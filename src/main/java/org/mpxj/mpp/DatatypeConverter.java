package org.mpxj.mpp;

import java.util.HashMap;
import java.util.Map;

import org.mpxj.AccrueType;
import org.mpxj.BookingType;
import org.mpxj.ConstraintType;
import org.mpxj.DayType;
import org.mpxj.EarnedValueMethod;
import org.mpxj.RelationType;
import org.mpxj.ResourceRequestType;
import org.mpxj.ScheduleFrom;
import org.mpxj.TaskMode;
import org.mpxj.TaskType;
import org.mpxj.TimescaleUnits;
import org.mpxj.ViewType;

// TODO: use of ordinals
public final class DatatypeConverter
{
   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static GanttBarMiddleShape readGanttBarMiddleShape(int type)
   {
      if (type < 0 || type >= GANTT_BAR_MIDDLE_SHAPES.length)
      {
         return GanttBarMiddleShape.NONE;
      }

      return GANTT_BAR_MIDDLE_SHAPES[type];
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static AccrueType readAccrueType(int type)
   {
      if (type < 0 || type >= ACCRUE_TYPES.length)
      {
         return AccrueType.PRORATED;
      }

      return ACCRUE_TYPES[type];
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static AccrueType readAccrueType(Number type)
   {
      if (type == null)
      {
         return AccrueType.PRORATED;
      }

      return readAccrueType(type.intValue());
   }

   /**
    * Retrieve an instance of the BackgroundPattern enum based on its int value.
    *
    * @param type int type
    * @return BackgroundPattern instance
    */
   public static BackgroundPattern readBackgroundPattern(int type)
   {
      if (type < 0 || type >= BACKGROUND_PATTERNS.length)
      {
         return BackgroundPattern.TRANSPARENT;
      }

      return BACKGROUND_PATTERNS[type];
   }

   /**
    * Retrieve a ColorType based on an int value.
    *
    * @param type int representation of a BookingType value
    * @return BookingType instance
    */
   public static BookingType readBookingType(int type)
   {
      if (type < 0 || type >= BOOKING_TYPES.length)
      {
         return BookingType.PROPOSED;
      }

      return BOOKING_TYPES[type];
   }

   /**
    * Retrieve a ColorType based on an int value.
    *
    * @param value int representation of a ColorType value
    * @return ColorType instance or null
    */
   public static ColorType readColorType(int value)
   {
      if (value < 0 || value >= COLOR_TYPES.length)
      {
         return ColorType.AUTOMATIC;
      }

      return COLOR_TYPES[value];
   }

   /**
    * Retrieve a GanttBarDateFormat based on an int value.
    *
    * @param value int representation of a GanttBarDateFormat value
    * @return GanttBarDateFormat instance or null
    */
   public static GanttBarDateFormat readGanttBarDateFormat(int value)
   {
      if (value < 0 || value >= GANTT_BAR_DATE_FORMATS.length)
      {
         return GanttBarDateFormat.DEFAULT;
      }

      return GANTT_BAR_DATE_FORMATS[value];
   }

   /**
    * Retrieve a GanttBarStartEndType based on an int value.
    *
    * @param value int representation of a GanttBarStartEndType value
    * @return GanttBarStartEndType instance or null
    */
   public static GanttBarStartEndType readGanttBarStartEndType(int value)
   {
      if (value < 0 || value >= GANTT_BAR_START_END_TYPES.length)
      {
         return GanttBarStartEndType.SOLID;
      }

      return GANTT_BAR_START_END_TYPES[value];
   }

   /**
    * Retrieve an Interval based on an int value.
    *
    * @param value int representation of a Interval value
    * @return Interval instance or null
    */
   public static Interval readInterval(int value)
   {
      if (value < 0 || value >= INTERVALS.length)
      {
         return null;
      }

      return INTERVALS[value];
   }

   /**
    * Retrieve a LineStyle based on an int value.
    *
    * @param value int representation of a LineStyle value
    * @return LineStyle instance or null
    */
   public static LineStyle readLineStyle(int value)
   {
      if (value < 0 || value >= LINE_STYLES.length)
      {
         return LineStyle.NONE;
      }

      return LINE_STYLES[value];
   }

   /**
    * Retrieve a NonWorkingTimeStyle based on an int value.
    *
    * @param value int representation of a NonWorkingTimeStyle value
    * @return NonWorkingTimeStyle instance or null
    */
   public static NonWorkingTimeStyle readNonWorkingTimeStyle(int value)
   {
      if (value < 0 || value >= NON_WORKING_TIME_STYLES.length)
      {
         return NonWorkingTimeStyle.IN_FRONT;
      }

      return NON_WORKING_TIME_STYLES[value];
   }

   /**
    * Retrieve a task type by its integer value.
    *
    * @param type task type value
    * @return TaskType instance
    */
   public static TaskType readTaskType(int type)
   {
      if (type < 0 || type >= TASK_TYPES.length)
      {
         return TaskType.FIXED_WORK;
      }
      return TASK_TYPES[type];
   }

   /**
    * Retrieve the integer value representing a task type.
    *
    * @param type TaskType instance
    * @return integer value
    */
   public static int writeTaskType(TaskType type)
   {
      if (type == null)
      {
         type = TaskType.FIXED_UNITS;
      }

      return TASK_TYPES_MAP.get(type).intValue();
   }

   /**
    * Retrieve a TimescaleAlignment based on an int value.
    *
    * @param value int representation of a TimescaleAlignment value
    * @return TimescaleAlignment instance or null
    */
   public static TimescaleAlignment readTimescaleAlignment(int value)
   {
      if (value < 0 || value >= TIMESCALE_ALIGNMENTS.length)
      {
         return TimescaleAlignment.CENTER;
      }

      return TIMESCALE_ALIGNMENTS[value];
   }

   /**
    * Retrieve a timescale unit by its integer value.
    *
    * @param type timescale units value
    * @return TimescaleUnits instance
    */
   public static TimescaleUnits readTimescaleUnits(int type)
   {
      type += 1;
      if (type < 0 || type > TIMESCALE_UNITS.length)
      {
         return TimescaleUnits.NONE;
      }

      return TIMESCALE_UNITS[type];
   }

   /**
    * Retrieve a ViewType based on an int value.
    *
    * @param value int representation of a ViewType value
    * @return ViewType instance
    */
   public static ViewType readViewType(int value)
   {
      if (value < 0 || value >= VIEW_TYPES.length)
      {
         return ViewType.UNKNOWN;
      }

      return VIEW_TYPES[value];
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static ScheduleFrom readScheduleFrom(int type)
   {
      if (type < 0 || type >= ScheduleFrom.values().length)
      {
         return ScheduleFrom.START;
      }
      return ScheduleFrom.values()[type];
   }

   public static int writeScheduleFrom(ScheduleFrom value)
   {
      return value.ordinal();
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static ConstraintType readConstraintType(int type)
   {
      if (type < 0 || type >= ConstraintType.values().length)
      {
         return ConstraintType.AS_SOON_AS_POSSIBLE;
      }
      return ConstraintType.values()[type];
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static DayType readDayType(int type)
   {
      if (type < 0 || type >= DayType.values().length)
      {
         return DayType.NON_WORKING;
      }

      return DayType.values()[type];
   }

   public static int writeDayType(DayType type)
   {
      if (type == null)
      {
         return DayType.DEFAULT.ordinal();
      }

      return type.ordinal();
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static LinkStyle readLinkStyle(int type)
   {
      if (type < 0 || type >= LinkStyle.values().length)
      {
         return LinkStyle.END_TOP;
      }

      return LinkStyle.values()[type];
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static TaskMode readTaskMode(int type)
   {
      if (type < 0 || type >= TaskMode.values().length)
      {
         return TaskMode.AUTO_SCHEDULED;
      }
      return TaskMode.values()[type];
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static EarnedValueMethod readEarnedValueMethod(int type)
   {
      if (type < 0 || type >= EarnedValueMethod.values().length)
      {
         return EarnedValueMethod.PHYSICAL_PERCENT_COMPLETE;
      }
      return EarnedValueMethod.values()[type];
   }

   public static int writeEarnedValueMethod(EarnedValueMethod value)
   {
      return value == null ? EarnedValueMethod.PERCENT_COMPLETE.ordinal() : value.ordinal();
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static ResourceRequestType readResourceRequestType(int type)
   {
      if (type < 0 || type >= ResourceRequestType.values().length)
      {
         return ResourceRequestType.NONE;
      }
      return ResourceRequestType.values()[type];
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static RelationType readRelationType(int type)
   {
      if (type < 0 || type >= RelationType.values().length)
      {
         return RelationType.FINISH_START;
      }
      return RelationType.values()[type];
   }

   private static final GanttBarMiddleShape[] GANTT_BAR_MIDDLE_SHAPES = new GanttBarMiddleShape[]
      {
         GanttBarMiddleShape.NONE,
         GanttBarMiddleShape.ROUNDED,
         GanttBarMiddleShape.TOP_THIN_ROUNDED,
         GanttBarMiddleShape.MIDDLE_THIN_ROUNDED,
         GanttBarMiddleShape.BOTTOM_THIN_ROUNDED,
         GanttBarMiddleShape.TOP_LINE,
         GanttBarMiddleShape.MIDDLE_LINE,
         GanttBarMiddleShape.BOTTOM_LINE
      };

   private static final AccrueType[] ACCRUE_TYPES = new AccrueType[] {null, AccrueType.START, AccrueType.END, AccrueType.PRORATED};

   private static final BackgroundPattern[] BACKGROUND_PATTERNS = new BackgroundPattern[]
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

   private static final BookingType[] BOOKING_TYPES = new BookingType[] {BookingType.COMMITTED, BookingType.PROPOSED};

   private static final ColorType[] COLOR_TYPES = {
      ColorType.BLACK,
      ColorType.RED,
      ColorType.YELLOW,
      ColorType.LIME,
      ColorType.AQUA,
      ColorType.BLUE,
      ColorType.FUSCHIA,
      ColorType.WHITE,
      ColorType.MAROON,
      ColorType.GREEN,
      ColorType.OLIVE,
      ColorType.NAVY,
      ColorType.PURPLE,
      ColorType.TEAL,
      ColorType.GRAY,
      ColorType.SILVER,
      ColorType.AUTOMATIC
   };

   private static final GanttBarDateFormat[] GANTT_BAR_DATE_FORMATS = {
      GanttBarDateFormat.DEFAULT,
      GanttBarDateFormat.DDMMYY_MMSS,
      GanttBarDateFormat.DDMMYY,
      GanttBarDateFormat.DD_MMMM_YYYY_HHMM,
      GanttBarDateFormat.DD_MMMM_YYYY,
      GanttBarDateFormat.DD_MMM_HHMM,
      GanttBarDateFormat.DD_MMM_YY,
      GanttBarDateFormat.DD_MMMM,
      GanttBarDateFormat.DD_MMM,
      GanttBarDateFormat.DDD_DDMMYY_HHMM,
      GanttBarDateFormat.DDD_DDMMYY,
      GanttBarDateFormat.DDD_DD_MMM_YY,
      GanttBarDateFormat.DDD_HHMM,
      GanttBarDateFormat.DDMM,
      GanttBarDateFormat.DD,
      GanttBarDateFormat.HHMM,
      GanttBarDateFormat.DDD_DD_MMM,
      GanttBarDateFormat.DDD_DDMM,
      GanttBarDateFormat.DDD_DD,
      GanttBarDateFormat.MWW,
      GanttBarDateFormat.MWWYY_HHMM,
      GanttBarDateFormat.DDMMYYYY
   };

   private static final GanttBarStartEndType[] GANTT_BAR_START_END_TYPES = {
      GanttBarStartEndType.SOLID,
      GanttBarStartEndType.FRAMED,
      GanttBarStartEndType.DASHED
   };

   private static final Interval[] INTERVALS = {
      Interval.DAILY,
      Interval.WEEKLY,
      Interval.MONTHLY
   };

   private static final LineStyle[] LINE_STYLES = {
      LineStyle.NONE,
      LineStyle.SOLID,
      LineStyle.DOTTED1,
      LineStyle.DOTTED2,
      LineStyle.DASHED
   };

   private static final NonWorkingTimeStyle[] NON_WORKING_TIME_STYLES = {
      NonWorkingTimeStyle.BEHIND,
      NonWorkingTimeStyle.IN_FRONT,
      NonWorkingTimeStyle.DO_NOT_DRAW
   };

   private static final TaskType[] TASK_TYPES = {
      TaskType.FIXED_UNITS,
      TaskType.FIXED_DURATION,
      TaskType.FIXED_WORK
   };

   private static final Map<TaskType, Integer> TASK_TYPES_MAP = new HashMap<>();
   static
   {
      TASK_TYPES_MAP.put(TaskType.FIXED_UNITS, Integer.valueOf(0));
      TASK_TYPES_MAP.put(TaskType.FIXED_DURATION, Integer.valueOf(1));
      TASK_TYPES_MAP.put(TaskType.FIXED_WORK, Integer.valueOf(2));
      TASK_TYPES_MAP.put(TaskType.FIXED_DURATION_AND_UNITS, Integer.valueOf(1));
   }

   private static final TimescaleAlignment[] TIMESCALE_ALIGNMENTS = {
      TimescaleAlignment.LEFT,
      TimescaleAlignment.CENTER,
      TimescaleAlignment.RIGHT
   };

   private static final TimescaleUnits[] TIMESCALE_UNITS = {
      TimescaleUnits.NONE,
      TimescaleUnits.MINUTES,
      TimescaleUnits.HOURS,
      TimescaleUnits.DAYS,
      TimescaleUnits.WEEKS,
      TimescaleUnits.THIRDS_OF_MONTHS,
      TimescaleUnits.MONTHS,
      TimescaleUnits.QUARTERS,
      TimescaleUnits.HALF_YEARS,
      TimescaleUnits.YEARS
   };

   private static final ViewType[] VIEW_TYPES = new ViewType[] {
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
