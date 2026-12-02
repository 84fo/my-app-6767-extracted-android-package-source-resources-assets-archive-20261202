package p454t7;

import android.view.Choreographer;
import p151g7.C5724e;
import p151g7.C5732i;

/* JADX INFO: renamed from: t7.h */
/* JADX INFO: loaded from: classes3.dex */
public class ChoreographerFrameCallbackC11199h extends AbstractC11192a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: l */
    public C5732i f41498l;

    /* JADX INFO: renamed from: d */
    public float f41490d = 1.0f;

    /* JADX INFO: renamed from: e */
    public boolean f41491e = false;

    /* JADX INFO: renamed from: f */
    public long f41492f = 0;

    /* JADX INFO: renamed from: g */
    public float f41493g = 0.0f;

    /* JADX INFO: renamed from: h */
    public float f41494h = 0.0f;

    /* JADX INFO: renamed from: i */
    public int f41495i = 0;

    /* JADX INFO: renamed from: j */
    public float f41496j = -2.1474836E9f;

    /* JADX INFO: renamed from: k */
    public float f41497k = 2.1474836E9f;

    /* JADX INFO: renamed from: m */
    public boolean f41499m = false;

    /* JADX INFO: renamed from: n */
    public boolean f41500n = false;

    /* JADX INFO: renamed from: B */
    public void m44060B() {
        if (isRunning()) {
            m44062D(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m44061C() {
        m44062D(true);
    }

    /* JADX INFO: renamed from: D */
    public void m44062D(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f41499m = false;
        }
    }

    /* JADX INFO: renamed from: F */
    public void m44063F() {
        this.f41499m = true;
        m44060B();
        this.f41492f = 0L;
        if (m44082x() && m44077r() == m44080u()) {
            m44066J(m44079t());
        } else if (!m44082x() && m44077r() == m44079t()) {
            m44066J(m44080u());
        }
        m44036f();
    }

    /* JADX INFO: renamed from: G */
    public void m44064G() {
        m44070R(-m44081v());
    }

    /* JADX INFO: renamed from: H */
    public void m44065H(C5732i c5732i) {
        boolean z10 = this.f41498l == null;
        this.f41498l = c5732i;
        if (z10) {
            m44068O(Math.max(this.f41496j, c5732i.m25870p()), Math.min(this.f41497k, c5732i.m25860f()));
        } else {
            m44068O((int) c5732i.m25870p(), (int) c5732i.m25860f());
        }
        float f10 = this.f41494h;
        this.f41494h = 0.0f;
        this.f41493g = 0.0f;
        m44066J((int) f10);
        m44038k();
    }

    /* JADX INFO: renamed from: J */
    public void m44066J(float f10) {
        if (this.f41493g == f10) {
            return;
        }
        float fM44087b = C11201j.m44087b(f10, m44080u(), m44079t());
        this.f41493g = fM44087b;
        if (this.f41500n) {
            fM44087b = (float) Math.floor(fM44087b);
        }
        this.f41494h = fM44087b;
        this.f41492f = 0L;
        m44038k();
    }

    /* JADX INFO: renamed from: M */
    public void m44067M(float f10) {
        m44068O(this.f41496j, f10);
    }

    /* JADX INFO: renamed from: O */
    public void m44068O(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        C5732i c5732i = this.f41498l;
        float fM25870p = c5732i == null ? -3.4028235E38f : c5732i.m25870p();
        C5732i c5732i2 = this.f41498l;
        float fM25860f = c5732i2 == null ? Float.MAX_VALUE : c5732i2.m25860f();
        float fM44087b = C11201j.m44087b(f10, fM25870p, fM25860f);
        float fM44087b2 = C11201j.m44087b(f11, fM25870p, fM25860f);
        if (fM44087b == this.f41496j && fM44087b2 == this.f41497k) {
            return;
        }
        this.f41496j = fM44087b;
        this.f41497k = fM44087b2;
        m44066J((int) C11201j.m44087b(this.f41494h, fM44087b, fM44087b2));
    }

    /* JADX INFO: renamed from: P */
    public void m44069P(int i10) {
        m44068O(i10, (int) this.f41497k);
    }

    /* JADX INFO: renamed from: R */
    public void m44070R(float f10) {
        this.f41490d = f10;
    }

    /* JADX INFO: renamed from: S */
    public void m44071S(boolean z10) {
        this.f41500n = z10;
    }

    /* JADX INFO: renamed from: U */
    public final void m44072U() {
        if (this.f41498l == null) {
            return;
        }
        float f10 = this.f41494h;
        if (f10 < this.f41496j || f10 > this.f41497k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f41496j), Float.valueOf(this.f41497k), Float.valueOf(this.f41494h)));
        }
    }

    @Override // p454t7.AbstractC11192a
    /* JADX INFO: renamed from: a */
    public void mo44032a() {
        super.mo44032a();
        m44033b(m44082x());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        mo44032a();
        m44061C();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        m44060B();
        if (this.f41498l == null || !isRunning()) {
            return;
        }
        if (C5724e.m25749h()) {
            C5724e.m25743b("LottieValueAnimator#doFrame");
        }
        long j11 = this.f41492f;
        float fM44078s = (j11 != 0 ? j10 - j11 : 0L) / m44078s();
        float f10 = this.f41493g;
        if (m44082x()) {
            fM44078s = -fM44078s;
        }
        float f11 = f10 + fM44078s;
        boolean zM44089d = C11201j.m44089d(f11, m44080u(), m44079t());
        float f12 = this.f41493g;
        float fM44087b = C11201j.m44087b(f11, m44080u(), m44079t());
        this.f41493g = fM44087b;
        if (this.f41500n) {
            fM44087b = (float) Math.floor(fM44087b);
        }
        this.f41494h = fM44087b;
        this.f41492f = j10;
        if (zM44089d) {
            m44073l(f12);
        } else if (getRepeatCount() == -1 || this.f41495i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f41491e = !this.f41491e;
                m44064G();
            } else {
                float fM44079t = m44082x() ? m44079t() : m44080u();
                this.f41493g = fM44079t;
                this.f41494h = fM44079t;
            }
            this.f41492f = j10;
            m44073l(f12);
            m44035e();
            this.f41495i++;
        } else {
            float fM44080u = this.f41490d < 0.0f ? m44080u() : m44079t();
            this.f41493g = fM44080u;
            this.f41494h = fM44080u;
            m44061C();
            m44073l(f12);
            m44033b(m44082x());
        }
        m44072U();
        if (C5724e.m25749h()) {
            C5724e.m25744c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fM44080u;
        float fM44079t;
        float fM44080u2;
        if (this.f41498l == null) {
            return 0.0f;
        }
        if (m44082x()) {
            fM44080u = m44079t() - this.f41494h;
            fM44079t = m44079t();
            fM44080u2 = m44080u();
        } else {
            fM44080u = this.f41494h - m44080u();
            fM44079t = m44079t();
            fM44080u2 = m44080u();
        }
        return fM44080u / (fM44079t - fM44080u2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m44076q());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C5732i c5732i = this.f41498l;
        if (c5732i == null) {
            return 0L;
        }
        return (long) c5732i.m25858d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f41499m;
    }

    /* JADX INFO: renamed from: l */
    public final void m44073l(float f10) {
        if (this.f41500n && this.f41493g == f10) {
            return;
        }
        m44038k();
    }

    /* JADX INFO: renamed from: o */
    public void m44074o() {
        this.f41498l = null;
        this.f41496j = -2.1474836E9f;
        this.f41497k = 2.1474836E9f;
    }

    /* JADX INFO: renamed from: p */
    public void m44075p() {
        m44061C();
        m44033b(m44082x());
    }

    /* JADX INFO: renamed from: q */
    public float m44076q() {
        C5732i c5732i = this.f41498l;
        if (c5732i == null) {
            return 0.0f;
        }
        return (this.f41494h - c5732i.m25870p()) / (this.f41498l.m25860f() - this.f41498l.m25870p());
    }

    /* JADX INFO: renamed from: r */
    public float m44077r() {
        return this.f41494h;
    }

    /* JADX INFO: renamed from: s */
    public final float m44078s() {
        C5732i c5732i = this.f41498l;
        if (c5732i == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c5732i.m25863i()) / Math.abs(this.f41490d);
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f41491e) {
            return;
        }
        this.f41491e = false;
        m44064G();
    }

    /* JADX INFO: renamed from: t */
    public float m44079t() {
        C5732i c5732i = this.f41498l;
        if (c5732i == null) {
            return 0.0f;
        }
        float f10 = this.f41497k;
        return f10 == 2.1474836E9f ? c5732i.m25860f() : f10;
    }

    /* JADX INFO: renamed from: u */
    public float m44080u() {
        C5732i c5732i = this.f41498l;
        if (c5732i == null) {
            return 0.0f;
        }
        float f10 = this.f41496j;
        return f10 == -2.1474836E9f ? c5732i.m25870p() : f10;
    }

    /* JADX INFO: renamed from: v */
    public float m44081v() {
        return this.f41490d;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m44082x() {
        return m44081v() < 0.0f;
    }

    /* JADX INFO: renamed from: y */
    public void m44083y() {
        m44061C();
        m44034c();
    }

    /* JADX INFO: renamed from: z */
    public void m44084z() {
        this.f41499m = true;
        m44037i(m44082x());
        m44066J((int) (m44082x() ? m44079t() : m44080u()));
        this.f41492f = 0L;
        this.f41495i = 0;
        m44060B();
    }
}
