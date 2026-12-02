package org.mpxj.mpp;

import org.mpxj.AccrueType;
import org.mpxj.common.NumberHelper;

public final class AccrueTypeHelper
{
   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static AccrueType getInstance(int type)
   {
      if (type < 0 || type >= TYPE_VALUES.length)
      {
         return AccrueType.PRORATED;
      }

      return TYPE_VALUES[type];
   }

   /**
    * Retrieve an instance of the enum based on its int value.
    *
    * @param type int type
    * @return enum instance
    */
   public static AccrueType getInstance(Number type)
   {
      if (type == null)
      {
         return AccrueType.PRORATED;
      }

      return getInstance(type.intValue());
   }

   private static final AccrueType[] TYPE_VALUES = new AccrueType[] {null, AccrueType.START, AccrueType.END, AccrueType.PRORATED};
}
