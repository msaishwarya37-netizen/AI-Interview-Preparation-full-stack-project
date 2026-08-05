import React, { useState, useEffect } from 'react';
import { aptitudeService } from '../services/api';
import { Brain, CheckCircle2, XCircle, HelpCircle, Award, Sparkles, Filter, ChevronRight, Flame } from 'lucide-react';
import Loader from '../components/Loader';

const AptitudePage = () => {
  const [questions, setQuestions] = useState([]);
  const [selectedQuestion, setSelectedQuestion] = useState(null);
  const [selectedOption, setSelectedOption] = useState('');
  const [categoryFilter, setCategoryFilter] = useState('');
  const [difficultyFilter, setDifficultyFilter] = useState('');
  const [evalResult, setEvalResult] = useState(null);
  const [stats, setStats] = useState(null);
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);

  const fetchQuestions = () => {
    setLoading(true);
    aptitudeService.getQuestions({ category: categoryFilter || undefined, difficulty: difficultyFilter || undefined })
      .then((res) => {
        setQuestions(res.data);
        if (res.data.length > 0 && !selectedQuestion) {
          setSelectedQuestion(res.data[0]);
        }
      })
      .catch(() => setQuestions([]))
      .finally(() => setLoading(false));
  };

  const fetchStats = () => {
    aptitudeService.getStats()
      .then((res) => setStats(res.data))
      .catch(() => setStats(null));
  };

  useEffect(() => {
    fetchQuestions();
    fetchStats();
  }, [categoryFilter, difficultyFilter]);

  const handleSelectQuestion = (q) => {
    setSelectedQuestion(q);
    setSelectedOption('');
    setEvalResult(null);
  };

  const handleSubmit = async () => {
    if (!selectedQuestion || !selectedOption) return;
    setSubmitting(true);
    try {
      const res = await aptitudeService.submitAnswer({
        questionId: selectedQuestion.id,
        selectedOption,
      });
      setEvalResult(res.data);
      fetchStats();
    } catch (err) {
      alert('Answer submission failed.');
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div className="space-y-8 pb-12">
      <div className="flex flex-col sm:flex-row items-start sm:items-center justify-between gap-4">
        <div>
          <h1 className="text-2xl font-extrabold text-slate-900 dark:text-white flex items-center space-x-2">
            <Brain className="text-purple-500" size={28} />
            <span>Quantitative & Logical Aptitude Studio</span>
          </h1>
          <p className="text-sm text-slate-500 dark:text-slate-400 mt-1">
            Master campus recruitment & enterprise aptitude tests (Probability, Speed & Distance, Syllogisms, Series).
          </p>
        </div>

        {stats && (
          <div className="flex items-center space-x-4 bg-purple-500/10 border border-purple-500/20 px-4 py-2 rounded-2xl text-purple-600 dark:text-purple-400 font-bold text-xs">
            <div className="flex items-center space-x-1">
              <Award size={16} />
              <span>Accuracy: {stats.accuracyPercentage}%</span>
            </div>
            <span>•</span>
            <div>Attempted: {stats.totalAttempted}</div>
          </div>
        )}
      </div>

      {/* Grid: Left Question Explorer & Right Quiz Workspace */}
      <div className="grid grid-cols-1 lg:grid-cols-12 gap-8">
        
        {/* Left Column (4): Problem Directory */}
        <div className="lg:col-span-4 space-y-4">
          <div className="glass-card p-4 rounded-3xl flex flex-wrap gap-2">
            <select
              value={categoryFilter}
              onChange={(e) => setCategoryFilter(e.target.value)}
              className="flex-1 px-3 py-2 rounded-xl bg-slate-100 dark:bg-slate-800 text-xs font-semibold text-slate-700 dark:text-slate-300 border-none"
            >
              <option value="">All Categories</option>
              <option value="QUANTITATIVE">Quantitative</option>
              <option value="LOGICAL">Logical Reasoning</option>
              <option value="VERBAL">Verbal Ability</option>
              <option value="DATA_INTERPRETATION">Data Interpretation</option>
            </select>

            <select
              value={difficultyFilter}
              onChange={(e) => setDifficultyFilter(e.target.value)}
              className="flex-1 px-3 py-2 rounded-xl bg-slate-100 dark:bg-slate-800 text-xs font-semibold text-slate-700 dark:text-slate-300 border-none"
            >
              <option value="">All Difficulties</option>
              <option value="EASY">Easy</option>
              <option value="MEDIUM">Medium</option>
              <option value="HARD">Hard</option>
            </select>
          </div>

          <div className="glass-card p-4 rounded-3xl space-y-2 max-h-[600px] overflow-y-auto">
            {loading ? (
              <Loader label="Fetching Aptitude Bank..." />
            ) : questions.length === 0 ? (
              <div className="text-center py-8 text-slate-400 text-xs">No aptitude questions match filters.</div>
            ) : (
              questions.map((q) => (
                <button
                  key={q.id}
                  onClick={() => handleSelectQuestion(q)}
                  className={`w-full text-left p-4 rounded-2xl transition-all ${
                    selectedQuestion?.id === q.id
                      ? 'bg-purple-600 text-white shadow-lg shadow-purple-500/25'
                      : 'hover:bg-slate-100 dark:hover:bg-slate-800 text-slate-800 dark:text-slate-200'
                  }`}
                >
                  <div className="flex items-center justify-between">
                    <p className="font-bold text-sm truncate max-w-[200px]">{q.title}</p>
                    <span
                      className={`text-[10px] font-extrabold px-2 py-0.5 rounded-full uppercase ${
                        q.difficulty === 'EASY'
                          ? 'bg-emerald-500/20 text-emerald-300'
                          : q.difficulty === 'MEDIUM'
                          ? 'bg-amber-500/20 text-amber-300'
                          : 'bg-rose-500/20 text-rose-300'
                      }`}
                    >
                      {q.difficulty}
                    </span>
                  </div>
                  <p className="text-xs opacity-75 mt-1">{q.topic}</p>
                </button>
              ))
            )}
          </div>
        </div>

        {/* Right Column (8): Interactive MCQ Workspace */}
        <div className="lg:col-span-8 space-y-6">
          {selectedQuestion ? (
            <>
              {/* Question Statement Box */}
              <div className="glass-card p-8 rounded-3xl space-y-6">
                <div className="flex items-center justify-between">
                  <span className="px-3 py-1 rounded-full text-xs font-bold bg-purple-500/10 text-purple-500 uppercase">
                    {selectedQuestion.category} • {selectedQuestion.topic}
                  </span>
                  <span className="text-xs font-mono text-slate-400">Problem ID #{selectedQuestion.id}</span>
                </div>

                <h2 className="text-lg sm:text-xl font-bold text-slate-900 dark:text-white leading-relaxed">
                  {selectedQuestion.questionText}
                </h2>

                {/* Multiple Choice Options */}
                <div className="grid grid-cols-1 sm:grid-cols-2 gap-4 pt-4">
                  {[
                    { key: 'A', text: selectedQuestion.optionA },
                    { key: 'B', text: selectedQuestion.optionB },
                    { key: 'C', text: selectedQuestion.optionC },
                    { key: 'D', text: selectedQuestion.optionD },
                  ].map((opt) => {
                    const isSelected = selectedOption === opt.key;
                    const isCorrectOpt = evalResult && evalResult.correctOption === opt.key;
                    const isWrongOpt = evalResult && isSelected && !evalResult.isCorrect;

                    return (
                      <button
                        key={opt.key}
                        disabled={submitting}
                        onClick={() => setSelectedOption(opt.key)}
                        className={`p-4 rounded-2xl text-left border font-semibold text-sm transition-all flex items-center justify-between ${
                          isCorrectOpt
                            ? 'bg-emerald-500/20 border-emerald-500 text-emerald-400'
                            : isWrongOpt
                            ? 'bg-rose-500/20 border-rose-500 text-rose-400'
                            : isSelected
                            ? 'bg-purple-600/20 border-purple-500 text-purple-400'
                            : 'bg-slate-50 dark:bg-slate-800/80 border-slate-200 dark:border-slate-700 text-slate-800 dark:text-slate-200 hover:border-purple-500/50'
                        }`}
                      >
                        <div className="flex items-center space-x-3">
                          <span className="w-8 h-8 rounded-xl bg-slate-200 dark:bg-slate-700 font-extrabold flex items-center justify-center text-xs">
                            {opt.key}
                          </span>
                          <span>{opt.text}</span>
                        </div>

                        {isCorrectOpt && <CheckCircle2 size={18} className="text-emerald-400" />}
                        {isWrongOpt && <XCircle size={18} className="text-rose-400" />}
                      </button>
                    );
                  })}
                </div>

                <div className="pt-4 flex items-center justify-end">
                  <button
                    onClick={handleSubmit}
                    disabled={!selectedOption || submitting}
                    className="gradient-btn text-white font-bold px-8 py-3 rounded-xl shadow-lg shadow-purple-500/25 flex items-center space-x-2 disabled:opacity-50 hover:scale-105 transition-all text-sm"
                  >
                    <span>{submitting ? 'Checking...' : 'Check Answer & Maintain Streak'}</span>
                    <ChevronRight size={18} />
                  </button>
                </div>
              </div>

              {/* Detailed Mathematical Explanation Card */}
              {evalResult && (
                <div className={`glass-card p-6 rounded-3xl space-y-4 animate-in fade-in border-l-4 ${
                  evalResult.isCorrect ? 'border-l-emerald-500' : 'border-l-rose-500'
                }`}>
                  <div className="flex items-center justify-between">
                    <div className="flex items-center space-x-2">
                      {evalResult.isCorrect ? (
                        <CheckCircle2 size={22} className="text-emerald-500" />
                      ) : (
                        <XCircle size={22} className="text-rose-500" />
                      )}
                      <span className={`font-extrabold text-base ${evalResult.isCorrect ? 'text-emerald-500' : 'text-rose-500'}`}>
                        {evalResult.isCorrect ? 'Correct Answer! Streak Updated 🔥' : 'Incorrect Answer'}
                      </span>
                    </div>

                    <span className="text-xs font-bold text-slate-400">
                      Correct Option: <span className="text-emerald-400 font-extrabold">{evalResult.correctOption}</span>
                    </span>
                  </div>

                  {evalResult.explanation && (
                    <div className="pt-2">
                      <h4 className="text-xs font-bold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2 flex items-center space-x-1">
                        <Sparkles size={14} className="text-amber-400" />
                        <span>Step-by-Step Mathematical Explanation</span>
                      </h4>
                      <p className="text-sm text-slate-700 dark:text-slate-300 leading-relaxed bg-slate-100 dark:bg-slate-800/80 p-4 rounded-2xl font-mono">
                        {evalResult.explanation}
                      </p>
                    </div>
                  )}
                </div>
              )}
            </>
          ) : (
            <div className="text-center py-20 text-slate-400">Select an aptitude problem from directory.</div>
          )}
        </div>

      </div>
    </div>
  );
};

export default AptitudePage;
