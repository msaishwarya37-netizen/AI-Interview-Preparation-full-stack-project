import React, { useState } from 'react';
import { aiService } from '../services/api';
import { Bot, Sparkles, Bookmark, Check, RefreshCw } from 'lucide-react';
import Loader from '../components/Loader';

const AiGeneratorPage = () => {
  const [category, setCategory] = useState('TECHNICAL');
  const [difficulty, setDifficulty] = useState('MEDIUM');
  const [targetCompany, setTargetCompany] = useState('');
  const [questionCount, setQuestionCount] = useState(5);

  const [response, setResponse] = useState(null);
  const [loading, setLoading] = useState(false);
  const [savedIds, setSavedIds] = useState(new Set());

  const handleGenerate = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      const res = await aiService.generateQuestions({
        category,
        difficulty,
        targetCompany,
        questionCount: parseInt(questionCount),
      });
      setResponse(res.data);
    } catch (err) {
      alert('Question generation failed.');
    } finally {
      setLoading(false);
    }
  };

  const toggleSave = async (id) => {
    try {
      await aiService.toggleSaveQuestion(id);
      setSavedIds((prev) => {
        const next = new Set(prev);
        if (next.has(id)) next.delete(id);
        else next.add(id);
        return next;
      });
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <div className="space-y-8 pb-12">
      <div>
        <h1 className="text-2xl font-extrabold text-slate-900 dark:text-white">AI Question Generator Bank</h1>
        <p className="text-sm text-slate-500 dark:text-slate-400 mt-1">
          Generate targeted Technical, HR, Behavioral, Coding & Company-specific question sets powered by Google Gemini AI.
        </p>
      </div>

      {/* Generator Form */}
      <div className="glass-card p-8 rounded-3xl space-y-6">
        <form onSubmit={handleGenerate} className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
          <div>
            <label className="block text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2">Category</label>
            <select
              value={category}
              onChange={(e) => setCategory(e.target.value)}
              className="w-full px-4 py-3 rounded-xl bg-slate-50 dark:bg-slate-800 border border-slate-200 dark:border-slate-700 text-slate-900 dark:text-white text-sm"
            >
              <option value="TECHNICAL">Technical Deep-Dive</option>
              <option value="HR">HR & Cultural Fit</option>
              <option value="BEHAVIORAL">Behavioral (STAR)</option>
              <option value="CODING">System & Algorithms</option>
              <option value="COMPANY_SPECIFIC">Company Specific</option>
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

          <div>
            <label className="block text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2">Target Company (Optional)</label>
            <input
              type="text"
              value={targetCompany}
              onChange={(e) => setTargetCompany(e.target.value)}
              placeholder="e.g. Google, Amazon, Microsoft"
              className="w-full px-4 py-3 rounded-xl bg-slate-50 dark:bg-slate-800 border border-slate-200 dark:border-slate-700 text-slate-900 dark:text-white text-sm"
            />
          </div>

          <div>
            <label className="block text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2">Quantity</label>
            <select
              value={questionCount}
              onChange={(e) => setQuestionCount(e.target.value)}
              className="w-full px-4 py-3 rounded-xl bg-slate-50 dark:bg-slate-800 border border-slate-200 dark:border-slate-700 text-slate-900 dark:text-white text-sm"
            >
              <option value={3}>3 Questions</option>
              <option value={5}>5 Questions</option>
              <option value={10}>10 Questions</option>
            </select>
          </div>

          <div className="sm:col-span-2 lg:col-span-4">
            <button
              type="submit"
              disabled={loading}
              className="w-full gradient-btn text-white font-bold py-3.5 rounded-xl shadow-lg shadow-blue-500/25 flex items-center justify-center space-x-2 transition-all hover:scale-[1.01] text-sm disabled:opacity-50"
            >
              <Sparkles size={18} />
              <span>{loading ? 'Consulting Gemini AI...' : 'Generate Custom Questions'}</span>
            </button>
          </div>
        </form>
      </div>

      {/* Generated Questions List */}
      {loading ? (
        <Loader label="Synthesizing Tailored Interview Questions with Gemini AI..." />
      ) : response && (
        <div className="space-y-6">
          <div className="flex items-center justify-between">
            <h2 className="text-xl font-bold text-slate-900 dark:text-white flex items-center space-x-2">
              <Bot size={22} className="text-blue-500" />
              <span>Generated Question Set ({response.category} • {response.difficulty})</span>
            </h2>
            <button
              onClick={handleGenerate}
              className="px-4 py-2 rounded-xl bg-slate-100 dark:bg-slate-800 text-xs font-semibold text-slate-700 dark:text-slate-200 flex items-center space-x-1 hover:bg-slate-200 dark:hover:bg-slate-700"
            >
              <RefreshCw size={14} />
              <span>Regenerate</span>
            </button>
          </div>

          <div className="space-y-4">
            {response.questions.map((q, index) => (
              <div
                key={q.id || index}
                className="glass-card p-6 rounded-3xl space-y-4 transition-all"
              >
                <div className="flex items-start justify-between gap-4">
                  <div className="flex items-start space-x-3">
                    <span className="w-8 h-8 rounded-xl bg-blue-500/10 text-blue-600 dark:text-blue-400 font-bold flex items-center justify-center text-sm shrink-0">
                      Q{index + 1}
                    </span>
                    <h3 className="font-bold text-lg text-slate-900 dark:text-white leading-snug">
                      {q.questionText}
                    </h3>
                  </div>

                  <button
                    onClick={() => toggleSave(q.id)}
                    className={`p-2.5 rounded-xl border transition-all ${
                      savedIds.has(q.id)
                        ? 'bg-amber-500/10 border-amber-500/30 text-amber-500'
                        : 'border-slate-200 dark:border-slate-700 text-slate-400 hover:text-amber-500'
                    }`}
                    title="Bookmark Question"
                  >
                    <Bookmark size={18} fill={savedIds.has(q.id) ? 'currentColor' : 'none'} />
                  </button>
                </div>

                {q.idealAnswer && (
                  <div className="p-4 rounded-2xl bg-slate-50 dark:bg-slate-800/80 border border-slate-200 dark:border-slate-700 text-sm">
                    <p className="font-bold text-xs uppercase tracking-wider text-slate-500 dark:text-slate-400 mb-1">
                      Ideal Answer Guidelines:
                    </p>
                    <p className="text-slate-700 dark:text-slate-300 leading-relaxed">{q.idealAnswer}</p>
                  </div>
                )}

                {q.keyPoints && (
                  <div className="flex items-center space-x-2 text-xs text-blue-600 dark:text-blue-400 font-medium">
                    <Check size={14} />
                    <span>Key Concepts: {q.keyPoints}</span>
                  </div>
                )}
              </div>
            ))}
          </div>
        </div>
      )}

    </div>
  );
};

export default AiGeneratorPage;
