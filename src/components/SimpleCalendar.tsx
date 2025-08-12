import React from "react";
import {
  format,
  startOfMonth,
  endOfMonth,
  eachDayOfInterval,
  isSameMonth,
  isSameDay,
  addMonths,
  subMonths,
} from "date-fns";

interface SimpleCalendarProps {
  currentDate?: Date;
  onDateSelect?: (date: Date) => void;
}

export const SimpleCalendar: React.FC<SimpleCalendarProps> = ({
  currentDate = new Date(),
  onDateSelect,
}) => {
  const [selectedDate, setSelectedDate] = React.useState(currentDate);
  const [viewDate, setViewDate] = React.useState(currentDate);

  const monthStart = startOfMonth(viewDate);
  const monthEnd = endOfMonth(viewDate);
  const daysInMonth = eachDayOfInterval({ start: monthStart, end: monthEnd });

  // Get the first day of the month to calculate padding
  const firstDayOfMonth = monthStart.getDay();
  const paddingDays = Array.from({ length: firstDayOfMonth }, (_, i) => i);

  const handleDateClick = (date: Date) => {
    setSelectedDate(date);
    onDateSelect?.(date);
  };

  const goToPreviousMonth = () => {
    setViewDate(subMonths(viewDate, 1));
  };

  const goToNextMonth = () => {
    setViewDate(addMonths(viewDate, 1));
  };

  const isToday = (date: Date) => isSameDay(date, new Date());
  const isSelected = (date: Date) => isSameDay(date, selectedDate);
  const isCurrentMonth = (date: Date) => isSameMonth(date, viewDate);

  return (
    <div className="w-full h-full bg-white rounded-lg shadow-sm">
      {/* Calendar Header */}
      <div className="flex items-center justify-between p-4 border-b">
        <button
          onClick={goToPreviousMonth}
          className="p-2 hover:bg-gray-100 rounded-lg transition-colors"
        >
          <svg
            className="w-5 h-5"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M15 19l-7-7 7-7"
            />
          </svg>
        </button>

        <h3 className="text-lg font-semibold text-gray-900">
          {format(viewDate, "MMMM yyyy")}
        </h3>

        <button
          onClick={goToNextMonth}
          className="p-2 hover:bg-gray-100 rounded-lg transition-colors"
        >
          <svg
            className="w-5 h-5"
            fill="none"
            stroke="currentColor"
            viewBox="0 0 24 24"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth={2}
              d="M9 5l7 7-7 7"
            />
          </svg>
        </button>
      </div>

      {/* Calendar Grid */}
      <div className="p-4">
        {/* Day Names */}
        <div className="grid grid-cols-7 gap-1 mb-2">
          {["Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"].map((day) => (
            <div
              key={day}
              className="text-center text-sm font-medium text-gray-500 py-2"
            >
              {day}
            </div>
          ))}
        </div>

        {/* Calendar Days */}
        <div className="grid grid-cols-7 gap-1">
          {/* Padding days */}
          {paddingDays.map((_, index) => (
            <div key={`padding-${index}`} className="h-10" />
          ))}

          {/* Month days */}
          {daysInMonth.map((day) => (
            <button
              key={day.toISOString()}
              onClick={() => handleDateClick(day)}
              className={`
                h-10 rounded-lg text-sm font-medium transition-colors
                ${
                  isToday(day)
                    ? "bg-blue-500 text-white hover:bg-blue-600"
                    : isSelected(day)
                    ? "bg-blue-100 text-blue-900 hover:bg-blue-200"
                    : isCurrentMonth(day)
                    ? "text-gray-900 hover:bg-gray-100"
                    : "text-gray-400"
                }
              `}
            >
              {format(day, "d")}
            </button>
          ))}
        </div>
      </div>
    </div>
  );
};
