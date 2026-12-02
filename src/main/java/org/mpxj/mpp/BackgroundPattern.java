/*
 * file:       BackgroundPattern.java
 * author:     Jon Iles
 * date:       2010-03-31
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
 * Represents the pattern used to fill a group.
 */
public enum BackgroundPattern
{
   TRANSPARENT,
   SOLID,
   LIGHT_DOTTED,
   DOTTED,
   HEAVY_DOTTED,
   BACK_SLASH,
   FORWARD_SLASH,
   INVERSE_BACK_SLASH,
   INVERSE_FORWARD_SLASH,
   LIGHT_VERTICAL_STRIPE,
   HEAVY_VERTICAL_STRIPE,
   CHECKERED,
   DENSE_FORWARD_SLASH,
   INVERSE_CHECKERED;
}
