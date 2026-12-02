package p353p0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p549x2.C12778g;

/* JADX INFO: renamed from: p0.z */
/* JADX INFO: loaded from: classes.dex */
public final class C9844z {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m39372a(Runnable runnable, CountDownLatch countDownLatch) {
        try {
            runnable.run();
        } finally {
            countDownLatch.countDown();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m39373b() {
        C12778g.m48590j(m39375d(), "Not in application's main thread");
    }

    /* JADX INFO: renamed from: c */
    public static Handler m39374c() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m39375d() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: e */
    public static void m39376e(Runnable runnable) {
        if (m39375d()) {
            runnable.run();
        } else {
            C12778g.m48590j(m39374c().post(runnable), "Unable to post to main thread");
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m39377f(final Runnable runnable) {
        if (m39375d()) {
            runnable.run();
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C12778g.m48590j(m39374c().post(new Runnable() { // from class: p0.y
            @Override // java.lang.Runnable
            public final void run() {
                C9844z.m39372a(runnable, countDownLatch);
            }
        }), "Unable to post to main thread");
        try {
            if (countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
            } else {
                throw new IllegalStateException("Timeout to wait main thread execution");
            }
        } catch (InterruptedException e10) {
            throw new C9830l(e10);
        }
    }
}
