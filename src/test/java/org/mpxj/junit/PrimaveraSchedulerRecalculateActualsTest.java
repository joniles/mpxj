/*
 * file:       PrimaveraSchedulerRecalculateActualsTest.java
 * date:       2026-12-10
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

package org.mpxj.junit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.mpxj.ProjectFile;
import org.mpxj.ResourceAssignment;
import org.mpxj.Task;
import org.mpxj.TimeUnit;
import org.mpxj.cpm.PrimaveraScheduler;
import org.mpxj.primavera.PrimaveraXERFileReader;

/**
 * Validate the actual and remaining work PrimaveraScheduler sets when
 * "Recalculate Actual Units and Cost when Duration % Complete Changes" is enabled.
 * The synthetic schedule uses a Monday to Friday, 08:00-12:00 and 13:00-17:00 calendar,
 * with a data date of Wednesday 2026-03-04 08:00. Resource dependent activity A2000
 * started on 2026-03-02 and its file holds a stale remaining duration of 16h.
 * Its assignment is 80h of planned work at 200% units, with 8h of lag and 8h of remaining lag.
 * Scheduling gives a remaining duration of 24h, so duration % complete becomes 40%
 * against the 40h planned duration, and the assignment's actuals are recalculated.
 */
public class PrimaveraSchedulerRecalculateActualsTest
{
   /**
    * Schedule the synthetic file and check the recalculated assignment.
    */
   @Test public void testRecalculatedWork() throws Exception
   {
      ProjectFile file = new PrimaveraXERFileReader().read(MpxjTestData.filePath("RecalculateActuals.xer"));
      new PrimaveraScheduler().schedule(file, file.getProjectProperties().getPlannedStart());

      Task task = file.getTaskByUniqueID(Integer.valueOf(600));
      assertEquals(40.0, task.getPercentageComplete().doubleValue(), 0.01);

      // 40% of 80h planned work: work is not divided by the 200% units
      ResourceAssignment assignment = task.getResourceAssignments().get(0);
      assertEquals(32.0, assignment.getActualWork().convertUnits(TimeUnit.HOURS, file.getProjectProperties()).getDuration(), 0.01);
      assertEquals(48.0, assignment.getRemainingWork().convertUnits(TimeUnit.HOURS, file.getProjectProperties()).getDuration(), 0.01);

      // 48h at 200% takes 24h, starting at the data date: lag is not applied once the assignment has started
      assertEquals(LocalDateTime.of(2026, 3, 4, 8, 0), assignment.getRemainingEarlyStart());
      assertEquals(LocalDateTime.of(2026, 3, 6, 17, 0), assignment.getRemainingEarlyFinish());
   }
}
