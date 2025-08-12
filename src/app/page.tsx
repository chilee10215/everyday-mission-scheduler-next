"use client";

import { SignIn, SignedIn, SignedOut } from "@clerk/nextjs";
import { MissionList } from "@/components/MissionList";
import { UserMenu } from "@/components/UserMenu";
import { Sidebar } from "@/components/Sidebar";

// Mock data - replace with real data later
const mockMissions = [
  {
    id: "1",
    name: "Morning Exercise",
    type: "daily" as const,
    completed: 5,
    target: 7,
  },
  {
    id: "2",
    name: "Read Books",
    type: "weekly" as const,
    completed: 3,
    target: 5,
  },
  {
    id: "3",
    name: "Complete Project",
    type: "monthly" as const,
    completed: 1,
    target: 1,
  },
];

export default function Home() {
  return (
    <>
      <SignedOut>
        <div className="min-h-screen flex items-center justify-center bg-gray-50">
          <SignIn />
        </div>
      </SignedOut>

      <SignedIn>
        <div className="min-h-screen bg-background">
          <header className="fixed top-0 left-0 right-0 bg-white shadow-sm z-40">
            <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 h-16 flex items-center justify-between">
              <h1 className="text-2xl font-bold text-gray-900">
                Everyday Mission Scheduler
              </h1>
              <UserMenu />
            </div>
          </header>

          <main className="pt-20 pb-8">
            <div className="max-w-3xl mx-auto px-4 sm:px-6 lg:px-8">
              <div className="mb-6 text-center">
                <p className="text-lg text-gray-600">
                  Welcome back! Ready to tackle today&apos;s missions?
                </p>
              </div>

              <div className="space-y-8">
                <section>
                  <h2 className="text-xl font-semibold text-gray-900 mb-4 text-center">
                    Today&apos;s Missions
                  </h2>
                  <MissionList missions={mockMissions} />
                </section>
              </div>
            </div>
          </main>

          <Sidebar />
        </div>
      </SignedIn>
    </>
  );
}
