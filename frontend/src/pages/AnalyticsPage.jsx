import React, { useEffect, useState } from 'react';
import { analyticsService } from '../services/api';
import { BarChart3, FileSpreadsheet, Sparkles, Award } from 'lucide-react';
import Loader from '../components/Loader';

const AnalyticsPage = () => {
  const [reports, setReports] = useState([]);
  const [loading, setLoading] = useState(true);
  const [generating, setGenerating] = useState(false);

  const fetchReports = () => {
    setLoading(true);
    analyticsService.getReports()
      .then((res) => setReports(res.data))
      .catch(() => setReports([]))
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    fetchReports();
  }, []);

  const handleGenerateReport = async (type) => {
    setGenerating(true);
    try {
      await analyticsService.generateReport(type);
      fetchReports();
    } catch (err) {
      alert('Report generation failed.');
    } finally {
      setGenerating(false);
    }
  };

  return (
    <div className="space-y-8 pb-12">
      <div className="flex flex-col sm:flex-row items-start sm:items-center justify-between gap-4">
        <div>
          <h1 className="text-2xl font-extrabold text-slate-900 dark:text-white">Performance Reports & Analytics</h1>
          <p className="text-sm text-slate-500 dark:text-slate-400 mt-1">
            Generate weekly, monthly, and comprehensive interview performance audits.
          </p>
        </div>

        <div className="flex space-x-3">
          <button
            onClick={() => handleGenerateReport('WEEKLY')}
            disabled={generating}
            className="gradient-btn text-white text-xs font-bold px-4 py-2.5 rounded-xl shadow-md"
          >
            {generating ? 'Generating...' : '+ Generate Weekly Report'}
          </button>
        </div>
      </div>

      {loading ? (
        <Loader label="Compiling Performance Reports..." />
      ) : reports.length === 0 ? (
        <div className="glass-card p-12 rounded-3xl text-center text-slate-500 text-sm">
          No reports generated yet. Click "+ Generate Weekly Report" above to compile your first analytics audit.
        </div>
      ) : (
        <div className="space-y-6">
          {reports.map((r) => (
            <div key={r.id} className="glass-card p-8 rounded-3xl space-y-6">
              <div className="flex flex-wrap items-center justify-between gap-4 border-b border-slate-200 dark:border-slate-800 pb-4">
                <div className="flex items-center space-x-3">
                  <div className="w-10 h-10 rounded-xl bg-purple-500/10 text-purple-500 flex items-center justify-center font-bold">
                    <FileSpreadsheet size={20} />
                  </div>
                  <div>
                    <h3 className="font-bold text-lg text-slate-900 dark:text-white">
                      {r.reportType} Readiness Report
                    </h3>
                    <p className="text-xs text-slate-500">
                      Generated on {new Date(r.generatedAt).toLocaleDateString()}
                    </p>
                  </div>
                </div>

                <div className="flex items-center space-x-4">
                  <span className="px-4 py-1.5 rounded-full text-sm font-extrabold bg-blue-500/10 text-blue-500">
                    Avg Score: {r.avgScore?.toFixed(1)} / 100
                  </span>
                </div>
              </div>

              <div className="grid grid-cols-1 sm:grid-cols-3 gap-6">
                <div className="p-4 rounded-2xl bg-slate-50 dark:bg-slate-800/80">
                  <p className="text-xs font-bold text-slate-500 uppercase">Technical Readiness</p>
                  <p className="text-2xl font-extrabold text-emerald-500 mt-1">{r.technicalReadinessPercentage}%</p>
                </div>
                <div className="p-4 rounded-2xl bg-slate-50 dark:bg-slate-800/80">
                  <p className="text-xs font-bold text-slate-500 uppercase">Behavioral Readiness</p>
                  <p className="text-2xl font-extrabold text-purple-500 mt-1">{r.behavioralReadinessPercentage}%</p>
                </div>
                <div className="p-4 rounded-2xl bg-slate-50 dark:bg-slate-800/80">
                  <p className="text-xs font-bold text-slate-500 uppercase">Interviews Evaluated</p>
                  <p className="text-2xl font-extrabold text-blue-500 mt-1">{r.totalInterviewsTaken}</p>
                </div>
              </div>

              <div className="space-y-3 text-xs">
                <div>
                  <p className="font-bold text-slate-900 dark:text-white mb-1">Identified Strengths:</p>
                  <p className="text-slate-600 dark:text-slate-300">{r.topSkills}</p>
                </div>
                <div>
                  <p className="font-bold text-amber-500 mb-1">Recommended Growth Focus:</p>
                  <p className="text-slate-600 dark:text-slate-300">{r.areaOfImprovement}</p>
                </div>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default AnalyticsPage;
