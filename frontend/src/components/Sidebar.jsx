import React from 'react';
import { NavLink } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { 
  LayoutDashboard, 
  FileText, 
  Bot, 
  Video, 
  Code2, 
  Brain,
  BarChart3, 
  Bell, 
  ShieldCheck, 
  UserCircle 
} from 'lucide-react';

const Sidebar = ({ isOpen, onClose }) => {
  const { isAdmin } = useAuth();

  const navItems = [
    { name: 'Dashboard', path: '/dashboard', icon: LayoutDashboard },
    { name: 'Mock Interview', path: '/interview/start', icon: Video },
    { name: 'AI Generator', path: '/ai-generator', icon: Bot },
    { name: 'Coding Practice', path: '/coding', icon: Code2 },
    { name: 'Aptitude Practice', path: '/aptitude', icon: Brain },
    { name: 'Resume Parser', path: '/resume', icon: FileText },
    { name: 'Analytics', path: '/analytics', icon: BarChart3 },
    { name: 'Notifications', path: '/notifications', icon: Bell },
    { name: 'Profile', path: '/profile', icon: UserCircle },
  ];

  if (isAdmin()) {
    navItems.push({ name: 'Admin Console', path: '/admin', icon: ShieldCheck });
  }

  return (
    <>
      {/* Backdrop for Mobile */}
      {isOpen && (
        <div
          onClick={onClose}
          className="fixed inset-0 bg-slate-900/50 backdrop-blur-sm z-30 lg:hidden"
        />
      )}

      <aside
        className={`fixed top-16 bottom-0 left-0 z-30 w-64 bg-white dark:bg-slate-900 border-r border-slate-200 dark:border-slate-800 transition-transform duration-200 ease-in-out lg:translate-x-0 ${
          isOpen ? 'translate-x-0' : '-translate-x-full'
        }`}
      >
        <div className="h-full flex flex-col justify-between p-4 overflow-y-auto">
          <nav className="space-y-1.5">
            {navItems.map((item) => {
              const Icon = item.icon;
              return (
                <NavLink
                  key={item.path}
                  to={item.path}
                  onClick={onClose}
                  className={({ isActive }) =>
                    `flex items-center space-x-3 px-3.5 py-3 rounded-xl font-medium text-sm transition-all ${
                      isActive
                        ? 'bg-blue-600 text-white shadow-lg shadow-blue-500/25'
                        : 'text-slate-600 dark:text-slate-400 hover:bg-slate-100 dark:hover:bg-slate-800 hover:text-slate-900 dark:hover:text-white'
                    }`
                  }
                >
                  <Icon size={19} />
                  <span>{item.name}</span>
                </NavLink>
              );
            })}
          </nav>

          {/* Upgrade Banner */}
          <div className="mt-8 p-4 rounded-2xl bg-gradient-to-br from-blue-900 to-indigo-900 text-white shadow-xl relative overflow-hidden">
            <div className="absolute -right-4 -bottom-4 w-20 h-20 bg-blue-500/20 rounded-full blur-xl"></div>
            <p className="text-xs font-semibold text-blue-300 uppercase tracking-wider mb-1">PRO ENGINE</p>
            <p className="font-bold text-sm mb-2">Gemini 1.5 Flash Active</p>
            <p className="text-xs text-blue-200">Generate unlimited AI questions & instant answer scoring.</p>
          </div>
        </div>
      </aside>
    </>
  );
};

export default Sidebar;
