import React from 'react';
import { Sparkles, Github, Twitter, Linkedin } from 'lucide-react';

const Footer = () => {
  return (
    <footer className="bg-white dark:bg-slate-900 border-t border-slate-200 dark:border-slate-800 py-8 transition-colors">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 flex flex-col md:flex-row items-center justify-between gap-4">
        
        <div className="flex items-center space-x-2">
          <Sparkles size={18} className="text-blue-500" />
          <span className="font-bold text-slate-800 dark:text-slate-200 text-sm">
            AI Interview Preparation Portal &copy; {new Date().getFullYear()}
          </span>
        </div>

        <p className="text-xs text-slate-500 dark:text-slate-400">
          Powered by Java 21 Spring Boot, Google Gemini AI & React Vite.
        </p>

        <div className="flex items-center space-x-4 text-slate-400 hover:text-slate-600 dark:hover:text-slate-200 text-sm">
          <a href="#" className="hover:text-blue-500"><Github size={18} /></a>
          <a href="#" className="hover:text-blue-500"><Twitter size={18} /></a>
          <a href="#" className="hover:text-blue-500"><Linkedin size={18} /></a>
        </div>

      </div>
    </footer>
  );
};

export default Footer;
