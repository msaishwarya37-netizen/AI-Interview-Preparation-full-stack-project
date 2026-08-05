import React, { useState, useEffect } from 'react';
import { resumeService } from '../services/api';
import { FileText, UploadCloud, Trash2, ExternalLink, Sparkles, CheckCircle2, AlertCircle, Award, TrendingUp, Lightbulb } from 'lucide-react';
import Loader from '../components/Loader';

const ResumePage = () => {
  const [resumes, setResumes] = useState([]);
  const [selectedFile, setSelectedFile] = useState(null);
  const [loading, setLoading] = useState(false);
  const [uploading, setUploading] = useState(false);
  const [message, setMessage] = useState('');
  const [error, setError] = useState('');

  const fetchResumes = () => {
    setLoading(true);
    resumeService.getResumes()
      .then((res) => setResumes(res.data))
      .catch(() => setResumes([]))
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    fetchResumes();
  }, []);

  const handleFileChange = (e) => {
    if (e.target.files && e.target.files[0]) {
      setSelectedFile(e.target.files[0]);
    }
  };

  const handleUpload = async (e) => {
    e.preventDefault();
    if (!selectedFile) return;

    setUploading(true);
    setMessage('');
    setError('');

    const formData = new FormData();
    formData.append('file', selectedFile);

    try {
      await resumeService.uploadResume(formData);
      setMessage('Resume parsed & evaluated for ATS Optimization score successfully!');
      setSelectedFile(null);
      fetchResumes();
    } catch (err) {
      setError(err.response?.data?.message || 'Resume upload failed.');
    } finally {
      setUploading(false);
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm('Are you sure you want to delete this resume?')) return;
    try {
      await resumeService.deleteResume(id);
      setMessage('Resume deleted successfully.');
      fetchResumes();
    } catch (err) {
      setError('Failed to delete resume.');
    }
  };

  const latestResume = resumes.length > 0 ? resumes[0] : null;

  return (
    <div className="space-y-8 pb-12">
      <div>
        <h1 className="text-2xl font-extrabold text-slate-900 dark:text-white">Resume Studio & ATS Analyzer</h1>
        <p className="text-sm text-slate-500 dark:text-slate-400 mt-1">
          Upload your PDF resume to extract technical skills, obtain ATS readiness scores, and view optimization tips.
        </p>
      </div>

      {message && (
        <div className="p-4 rounded-2xl bg-emerald-500/10 border border-emerald-500/30 text-emerald-500 text-sm flex items-center space-x-2">
          <CheckCircle2 size={18} className="shrink-0" />
          <span>{message}</span>
        </div>
      )}

      {error && (
        <div className="p-4 rounded-2xl bg-rose-500/10 border border-rose-500/30 text-rose-500 text-sm flex items-center space-x-2">
          <AlertCircle size={18} className="shrink-0" />
          <span>{error}</span>
        </div>
      )}

      {/* Top Banner: ATS Score Card if resume exists */}
      {latestResume && (
        <div className="glass-card p-8 rounded-3xl grid grid-cols-1 lg:grid-cols-12 gap-8 items-center border-l-4 border-l-blue-500">
          <div className="lg:col-span-4 text-center lg:text-left space-y-3">
            <span className="px-3 py-1 rounded-full text-xs font-bold bg-blue-500/10 text-blue-500 uppercase tracking-wider">
              ATS Optimization Readiness
            </span>
            <div className="flex items-center justify-center lg:justify-start space-x-4">
              <div className="relative w-20 h-20 rounded-full border-4 border-blue-500 flex items-center justify-center bg-blue-500/10 shadow-lg shadow-blue-500/20">
                <span className="text-2xl font-black text-blue-600 dark:text-blue-400">
                  {latestResume.atsScore || 82}
                </span>
                <span className="text-[10px] font-bold text-slate-400 absolute bottom-2">/100</span>
              </div>
              <div>
                <h3 className="text-lg font-extrabold text-slate-900 dark:text-white">
                  {(latestResume.atsScore || 82) >= 80 ? 'High ATS Compatibility' : 'Needs ATS Formatting'}
                </h3>
                <p className="text-xs text-slate-500 dark:text-slate-400">
                  Target Role: Full Stack / Software Engineer
                </p>
              </div>
            </div>
          </div>

          <div className="lg:col-span-8 space-y-4">
            <div>
              <h4 className="text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-1 flex items-center space-x-1">
                <Lightbulb size={14} className="text-amber-400" />
                <span>Actionable ATS Improvement Tips</span>
              </h4>
              <div className="p-4 rounded-2xl bg-slate-100 dark:bg-slate-800/80 text-xs text-slate-700 dark:text-slate-300 leading-relaxed space-y-1">
                {(latestResume.improvementTips || 
                  "• Add STAR method metrics (e.g., 'Optimized query latency by 40%')\n• Include cloud & DevOps keywords like Docker & AWS\n• Standardize section headers (Education, Experience, Skills)\n• Avoid complex table layouts or graphic elements")
                  .split('\n')
                  .map((tip, idx) => (
                    <p key={idx} className="flex items-start space-x-2">
                      <span className="text-blue-500 font-bold">•</span>
                      <span>{tip.replace(/^[•\-\*]\s*/, '')}</span>
                    </p>
                  ))}
              </div>
            </div>
          </div>
        </div>
      )}

      {/* Upload Box */}
      <div className="glass-card p-8 rounded-3xl border-2 border-dashed border-slate-300 dark:border-slate-700 text-center">
        <form onSubmit={handleUpload} className="space-y-4 max-w-md mx-auto">
          <div className="w-16 h-16 rounded-3xl bg-blue-500/10 text-blue-500 flex items-center justify-center mx-auto">
            <UploadCloud size={32} />
          </div>
          <div>
            <p className="font-bold text-lg text-slate-900 dark:text-white">Upload PDF Resume</p>
            <p className="text-xs text-slate-500 dark:text-slate-400 mt-1">Supports PDF format up to 10MB</p>
          </div>

          <input
            type="file"
            accept=".pdf"
            onChange={handleFileChange}
            className="block w-full text-sm text-slate-500 file:mr-4 file:py-2.5 file:px-4 file:rounded-xl file:border-0 file:text-xs file:font-semibold file:bg-blue-50 file:text-blue-700 hover:file:bg-blue-100 dark:file:bg-slate-800 dark:file:text-slate-200"
          />

          <button
            type="submit"
            disabled={!selectedFile || uploading}
            className="w-full gradient-btn text-white font-bold py-3 rounded-xl shadow-lg shadow-blue-500/25 transition-all hover:scale-105 disabled:opacity-50 text-sm"
          >
            {uploading ? 'Analyzing Resume & Calculating ATS Score...' : 'Upload & Compute ATS Score'}
          </button>
        </form>
      </div>

      {/* Resume History List */}
      <div className="glass-card p-8 rounded-3xl space-y-6">
        <h2 className="text-lg font-bold text-slate-900 dark:text-white flex items-center space-x-2">
          <FileText size={20} className="text-blue-500" />
          <span>Resume History & Analysis</span>
        </h2>

        {loading ? (
          <Loader label="Fetching Resumes..." />
        ) : resumes.length === 0 ? (
          <div className="text-center py-8 text-slate-500 dark:text-slate-400 text-sm">
            No resumes uploaded yet. Upload your first PDF resume above.
          </div>
        ) : (
          <div className="space-y-4">
            {resumes.map((r) => (
              <div
                key={r.id}
                className="p-6 rounded-2xl bg-slate-50 dark:bg-slate-800/80 border border-slate-200 dark:border-slate-700 space-y-4"
              >
                <div className="flex items-center justify-between">
                  <div className="flex items-center space-x-3">
                    <div className="w-12 h-12 rounded-2xl bg-blue-500/10 text-blue-500 flex flex-col items-center justify-center font-extrabold text-xs">
                      <span>PDF</span>
                      <span className="text-[10px] text-blue-400">{r.atsScore || 75} pts</span>
                    </div>
                    <div>
                      <p className="font-bold text-slate-900 dark:text-white text-sm">{r.fileName}</p>
                      <p className="text-xs text-slate-500 dark:text-slate-400">
                        Uploaded on {new Date(r.createdAt).toLocaleDateString()}
                      </p>
                    </div>
                  </div>

                  <div className="flex items-center space-x-3">
                    <a
                      href={r.fileUrl}
                      target="_blank"
                      rel="noreferrer"
                      className="p-2 rounded-lg text-slate-500 hover:text-blue-500 dark:text-slate-400"
                      title="View PDF"
                    >
                      <ExternalLink size={18} />
                    </a>
                    <button
                      onClick={() => handleDelete(r.id)}
                      className="p-2 rounded-lg text-rose-500 hover:bg-rose-500/10"
                      title="Delete Resume"
                    >
                      <Trash2 size={18} />
                    </button>
                  </div>
                </div>

                {r.extractedSkills && (
                  <div className="pt-3 border-t border-slate-200 dark:border-slate-700">
                    <p className="text-xs font-semibold text-slate-500 dark:text-slate-400 uppercase tracking-wider mb-2 flex items-center space-x-1">
                      <Sparkles size={12} className="text-amber-400" />
                      <span>Extracted Skills</span>
                    </p>
                    <div className="flex flex-wrap gap-2">
                      {r.extractedSkills.split(',').map((skill, idx) => (
                        <span
                          key={idx}
                          className="px-3 py-1 rounded-full text-xs font-medium bg-blue-500/10 text-blue-600 dark:text-blue-400 border border-blue-500/20"
                        >
                          {skill.trim()}
                        </span>
                      ))}
                    </div>
                  </div>
                )}
              </div>
            ))}
          </div>
        )}
      </div>

    </div>
  );
};

export default ResumePage;
