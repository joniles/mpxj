/*
 * file:       ViewType.java
 * author:     Jon Iles
 * date:       2006-01-27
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

import org.mpxj.common.EnumHelper;
import org.mpxj.common.NumberHelper;

/**
 * This class represents the enumeration of the valid types of view.
 */
public enum ViewType
{
   UNKNOWN,
   GANTT_CHART,
   NETWORK_DIAGRAM,
   RELATIONSHIP_DIAGRAM,
   TASK_FORM,
   TASK_SHEET,
   RESOURCE_FORM,
   RESOURCE_SHEET,
   RESOURCE_GRAPH,
   TASK_DETAILS_FORM,
   TASK_NAME_FORM,
   RESOURCE_NAME_FORM,
   CALENDAR,
   TASK_USAGE,
   RESOURCE_USAGE;
}
