package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p235k2.C6956k;
import p457tb.C11296m;
import p501v9.C12007m;

/* JADX INFO: renamed from: com.google.firebase.messaging.e */
/* JADX INFO: loaded from: classes2.dex */
public class C2855e {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f11334a;

    /* JADX INFO: renamed from: b */
    public final Context f11335b;

    /* JADX INFO: renamed from: c */
    public final C2865h0 f11336c;

    public C2855e(Context context, C2865h0 c2865h0, ExecutorService executorService) {
        this.f11334a = executorService;
        this.f11335b = context;
        this.f11336c = c2865h0;
    }

    /* JADX INFO: renamed from: a */
    public boolean m14882a() {
        if (this.f11336c.m14937a("gcm.n.noui")) {
            return true;
        }
        if (m14883b()) {
            return false;
        }
        C2853d0 c2853d0M14885d = m14885d();
        C2849c.a aVarM14855e = C2849c.m14855e(this.f11335b, this.f11336c);
        m14886e(aVarM14855e.f11321a, c2853d0M14885d);
        m14884c(aVarM14855e);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14883b() {
        if (((KeyguardManager) this.f11335b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!C12007m.m46558e()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f11335b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    if (runningAppProcessInfo.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m14884c(C2849c.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f11335b.getSystemService("notification")).notify(aVar.f11322b, aVar.f11323c, aVar.f11321a.m29200d());
    }

    /* JADX INFO: renamed from: d */
    public final C2853d0 m14885d() {
        C2853d0 c2853d0M14870d = C2853d0.m14870d(this.f11336c.m14951p("gcm.n.image"));
        if (c2853d0M14870d != null) {
            c2853d0M14870d.m14874f(this.f11334a);
        }
        return c2853d0M14870d;
    }

    /* JADX INFO: renamed from: e */
    public final void m14886e(C6956k.f fVar, C2853d0 c2853d0) {
        if (c2853d0 == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) C11296m.m44268b(c2853d0.m14873e(), 5L, TimeUnit.SECONDS);
            fVar.m29216u(bitmap);
            fVar.m29191E(new C6956k.c().m29178i(bitmap).m29177h(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            c2853d0.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e10) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e10.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            c2853d0.close();
        }
    }
}
