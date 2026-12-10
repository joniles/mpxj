/*
 * file:       CombinedCalendar.java
 * author:     Jon Iles
 * copyright:  (c) Packwood Software 2022
 * date:       08/11/2022
 */

/*
 * This library is free software; you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as published by the
 * Free Software Foundation; either version 2.1 of the License, or (at your
 * option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but
 * WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 * or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public
 * License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this library; if not, write to the Free Software Foundation, Inc.,
 * 59 Temple Place, Suite 330, Boston, MA 02111-1307, USA.
 */

package org.mpxj.common;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import org.mpxj.LocalTimeRange;
import org.mpxj.ProjectCalendar;
import org.mpxj.ProjectCalendarException;
import org.mpxj.ProjectCalendarHours;
import org.mpxj.TemporaryCalendar;

/**
 * A calendar which represents the intersection of working time between
 * two other calendars.
 */
public class CombinedCalendar extends ProjectCalendar
{
   /**
    * Constructor.
    *
    * @param calendar1 source calendar
    * @param calendar2 source calendar
    */
   public CombinedCalendar(ProjectCalendar calendar1, ProjectCalendar calendar2)
   {
      super(calendar1.getProjectContext(), true);
      m_calendar1 = calendar1;
      m_calendar2 = calendar2;
      m_exceptionCalendar = new TemporaryCalendar(calendar1.getProjectContext());
   }

   @Override public ProjectCalendarException getException(LocalDate date)
   {
      return getIntersection(date, m_calendar1.getException(date), m_calendar2.getException(date));
   }

   @Override public ProjectCalendarHours getHours(DayOfWeek day)
   {
      return getIntersection(m_calendar1.getHours(day), m_calendar2.getHours(day));
   }

   @Override protected ProjectCalendarHours getRanges(LocalDate date)
   {
      return getIntersection(m_calendar1.getHours(date), m_calendar2.getHours(date));
   }

   @Override protected ProjectCalendarHours getRanges(DayOfWeek day)
   {
      return getIntersection(m_calendar1.getHours(day), m_calendar2.getHours(day));
   }

   @Override public ProjectCalendarHours getCalendarHours(DayOfWeek day)
   {
      return getIntersection(m_calendar1.getCalendarHours(day), m_calendar2.getCalendarHours(day));
   }

   /**
    * Return the intersection between two sets of working hours.
    *
    * @param hours1 calendar1 working hours
    * @param hours2 caendar2 working hours
    * @return working hours intersection
    */
   private ProjectCalendarHours getIntersection(ProjectCalendarHours hours1, ProjectCalendarHours hours2)
   {
      if (hours1 == null)
      {
         hours1 = EMPTY_DATE_RANGES;
      }

      if (hours2 == null)
      {
         hours2 = EMPTY_DATE_RANGES;
      }

      return intersect(hours1, hours2, new ProjectCalendarHours());
   }

   /**
    * Return the intersection between two calendar exceptions. Where only one calendar
    * has an exception, it is intersected with the other calendar's hours for the date.
    *
    * @param date target date
    * @param exception1 calendar1 exception
    * @param exception2 calendar2 exception
    * @return exceptions intersection
    */
   private ProjectCalendarException getIntersection(LocalDate date, ProjectCalendarException exception1, ProjectCalendarException exception2)
   {
      // Neither calendar has an exception
      if (exception1 == null && exception2 == null)
      {
         return null;
      }

      // Results are held by a separate calendar so lookups don't add exceptions to this one.
      // shortcut: cached per date, assumes the source calendars don't change while this instance is in use
      return m_intersections.computeIfAbsent(date, d -> intersect(exception1 == null ? m_calendar1.getHours(d) : exception1, exception2 == null ? m_calendar2.getHours(d) : exception2, m_exceptionCalendar.addCalendarException(d)));
   }

   /**
    * Return the intersection between two sets of working hours.
    *
    * @param hours1 calendar1 working hours
    * @param hours2 calendar2 working hours
    * @param result container to populate with the result
    * @return container populated with the result
    * @param <T> hours contsianer type
    */
   private <T extends ProjectCalendarHours> T intersect(ProjectCalendarHours hours1, ProjectCalendarHours hours2, T result)
   {
      if (hours1 == null || hours2 == null)
      {
         return result;
      }

      for (LocalTimeRange range1 : hours1)
      {
         LocalTime range1Start = range1.getStart();
         LocalTime range1End = range1.getEnd();

         for (LocalTimeRange range2 : hours2)
         {
            LocalTime range2Start = range2.getStart();

            if (range1End != LocalTime.MIDNIGHT && !range1End.isAfter(range2Start))
            {
               // range1 finishes before range2 starts so there is no overlap, get the next range1
               break;
            }

            LocalTime range2End = range2.getEnd();
            if (range2End != LocalTime.MIDNIGHT && !range1Start.isBefore(range2End))
            {
               // range1 starts after range2 so there is no overlap, get the next range2
               continue;
            }

            LocalTime start = range1Start.isAfter(range2Start) ? range1Start : range2Start;
            LocalTime end;
            if (range1End == LocalTime.MIDNIGHT)
            {
               end = range2End;
            }
            else
            {
               if (range2End == LocalTime.MIDNIGHT)
               {
                  end = range1End;
               }
               else
               {
                  end = range1End.isBefore(range2End) ? range1End : range2End;
               }
            }
            result.add(new LocalTimeRange(start, end));
         }
      }

      return result;
   }

   private final ProjectCalendar m_calendar1;
   private final ProjectCalendar m_calendar2;
   private final ProjectCalendar m_exceptionCalendar;
   private final Map<LocalDate, ProjectCalendarException> m_intersections = new HashMap<>();
}