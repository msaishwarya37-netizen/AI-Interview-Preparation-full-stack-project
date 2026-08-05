import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { analyticsService } from '../services/api';
import { 
  Video, 
  Bot, 
  Code2, 
  FileText, 
  TrendingUp, 
  Award, 
  Sparkles,
  FileCheck,
  Brain,
  Flame
} from 'lucide-react';
import { Line, Radar } from 'react-chartjs-2';
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  RadialLinearScale,
  Title,
  Tooltip,
  Legend,
  Filler,
} from 'chart.js';
import Loader from '../components/Loader';

ChartJS.register(
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  RadialLinearScale,
  Title,
  Tooltip,
  Legend,
  Filler
);

const DashboardPage = () => {
  const { user } = useAuth();
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    analyticsService.getAnalytics()
      .then((res) => {
        setStats(res.data);
      })
      .catch(() => {
        setStats({
          totalInterviews: 1,
          avgScore: 82.5,
          codingSolved: 3,
          atsScore: 78,
          technicalReadinessPercentage: 75.0,
          streakInfo: { currentStreak: 5, maxStreak: 7 },
          trendScores: [65, 72, 78, 85],
          skillRadar: {
            'Algorithms': 70,
            'System Design': 75,
            'Frontend/React': 82,
            'Backend/Java': 88,
            'Soft Skills': 85
          }
        });
      })
      .finally(() => setLoading(false));
  }, []);

  if (loading) return <Loader label="Computing Real-Time Analytics & Streak Stats..." />;

  const streakVal = stats?.streakInfo?.currentStreak || 1;
  const trendData = stats?.trendScores || [65, 72, 78, 85];
  const lineChartData = {
    labels: trendData.map((_, idx) => `Session ${idx + 1}`),
    datasets: [
      {
        label: 'Interview Score Trend',
        data: trendData,
        borderColor: '#3b82f6',
        backgroundColor: 'rgba(59, 130, 246, 0.15)',
        fill: true,
        tension: 0.4,
        pointBackgroundColor: '#2563eb',
      },
    ],
  };

  const radarKeys = stats?.skillRadar ? Object.keys(stats.skillRadar) : ['Algorithms', 'System Design', 'Quantitative Aptitude', 'Frontend/React', 'Backend/Java', 'Soft Skills'];
  const radarValues = stats?.skillRadar ? Object.values(stats.skillRadar) : [70, 75, 80, 82, 88, 85];

  const radarChartData = {
    labels: radarKeys,
    datasets: [
      {
        label: 'Skill Proficiency (%)',
        data: radarValues,
        backgroundColor: 'rgba(139, 92, 246, 0.25)',
        borderColor: '#8b5cf6',
        pointBackgroundColor: '#7c3aed',
      },
    ],
  };

  return (
    <div className="space-y-8 pb-12">
      
      {/* Welcome Banner */}
      <div className="p-8 rounded-3xl bg-gradient-to-r from-blue-900 via-indigo-900 to-slate-900 text-white relative overflow-hidden shadow-2xl border border-blue-800/40">
        <div className="absolute top-0 right-0 w-96 h-96 bg-blue-500/10 rounded-full blur-3xl -z-0"></div>
        <div className="relative z-10 max-w-3xl">
          <div className="flex flex-wrap items-center gap-2 mb-3">
            <div className="inline-flex items-center space-x-2 px-3.5 py-1.5 rounded-full bg-blue-500/20 text-blue-300 text-xs font-semibold border border-blue-400/30">
              <Sparkles size={14} className="text-amber-400" />
              <span>Target Role: {user?.targetRole || 'Full Stack Software Engineer'}</span>
            </div>
            <div className="inline-flex items-center space-x-1.5 px-3 py-1.5 rounded-full bg-amber-500/20 text-amber-300 text-xs font-extrabold border border-amber-500/40">
              <Flame size={16} className="text-amber-400 animate-bounce" />
              <span>{streakVal}-DAY ACTIVE STREAK 🔥</span>
            </div>
          </div>

          <h1 className="text-3xl sm:text-4xl font-extrabold tracking-tight">
            Welcome back, {user?.name || 'Developer'}! 👋
          </h1>
          <p className="mt-2 text-slate-300 text-sm sm:text-base leading-relaxed">
            Your overall technical readiness is currently at <span className="text-emerald-400 font-bold">{stats?.technicalReadinessPercentage || 75}%</span>. Solve top company coding questions and take AI mock interviews to boost your streak!
          </p>
          <div className="mt-6 flex flex-wrap gap-4">
            <Link
              to="/interview/start"
              className="gradient-btn text-white text-sm font-semibold px-6 py-3 rounded-xl shadow-lg shadow-blue-500/25 flex items-center space-x-2 hover:scale-105 transition-all"
            >
              <Video size={18} />
              <span>Launch Mock Interview</span>
            </Link>
            <Link
              to="/coding"
              className="bg-slate-800/80 hover:bg-slate-700 text-slate-200 text-sm font-semibold px-6 py-3 rounded-xl border border-slate-700 flex items-center space-x-2 transition-all"
            >
              <Code2 size={18} />
              <span>DSA Coding Practice</span>
            </Link>
            <Link
              to="/aptitude"
              className="bg-purple-600/80 hover:bg-purple-600 text-white text-sm font-semibold px-6 py-3 rounded-xl border border-purple-500/40 flex items-center space-x-2 transition-all"
            >
              <Brain size={18} />
              <span>Aptitude Practice</span>
            </Link>
          </div>
        </div>
      </div>

      {/* Quick Metrics Grid */}
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-6 gap-6">
        <div className="glass-card p-6 rounded-3xl flex items-center space-x-4">
          <div className="w-12 h-12 rounded-2xl bg-amber-500/10 text-amber-500 flex items-center justify-center">
            <Flame size={24} />
          </div>
          <div>
            <p className="text-xs text-slate-500 dark:text-slate-400 font-semibold uppercase">Daily Streak</p>
            <p className="text-2xl font-extrabold text-slate-900 dark:text-white">{streakVal} Days 🔥</p>
          </div>
        </div>

        <div className="glass-card p-6 rounded-3xl flex items-center space-x-4">
          <div className="w-12 h-12 rounded-2xl bg-blue-500/10 text-blue-500 flex items-center justify-center">
            <Video size={24} />
          </div>
          <div>
            <p className="text-xs text-slate-500 dark:text-slate-400 font-semibold uppercase">Total Interviews</p>
            <p className="text-2xl font-extrabold text-slate-900 dark:text-white">{stats?.totalInterviews || 0}</p>
          </div>
        </div>

        <div className="glass-card p-6 rounded-3xl flex items-center space-x-4">
          <div className="w-12 h-12 rounded-2xl bg-purple-500/10 text-purple-500 flex items-center justify-center">
            <Award size={24} />
          </div>
          <div>
            <p className="text-xs text-slate-500 dark:text-slate-400 font-semibold uppercase">Avg Score</p>
            <p className="text-2xl font-extrabold text-slate-900 dark:text-white">{stats?.avgScore || 0} / 100</p>
          </div>
        </div>

        <div className="glass-card p-6 rounded-3xl flex items-center space-x-4">
          <div className="w-12 h-12 rounded-2xl bg-emerald-500/10 text-emerald-500 flex items-center justify-center">
            <Code2 size={24} />
          </div>
          <div>
            <p className="text-xs text-slate-500 dark:text-slate-400 font-semibold uppercase">DSA Solved</p>
            <p className="text-2xl font-extrabold text-slate-900 dark:text-white">{stats?.codingSolved || 0}</p>
          </div>
        </div>

        <div className="glass-card p-6 rounded-3xl flex items-center space-x-4">
          <div className="w-12 h-12 rounded-2xl bg-indigo-500/10 text-indigo-500 flex items-center justify-center">
            <FileCheck size={24} />
          </div>
          <div>
            <p className="text-xs text-slate-500 dark:text-slate-400 font-semibold uppercase">ATS Score</p>
            <p className="text-2xl font-extrabold text-slate-900 dark:text-white">{stats?.atsScore || 75} pts</p>
          </div>
        </div>

        <div className="glass-card p-6 rounded-3xl flex items-center space-x-4">
          <div className="w-12 h-12 rounded-2xl bg-teal-500/10 text-teal-500 flex items-center justify-center">
            <TrendingUp size={24} />
          </div>
          <div>
            <p className="text-xs text-slate-500 dark:text-slate-400 font-semibold uppercase">Readiness</p>
            <p className="text-2xl font-extrabold text-slate-900 dark:text-white">{stats?.technicalReadinessPercentage || 75}%</p>
          </div>
        </div>
      </div>

      {/* Analytics Charts */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
        <div className="glass-card p-6 rounded-3xl">
          <h3 className="font-bold text-lg text-slate-900 dark:text-white mb-4">Interview Progress Trend</h3>
          <div className="h-64">
            <Line data={lineChartData} options={{ responsive: true, maintainAspectRatio: false }} />
          </div>
        </div>

        <div className="glass-card p-6 rounded-3xl">
          <h3 className="font-bold text-lg text-slate-900 dark:text-white mb-4">Skill Radar Analysis</h3>
          <div className="h-64 flex justify-center">
            <Radar data={radarChartData} options={{ responsive: true, maintainAspectRatio: false }} />
          </div>
        </div>
      </div>

      {/* Quick Actions */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-6">
        <Link
          to="/interview/start"
          className="glass-card p-6 rounded-3xl flex items-center space-x-4 hover:border-blue-500/50 transition-all hover:scale-[1.02]"
        >
          <div className="w-12 h-12 rounded-2xl bg-blue-500/10 text-blue-500 flex items-center justify-center">
            <Video size={24} />
          </div>
          <div>
            <p className="font-bold text-slate-900 dark:text-white text-base">Launch Mock Interview</p>
            <p className="text-xs text-slate-500 dark:text-slate-400">Live AI monitored session</p>
          </div>
        </Link>

        <Link
          to="/coding"
          className="glass-card p-6 rounded-3xl flex items-center space-x-4 hover:border-emerald-500/50 transition-all hover:scale-[1.02]"
        >
          <div className="w-12 h-12 rounded-2xl bg-emerald-500/10 text-emerald-500 flex items-center justify-center">
            <Code2 size={24} />
          </div>
          <div>
            <p className="font-bold text-slate-900 dark:text-white text-base">100+ Top Company DSA</p>
            <p className="text-xs text-slate-500 dark:text-slate-400">Google, Meta, Amazon questions</p>
          </div>
        </Link>

        <Link
          to="/aptitude"
          className="glass-card p-6 rounded-3xl flex items-center space-x-4 hover:border-purple-500/50 transition-all hover:scale-[1.02]"
        >
          <div className="w-12 h-12 rounded-2xl bg-purple-500/10 text-purple-500 flex items-center justify-center">
            <Brain size={24} />
          </div>
          <div>
            <p className="font-bold text-slate-900 dark:text-white text-base">100+ Aptitude Questions</p>
            <p className="text-xs text-slate-500 dark:text-slate-400">Math, Syllogisms & Logic Studio</p>
          </div>
        </Link>

        <Link
          to="/resume"
          className="glass-card p-6 rounded-3xl flex items-center space-x-4 hover:border-indigo-500/50 transition-all hover:scale-[1.02]"
        >
          <div className="w-12 h-12 rounded-2xl bg-indigo-500/10 text-indigo-500 flex items-center justify-center">
            <FileText size={24} />
          </div>
          <div>
            <p className="font-bold text-slate-900 dark:text-white text-base">Resume ATS Analyzer</p>
            <p className="text-xs text-slate-500 dark:text-slate-400">PDF skill extraction & ATS tips</p>
          </div>
        </Link>
      </div>

    </div>
  );
};

export default DashboardPage;
