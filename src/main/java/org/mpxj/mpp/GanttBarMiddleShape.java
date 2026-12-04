/*
 * file:       GanttBarMiddleShape.java
 * author:     Tom Ollar
 * date:       2009-04-04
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
 * Represents the shape type used to draw the middle section of a Gantt bar.
 */
public enum GanttBarMiddleShape
{
   NONE,
   ROUNDED,
   TOP_THIN_ROUNDED,
   MIDDLE_THIN_ROUNDED,
   BOTTOM_THIN_ROUNDED,
   TOP_LINE,
   MIDDLE_LINE,
   BOTTOM_LINE,
}
