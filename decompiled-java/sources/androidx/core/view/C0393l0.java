package androidx.core.view;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.core.view.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0393l0 {

    /* JADX INFO: renamed from: a */
    public static Map<VelocityTracker, C0396m0> f2128a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: androidx.core.view.l0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static float m2188a(VelocityTracker velocityTracker, int i10) {
            return velocityTracker.getAxisVelocity(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m2183a(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!f2128a.containsKey(velocityTracker)) {
                f2128a.put(velocityTracker, new C0396m0());
            }
            f2128a.get(velocityTracker).m2212a(motionEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2184b(VelocityTracker velocityTracker, int i10) {
        m2185c(velocityTracker, i10, Float.MAX_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public static void m2185c(VelocityTracker velocityTracker, int i10, float f10) {
        velocityTracker.computeCurrentVelocity(i10, f10);
        C0396m0 c0396m0M2187e = m2187e(velocityTracker);
        if (c0396m0M2187e != null) {
            c0396m0M2187e.m2214c(i10, f10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static float m2186d(VelocityTracker velocityTracker, int i10) {
        if (Build.VERSION.SDK_INT >= 34) {
            return a.m2188a(velocityTracker, i10);
        }
        if (i10 == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i10 == 1) {
            return velocityTracker.getYVelocity();
        }
        C0396m0 c0396m0M2187e = m2187e(velocityTracker);
        if (c0396m0M2187e != null) {
            return c0396m0M2187e.m2215d(i10);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: e */
    public static C0396m0 m2187e(VelocityTracker velocityTracker) {
        return f2128a.get(velocityTracker);
    }
}
