/*
 * file:       ConstraintType.java
 * author:     Jon Iles
 * date:       2003-02-01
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

package org.mpxj;

/**
 * Constraint types recognised by MPXJ.
 */
public enum ConstraintType
{
   AS_SOON_AS_POSSIBLE,
   AS_LATE_AS_POSSIBLE,
   MUST_START_ON,
   MUST_FINISH_ON,
   START_NO_EARLIER_THAN,
   START_NO_LATER_THAN,
   FINISH_NO_EARLIER_THAN,
   FINISH_NO_LATER_THAN,
   START_ON,
   FINISH_ON;
}
