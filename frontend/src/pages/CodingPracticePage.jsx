import React, { useState, useEffect } from 'react';
import { codingService } from '../services/api';
import { Code2, Play, CheckCircle2, XCircle, Clock, Cpu, Filter, Building2, Search, Flame } from 'lucide-react';
import Loader from '../components/Loader';

const CodingPracticePage = () => {
  const [questions, setQuestions] = useState([]);
  const [selectedQuestion, setSelectedQuestion] = useState(null);
  const [language, setLanguage] = useState('JAVA');
  const [codeBody, setCodeBody] = useState('');
  const [searchQuery, setSearchQuery] = useState('');
  const [topicFilter, setTopicFilter] = useState('');
  const [difficultyFilter, setDifficultyFilter] = useState('');
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(true);
  const [submitting, setSubmitting] = useState(false);

  const cleanCodeString = (str) => {
    if (!str) return '';
    return str.replace(/\\n/g, '\n');
  };

  useEffect(() => {
    setLoading(true);
    codingService.getQuestions({ topic: topicFilter || undefined, difficulty: difficultyFilter || undefined })
      .then((res) => {
        setQuestions(res.data);
        if (res.data.length > 0 && !selectedQuestion) {
          setSelectedQuestion(res.data[0]);
          setCodeBody(cleanCodeString(res.data[0].starterCodeJava || '// Write your solution'));
        }
      })
      .catch(() => setQuestions([]))
      .finally(() => setLoading(false));
  }, [topicFilter, difficultyFilter]);

  const handleSelectQuestion = (q) => {
    setSelectedQuestion(q);
    setResult(null);
    if (language === 'JAVA') setCodeBody(cleanCodeString(q.starterCodeJava));
    else if (language === 'PYTHON') setCodeBody(cleanCodeString(q.starterCodePython));
    else setCodeBody(cleanCodeString(q.starterCodeJavascript));
  };

  const handleLanguageChange = (lang) => {
    setLanguage(lang);
    if (!selectedQuestion) return;
    if (lang === 'JAVA') setCodeBody(cleanCodeString(selectedQuestion.starterCodeJava));
    else if (lang === 'PYTHON') setCodeBody(cleanCodeString(selectedQuestion.starterCodePython));
    else setCodeBody(cleanCodeString(selectedQuestion.starterCodeJavascript));
  };

  const handleSubmit = async () => {
    if (!selectedQuestion) return;
    setSubmitting(true);
    setResult(null);
    try {
      const res = await codingService.submitCode({
        questionId: selectedQuestion.id,
        language,
        codeBody,
      });
      setResult(res.data);
    } catch (err) {
      alert('Code submission failed.');
    } finally {
      setSubmitting(false);
    }
  };

  const filteredQuestions = questions.filter((q) => {
    if (!searchQuery) return true;
    const term = searchQuery.toLowerCase();
    return q.title.toLowerCase().includes(term) || q.topic.toLowerCase().includes(term);
  });

  return (
    <div className="space-y-8 pb-12">
      <div className="flex flex-col sm:flex-row items-start sm:items-center justify-between gap-4">
        <div>
          <h1 className="text-2xl font-extrabold text-slate-900 dark:text-white flex items-center space-x-2">
            <Code2 className="text-emerald-500" size={28} />
            <span>Top 100 Companies Algorithmic Playground</span>
          </h1>
          <p className="text-sm text-slate-500 dark:text-slate-400 mt-1">
            Solve top-tier company data structure & algorithm challenges (Google, Meta, Amazon, Microsoft, Netflix, Apple).
          </p>
        </div>
      </div>

      {/* Main Grid: Left Question List & Right Code Editor */}
      <div className="grid grid-cols-1 lg:grid-cols-12 gap-8">
        
        {/* Left Col (4): Problem Selector & Filters */}
        <div className="lg:col-span-4 space-y-4">
          <div className="glass-card p-4 rounded-3xl space-y-3">
            {/* Search Input */}
            <div className="relative">
              <Search className="absolute left-3 top-3 text-slate-400" size={16} />
              <input
                type="text"
                placeholder="Search by company or title..."
                value={searchQuery}
                onChange={(e) => setSearchQuery(e.target.value)}
                className="w-full pl-9 pr-4 py-2 rounded-xl bg-slate-100 dark:bg-slate-800 text-xs font-medium text-slate-800 dark:text-slate-200 border-none focus:outline-none"
              />
            </div>

            <div className="flex flex-wrap gap-2">
              <select
                value={topicFilter}
                onChange={(e) => setTopicFilter(e.target.value)}
                className="flex-1 px-3 py-2 rounded-xl bg-slate-100 dark:bg-slate-800 text-xs font-semibold text-slate-700 dark:text-slate-300 border-none"
              >
                <option value="">All Topics</option>
                <option value="ARRAYS">Arrays & HashMaps</option>
                <option value="STRINGS">Strings & Sliding Window</option>
                <option value="TREES">Trees & Graphs</option>
                <option value="DYNAMIC_PROGRAMMING">Dynamic Programming</option>
                <option value="DESIGN">System Design & Cache</option>
                <option value="STACKS">Stacks & Queues</option>
                <option value="BINARY_SEARCH">Binary Search</option>
                <option value="TWO_POINTERS">Two Pointers</option>
                <option value="BACKTRACKING">Backtracking</option>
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
          </div>

          <div className="glass-card p-4 rounded-3xl space-y-2 max-h-[600px] overflow-y-auto">
            {loading ? (
              <Loader label="Loading Top Company Problems..." />
            ) : filteredQuestions.length === 0 ? (
              <div className="text-center py-8 text-slate-400 text-xs">No problems found matching filters.</div>
            ) : (
              filteredQuestions.map((q) => (
                <button
                  key={q.id}
                  onClick={() => handleSelectQuestion(q)}
                  className={`w-full text-left p-4 rounded-2xl transition-all ${
                    selectedQuestion?.id === q.id
                      ? 'bg-blue-600 text-white shadow-lg shadow-blue-500/25'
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
                  <div className="flex items-center justify-between mt-2">
                    <p className="text-xs opacity-75">{q.topic}</p>
                  </div>
                </button>
              ))
            )}
          </div>
        </div>

        {/* Right Col (8): Editor & Output */}
        <div className="lg:col-span-8 space-y-6">
          {selectedQuestion ? (
            <>
              {/* Problem Description Box */}
              <div className="glass-card p-6 rounded-3xl space-y-3">
                <div className="flex items-center justify-between">
                  <h2 className="text-xl font-bold text-slate-900 dark:text-white">{selectedQuestion.title}</h2>
                  <span className="px-3 py-1 rounded-full text-xs font-bold bg-blue-500/10 text-blue-500 flex items-center space-x-1">
                    <Building2 size={12} />
                    <span>{selectedQuestion.topic}</span>
                  </span>
                </div>
                <p className="text-sm text-slate-700 dark:text-slate-300 leading-relaxed">{selectedQuestion.description}</p>
                {selectedQuestion.constraintsText && (
                  <div className="p-3 rounded-xl bg-slate-100 dark:bg-slate-800 text-xs font-mono text-slate-600 dark:text-slate-400">
                    Constraints: {selectedQuestion.constraintsText}
                  </div>
                )}
              </div>

              {/* Code Editor Box */}
              <div className="glass-card p-6 rounded-3xl space-y-4">
                <div className="flex items-center justify-between">
                  <div className="flex items-center space-x-2">
                    {['JAVA', 'PYTHON', 'JAVASCRIPT'].map((lang) => (
                      <button
                        key={lang}
                        onClick={() => handleLanguageChange(lang)}
                        className={`px-3 py-1.5 rounded-xl text-xs font-bold transition-all ${
                          language === lang
                            ? 'bg-blue-600 text-white'
                            : 'bg-slate-100 dark:bg-slate-800 text-slate-600 dark:text-slate-400'
                        }`}
                      >
                        {lang}
                      </button>
                    ))}
                  </div>

                  <button
                    onClick={handleSubmit}
                    disabled={submitting}
                    className="gradient-btn text-white font-bold px-6 py-2 rounded-xl text-xs shadow-lg shadow-blue-500/25 flex items-center space-x-2 disabled:opacity-50 hover:scale-105"
                  >
                    <Play size={14} />
                    <span>{submitting ? 'Running Tests...' : 'Run Code & Maintain Streak'}</span>
                  </button>
                </div>

                <textarea
                  rows={14}
                  value={codeBody}
                  onChange={(e) => setCodeBody(e.target.value)}
                  className="w-full p-4 rounded-2xl bg-slate-950 text-emerald-400 font-mono text-sm border border-slate-800 focus:outline-none leading-relaxed"
                />
              </div>

              {/* Submission Result Console */}
              {result && (
                <div className="glass-card p-6 rounded-3xl space-y-3 animate-in fade-in border-l-4 border-l-emerald-500">
                  <div className="flex items-center justify-between">
                    <div className="flex items-center space-x-2">
                      {result.status === 'ACCEPTED' ? (
                        <CheckCircle2 size={20} className="text-emerald-500" />
                      ) : (
                        <XCircle size={20} className="text-rose-500" />
                      )}
                      <span className={`font-extrabold text-base ${result.status === 'ACCEPTED' ? 'text-emerald-500' : 'text-rose-500'}`}>
                        {result.status} • Streak Preserved 🔥
                      </span>
                    </div>

                    <div className="flex items-center space-x-4 text-xs font-mono text-slate-500">
                      <span className="flex items-center space-x-1"><Clock size={14} /><span>{result.executionTimeMs} ms</span></span>
                      <span className="flex items-center space-x-1"><Cpu size={14} /><span>{result.memoryUsedKb} KB</span></span>
                    </div>
                  </div>

                  <p className="text-xs text-slate-600 dark:text-slate-300 font-medium">
                    Test Cases Passed: {result.passCount} / {result.totalTestCases}
                  </p>

                  <pre className="p-4 rounded-2xl bg-slate-950 text-slate-300 text-xs font-mono overflow-x-auto">
                    {result.output || result.errorLog}
                  </pre>
                </div>
              )}
            </>
          ) : (
            <div className="text-center py-20 text-slate-400">Select a problem to open code editor.</div>
          )}
        </div>

      </div>
    </div>
  );
};

export default CodingPracticePage;
