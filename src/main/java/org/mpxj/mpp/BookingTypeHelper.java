/*
 * file:       BookingTypeHelper.java
 * author:     Jon Iles
 * date:       2026-12-02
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

import org.mpxj.BookingType;

/**
 * Helper class for the BookingType enumeration.
 */
public final class BookingTypeHelper
{
   /**
    * Retrieve a ColorType based on an int value.
    *
    * @param type int representation of a BookingType value
    * @return BookingType instance
    */
   public static BookingType getInstance(int type)
   {
      if (type < 0 || type >= TYPE_VALUES.length)
      {
         return BookingType.PROPOSED;
      }

      return TYPE_VALUES[type];
   }

   private static final BookingType[] TYPE_VALUES = new BookingType[] {BookingType.COMMITTED, BookingType.PROPOSED};
}
