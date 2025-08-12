import React from "react";
import { CheckCircle, Clock, Target } from "lucide-react";
import * as Progress from "@radix-ui/react-progress";

interface Mission {
  id: string;
  name: string;
  type: "daily" | "weekly" | "monthly";
  completed: number;
  target: number;
}

interface MissionListProps {
  missions: Mission[];
}

const getMissionIcon = (type: Mission["type"]) => {
  switch (type) {
    case "daily":
      return <Clock className="w-5 h-5 text-blue-500" />;
    case "weekly":
      return <Target className="w-5 h-5 text-green-500" />;
    case "monthly":
      return <CheckCircle className="w-5 h-5 text-purple-500" />;
    default:
      return <Clock className="w-5 h-5 text-gray-500" />;
  }
};

const getMissionTypeLabel = (type: Mission["type"]) => {
  switch (type) {
    case "daily":
      return "Daily";
    case "weekly":
      return "Weekly";
    case "monthly":
      return "Monthly";
    default:
      return "Unknown";
  }
};

export const MissionList: React.FC<MissionListProps> = ({ missions }) => {
  return (
    <div className="space-y-4">
      {missions.map((mission) => {
        const progress = (mission.completed / mission.target) * 100;
        return (
          <div
            key={mission.id}
            className="bg-white rounded-lg shadow-sm border p-4 hover:shadow-md transition-shadow"
          >
            <div className="flex items-center justify-between mb-3">
              <div className="flex items-center gap-3">
                {getMissionIcon(mission.type)}
                <div>
                  <h3 className="font-medium text-gray-900">{mission.name}</h3>
                  <p className="text-sm text-gray-500">
                    {getMissionTypeLabel(mission.type)} Mission
                  </p>
                </div>
              </div>
              <div className="text-right">
                <p className="text-sm font-medium text-gray-900">
                  {mission.completed}/{mission.target}
                </p>
                <p className="text-xs text-gray-500">completed</p>
              </div>
            </div>
            <Progress.Root
              className="relative overflow-hidden bg-gray-200 rounded-full h-2"
              value={progress}
            >
              <Progress.Indicator
                className="bg-primary h-full transition-all duration-300 ease-out"
                style={{ width: `${progress}%` }}
              />
            </Progress.Root>
          </div>
        );
      })}
    </div>
  );
};
