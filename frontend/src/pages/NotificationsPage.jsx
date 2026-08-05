import React, { useEffect, useState } from 'react';
import { notificationService } from '../services/api';
import { Bell, Check, CheckCheck } from 'lucide-react';
import Loader from '../components/Loader';

const NotificationsPage = () => {
  const [notifications, setNotifications] = useState([]);
  const [loading, setLoading] = useState(true);

  const fetchNotifications = () => {
    setLoading(true);
    notificationService.getNotifications()
      .then((res) => setNotifications(res.data))
      .catch(() => setNotifications([]))
      .finally(() => setLoading(false));
  };

  useEffect(() => {
    fetchNotifications();
  }, []);

  const handleMarkRead = async (id) => {
    await notificationService.markAsRead(id);
    fetchNotifications();
  };

  const handleMarkAllRead = async () => {
    await notificationService.markAllAsRead();
    fetchNotifications();
  };

  return (
    <div className="max-w-4xl mx-auto space-y-8 pb-12">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-2xl font-extrabold text-slate-900 dark:text-white">System Notifications</h1>
          <p className="text-sm text-slate-500 dark:text-slate-400 mt-1">
            Interview reminders, Cloudinary upload confirmations, and AI system alerts.
          </p>
        </div>

        <button
          onClick={handleMarkAllRead}
          className="text-xs font-semibold text-blue-500 hover:underline flex items-center space-x-1"
        >
          <CheckCheck size={16} />
          <span>Mark All Read</span>
        </button>
      </div>

      <div className="glass-card p-6 rounded-3xl space-y-4">
        {loading ? (
          <Loader label="Loading Notifications..." />
        ) : notifications.length === 0 ? (
          <div className="text-center py-12 text-slate-500 text-sm">
            No notifications available. You're all caught up!
          </div>
        ) : (
          <div className="divide-y divide-slate-100 dark:divide-slate-800">
            {notifications.map((n) => (
              <div key={n.id} className="py-4 flex items-start justify-between gap-4">
                <div className="flex items-start space-x-3">
                  <div className={`w-8 h-8 rounded-xl flex items-center justify-center text-sm ${n.isRead ? 'bg-slate-100 text-slate-400 dark:bg-slate-800' : 'bg-blue-500/10 text-blue-500 font-bold'}`}>
                    <Bell size={16} />
                  </div>
                  <div>
                    <h3 className={`font-bold text-sm ${n.isRead ? 'text-slate-600 dark:text-slate-400' : 'text-slate-900 dark:text-white'}`}>
                      {n.title}
                    </h3>
                    <p className="text-xs text-slate-500 dark:text-slate-400 mt-0.5">{n.message}</p>
                    <p className="text-[10px] text-slate-400 mt-1">{new Date(n.createdAt).toLocaleString()}</p>
                  </div>
                </div>

                {!n.isRead && (
                  <button
                    onClick={() => handleMarkRead(n.id)}
                    className="p-1.5 rounded-lg text-blue-500 hover:bg-blue-500/10"
                    title="Mark as Read"
                  >
                    <Check size={16} />
                  </button>
                )}
              </div>
            ))}
          </div>
        )}
      </div>
    </div>
  );
};

export default NotificationsPage;
