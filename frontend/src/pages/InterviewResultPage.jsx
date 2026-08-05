import React, { useEffect, useState } from 'react';
import { useParams, Link } from 'react-router-dom';
import { interviewService } from '../services/api';
import { Award, CheckCircle2, AlertTriangle, ArrowLeft, RefreshCcw, Sparkles } from 'lucide-react';
import Loader from '../components/Loader';

const InterviewResultPage = () => {
  const { id } = useParams();
  const [interview, setInterview] = useState(null);
  const [answers, setAnswers] = useState([]);
  const [questions, setQuestions] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    Promise.all([
      interviewService.getInterviewDetails(id),
      interviewService.getQuestions(id),
      interviewService.getAnswers(id),
    ])
      .then(([intRes, qRes, aRes]) => {
        setInterview(intRes.data);
        setQuestions(qRes.data);
        setAnswers(aRes.data);
      })
      .catch(() => alert('Could not fetch results.'))
      .finally(() => setLoading(false));
  }, [id]);

  if (loading) return <Loader label="Generating Comprehensive Final Report..." />;

  return (
    <div className="max-w-4xl mx-auto space-y-8 pb-12">
      <Link to="/dashboard" className="inline-flex items-center space-x-2 text-sm text-slate-500 hover:text-slate-900 dark:hover:text-white">
        <ArrowLeft size={16} />
        <span>Return to Dashboard</span>
      </Link>

      {/* Hero Score Box */}
      <div className="glass-card p-8 rounded-3xl text-center relative overflow-hidden space-y-4">
        <div className="w-20 h-20 rounded-full bg-gradient-to-tr from-blue-500 to-purple-600 text-white flex items-center justify-center mx-auto shadow-2xl shadow-blue-500/30">
          <Award size={40} />
        </div>

        <h1 className="text-3xl font-extrabold text-slate-900 dark:text-white">Interview Performance Summary</h1>
        <p className="text-sm text-slate-500 dark:text-slate-400">{interview?.title} • {interview?.category}</p>

        <div className="inline-block px-8 py-4 rounded-3xl bg-slate-100 dark:bg-slate-800 border border-slate-200 dark:border-slate-700">
          <p className="text-xs font-bold text-slate-500 uppercase tracking-wider">Overall AI Assessment Score</p>
          <p className="text-5xl font-black text-blue-600 dark:text-blue-400 mt-1">
            {interview?.overallScore?.toFixed(1)} <span className="text-lg font-normal text-slate-400">/ 100</span>
          </p>
        </div>

        <p className="text-sm text-slate-600 dark:text-slate-300 max-w-xl mx-auto italic">
          "{interview?.feedbackSummary}"
        </p>

        <div className="flex justify-center gap-4 pt-4">
          <Link
            to="/interview/start"
            className="gradient-btn text-white text-sm font-semibold px-6 py-3 rounded-xl shadow-lg shadow-blue-500/25 flex items-center space-x-2"
          >
            <RefreshCcw size={16} />
            <span>Retake Interview</span>
          </Link>
        </div>
      </div>

      {/* Answer Detail Breakdowns */}
      <div className="space-y-6">
        <h2 className="text-xl font-bold text-slate-900 dark:text-white">Detailed Question Breakdown</h2>

        {questions.map((q, idx) => {
          const ans = answers.find((a) => a.question?.id === q.id || a.questionId === q.id);
          return (
            <div key={q.id} className="glass-card p-6 rounded-3xl space-y-4">
              <div className="flex items-start justify-between gap-4">
                <h3 className="font-bold text-slate-900 dark:text-white text-base">
                  Q{idx + 1}. {q.questionText}
                </h3>
                <span className="px-3 py-1 rounded-full text-xs font-bold bg-blue-500/10 text-blue-600 shrink-0">
                  {ans?.score || 0} / 100
                </span>
              </div>

              {ans?.userAnswer && (
                <div className="p-4 rounded-2xl bg-slate-50 dark:bg-slate-800/80 border border-slate-200 dark:border-slate-700 text-xs">
                  <p className="font-bold text-slate-500 uppercase tracking-wider mb-1">Your Submission:</p>
                  <p className="text-slate-700 dark:text-slate-300">{ans.userAnswer}</p>
                </div>
              )}

              {ans?.aiFeedback && (
                <div className="p-4 rounded-2xl bg-amber-500/10 border border-amber-500/20 text-xs text-amber-900 dark:text-amber-300">
                  <p className="font-bold uppercase tracking-wider mb-1 flex items-center space-x-1">
                    <Sparkles size={14} className="text-amber-500" />
                    <span>Gemini AI Evaluation:</span>
                  </p>
                  <p>{ans.aiFeedback}</p>
                </div>
              )}
            </div>
          );
        })}
      </div>

    </div>
  );
};

export default InterviewResultPage;
