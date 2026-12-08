package org.mpxj.mpx;

import org.mpxj.DateOrder;
import org.mpxj.DayType;
import org.mpxj.ScheduleFrom;

final class DatatypeConverter
{
   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param value idate order as a string
    * @return enum instance
    */
   public static DateOrder parseDateOrder(String value)
   {
      int type = Integer.parseInt(value);
      if (type < 0 || type >= DateOrder.values().length)
      {
         return(DateOrder.MDY);
      }

      return DateOrder.values()[type];
   }

   public static String printDateOrder(DateOrder value)
   {
      return value == null ? "" : String.valueOf(value.ordinal());
   }

   public static DayType parseDayType(String value)
   {
      return org.mpxj.mpp.DatatypeConverter.readDayType(Integer.parseInt(value));
   }

   public static String printDayType(DayType value)
   {
      return String.valueOf(org.mpxj.mpp.DatatypeConverter.writeDayType(value));
   }

   public static ScheduleFrom parseScheduleFrom(String value)
   {
      return org.mpxj.mpp.DatatypeConverter.readScheduleFrom(Integer.parseInt(value));
   }

   public static String printScheduleFrom(ScheduleFrom value)
   {
      return value == null ? null : String.valueOf(org.mpxj.mpp.DatatypeConverter.writeScheduleFrom(value));
   }
}
