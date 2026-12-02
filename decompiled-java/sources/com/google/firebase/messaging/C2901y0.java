package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.firebase.messaging.y0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2901y0 {

    /* JADX INFO: renamed from: d */
    public static WeakReference<C2901y0> f11425d;

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f11426a;

    /* JADX INFO: renamed from: b */
    public C2893u0 f11427b;

    /* JADX INFO: renamed from: c */
    public final Executor f11428c;

    public C2901y0(SharedPreferences sharedPreferences, Executor executor) {
        this.f11428c = executor;
        this.f11426a = sharedPreferences;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C2901y0 m15045a(Context context, Executor executor) {
        C2901y0 c2901y0;
        try {
            WeakReference<C2901y0> weakReference = f11425d;
            c2901y0 = weakReference != null ? weakReference.get() : null;
            if (c2901y0 == null) {
                c2901y0 = new C2901y0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                c2901y0.m15047c();
                f11425d = new WeakReference<>(c2901y0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c2901y0;
    }

    /* JADX INFO: renamed from: b */
    public synchronized C2899x0 m15046b() {
        return C2899x0.m15039a(this.f11427b.m15019e());
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m15047c() {
        this.f11427b = C2893u0.m15016c(this.f11426a, "topic_operation_queue", ",", this.f11428c);
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m15048d(C2899x0 c2899x0) {
        return this.f11427b.m15020f(c2899x0.m15043e());
    }
}
