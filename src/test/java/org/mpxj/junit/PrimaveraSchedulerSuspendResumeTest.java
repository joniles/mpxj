/*
 * file:       PrimaveraSchedulerSuspendResumeTest.java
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
import org.mpxj.Task;
import org.mpxj.TimeUnit;
import org.mpxj.cpm.PrimaveraScheduler;
import org.mpxj.primavera.PrimaveraXERFileReader;

/**
 * Validate that PrimaveraScheduler places the remaining work of an activity
 * suspended at the data date from its resume date (#937).
 * The synthetic schedule uses a Monday to Friday, 08:00-12:00 and 13:00-17:00 calendar,
 * with a data date of Wednesday 2026-03-04 08:00. Activity A1000 started on 2026-03-02,
 * was suspended at 2026-03-03 17:00 after 16h of work, and resumes on 2026-03-09 08:00
 * with 24h remaining. A1010 is a 16h finish-to-start successor.
 */
public class PrimaveraSchedulerSuspendResumeTest
{
   /**
    * Schedule the synthetic file and check the suspended activity and its successor.
    */
   @Test public void testRemainingWorkStartsAtResume() throws Exception
   {
      ProjectFile file = new PrimaveraXERFileReader().read(MpxjTestData.filePath("SuspendResume.xer"));
      new PrimaveraScheduler().schedule(file, file.getProjectProperties().getPlannedStart());

      Task suspended = file.getTaskByUniqueID(Integer.valueOf(300));
      assertEquals(LocalDateTime.of(2026, 3, 9, 8, 0), suspended.getRemainingEarlyStart());
      assertEquals(LocalDateTime.of(2026, 3, 11, 17, 0), suspended.getRemainingEarlyFinish());
      assertEquals(16.0, suspended.getActualDuration().convertUnits(TimeUnit.HOURS, file.getProjectProperties()).getDuration(), 0.01);
      assertEquals(24.0, suspended.getRemainingDuration().convertUnits(TimeUnit.HOURS, file.getProjectProperties()).getDuration(), 0.01);
      assertEquals(40.0, suspended.getDuration().convertUnits(TimeUnit.HOURS, file.getProjectProperties()).getDuration(), 0.01);

      Task successor = file.getTaskByUniqueID(Integer.valueOf(301));
      assertEquals(LocalDateTime.of(2026, 3, 12, 8, 0), successor.getEarlyStart());
      assertEquals(LocalDateTime.of(2026, 3, 13, 17, 0), successor.getEarlyFinish());
   }
}
