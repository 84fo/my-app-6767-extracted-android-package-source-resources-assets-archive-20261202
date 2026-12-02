package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p457tb.C11292k;
import p457tb.C11296m;
import p519w1.C12396a;

/* JADX INFO: renamed from: com.google.firebase.messaging.a1 */
/* JADX INFO: loaded from: classes2.dex */
public class C2845a1 {

    /* JADX INFO: renamed from: i */
    public static final long f11293i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: a */
    public final Context f11294a;

    /* JADX INFO: renamed from: b */
    public final C2862g0 f11295b;

    /* JADX INFO: renamed from: c */
    public final C2847b0 f11296c;

    /* JADX INFO: renamed from: d */
    public final FirebaseMessaging f11297d;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f11299f;

    /* JADX INFO: renamed from: h */
    public final C2901y0 f11301h;

    /* JADX INFO: renamed from: e */
    public final Map<String, ArrayDeque<C11292k<Void>>> f11298e = new C12396a();

    /* JADX INFO: renamed from: g */
    public boolean f11300g = false;

    public C2845a1(FirebaseMessaging firebaseMessaging, C2862g0 c2862g0, C2901y0 c2901y0, C2847b0 c2847b0, Context context, @NonNull ScheduledExecutorService scheduledExecutorService) {
        this.f11297d = firebaseMessaging;
        this.f11295b = c2862g0;
        this.f11301h = c2901y0;
        this.f11296c = c2847b0;
        this.f11294a = context;
        this.f11299f = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2845a1 m14806a(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, C2862g0 c2862g0, C2847b0 c2847b0) {
        return new C2845a1(firebaseMessaging, c2862g0, C2901y0.m15045a(context, scheduledExecutorService), c2847b0, context, scheduledExecutorService);
    }

    /* JADX INFO: renamed from: b */
    public static <T> void m14807b(Task<T> task) throws IOException {
        try {
            C11296m.m44268b(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e10) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e10);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e11);
            }
            throw ((RuntimeException) cause);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Task<C2845a1> m14808e(final FirebaseMessaging firebaseMessaging, final C2862g0 c2862g0, final C2847b0 c2847b0, final Context context, @NonNull final ScheduledExecutorService scheduledExecutorService) {
        return C11296m.m44269c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.z0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2845a1.m14806a(context, scheduledExecutorService, firebaseMessaging, c2862g0, c2847b0);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static boolean m14809g() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    /* JADX INFO: renamed from: c */
    public final void m14810c(String str) throws IOException {
        m14807b(this.f11296c.m14838l(this.f11297d.m14785k(), str));
    }

    /* JADX INFO: renamed from: d */
    public final void m14811d(String str) throws IOException {
        m14807b(this.f11296c.m14839m(this.f11297d.m14785k(), str));
    }

    /* JADX INFO: renamed from: f */
    public boolean m14812f() {
        return this.f11301h.m15046b() != null;
    }

    /* JADX INFO: renamed from: h */
    public synchronized boolean m14813h() {
        return this.f11300g;
    }

    /* JADX INFO: renamed from: i */
    public final void m14814i(C2899x0 c2899x0) {
        synchronized (this.f11298e) {
            try {
                String strM15043e = c2899x0.m15043e();
                if (this.f11298e.containsKey(strM15043e)) {
                    ArrayDeque<C11292k<Void>> arrayDeque = this.f11298e.get(strM15043e);
                    C11292k<Void> c11292kPoll = arrayDeque.poll();
                    if (c11292kPoll != null) {
                        c11292kPoll.m44264c(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f11298e.remove(strM15043e);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m14815j(C2899x0 c2899x0) throws IOException {
        try {
            String strM15041b = c2899x0.m15041b();
            int iHashCode = strM15041b.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strM15041b.equals("U")) {
                    m14811d(c2899x0.m15042c());
                    if (!m14809g()) {
                        return true;
                    }
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + c2899x0.m15042c() + " succeeded.");
                    return true;
                }
            } else if (strM15041b.equals("S")) {
                m14810c(c2899x0.m15042c());
                if (!m14809g()) {
                    return true;
                }
                Log.d("FirebaseMessaging", "Subscribe to topic: " + c2899x0.m15042c() + " succeeded.");
                return true;
            }
            if (!m14809g()) {
                return true;
            }
            Log.d("FirebaseMessaging", "Unknown topic operation" + c2899x0 + ".");
            return true;
        } catch (IOException e10) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e10.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e10.getMessage()) && !"TOO_MANY_SUBSCRIBERS".equals(e10.getMessage())) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e10.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m14816k(Runnable runnable, long j10) {
        this.f11299f.schedule(runnable, j10, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: l */
    public synchronized void m14817l(boolean z10) {
        this.f11300g = z10;
    }

    /* JADX INFO: renamed from: m */
    public final void m14818m() {
        if (m14813h()) {
            return;
        }
        m14821p(0L);
    }

    /* JADX INFO: renamed from: n */
    public void m14819n() {
        if (m14812f()) {
            m14818m();
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m14820o() {
        while (true) {
            synchronized (this) {
                try {
                    C2899x0 c2899x0M15046b = this.f11301h.m15046b();
                    if (c2899x0M15046b == null) {
                        if (m14809g()) {
                            Log.d("FirebaseMessaging", "topic sync succeeded");
                        }
                        return true;
                    }
                    if (!m14815j(c2899x0M15046b)) {
                        return false;
                    }
                    this.f11301h.m15048d(c2899x0M15046b);
                    m14814i(c2899x0M15046b);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public void m14821p(long j10) {
        m14816k(new RunnableC2848b1(this, this.f11294a, this.f11295b, Math.min(Math.max(30L, 2 * j10), f11293i)), j10);
        m14817l(true);
    }
}
