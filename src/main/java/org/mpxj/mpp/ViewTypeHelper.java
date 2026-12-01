/*
 * file:       ViewTypeHelper.java
 * author:     Jon Iles
 * date:       2026-06-07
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

package org.mpxj.mpp;

import org.mpxj.ViewType;

/**
 * Helper class for the ViewType enumeration.
 */
final class ViewTypeHelper
{
   /**
    * Retrieve a ViewType based on an int value.
    *
    * @param value int representation of a ViewType value
    * @return ViewType instance
    */
   public static ViewType getInstance(int value)
   {
      if (value < 0 || value >= TYPE_VALUES.length)
      {
         return ViewType.UNKNOWN;
      }

      return TYPE_VALUES[value];
   }

   private static final ViewType[] TYPE_VALUES = new ViewType[] {
      ViewType.UNKNOWN,
      ViewType.GANTT_CHART,
      ViewType.NETWORK_DIAGRAM,
      ViewType.RELATIONSHIP_DIAGRAM,
      ViewType.TASK_FORM,
      ViewType.TASK_SHEET,
      ViewType.RESOURCE_FORM,
      ViewType.RESOURCE_SHEET,
      ViewType.RESOURCE_GRAPH,
      ViewType.UNKNOWN,
      ViewType.TASK_DETAILS_FORM,
      ViewType.TASK_NAME_FORM,
      ViewType.RESOURCE_NAME_FORM,
      ViewType.CALENDAR,
      ViewType.TASK_USAGE,
      ViewType.RESOURCE_USAGE
   };
}
