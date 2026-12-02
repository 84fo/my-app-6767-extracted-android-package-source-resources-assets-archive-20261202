package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import androidx.p637lifecycle.ServiceC0728y;
import com.google.mlkit.vision.barcode.common.Barcode;
import p583y5.AbstractC13134w;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends ServiceC0728y implements C0848a.b {

    /* JADX INFO: renamed from: e */
    public static final String f3897e = AbstractC13134w.m50185i("SystemFgService");

    /* JADX INFO: renamed from: f */
    public static SystemForegroundService f3898f = null;

    /* JADX INFO: renamed from: b */
    public boolean f3899b;

    /* JADX INFO: renamed from: c */
    public C0848a f3900c;

    /* JADX INFO: renamed from: d */
    public NotificationManager f3901d;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.SystemForegroundService$a */
    public static class C0846a {
        /* JADX INFO: renamed from: a */
        public static void m5124a(Service service, int i10, Notification notification, int i11) {
            service.startForeground(i10, notification, i11);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.SystemForegroundService$b */
    public static class C0847b {
        /* JADX INFO: renamed from: a */
        public static void m5125a(Service service, int i10, Notification notification, int i11) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (ForegroundServiceStartNotAllowedException e10) {
                AbstractC13134w.m50183e().mo50194l(SystemForegroundService.f3897e, "Unable to start foreground service", e10);
            } catch (SecurityException e11) {
                AbstractC13134w.m50183e().mo50194l(SystemForegroundService.f3897e, "Unable to start foreground service", e11);
            }
        }
    }

    @Override // androidx.work.impl.foreground.C0848a.b
    /* JADX INFO: renamed from: b */
    public void mo5119b(int i10, Notification notification) {
        this.f3901d.notify(i10, notification);
    }

    @Override // androidx.work.impl.foreground.C0848a.b
    /* JADX INFO: renamed from: c */
    public void mo5120c(int i10) {
        this.f3899b = true;
        AbstractC13134w.m50183e().mo50186a(f3897e, "Shutting down.");
        stopForeground(true);
        f3898f = null;
        stopSelf(i10);
    }

    @Override // androidx.work.impl.foreground.C0848a.b
    /* JADX INFO: renamed from: d */
    public void mo5121d(int i10, int i11, Notification notification) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 31) {
            C0847b.m5125a(this, i10, notification, i11);
        } else if (i12 >= 29) {
            C0846a.m5124a(this, i10, notification, i11);
        } else {
            startForeground(i10, notification);
        }
    }

    @Override // androidx.work.impl.foreground.C0848a.b
    /* JADX INFO: renamed from: e */
    public void mo5122e(int i10) {
        this.f3901d.cancel(i10);
    }

    /* JADX INFO: renamed from: g */
    public final void m5123g() {
        this.f3901d = (NotificationManager) getApplicationContext().getSystemService("notification");
        C0848a c0848a = new C0848a(getApplicationContext());
        this.f3900c = c0848a;
        c0848a.m5138o(this);
    }

    @Override // androidx.p637lifecycle.ServiceC0728y, android.app.Service
    public void onCreate() {
        super.onCreate();
        f3898f = this;
        m5123g();
    }

    @Override // androidx.p637lifecycle.ServiceC0728y, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f3900c.m5135l();
    }

    @Override // androidx.p637lifecycle.ServiceC0728y, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f3899b) {
            AbstractC13134w.m50183e().mo50190f(f3897e, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f3900c.m5135l();
            m5123g();
            this.f3899b = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f3900c.m5136m(intent, i11);
        return 3;
    }

    @Override // android.app.Service
    public void onTimeout(int i10) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f3900c.m5137n(i10, Barcode.FORMAT_PDF417);
    }

    public void onTimeout(int i10, int i11) {
        this.f3900c.m5137n(i10, i11);
    }
}
