import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { interviewService } from '../services/api';
import { Clock, Mic, MicOff, Send, CheckCircle2, ChevronRight, ChevronLeft, Sparkles, Award } from 'lucide-react';
import Loader from '../components/Loader';

const InterviewSessionPage = () => {
  const { id } = useParams();
  const navigate = useNavigate();

  const [interview, setInterview] = useState(null);
  const [questions, setQuestions] = useState([]);
  const [currentIndex, setCurrentIndex] = useState(0);
  const [userAnswer, setUserAnswer] = useState('');
  const [evaluations, setEvaluations] = useState({});
  const [evaluating, setEvaluating] = useState(false);
  const [isRecording, setIsRecording] = useState(false);
  const [timeLeft, setTimeLeft] = useState(1800); // 30 mins timer
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    Promise.all([
      interviewService.getInterviewDetails(id),
      interviewService.getQuestions(id),
    ])
      .then(([intRes, qRes]) => {
        setInterview(intRes.data);
        setQuestions(qRes.data);
        if (intRes.data.durationMinutes) {
          setTimeLeft(intRes.data.durationMinutes * 60);
        }
      })
      .catch(() => alert('Could not load interview session details.'))
      .finally(() => setLoading(false));
  }, [id]);

  useEffect(() => {
    if (timeLeft <= 0) return;
    const timer = setInterval(() => setTimeLeft((prev) => prev - 1), 1000);
    return () => clearInterval(timer);
  }, [timeLeft]);

  const formatTime = (seconds) => {
    const mins = Math.floor(seconds / 60);
    const secs = seconds % 60;
    return `${mins.toString().padStart(2, '0')}:${secs.toString().padStart(2, '0')}`;
  };

  const handleSpeechToggle = () => {
    if (!('webkitSpeechRecognition' in window || 'SpeechRecognition' in window)) {
      alert('Speech recognition is not supported in this browser version.');
      return;
    }
    const SpeechRecognition = window.SpeechRecognition || window.webkitSpeechRecognition;
    const recognition = new SpeechRecognition();
    recognition.continuous = true;
    recognition.interimResults = true;

    if (!isRecording) {
      setIsRecording(true);
      recognition.start();
      recognition.onresult = (event) => {
        let transcript = '';
        for (let i = event.resultIndex; i < event.results.length; i++) {
          transcript += event.results[i][0].transcript;
        }
        setUserAnswer((prev) => prev + ' ' + transcript);
      };
      recognition.onerror = () => setIsRecording(false);
      recognition.onend = () => setIsRecording(false);
    } else {
      setIsRecording(false);
    }
  };

  const handleSubmitAnswer = async () => {
    if (!userAnswer.trim()) return;
    setEvaluating(true);
    const currentQ = questions[currentIndex];
    try {
      const res = await interviewService.submitAnswer({
        interviewId: parseInt(id),
        questionId: currentQ.id,
        userAnswer,
      });
      setEvaluations((prev) => ({ ...prev, [currentQ.id]: res.data }));
    } catch (err) {
      alert('Evaluation failed.');
    } finally {
      setEvaluating(false);
    }
  };

  const handleFinish = async () => {
    try {
      await interviewService.finishInterview(id);
      navigate(`/interview/result/${id}`);
    } catch (err) {
      alert('Error finalizing interview.');
    }
  };

  if (loading) return <Loader label="Connecting to Live AI Interview Studio..." />;
  if (questions.length === 0) return <div className="p-8 text-center">No questions found for this session.</div>;

  const currentQ = questions[currentIndex];
  const currentEval = evaluations[currentQ?.id];

  return (
    <div className="space-y-8 pb-12">
      {/* Session Top Bar */}
      <div className="glass-card p-6 rounded-3xl flex flex-wrap items-center justify-between gap-4">
        <div>
          <span className="px-3 py-1 rounded-full text-xs font-bold bg-blue-500/10 text-blue-600 dark:text-blue-400">
            {interview?.category} • {interview?.difficulty}
          </span>
          <h1 className="text-xl font-extrabold text-slate-900 dark:text-white mt-1">{interview?.title}</h1>
        </div>

        <div className="flex items-center space-x-6">
          <div className="flex items-center space-x-2 text-slate-700 dark:text-slate-200 font-mono text-lg font-bold bg-slate-100 dark:bg-slate-800 px-4 py-2 rounded-2xl">
            <Clock size={20} className="text-amber-500" />
            <span>{formatTime(timeLeft)}</span>
          </div>

          <button
            onClick={handleFinish}
            className="bg-emerald-600 hover:bg-emerald-700 text-white font-bold text-sm px-5 py-2.5 rounded-xl shadow-lg shadow-emerald-500/25 transition-all"
          >
            Finish & View Score
          </button>
        </div>
      </div>

      {/* Main Studio Grid */}
      <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
        
        {/* Left 2 Cols: Question & Answer Studio */}
        <div className="lg:col-span-2 space-y-6">
          
          <div className="glass-card p-8 rounded-3xl space-y-4">
            <div className="flex items-center justify-between">
              <span className="text-xs font-bold text-slate-400 uppercase tracking-wider">
                Question {currentIndex + 1} of {questions.length}
              </span>
              <span className="text-xs font-semibold text-blue-500">{currentQ?.category}</span>
            </div>

            <h2 className="text-xl font-bold text-slate-900 dark:text-white leading-relaxed">
              {currentQ?.questionText}
            </h2>
          </div>

          {/* Answer Box */}
          <div className="glass-card p-8 rounded-3xl space-y-4">
            <div className="flex items-center justify-between">
              <label className="block text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider">
                Your Answer (Text or Speech)
              </label>

              <button
                onClick={handleSpeechToggle}
                className={`p-2 rounded-xl flex items-center space-x-2 text-xs font-bold transition-all ${
                  isRecording
                    ? 'bg-rose-500 text-white animate-pulse'
                    : 'bg-slate-100 dark:bg-slate-800 text-slate-700 dark:text-slate-300'
                }`}
              >
                {isRecording ? <MicOff size={16} /> : <Mic size={16} />}
                <span>{isRecording ? 'Listening...' : 'Voice Dictation'}</span>
              </button>
            </div>

            <textarea
              rows={6}
              value={userAnswer}
              onChange={(e) => setUserAnswer(e.target.value)}
              placeholder="Type your structured answer here using the STAR technique or reference key architecture trade-offs..."
              className="w-full p-4 rounded-2xl bg-slate-50 dark:bg-slate-800 border border-slate-200 dark:border-slate-700 text-slate-900 dark:text-white text-sm focus:outline-none focus:border-blue-500"
            />

            <div className="flex items-center justify-between pt-2">
              <div className="flex items-center space-x-3">
                <button
                  disabled={currentIndex === 0}
                  onClick={() => {
                    setCurrentIndex((prev) => prev - 1);
                    setUserAnswer('');
                  }}
                  className="px-4 py-2 rounded-xl border border-slate-200 dark:border-slate-700 text-xs font-bold text-slate-700 dark:text-slate-300 disabled:opacity-30"
                >
                  <ChevronLeft size={16} />
                </button>
                <button
                  disabled={currentIndex === questions.length - 1}
                  onClick={() => {
                    setCurrentIndex((prev) => prev + 1);
                    setUserAnswer('');
                  }}
                  className="px-4 py-2 rounded-xl border border-slate-200 dark:border-slate-700 text-xs font-bold text-slate-700 dark:text-slate-300 disabled:opacity-30"
                >
                  <ChevronRight size={16} />
                </button>
              </div>

              <button
                onClick={handleSubmitAnswer}
                disabled={evaluating || !userAnswer.trim()}
                className="gradient-btn text-white font-bold px-6 py-2.5 rounded-xl text-sm shadow-lg shadow-blue-500/25 flex items-center space-x-2 disabled:opacity-50"
              >
                <Send size={16} />
                <span>{evaluating ? 'Gemini Evaluating...' : 'Evaluate Answer'}</span>
              </button>
            </div>
          </div>

        </div>

        {/* Right Col: AI Evaluation Feedback Card */}
        <div className="glass-card p-6 rounded-3xl space-y-6">
          <h3 className="font-bold text-lg text-slate-900 dark:text-white flex items-center space-x-2">
            <Sparkles size={20} className="text-amber-400" />
            <span>AI Evaluation Studio</span>
          </h3>

          {evaluating ? (
            <Loader label="Gemini AI Analyzing Technical Depth & Clarity..." />
          ) : currentEval ? (
            <div className="space-y-6 animate-in fade-in">
              <div className="p-4 rounded-2xl bg-blue-500/10 border border-blue-500/20 text-center">
                <p className="text-xs font-bold text-blue-500 uppercase tracking-wider">Overall Question Score</p>
                <p className="text-4xl font-extrabold text-blue-600 dark:text-blue-400 mt-1">
                  {currentEval.score} <span className="text-sm font-normal text-slate-500">/ 100</span>
                </p>
              </div>

              <div className="grid grid-cols-2 gap-4 text-center">
                <div className="p-3 rounded-xl bg-slate-100 dark:bg-slate-800">
                  <p className="text-[10px] text-slate-500 font-bold uppercase">Accuracy</p>
                  <p className="text-lg font-bold text-emerald-500">{currentEval.technicalAccuracy}%</p>
                </div>
                <div className="p-3 rounded-xl bg-slate-100 dark:bg-slate-800">
                  <p className="text-[10px] text-slate-500 font-bold uppercase">Clarity</p>
                  <p className="text-lg font-bold text-purple-500">{currentEval.clarityScore}%</p>
                </div>
              </div>

              <div className="space-y-3 text-xs">
                <div>
                  <p className="font-bold text-slate-900 dark:text-white mb-1">AI Feedback:</p>
                  <p className="text-slate-600 dark:text-slate-300 bg-slate-50 dark:bg-slate-800 p-3 rounded-xl">{currentEval.aiFeedback}</p>
                </div>

                <div>
                  <p className="font-bold text-emerald-600 dark:text-emerald-400 mb-1">Strengths:</p>
                  <p className="text-slate-600 dark:text-slate-300">{currentEval.strengths}</p>
                </div>

                <div>
                  <p className="font-bold text-amber-600 dark:text-amber-400 mb-1">Tips for Improvement:</p>
                  <p className="text-slate-600 dark:text-slate-300">{currentEval.improvementTips}</p>
                </div>
              </div>
            </div>
          ) : (
            <div className="text-center py-12 text-slate-400 text-xs leading-relaxed">
              Submit your answer to receive real-time Gemini AI scoring, technical accuracy evaluation, and improvement suggestions.
            </div>
          )}
        </div>

      </div>
    </div>
  );
};

export default InterviewSessionPage;
