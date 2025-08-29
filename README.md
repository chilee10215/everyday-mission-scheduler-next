# Everyday Mission Scheduler - Next.js

A modern, responsive Next.js application for tracking daily, weekly, and monthly missions with calendar integration and user authentication.

## ✨ Features

- 🔐 **User Authentication** with Clerk
- 📅 **Interactive Calendar** with mission scheduling
- 🎯 **Mission Tracking** with progress bars
- 🎨 **Modern UI** with Tailwind CSS
- ✨ **Smooth Animations** with React Spring
- 📱 **Responsive Design** for all devices
- 🔄 **Real-time Updates** with React hooks

## 🚀 Tech Stack

- **Framework**: Next.js 15 with App Router
- **Authentication**: Clerk
- **Styling**: Tailwind CSS
- **Animations**: React Spring
- **UI Components**: Radix UI
- **Icons**: Lucide React
- **Language**: TypeScript
- **State Management**: React Hooks

## 📋 Prerequisites

- Node.js 18+
- npm or yarn
- Clerk account for authentication

## 🛠️ Installation

1. **Clone the repository**

   ```bash
   git clone https://github.com/LeeJinnccucs/everyday-mission-scheduler-next.git
   cd everyday-mission-scheduler-next
   ```

2. **Install dependencies**

   ```bash
   npm install
   ```

3. **Set up environment variables**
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

4. **Run the development server**

   ```bash
   npm run dev
   ```

5. **Open your browser**
   Navigate to [http://localhost:3000](http://localhost:3000)

## 📁 Project Structure

```
everyday-mission-scheduler-next/
├── src/                    # Next.js Frontend App
│   ├── app/               # Next.js App Router
│   │   ├── globals.css    # Global styles
│   │   ├── layout.tsx     # Root layout with Clerk provider
│   │   └── page.tsx       # Main dashboard page
│   ├── components/        # Reusable components
│   │   ├── Dialog.tsx     # Modal dialog component
│   │   ├── MissionList.tsx # Mission list with progress bars
│   │   ├── Sidebar.tsx    # Animated sidebar with calendar
│   │   ├── SimpleCalendar.tsx # Custom calendar component
│   │   └── UserMenu.tsx   # User menu with dropdown
│   └── types/             # TypeScript type definitions
│       └── toast-ui-calendar.d.ts
├── backend/               # Spring Boot Backend API
│   ├── src/              # Java source code
│   ├── pom.xml           # Maven dependencies
│   └── application.yml   # Spring Boot configuration
├── mongo-init/           # MongoDB initialization scripts
├── middleware.ts         # Clerk authentication middleware
├── docker-compose.yml    # MongoDB + services
└── README.md
```

## 🎯 Key Components

### MissionList

Displays daily, weekly, and monthly missions with progress tracking and visual indicators.

### Sidebar

Animated sidebar featuring:

- Interactive calendar view
- Achievement tracking
- Progress visualization

### SimpleCalendar

Custom-built calendar component with:

- Month navigation
- Date selection
- Mission scheduling capabilities
- Responsive grid layout

### UserMenu

User profile management with:

- Profile information display
- Mission editing options
- Settings and sign-out functionality

## 🚀 Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run start` - Start production server
- `npm run lint` - Run ESLint

## 🔧 Development

### Adding New Features

1. Create new components in `src/components/`
2. Add new pages in `src/app/` following Next.js App Router conventions
3. Update types in `src/types/` as needed

### Code Style

- Use TypeScript for type safety
- Follow ESLint configuration
- Use Tailwind CSS for styling
- Implement responsive design patterns

## 🚀 Deployment

### CI/CD Pipeline

This project includes GitHub Actions workflows for:

- **Continuous Integration**: Automated testing and building
- **Deployment**: Production deployment on main branch push
- **Preview Deployments**: Automatic previews for pull requests

### Deployment Platforms

The app can be deployed to:

- **Vercel** (recommended for Next.js)
- **Netlify**
- **AWS Amplify**
- Any other Next.js-compatible platform

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **Next.js** team for the amazing framework
- **Clerk** for authentication services
- **Tailwind CSS** for the utility-first CSS framework
- **Radix UI** for accessible component primitives

## 📞 Support

If you have any questions or need help:

- Open an issue on GitHub
- Check the documentation
- Review the code examples

---

**Built with ❤️ using Next.js and modern web technologies**
