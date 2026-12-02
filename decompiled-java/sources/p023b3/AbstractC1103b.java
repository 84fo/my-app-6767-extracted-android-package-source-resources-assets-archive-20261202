package p023b3;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.graphics.Insets;

/* JADX INFO: renamed from: b3.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1103b {

    /* JADX INFO: renamed from: l */
    public static final Interpolator f4580l = new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: m */
    public static final Interpolator f4581m = new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: n */
    public static final Interpolator f4582n = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: o */
    public static final Interpolator f4583o = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: a */
    public final int f4584a;

    /* JADX INFO: renamed from: b */
    public final a f4585b = new a();

    /* JADX INFO: renamed from: c */
    public Insets f4586c;

    /* JADX INFO: renamed from: d */
    public Insets f4587d;

    /* JADX INFO: renamed from: e */
    public float f4588e;

    /* JADX INFO: renamed from: f */
    public float f4589f;

    /* JADX INFO: renamed from: g */
    public float f4590g;

    /* JADX INFO: renamed from: h */
    public float f4591h;

    /* JADX INFO: renamed from: i */
    public Object f4592i;

    /* JADX INFO: renamed from: j */
    public ValueAnimator f4593j;

    /* JADX INFO: renamed from: k */
    public ValueAnimator f4594k;

    /* JADX INFO: renamed from: b3.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f4595a = -1;

        /* JADX INFO: renamed from: b */
        public int f4596b = -1;

        /* JADX INFO: renamed from: c */
        public Insets f4597c = Insets.NONE;

        /* JADX INFO: renamed from: d */
        public boolean f4598d = false;

        /* JADX INFO: renamed from: e */
        public Drawable f4599e = null;

        /* JADX INFO: renamed from: f */
        public float f4600f = 0.0f;

        /* JADX INFO: renamed from: g */
        public float f4601g = 0.0f;

        /* JADX INFO: renamed from: h */
        public float f4602h = 1.0f;

        /* JADX INFO: renamed from: i */
        public InterfaceC13996a f4603i;

        /* JADX INFO: renamed from: b3.b$a$a, reason: collision with other inner class name */
        public interface InterfaceC13996a {
            /* JADX INFO: renamed from: a */
            default void mo6248a(int i10) {
            }

            /* JADX INFO: renamed from: b */
            default void mo6249b(boolean z10) {
            }

            /* JADX INFO: renamed from: c */
            default void mo6250c(Insets insets) {
            }

            /* JADX INFO: renamed from: d */
            default void mo6251d(float f10) {
            }

            /* JADX INFO: renamed from: e */
            default void mo6252e(int i10) {
            }

            /* JADX INFO: renamed from: f */
            default void mo6253f(float f10) {
            }

            /* JADX INFO: renamed from: g */
            default void mo6254g(float f10) {
            }

            /* JADX INFO: renamed from: h */
            default void mo6255h(Drawable drawable) {
            }
        }

        /* JADX INFO: renamed from: A */
        public final void m6231A(int i10) {
            if (this.f4595a != i10) {
                this.f4595a = i10;
                InterfaceC13996a interfaceC13996a = this.f4603i;
                if (interfaceC13996a != null) {
                    interfaceC13996a.mo6252e(i10);
                }
            }
        }

        /* JADX INFO: renamed from: k */
        public float m6232k() {
            return this.f4602h;
        }

        /* JADX INFO: renamed from: l */
        public Drawable m6233l() {
            return this.f4599e;
        }

        /* JADX INFO: renamed from: m */
        public int m6234m() {
            return this.f4596b;
        }

        /* JADX INFO: renamed from: n */
        public Insets m6235n() {
            return this.f4597c;
        }

        /* JADX INFO: renamed from: o */
        public float m6236o() {
            return this.f4600f;
        }

        /* JADX INFO: renamed from: p */
        public float m6237p() {
            return this.f4601g;
        }

        /* JADX INFO: renamed from: q */
        public int m6238q() {
            return this.f4595a;
        }

        /* JADX INFO: renamed from: r */
        public boolean m6239r() {
            return this.f4598d;
        }

        /* JADX INFO: renamed from: s */
        public final void m6240s(float f10) {
            if (this.f4602h != f10) {
                this.f4602h = f10;
                InterfaceC13996a interfaceC13996a = this.f4603i;
                if (interfaceC13996a != null) {
                    interfaceC13996a.mo6251d(f10);
                }
            }
        }

        /* JADX INFO: renamed from: t */
        public void m6241t(InterfaceC13996a interfaceC13996a) {
            if (this.f4603i != null && interfaceC13996a != null) {
                throw new IllegalStateException("Trying to overwrite the existing callback. Did you send one protection to multiple ProtectionLayouts?");
            }
            this.f4603i = interfaceC13996a;
        }

        /* JADX INFO: renamed from: u */
        public final void m6242u(Drawable drawable) {
            this.f4599e = drawable;
            InterfaceC13996a interfaceC13996a = this.f4603i;
            if (interfaceC13996a != null) {
                interfaceC13996a.mo6255h(drawable);
            }
        }

        /* JADX INFO: renamed from: v */
        public final void m6243v(int i10) {
            if (this.f4596b != i10) {
                this.f4596b = i10;
                InterfaceC13996a interfaceC13996a = this.f4603i;
                if (interfaceC13996a != null) {
                    interfaceC13996a.mo6248a(i10);
                }
            }
        }

        /* JADX INFO: renamed from: w */
        public final void m6244w(Insets insets) {
            if (this.f4597c.equals(insets)) {
                return;
            }
            this.f4597c = insets;
            InterfaceC13996a interfaceC13996a = this.f4603i;
            if (interfaceC13996a != null) {
                interfaceC13996a.mo6250c(insets);
            }
        }

        /* JADX INFO: renamed from: x */
        public final void m6245x(float f10) {
            if (this.f4600f != f10) {
                this.f4600f = f10;
                InterfaceC13996a interfaceC13996a = this.f4603i;
                if (interfaceC13996a != null) {
                    interfaceC13996a.mo6253f(f10);
                }
            }
        }

        /* JADX INFO: renamed from: y */
        public final void m6246y(float f10) {
            if (this.f4601g != f10) {
                this.f4601g = f10;
                InterfaceC13996a interfaceC13996a = this.f4603i;
                if (interfaceC13996a != null) {
                    interfaceC13996a.mo6254g(f10);
                }
            }
        }

        /* JADX INFO: renamed from: z */
        public final void m6247z(boolean z10) {
            if (this.f4598d != z10) {
                this.f4598d = z10;
                InterfaceC13996a interfaceC13996a = this.f4603i;
                if (interfaceC13996a != null) {
                    interfaceC13996a.mo6249b(z10);
                }
            }
        }
    }

    public AbstractC1103b(int i10) {
        Insets insets = Insets.NONE;
        this.f4586c = insets;
        this.f4587d = insets;
        this.f4588e = 1.0f;
        this.f4589f = 1.0f;
        this.f4590g = 1.0f;
        this.f4591h = 1.0f;
        this.f4592i = null;
        this.f4593j = null;
        this.f4594k = null;
        if (i10 == 1 || i10 == 2 || i10 == 4 || i10 == 8) {
            this.f4584a = i10;
            return;
        }
        throw new IllegalArgumentException("Unexpected side: " + i10);
    }

    /* JADX INFO: renamed from: a */
    public void mo6204a(int i10) {
    }

    /* JADX INFO: renamed from: b */
    public Insets m6208b(Insets insets, Insets insets2, Insets insets3) {
        this.f4586c = insets;
        this.f4587d = insets2;
        this.f4585b.m6244w(insets3);
        return m6220o();
    }

    /* JADX INFO: renamed from: c */
    public a m6209c() {
        return this.f4585b;
    }

    /* JADX INFO: renamed from: d */
    public Object m6210d() {
        return this.f4592i;
    }

    /* JADX INFO: renamed from: e */
    public int m6211e() {
        return this.f4584a;
    }

    /* JADX INFO: renamed from: f */
    public int m6212f(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo6205g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public void m6213h(Object obj) {
        this.f4592i = obj;
    }

    /* JADX INFO: renamed from: i */
    public void m6214i(Drawable drawable) {
        this.f4585b.m6242u(drawable);
    }

    /* JADX INFO: renamed from: j */
    public void m6215j(float f10) {
        this.f4588e = f10;
        m6218m();
    }

    /* JADX INFO: renamed from: k */
    public void m6216k(float f10) {
        this.f4590g = f10;
        m6219n();
    }

    /* JADX INFO: renamed from: l */
    public void m6217l(boolean z10) {
        this.f4585b.m6247z(z10);
    }

    /* JADX INFO: renamed from: m */
    public final void m6218m() {
        this.f4585b.m6240s(this.f4588e * this.f4589f);
    }

    /* JADX INFO: renamed from: n */
    public final void m6219n() {
        float f10 = this.f4591h * this.f4590g;
        int i10 = this.f4584a;
        if (i10 == 1) {
            a aVar = this.f4585b;
            aVar.m6245x((-(1.0f - f10)) * aVar.f4595a);
            return;
        }
        if (i10 == 2) {
            a aVar2 = this.f4585b;
            aVar2.m6246y((-(1.0f - f10)) * aVar2.f4596b);
        } else if (i10 == 4) {
            a aVar3 = this.f4585b;
            aVar3.m6245x((1.0f - f10) * aVar3.f4595a);
        } else {
            if (i10 != 8) {
                return;
            }
            a aVar4 = this.f4585b;
            aVar4.m6246y((1.0f - f10) * aVar4.f4596b);
        }
    }

    /* JADX INFO: renamed from: o */
    public Insets m6220o() {
        int i10;
        Insets insetsM1907of = Insets.NONE;
        int i11 = this.f4584a;
        if (i11 == 1) {
            i10 = this.f4586c.left;
            this.f4585b.m6231A(m6212f(this.f4587d.left));
            if (mo6205g()) {
                insetsM1907of = Insets.m1907of(m6212f(i10), 0, 0, 0);
            }
        } else if (i11 == 2) {
            i10 = this.f4586c.top;
            this.f4585b.m6243v(m6212f(this.f4587d.top));
            if (mo6205g()) {
                insetsM1907of = Insets.m1907of(0, m6212f(i10), 0, 0);
            }
        } else if (i11 == 4) {
            i10 = this.f4586c.right;
            this.f4585b.m6231A(m6212f(this.f4587d.right));
            if (mo6205g()) {
                insetsM1907of = Insets.m1907of(0, 0, m6212f(i10), 0);
            }
        } else if (i11 != 8) {
            i10 = 0;
        } else {
            i10 = this.f4586c.bottom;
            this.f4585b.m6243v(m6212f(this.f4587d.bottom));
            if (mo6205g()) {
                insetsM1907of = Insets.m1907of(0, 0, 0, m6212f(i10));
            }
        }
        m6217l(i10 > 0);
        m6215j(i10 > 0 ? 1.0f : 0.0f);
        m6216k(i10 > 0 ? 1.0f : 0.0f);
        return insetsM1907of;
    }
}
