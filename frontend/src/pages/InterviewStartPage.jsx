import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { interviewService } from '../services/api';
import { Video, Clock, HelpCircle, Sparkles, ArrowRight } from 'lucide-react';
import Loader from '../components/Loader';

const InterviewStartPage = () => {
  const [title, setTitle] = useState('Full Stack Spring & React Assessment');
  const [category, setCategory] = useState('TECHNICAL');
  const [difficulty, setDifficulty] = useState('MEDIUM');
  const [targetCompany, setTargetCompany] = useState('');
  const [durationMinutes, setDurationMinutes] = useState(30);
  const [totalQuestions, setTotalQuestions] = useState(5);
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  const handleStart = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      const res = await interviewService.startInterview({
        title,
        category,
        difficulty,
        targetCompany,
        durationMinutes: parseInt(durationMinutes),
        totalQuestions: parseInt(totalQuestions),
      });
      navigate(`/interview/session/${res.data.id}`);
    } catch (err) {
      alert('Failed to launch mock interview session.');
    } finally {
      setLoading(false);
    }
  };

  if (loading) return <Loader label="Initializing Mock Studio & Generating Live Questions with Gemini AI..." />;

  return (
    <div className="max-w-3xl mx-auto space-y-8 pb-12">
      <div>
        <h1 className="text-2xl font-extrabold text-slate-900 dark:text-white">Configure Mock Interview Studio</h1>
        <p className="text-sm text-slate-500 dark:text-slate-400 mt-1">
          Set up category, difficulty, time constraints, and start a live AI-monitored interview session.
        </p>
      </div>

      <div className="glass-card p-8 rounded-3xl space-y-6">
        <form onSubmit={handleStart} className="space-y-6">
          <div>
            <label className="block text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2">Interview Title</label>
            <input
              type="text"
              required
              value={title}
              onChange={(e) => setTitle(e.target.value)}
              className="w-full px-4 py-3 rounded-xl bg-slate-50 dark:bg-slate-800 border border-slate-200 dark:border-slate-700 text-slate-900 dark:text-white text-sm"
            />
          </div>

          <div className="grid grid-cols-1 sm:grid-cols-2 gap-6">
            <div>
              <label className="block text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2">Category</label>
              <select
                value={category}
                onChange={(e) => setCategory(e.target.value)}
                className="w-full px-4 py-3 rounded-xl bg-slate-50 dark:bg-slate-800 border border-slate-200 dark:border-slate-700 text-slate-900 dark:text-white text-sm"
              >
                <option value="TECHNICAL">Technical Architecture</option>
                <option value="HR">HR & Culture</option>
                <option value="BEHAVIORAL">Behavioral STAR</option>
                <option value="CODING">System & Algorithms</option>
                <option value="COMPANY_SPECIFIC">Company Focused</option>
              </select>
            </div>

            <div>
              <label className="block text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2">Difficulty</label>
              <select
                value={difficulty}
                onChange={(e) => setDifficulty(e.target.value)}
                className="w-full px-4 py-3 rounded-xl bg-slate-50 dark:bg-slate-800 border border-slate-200 dark:border-slate-700 text-slate-900 dark:text-white text-sm"
              >
                <option value="EASY">Easy</option>
                <option value="MEDIUM">Medium</option>
                <option value="HARD">Hard</option>
              </select>
            </div>
          </div>

          <div className="grid grid-cols-1 sm:grid-cols-3 gap-6">
            <div>
              <label className="block text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2">Target Company</label>
              <input
                type="text"
                value={targetCompany}
                onChange={(e) => setTargetCompany(e.target.value)}
                placeholder="Optional"
                className="w-full px-4 py-3 rounded-xl bg-slate-50 dark:bg-slate-800 border border-slate-200 dark:border-slate-700 text-slate-900 dark:text-white text-sm"
              />
            </div>

            <div>
              <label className="block text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2">Duration (Mins)</label>
              <input
                type="number"
                min="10"
                max="60"
                value={durationMinutes}
                onChange={(e) => setDurationMinutes(e.target.value)}
                className="w-full px-4 py-3 rounded-xl bg-slate-50 dark:bg-slate-800 border border-slate-200 dark:border-slate-700 text-slate-900 dark:text-white text-sm"
              />
            </div>

            <div>
              <label className="block text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2">Total Questions</label>
              <input
                type="number"
                min="3"
                max="10"
                value={totalQuestions}
                onChange={(e) => setTotalQuestions(e.target.value)}
                className="w-full px-4 py-3 rounded-xl bg-slate-50 dark:bg-slate-800 border border-slate-200 dark:border-slate-700 text-slate-900 dark:text-white text-sm"
              />
            </div>
          </div>

          <button
            type="submit"
            className="w-full gradient-btn text-white font-bold py-4 rounded-xl shadow-xl shadow-blue-500/25 flex items-center justify-center space-x-2 text-base hover:scale-[1.01] transition-all"
          >
            <Video size={20} />
            <span>Launch Mock Interview Session</span>
            <ArrowRight size={18} />
          </button>
        </form>
      </div>
    </div>
  );
};

export default InterviewStartPage;
