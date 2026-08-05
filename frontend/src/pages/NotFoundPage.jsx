import React from 'react';
import { Link } from 'react-router-dom';
import { ArrowLeft, AlertTriangle } from 'lucide-react';

const NotFoundPage = () => {
  return (
    <div className="min-h-[70vh] flex flex-col items-center justify-center text-center space-y-4">
      <div className="w-16 h-16 rounded-3xl bg-amber-500/10 text-amber-500 flex items-center justify-center">
        <AlertTriangle size={36} />
      </div>
      <h1 className="text-4xl font-extrabold text-slate-900 dark:text-white">404 - Page Not Found</h1>
      <p className="text-sm text-slate-500 dark:text-slate-400 max-w-md">
        The interview module or resource page you requested does not exist or has been relocated.
      </p>
      <Link
        to="/dashboard"
        className="gradient-btn text-white text-sm font-semibold px-6 py-3 rounded-xl shadow-lg shadow-blue-500/25 flex items-center space-x-2"
      >
        <ArrowLeft size={16} />
        <span>Return to Safety</span>
      </Link>
    </div>
  );
};

export default NotFoundPage;
