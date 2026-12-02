package p611z3;

import android.os.Looper;
import android.util.AndroidRuntimeException;

/* JADX INFO: renamed from: z3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13654e extends AbstractC13651b<C13654e> {

    /* JADX INFO: renamed from: A */
    public C13655f f49922A;

    /* JADX INFO: renamed from: B */
    public float f49923B;

    /* JADX INFO: renamed from: C */
    public boolean f49924C;

    public C13654e(C13653d c13653d) {
        super(c13653d);
        this.f49922A = null;
        this.f49923B = Float.MAX_VALUE;
        this.f49924C = false;
    }

    @Override // p611z3.AbstractC13651b
    /* JADX INFO: renamed from: o */
    public void mo52039o(float f10) {
    }

    @Override // p611z3.AbstractC13651b
    /* JADX INFO: renamed from: p */
    public void mo52040p() {
        m52076v();
        this.f49922A.m52085g(m52031f());
        super.mo52040p();
    }

    @Override // p611z3.AbstractC13651b
    /* JADX INFO: renamed from: r */
    public boolean mo52042r(long j10) {
        if (this.f49924C) {
            float f10 = this.f49923B;
            if (f10 != Float.MAX_VALUE) {
                this.f49922A.m52083e(f10);
                this.f49923B = Float.MAX_VALUE;
            }
            this.f49905b = this.f49922A.m52079a();
            this.f49904a = 0.0f;
            this.f49924C = false;
            return true;
        }
        if (this.f49923B != Float.MAX_VALUE) {
            this.f49922A.m52079a();
            long j11 = j10 / 2;
            AbstractC13651b.p pVarM52086h = this.f49922A.m52086h(this.f49905b, this.f49904a, j11);
            this.f49922A.m52083e(this.f49923B);
            this.f49923B = Float.MAX_VALUE;
            AbstractC13651b.p pVarM52086h2 = this.f49922A.m52086h(pVarM52086h.f49918a, pVarM52086h.f49919b, j11);
            this.f49905b = pVarM52086h2.f49918a;
            this.f49904a = pVarM52086h2.f49919b;
        } else {
            AbstractC13651b.p pVarM52086h3 = this.f49922A.m52086h(this.f49905b, this.f49904a, j10);
            this.f49905b = pVarM52086h3.f49918a;
            this.f49904a = pVarM52086h3.f49919b;
        }
        float fMax = Math.max(this.f49905b, this.f49911h);
        this.f49905b = fMax;
        float fMin = Math.min(fMax, this.f49910g);
        this.f49905b = fMin;
        if (!m52075u(fMin, this.f49904a)) {
            return false;
        }
        this.f49905b = this.f49922A.m52079a();
        this.f49904a = 0.0f;
        return true;
    }

    /* JADX INFO: renamed from: s */
    public void m52073s(float f10) {
        if (m52032g()) {
            this.f49923B = f10;
            return;
        }
        if (this.f49922A == null) {
            this.f49922A = new C13655f(f10);
        }
        this.f49922A.m52083e(f10);
        mo52040p();
    }

    /* JADX INFO: renamed from: t */
    public boolean m52074t() {
        return this.f49922A.f49926b > 0.0d;
    }

    /* JADX INFO: renamed from: u */
    public boolean m52075u(float f10, float f11) {
        return this.f49922A.m52081c(f10, f11);
    }

    /* JADX INFO: renamed from: v */
    public final void m52076v() {
        C13655f c13655f = this.f49922A;
        if (c13655f == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dM52079a = c13655f.m52079a();
        if (dM52079a > this.f49910g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dM52079a < this.f49911h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    /* JADX INFO: renamed from: w */
    public C13654e m52077w(C13655f c13655f) {
        this.f49922A = c13655f;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public void m52078x() {
        if (!m52074t()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f49909f) {
            this.f49924C = true;
        }
    }

    public <K> C13654e(K k10, AbstractC13652c<K> abstractC13652c) {
        super(k10, abstractC13652c);
        this.f49922A = null;
        this.f49923B = Float.MAX_VALUE;
        this.f49924C = false;
    }
}
