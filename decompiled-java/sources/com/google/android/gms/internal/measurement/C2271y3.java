package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y3 */
/* JADX INFO: loaded from: classes.dex */
public final class C2271y3 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2289z3 f9021a;

    public C2271y3(C2289z3 c2289z3) {
        Objects.requireNonNull(c2289z3);
        this.f9021a = c2289z3;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f9021a.m11479i(new C2127q3(this, bundle, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f9021a.m11479i(new C2235w3(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f9021a.m11479i(new C2181t3(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f9021a.m11479i(new C2163s3(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        BinderC2143r1 binderC2143r1 = new BinderC2143r1();
        this.f9021a.m11479i(new C2217v3(this, activity, binderC2143r1));
        Bundle bundleM11132u2 = binderC2143r1.m11132u2(50L);
        if (bundleM11132u2 != null) {
            bundle.putAll(bundleM11132u2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f9021a.m11479i(new C2145r3(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.f9021a.m11479i(new C2199u3(this, activity));
    }
}
