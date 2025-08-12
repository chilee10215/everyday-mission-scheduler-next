import React, { useState } from "react";
import { Calendar as CalendarIcon, Trophy } from "lucide-react";
import { useSpring, animated } from "@react-spring/web";
import * as Progress from "@radix-ui/react-progress";
import { Dialog } from "./Dialog";
import { SimpleCalendar } from "./SimpleCalendar";

export const Sidebar: React.FC = () => {
  const [isOpen, setIsOpen] = useState(false);
  const [activeDialog, setActiveDialog] = useState<
    "calendar" | "achievements" | null
  >(null);

  const sidebarSpring = useSpring({
    transform: isOpen ? "translateX(0%)" : "translateX(100%)",
    width: isOpen ? 200 : 40,
    config: {
      tension: 300,
      friction: 30,
    },
  });

  const CalendarContent = () => (
    <div className="h-[600px]">
      <SimpleCalendar
        currentDate={new Date()}
        onDateSelect={(date) => {
          console.log("Selected date:", date);
          // You can add mission creation or editing logic here
        }}
      />
    </div>
  );

  const AchievementsContent = () => (
    <div className="space-y-6">
      <div className="card">
        <h3 className="text-lg font-semibold mb-4">Monthly Progress</h3>
        <Progress.Root
          className="relative overflow-hidden bg-gray-200 rounded-full h-4 mb-2"
          value={75}
        >
          <Progress.Indicator
            className="bg-primary w-full h-full transition-transform duration-300 ease-out"
            style={{ transform: "translateX(-25%)" }}
          />
        </Progress.Root>
        <p className="text-sm text-gray-600">75% completed</p>
      </div>

      <div className="card">
        <h3 className="text-lg font-semibold mb-4">Rewards</h3>
        <div className="space-y-3">
          <div className="flex items-center gap-3">
            <Trophy className="w-5 h-5 text-yellow-500" />
            <span className="text-sm">Early Bird (5 days streak)</span>
          </div>
          <div className="flex items-center gap-3">
            <Trophy className="w-5 h-5 text-gray-400" />
            <span className="text-sm text-gray-500">
              Super Achiever (Locked)
            </span>
          </div>
        </div>
      </div>
    </div>
  );

  return (
    <>
      <div className="fixed top-0 right-0 h-screen z-50 pointer-events-none">
        <button
          className="absolute left-0 top-1/2 -translate-x-full -translate-y-1/2 w-10 h-20 bg-white shadow-lg rounded-l-lg flex items-center justify-center cursor-pointer pointer-events-auto"
          onClick={() => setIsOpen(!isOpen)}
        >
          {isOpen ? (
            <span className="text-gray-600 text-xl">&gt;</span>
          ) : (
            <span className="text-gray-600 text-xl">&lt;</span>
          )}
        </button>

        <animated.div
          style={sidebarSpring}
          className="h-full bg-white shadow-lg pointer-events-auto"
        >
          <div className="p-4 space-y-4">
            <button
              onClick={() => setActiveDialog("calendar")}
              className="flex items-center gap-2 w-full px-4 py-2 text-sm font-medium text-gray-700 rounded-lg hover:bg-gray-100 transition-colors"
            >
              <CalendarIcon className="w-4 h-4" />
              Calendar
            </button>
            <button
              onClick={() => setActiveDialog("achievements")}
              className="flex items-center gap-2 w-full px-4 py-2 text-sm font-medium text-gray-700 rounded-lg hover:bg-gray-100 transition-colors"
            >
              <Trophy className="w-4 h-4" />
              Achievements
            </button>
          </div>
        </animated.div>
      </div>

      <Dialog
        isOpen={activeDialog === "calendar"}
        onClose={() => setActiveDialog(null)}
        title="Calendar"
      >
        <CalendarContent />
      </Dialog>

      <Dialog
        isOpen={activeDialog === "achievements"}
        onClose={() => setActiveDialog(null)}
        title="Achievements"
      >
        <AchievementsContent />
      </Dialog>
    </>
  );
};
