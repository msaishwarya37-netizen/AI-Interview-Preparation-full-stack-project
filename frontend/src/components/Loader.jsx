import React from 'react';
import { Loader2 } from 'lucide-react';

const Loader = ({ label = 'Processing AI Request...' }) => {
  return (
    <div className="flex flex-col items-center justify-center p-8 space-y-4">
      <div className="relative">
        <div className="w-12 h-12 rounded-full border-4 border-blue-500/20 border-t-blue-600 animate-spin" />
        <Loader2 size={24} className="absolute inset-0 m-auto text-blue-500 animate-pulse" />
      </div>
      <p className="text-sm font-medium text-slate-600 dark:text-slate-300 animate-pulse">{label}</p>
    </div>
  );
};

export default Loader;
