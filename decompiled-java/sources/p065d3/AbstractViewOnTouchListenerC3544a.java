package p065d3;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.C0400o0;

/* JADX INFO: renamed from: d3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC3544a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r */
    public static final int f15306r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c */
    public final View f15309c;

    /* JADX INFO: renamed from: d */
    public Runnable f15310d;

    /* JADX INFO: renamed from: g */
    public int f15313g;

    /* JADX INFO: renamed from: h */
    public int f15314h;

    /* JADX INFO: renamed from: l */
    public boolean f15318l;

    /* JADX INFO: renamed from: m */
    public boolean f15319m;

    /* JADX INFO: renamed from: n */
    public boolean f15320n;

    /* JADX INFO: renamed from: o */
    public boolean f15321o;

    /* JADX INFO: renamed from: p */
    public boolean f15322p;

    /* JADX INFO: renamed from: q */
    public boolean f15323q;

    /* JADX INFO: renamed from: a */
    public final a f15307a = new a();

    /* JADX INFO: renamed from: b */
    public final Interpolator f15308b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e */
    public float[] f15311e = {0.0f, 0.0f};

    /* JADX INFO: renamed from: f */
    public float[] f15312f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i */
    public float[] f15315i = {0.0f, 0.0f};

    /* JADX INFO: renamed from: j */
    public float[] f15316j = {0.0f, 0.0f};

    /* JADX INFO: renamed from: k */
    public float[] f15317k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: d3.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f15324a;

        /* JADX INFO: renamed from: b */
        public int f15325b;

        /* JADX INFO: renamed from: c */
        public float f15326c;

        /* JADX INFO: renamed from: d */
        public float f15327d;

        /* JADX INFO: renamed from: j */
        public float f15333j;

        /* JADX INFO: renamed from: k */
        public int f15334k;

        /* JADX INFO: renamed from: e */
        public long f15328e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i */
        public long f15332i = -1;

        /* JADX INFO: renamed from: f */
        public long f15329f = 0;

        /* JADX INFO: renamed from: g */
        public int f15330g = 0;

        /* JADX INFO: renamed from: h */
        public int f15331h = 0;

        /* JADX INFO: renamed from: a */
        public void m18782a() {
            if (this.f15329f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fM18788g = m18788g(m18786e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f15329f;
            this.f15329f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fM18788g;
            this.f15330g = (int) (this.f15326c * f10);
            this.f15331h = (int) (f10 * this.f15327d);
        }

        /* JADX INFO: renamed from: b */
        public int m18783b() {
            return this.f15330g;
        }

        /* JADX INFO: renamed from: c */
        public int m18784c() {
            return this.f15331h;
        }

        /* JADX INFO: renamed from: d */
        public int m18785d() {
            float f10 = this.f15326c;
            return (int) (f10 / Math.abs(f10));
        }

        /* JADX INFO: renamed from: e */
        public final float m18786e(long j10) {
            long j11 = this.f15328e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f15332i;
            if (j12 < 0 || j10 < j12) {
                return AbstractViewOnTouchListenerC3544a.m18760e((j10 - j11) / this.f15324a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f15333j;
            return (1.0f - f10) + (f10 * AbstractViewOnTouchListenerC3544a.m18760e((j10 - j12) / this.f15334k, 0.0f, 1.0f));
        }

        /* JADX INFO: renamed from: f */
        public int m18787f() {
            float f10 = this.f15327d;
            return (int) (f10 / Math.abs(f10));
        }

        /* JADX INFO: renamed from: g */
        public final float m18788g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        /* JADX INFO: renamed from: h */
        public boolean m18789h() {
            return this.f15332i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f15332i + ((long) this.f15334k);
        }

        /* JADX INFO: renamed from: i */
        public void m18790i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f15334k = AbstractViewOnTouchListenerC3544a.m18761f((int) (jCurrentAnimationTimeMillis - this.f15328e), 0, this.f15325b);
            this.f15333j = m18786e(jCurrentAnimationTimeMillis);
            this.f15332i = jCurrentAnimationTimeMillis;
        }

        /* JADX INFO: renamed from: j */
        public void m18791j(int i10) {
            this.f15325b = i10;
        }

        /* JADX INFO: renamed from: k */
        public void m18792k(int i10) {
            this.f15324a = i10;
        }

        /* JADX INFO: renamed from: l */
        public void m18793l(float f10, float f11) {
            this.f15326c = f10;
            this.f15327d = f11;
        }

        /* JADX INFO: renamed from: m */
        public void m18794m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f15328e = jCurrentAnimationTimeMillis;
            this.f15332i = -1L;
            this.f15329f = jCurrentAnimationTimeMillis;
            this.f15333j = 0.5f;
            this.f15330g = 0;
            this.f15331h = 0;
        }
    }

    /* JADX INFO: renamed from: d3.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC3544a abstractViewOnTouchListenerC3544a = AbstractViewOnTouchListenerC3544a.this;
            if (abstractViewOnTouchListenerC3544a.f15321o) {
                if (abstractViewOnTouchListenerC3544a.f15319m) {
                    abstractViewOnTouchListenerC3544a.f15319m = false;
                    abstractViewOnTouchListenerC3544a.f15307a.m18794m();
                }
                a aVar = AbstractViewOnTouchListenerC3544a.this.f15307a;
                if (aVar.m18789h() || !AbstractViewOnTouchListenerC3544a.this.m18780u()) {
                    AbstractViewOnTouchListenerC3544a.this.f15321o = false;
                    return;
                }
                AbstractViewOnTouchListenerC3544a abstractViewOnTouchListenerC3544a2 = AbstractViewOnTouchListenerC3544a.this;
                if (abstractViewOnTouchListenerC3544a2.f15320n) {
                    abstractViewOnTouchListenerC3544a2.f15320n = false;
                    abstractViewOnTouchListenerC3544a2.m18764c();
                }
                aVar.m18782a();
                AbstractViewOnTouchListenerC3544a.this.mo18769j(aVar.m18783b(), aVar.m18784c());
                C0400o0.m2267e0(AbstractViewOnTouchListenerC3544a.this.f15309c, this);
            }
        }
    }

    public AbstractViewOnTouchListenerC3544a(View view) {
        this.f15309c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        m18774o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        m18775p(f12, f12);
        m18771l(1);
        m18773n(Float.MAX_VALUE, Float.MAX_VALUE);
        m18778s(0.2f, 0.2f);
        m18779t(1.0f, 1.0f);
        m18770k(f15306r);
        m18777r(500);
        m18776q(500);
    }

    /* JADX INFO: renamed from: e */
    public static float m18760e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    /* JADX INFO: renamed from: f */
    public static int m18761f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo18762a(int i10);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo18763b(int i10);

    /* JADX INFO: renamed from: c */
    public void m18764c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f15309c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: d */
    public final float m18765d(int i10, float f10, float f11, float f12) {
        float fM18767h = m18767h(this.f15311e[i10], f11, this.f15312f[i10], f10);
        if (fM18767h == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f15315i[i10];
        float f14 = this.f15316j[i10];
        float f15 = this.f15317k[i10];
        float f16 = f13 * f12;
        return fM18767h > 0.0f ? m18760e(fM18767h * f16, f14, f15) : -m18760e((-fM18767h) * f16, f14, f15);
    }

    /* JADX INFO: renamed from: g */
    public final float m18766g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f15313g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f15321o && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: h */
    public final float m18767h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fM18760e = m18760e(f10 * f11, 0.0f, f12);
        float fM18766g = m18766g(f11 - f13, fM18760e) - m18766g(f13, fM18760e);
        if (fM18766g < 0.0f) {
            interpolation = -this.f15308b.getInterpolation(-fM18766g);
        } else {
            if (fM18766g <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f15308b.getInterpolation(fM18766g);
        }
        return m18760e(interpolation, -1.0f, 1.0f);
    }

    /* JADX INFO: renamed from: i */
    public final void m18768i() {
        if (this.f15319m) {
            this.f15321o = false;
        } else {
            this.f15307a.m18790i();
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo18769j(int i10, int i11);

    /* JADX INFO: renamed from: k */
    public AbstractViewOnTouchListenerC3544a m18770k(int i10) {
        this.f15314h = i10;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public AbstractViewOnTouchListenerC3544a m18771l(int i10) {
        this.f15313g = i10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public AbstractViewOnTouchListenerC3544a m18772m(boolean z10) {
        if (this.f15322p && !z10) {
            m18768i();
        }
        this.f15322p = z10;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public AbstractViewOnTouchListenerC3544a m18773n(float f10, float f11) {
        float[] fArr = this.f15312f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public AbstractViewOnTouchListenerC3544a m18774o(float f10, float f11) {
        float[] fArr = this.f15317k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f15322p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m18768i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m18768i();
                }
            }
            return !this.f15323q && this.f15321o;
        }
        this.f15320n = true;
        this.f15318l = false;
        this.f15307a.m18793l(m18765d(0, motionEvent.getX(), view.getWidth(), this.f15309c.getWidth()), m18765d(1, motionEvent.getY(), view.getHeight(), this.f15309c.getHeight()));
        if (!this.f15321o && m18780u()) {
            m18781v();
        }
        if (this.f15323q) {
        }
    }

    /* JADX INFO: renamed from: p */
    public AbstractViewOnTouchListenerC3544a m18775p(float f10, float f11) {
        float[] fArr = this.f15316j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public AbstractViewOnTouchListenerC3544a m18776q(int i10) {
        this.f15307a.m18791j(i10);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public AbstractViewOnTouchListenerC3544a m18777r(int i10) {
        this.f15307a.m18792k(i10);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public AbstractViewOnTouchListenerC3544a m18778s(float f10, float f11) {
        float[] fArr = this.f15311e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC3544a m18779t(float f10, float f11) {
        float[] fArr = this.f15315i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: u */
    public boolean m18780u() {
        a aVar = this.f15307a;
        int iM18787f = aVar.m18787f();
        int iM18785d = aVar.m18785d();
        if (iM18787f == 0 || !mo18763b(iM18787f)) {
            return iM18785d != 0 && mo18762a(iM18785d);
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final void m18781v() {
        int i10;
        if (this.f15310d == null) {
            this.f15310d = new b();
        }
        this.f15321o = true;
        this.f15319m = true;
        if (this.f15318l || (i10 = this.f15314h) <= 0) {
            this.f15310d.run();
        } else {
            C0400o0.m2269f0(this.f15309c, this.f15310d, i10);
        }
        this.f15318l = true;
    }
}
