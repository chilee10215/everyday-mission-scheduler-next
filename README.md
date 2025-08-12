# Everyday Mission Scheduler - Next.js

A Next.js application for tracking daily, weekly, and monthly missions with calendar integration.

## Features

- 🔐 User authentication with Clerk
- 📅 Mission tracking with progress bars
- 🗓️ Calendar integration with Toast UI Calendar
- 🎯 Achievement and reward system
- ✨ Smooth animations with React Spring
- 🎨 Modern UI with Tailwind CSS

## Tech Stack

- **Framework**: Next.js 15 with App Router
- **Authentication**: Clerk
- **Styling**: Tailwind CSS
- **Animations**: React Spring
- **Calendar**: Toast UI Calendar
- **UI Components**: Radix UI
- **Icons**: Lucide React
- **Language**: TypeScript

## Getting Started

### Prerequisites

- Node.js 18+
- npm or yarn
- Clerk account

### Installation

1. Clone the repository:

```bash
git clone <repository-url>
cd everyday-mission-scheduler-next
```

2. Install dependencies:

```bash
npm install
```

3. Set up environment variables:
   Create a `.env.local` file in the root directory:

```env
# Clerk Configuration
NEXT_PUBLIC_CLERK_PUBLISHABLE_KEY=your_publishable_key_here
CLERK_SECRET_KEY=your_secret_key_here

# Optional: Clerk URLs
NEXT_PUBLIC_CLERK_SIGN_IN_URL=/sign-in
NEXT_PUBLIC_CLERK_SIGN_UP_URL=/sign-up
NEXT_PUBLIC_CLERK_AFTER_SIGN_IN_URL=/
NEXT_PUBLIC_CLERK_AFTER_SIGN_UP_URL=/
```

4. Run the development server:

```bash
npm run dev
```

5. Open [http://localhost:3000](http://localhost:3000) in your browser.

## Project Structure

```
src/
├── app/
│   ├── globals.css          # Global styles
│   ├── layout.tsx           # Root layout with Clerk provider
│   └── page.tsx             # Main dashboard page
├── components/
│   ├── Dialog.tsx           # Reusable dialog component
│   ├── MissionList.tsx      # Mission list with progress bars
│   ├── Sidebar.tsx          # Animated sidebar with calendar
│   └── UserMenu.tsx         # User menu with dropdown
└── types/
    └── toast-ui-calendar.d.ts  # TypeScript declarations
```

## Key Components

### MissionList

Displays daily, weekly, and monthly missions with progress tracking.

### Sidebar

Animated sidebar with:

- Calendar view using Toast UI Calendar
- Achievement tracking
- Progress bars for different time periods

### UserMenu

User profile menu with:

- Profile information
- Mission editing
- Settings
- Sign out functionality

## Development

### Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run start` - Start production server
- `npm run lint` - Run ESLint

### Adding New Features

1. Create new components in `src/components/`
2. Add new pages in `src/app/` following Next.js App Router conventions
3. Update types in `src/types/` as needed

## Deployment

The app can be deployed to Vercel, Netlify, or any other Next.js-compatible platform.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

## License

MIT License
