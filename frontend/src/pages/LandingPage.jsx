import React from 'react';
import { Link } from 'react-router-dom';
import { motion } from 'framer-motion';
import { 
  Sparkles, 
  Bot, 
  Video, 
  Code2, 
  FileText, 
  BarChart, 
  ArrowRight, 
  CheckCircle2, 
  Zap, 
  ShieldCheck 
} from 'lucide-react';
import Footer from '../components/Footer';

const LandingPage = () => {
  const features = [
    {
      icon: Video,
      title: 'Real-Time AI Mock Studio',
      description: 'Simulate high-pressure technical & behavioral interviews with live instant scoring and speech response feedback.'
    },
    {
      icon: Bot,
      title: 'Targeted Question Generator',
      description: 'Generate customized technical, HR, coding, and company-specific interview question sets powered by Google Gemini AI.'
    },
    {
      icon: Code2,
      title: 'Interactive Code Playground',
      description: 'Practice algorithmic coding challenges in Java, Python, and JavaScript with automated test case evaluation.'
    },
    {
      icon: FileText,
      title: 'Cloudinary Resume Parser',
      description: 'Upload your PDF resume to instantly extract technical skills, keywords, and tailor AI question prompts.'
    },
    {
      icon: BarChart,
      title: 'In-Depth Analytics',
      description: 'Track weekly score trends, response clarity, technical readiness percentage, and weak area analysis.'
    },
    {
      icon: ShieldCheck,
      title: 'Enterprise Security',
      description: 'Secured with Spring Security, JWT authentication tokens, BCrypt password hashing, and role-based access.'
    }
  ];

  return (
    <div className="min-h-screen bg-slate-900 text-white flex flex-col justify-between selection:bg-blue-500">
      
      {/* Hero Section */}
      <div className="relative overflow-hidden pt-12 pb-20 lg:pt-20 lg:pb-32">
        <div className="absolute top-1/4 left-1/2 -translate-x-1/2 -translate-y-1/2 w-[600px] h-[600px] bg-gradient-to-tr from-blue-600/30 to-purple-600/30 rounded-full blur-3xl -z-10 animate-pulse"></div>

        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 text-center">
          
          <motion.div 
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.6 }}
            className="inline-flex items-center space-x-2 px-4 py-2 rounded-full bg-slate-800/80 border border-slate-700 text-blue-400 text-sm font-semibold mb-8 backdrop-blur-md"
          >
            <Sparkles size={16} className="text-amber-400" />
            <span>Next-Gen Enterprise AI Interview Platform</span>
          </motion.div>

          <motion.h1 
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.6, delay: 0.1 }}
            className="text-4xl sm:text-6xl lg:text-7xl font-extrabold tracking-tight max-w-5xl mx-auto leading-tight"
          >
            Ace Your Next Technical Interview with <span className="gradient-text">Google Gemini AI</span>
          </motion.h1>

          <motion.p 
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.6, delay: 0.2 }}
            className="mt-6 text-lg sm:text-xl text-slate-400 max-w-3xl mx-auto leading-relaxed"
          >
            Practice real-time voice & text mock interviews, solve algorithmic coding problems, analyze your resume skills, and receive instant actionable AI evaluations.
          </motion.p>

          <motion.div 
            initial={{ opacity: 0, y: 20 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.6, delay: 0.3 }}
            className="mt-10 flex flex-col sm:flex-row items-center justify-center gap-4"
          >
            <Link
              to="/register"
              className="w-full sm:w-auto gradient-btn text-white text-base font-bold px-8 py-4 rounded-2xl shadow-xl shadow-blue-500/25 flex items-center justify-center space-x-2 hover:scale-105 transition-all"
            >
              <span>Start Free Trial</span>
              <ArrowRight size={18} />
            </Link>
            <Link
              to="/login"
              className="w-full sm:w-auto bg-slate-800/90 hover:bg-slate-700/90 text-slate-200 border border-slate-700 text-base font-semibold px-8 py-4 rounded-2xl transition-all"
            >
              Sign In
            </Link>
          </motion.div>

          {/* Stats Bar */}
          <div className="mt-16 grid grid-cols-2 md:grid-cols-4 gap-6 max-w-4xl mx-auto border-t border-slate-800 pt-10">
            <div>
              <p className="text-3xl font-extrabold text-white">99.4%</p>
              <p className="text-sm text-slate-400 mt-1">Evaluation Accuracy</p>
            </div>
            <div>
              <p className="text-3xl font-extrabold text-blue-400">10k+</p>
              <p className="text-sm text-slate-400 mt-1">Questions Generated</p>
            </div>
            <div>
              <p className="text-3xl font-extrabold text-purple-400">500+</p>
              <p className="text-sm text-slate-400 mt-1">Coding Problems</p>
            </div>
            <div>
              <p className="text-3xl font-extrabold text-emerald-400">&lt; 200ms</p>
              <p className="text-sm text-slate-400 mt-1">AI Response Time</p>
            </div>
          </div>

        </div>
      </div>

      {/* Feature Grid */}
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-20 border-t border-slate-800">
        <div className="text-center mb-16">
          <h2 className="text-3xl sm:text-4xl font-extrabold text-white">
            Everything You Need to Get Hired
          </h2>
          <p className="text-slate-400 mt-3 max-w-2xl mx-auto">
            Architected for ambitious developers, software engineers, and enterprise hiring preparation.
          </p>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
          {features.map((f, i) => {
            const Icon = f.icon;
            return (
              <div
                key={i}
                className="p-8 rounded-3xl bg-slate-800/50 border border-slate-700/50 hover:border-blue-500/50 transition-all hover:-translate-y-1"
              >
                <div className="w-12 h-12 rounded-2xl bg-blue-600/20 text-blue-400 flex items-center justify-center mb-6">
                  <Icon size={24} />
                </div>
                <h3 className="text-xl font-bold text-white mb-2">{f.title}</h3>
                <p className="text-slate-400 text-sm leading-relaxed">{f.description}</p>
              </div>
            );
          })}
        </div>
      </div>

      <Footer />
    </div>
  );
};

export default LandingPage;
