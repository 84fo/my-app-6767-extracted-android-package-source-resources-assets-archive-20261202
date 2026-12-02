package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.C0837a;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p026b6.C1121f;
import p150g6.C5670j0;
import p150g6.InterfaceC5652d0;
import p150g6.InterfaceC5673k0;
import p165h6.C6123l;
import p165h6.C6134w;
import p165h6.C6135x;
import p467u2.C11593p;
import p549x2.InterfaceC12772a;
import p583y5.AbstractC13134w;
import p583y5.C13119o0;
import p613z5.C13677f1;
import p613z5.C13685i0;
import p613z5.C13725x;

/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: e */
    public static final String f3915e = AbstractC13134w.m50185i("ForceStopRunnable");

    /* JADX INFO: renamed from: f */
    public static final long f3916f = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: a */
    public final Context f3917a;

    /* JADX INFO: renamed from: b */
    public final C13677f1 f3918b;

    /* JADX INFO: renamed from: c */
    public final C6134w f3919c;

    /* JADX INFO: renamed from: d */
    public int f3920d = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public static final String f3921a = AbstractC13134w.m50185i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            AbstractC13134w.m50183e().mo50192j(f3921a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.m5141g(context);
        }
    }

    public ForceStopRunnable(Context context, C13677f1 c13677f1) {
        this.f3917a = context.getApplicationContext();
        this.f3918b = c13677f1;
        this.f3919c = c13677f1.m52138q();
    }

    /* JADX INFO: renamed from: c */
    public static Intent m5139c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    /* JADX INFO: renamed from: d */
    public static PendingIntent m5140d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, m5139c(context), i10);
    }

    /* JADX INFO: renamed from: g */
    public static void m5141g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentM5140d = m5140d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f3916f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentM5140d);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m5142a() {
        boolean zM6324i = C1121f.m6324i(this.f3917a, this.f3918b.m52142u());
        WorkDatabase workDatabaseM52142u = this.f3918b.m52142u();
        InterfaceC5673k0 interfaceC5673k0Mo5068c0 = workDatabaseM52142u.mo5068c0();
        InterfaceC5652d0 interfaceC5652d0Mo5067b0 = workDatabaseM52142u.mo5067b0();
        workDatabaseM52142u.m50014i();
        try {
            List<C5670j0> listMo25619w = interfaceC5673k0Mo5068c0.mo25619w();
            boolean z10 = (listMo25619w == null || listMo25619w.isEmpty()) ? false : true;
            if (z10) {
                for (C5670j0 c5670j0 : listMo25619w) {
                    interfaceC5673k0Mo5068c0.mo25606j(C13119o0.c.ENQUEUED, c5670j0.id);
                    interfaceC5673k0Mo5068c0.mo25600d(c5670j0.id, -512);
                    interfaceC5673k0Mo5068c0.mo25613q(c5670j0.id, -1L);
                }
            }
            interfaceC5652d0Mo5067b0.mo25544b();
            workDatabaseM52142u.m50009V();
            workDatabaseM52142u.m50017p();
            return z10 || zM6324i;
        } catch (Throwable th2) {
            workDatabaseM52142u.m50017p();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5143b() {
        boolean zM5142a = m5142a();
        if (m5146h()) {
            AbstractC13134w.m50183e().mo50186a(f3915e, "Rescheduling Workers.");
            this.f3918b.m52145x();
            this.f3918b.m52138q().m26705e(false);
        } else if (m5144e()) {
            AbstractC13134w.m50183e().mo50186a(f3915e, "Application was force-stopped, rescheduling.");
            this.f3918b.m52145x();
            this.f3919c.m26704d(this.f3918b.m52137n().getClock().mo50065a());
        } else if (zM5142a) {
            AbstractC13134w.m50183e().mo50186a(f3915e, "Found unfinished work, scheduling it.");
            C13725x.m52242f(this.f3918b.m52137n(), this.f3918b.m52142u(), this.f3918b.m52140s());
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m5144e() {
        try {
            int i10 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentM5140d = m5140d(this.f3917a, i10 >= 31 ? 570425344 : 536870912);
            if (i10 >= 30) {
                if (pendingIntentM5140d != null) {
                    pendingIntentM5140d.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f3917a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jM26702a = this.f3919c.m26702a();
                    for (int i11 = 0; i11 < historicalProcessExitReasons.size(); i11++) {
                        ApplicationExitInfo applicationExitInfoM26675a = C6123l.m26675a(historicalProcessExitReasons.get(i11));
                        if (applicationExitInfoM26675a.getReason() == 10 && applicationExitInfoM26675a.getTimestamp() >= jM26702a) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentM5140d == null) {
                m5141g(this.f3917a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e10) {
            e = e10;
            AbstractC13134w.m50183e().mo50194l(f3915e, "Ignoring exception", e);
            return true;
        } catch (SecurityException e11) {
            e = e11;
            AbstractC13134w.m50183e().mo50194l(f3915e, "Ignoring exception", e);
            return true;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m5145f() {
        C0837a c0837aM52137n = this.f3918b.m52137n();
        if (TextUtils.isEmpty(c0837aM52137n.getDefaultProcessName())) {
            AbstractC13134w.m50183e().mo50186a(f3915e, "The default process name was not specified.");
            return true;
        }
        boolean zM26707b = C6135x.m26707b(this.f3917a, c0837aM52137n);
        AbstractC13134w.m50183e().mo50186a(f3915e, "Is default app process = " + zM26707b);
        return zM26707b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m5146h() {
        return this.f3918b.m52138q().m26703b();
    }

    /* JADX INFO: renamed from: i */
    public void m5147i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        try {
            if (m5145f()) {
                while (true) {
                    try {
                        C13685i0.m52150c(this.f3917a);
                        AbstractC13134w.m50183e().mo50186a(f3915e, "Performing cleanup operations.");
                        try {
                            m5143b();
                            break;
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e10) {
                            i10 = this.f3920d + 1;
                            this.f3920d = i10;
                            if (i10 >= 3) {
                                String str = C11593p.m45006a(this.f3917a) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                AbstractC13134w abstractC13134wM50183e = AbstractC13134w.m50183e();
                                String str2 = f3915e;
                                abstractC13134wM50183e.mo50189d(str2, str, e10);
                                IllegalStateException illegalStateException = new IllegalStateException(str, e10);
                                InterfaceC12772a<Throwable> interfaceC12772aM4990e = this.f3918b.m52137n().m4990e();
                                if (interfaceC12772aM4990e == null) {
                                    throw illegalStateException;
                                }
                                AbstractC13134w.m50183e().mo50187b(str2, "Routing exception to the specified exception handler", illegalStateException);
                                interfaceC12772aM4990e.accept(illegalStateException);
                                break;
                            }
                            AbstractC13134w.m50183e().mo50187b(f3915e, "Retrying after " + (((long) i10) * 300), e10);
                            m5147i(((long) this.f3920d) * 300);
                        }
                        AbstractC13134w.m50183e().mo50187b(f3915e, "Retrying after " + (((long) i10) * 300), e10);
                        m5147i(((long) this.f3920d) * 300);
                    } catch (SQLiteException e11) {
                        AbstractC13134w.m50183e().mo50188c(f3915e, "Unexpected SQLite exception during migrations");
                        IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                        InterfaceC12772a<Throwable> interfaceC12772aM4990e2 = this.f3918b.m52137n().m4990e();
                        if (interfaceC12772aM4990e2 == null) {
                            throw illegalStateException2;
                        }
                        interfaceC12772aM4990e2.accept(illegalStateException2);
                    }
                }
            }
            this.f3918b.m52144w();
        } catch (Throwable th2) {
            this.f3918b.m52144w();
            throw th2;
        }
    }
}
