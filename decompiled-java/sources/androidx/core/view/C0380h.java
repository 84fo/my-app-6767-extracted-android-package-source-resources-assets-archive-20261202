package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: androidx.core.view.h */
/* JADX INFO: loaded from: classes.dex */
public class C0380h {

    /* JADX INFO: renamed from: a */
    public final Context f2104a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0383i f2105b;

    /* JADX INFO: renamed from: c */
    public final b f2106c;

    /* JADX INFO: renamed from: d */
    public final a f2107d;

    /* JADX INFO: renamed from: e */
    public VelocityTracker f2108e;

    /* JADX INFO: renamed from: f */
    public float f2109f;

    /* JADX INFO: renamed from: g */
    public int f2110g;

    /* JADX INFO: renamed from: h */
    public int f2111h;

    /* JADX INFO: renamed from: i */
    public int f2112i;

    /* JADX INFO: renamed from: j */
    public final int[] f2113j;

    /* JADX INFO: renamed from: androidx.core.view.h$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        float mo2139a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: renamed from: androidx.core.view.h$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo2134a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public C0380h(Context context, InterfaceC0383i interfaceC0383i) {
        this(context, interfaceC0383i, new b() { // from class: androidx.core.view.f
            @Override // androidx.core.view.C0380h.b
            /* JADX INFO: renamed from: a */
            public final void mo2134a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                C0380h.m2143c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: androidx.core.view.g
            @Override // androidx.core.view.C0380h.a
            /* JADX INFO: renamed from: a */
            public final float mo2139a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return C0380h.m2144f(velocityTracker, motionEvent, i10);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static void m2143c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = C0406r0.m2409g(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = C0406r0.m2408f(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    /* JADX INFO: renamed from: f */
    public static float m2144f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        C0393l0.m2183a(velocityTracker, motionEvent);
        C0393l0.m2184b(velocityTracker, 1000);
        return C0393l0.m2186d(velocityTracker, i10);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2145d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f2111h == source && this.f2112i == deviceId && this.f2110g == i10) {
            return false;
        }
        this.f2106c.mo2134a(this.f2104a, this.f2113j, motionEvent, i10);
        this.f2111h = source;
        this.f2112i = deviceId;
        this.f2110g = i10;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final float m2146e(MotionEvent motionEvent, int i10) {
        if (this.f2108e == null) {
            this.f2108e = VelocityTracker.obtain();
        }
        return this.f2107d.mo2139a(this.f2108e, motionEvent, i10);
    }

    /* JADX INFO: renamed from: g */
    public void m2147g(MotionEvent motionEvent, int i10) {
        boolean zM2145d = m2145d(motionEvent, i10);
        if (this.f2113j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f2108e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f2108e = null;
                return;
            }
            return;
        }
        float fM2146e = m2146e(motionEvent, i10) * this.f2105b.mo2150b();
        float fSignum = Math.signum(fM2146e);
        if (zM2145d || (fSignum != Math.signum(this.f2109f) && fSignum != 0.0f)) {
            this.f2105b.mo2151c();
        }
        float fAbs = Math.abs(fM2146e);
        int[] iArr = this.f2113j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fM2146e, i11));
        this.f2109f = this.f2105b.mo2149a(fMax) ? fMax : 0.0f;
    }

    public C0380h(Context context, InterfaceC0383i interfaceC0383i, b bVar, a aVar) {
        this.f2110g = -1;
        this.f2111h = -1;
        this.f2112i = -1;
        this.f2113j = new int[]{Integer.MAX_VALUE, 0};
        this.f2104a = context;
        this.f2105b = interfaceC0383i;
        this.f2106c = bVar;
        this.f2107d = aVar;
    }
}
