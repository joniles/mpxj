/*
 * file:       BackgroundPatternHelper.java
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

/**
 * Helper class for the BackgroundPattern enumeration.
 */
final class BackgroundPatternHelper
{
   /**
    * Retrieve an instance of the BackgroundPattern enum based on its int value.
    *
    * @param type int type
    * @return BackgroundPattern instance
    */
   public static BackgroundPattern getInstance(int type)
   {
      if (type < 0 || type >= TYPE_VALUES.length)
      {
         return BackgroundPattern.TRANSPARENT;
      }

      return TYPE_VALUES[type];
   }

   private static final BackgroundPattern[] TYPE_VALUES = new BackgroundPattern[]
      {
         BackgroundPattern.TRANSPARENT,
         BackgroundPattern.SOLID,
         BackgroundPattern.LIGHT_DOTTED,
         BackgroundPattern.DOTTED,
         BackgroundPattern.HEAVY_DOTTED,
         BackgroundPattern.BACK_SLASH,
         BackgroundPattern.FORWARD_SLASH,
         BackgroundPattern.INVERSE_BACK_SLASH,
         BackgroundPattern.INVERSE_FORWARD_SLASH,
         BackgroundPattern.LIGHT_VERTICAL_STRIPE,
         BackgroundPattern.HEAVY_VERTICAL_STRIPE,
         BackgroundPattern.CHECKERED,
         BackgroundPattern.DENSE_FORWARD_SLASH,
         BackgroundPattern.INVERSE_CHECKERED
      };
}
