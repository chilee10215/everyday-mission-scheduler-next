import React from "react";
import { useUser, useClerk } from "@clerk/nextjs";
import { Settings, Edit3, User, LogOut } from "lucide-react";
import * as DropdownMenu from "@radix-ui/react-dropdown-menu";
import * as Avatar from "@radix-ui/react-avatar";

export const UserMenu: React.FC = () => {
  const { user } = useUser();
  const { signOut } = useClerk();

  return (
    <div className="flex items-center gap-4">
      <DropdownMenu.Root>
        <DropdownMenu.Trigger asChild>
          <button className="flex items-center gap-2 p-2 rounded-lg hover:bg-gray-100 transition-colors">
            <Avatar.Root className="w-8 h-8 rounded-full overflow-hidden">
              <Avatar.Image
                src={user?.imageUrl}
                alt={user?.fullName || "User"}
                className="w-full h-full object-cover"
              />
              <Avatar.Fallback className="w-full h-full bg-gray-200 flex items-center justify-center text-sm font-medium text-gray-600">
                {user?.firstName?.charAt(0) || "U"}
              </Avatar.Fallback>
            </Avatar.Root>
          </button>
        </DropdownMenu.Trigger>

        <DropdownMenu.Portal>
          <DropdownMenu.Content
            className="min-w-[200px] bg-white rounded-lg shadow-lg border p-1 z-50"
            sideOffset={5}
          >
            <div className="px-3 py-2 border-b">
              <p className="text-sm font-medium text-gray-900">
                {user?.fullName || "User"}
              </p>
              <p className="text-xs text-gray-500">
                {user?.primaryEmailAddress?.emailAddress}
              </p>
            </div>

            <DropdownMenu.Item className="flex items-center gap-2 px-3 py-2 text-sm text-gray-700 rounded hover:bg-gray-100 cursor-pointer transition-colors">
              <User className="w-4 h-4" />
              Profile
            </DropdownMenu.Item>

            <DropdownMenu.Item className="flex items-center gap-2 px-3 py-2 text-sm text-gray-700 rounded hover:bg-gray-100 cursor-pointer transition-colors">
              <Edit3 className="w-4 h-4" />
              Edit Missions
            </DropdownMenu.Item>

            <DropdownMenu.Item className="flex items-center gap-2 px-3 py-2 text-sm text-gray-700 rounded hover:bg-gray-100 cursor-pointer transition-colors">
              <Settings className="w-4 h-4" />
              Settings
            </DropdownMenu.Item>

            <DropdownMenu.Separator className="h-px bg-gray-200 my-1" />

            <DropdownMenu.Item
              className="flex items-center gap-2 px-3 py-2 text-sm text-red-600 rounded hover:bg-red-50 cursor-pointer transition-colors"
              onClick={() => signOut()}
            >
              <LogOut className="w-4 h-4" />
              Sign Out
            </DropdownMenu.Item>
          </DropdownMenu.Content>
        </DropdownMenu.Portal>
      </DropdownMenu.Root>
    </div>
  );
};
