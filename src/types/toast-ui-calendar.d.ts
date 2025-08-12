declare module '@toast-ui/react-calendar' {
  import React from 'react';

  interface CalendarProps {
    height?: string | number;
    view?: string;
    month?: {
      dayNames?: string[];
      isAlways6Weeks?: boolean;
    };
    usageStatistics?: boolean;
  }

  const Calendar: React.FC<CalendarProps>;
  export default Calendar;
} 