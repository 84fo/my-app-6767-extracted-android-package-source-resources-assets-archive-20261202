package p064d2;

import p038c2.C1445d;
import p038c2.C1446e;

/* JADX INFO: renamed from: d2.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3543p implements InterfaceC3531d {

    /* JADX INFO: renamed from: a */
    public int f15290a;

    /* JADX INFO: renamed from: b */
    public C1446e f15291b;

    /* JADX INFO: renamed from: c */
    public C3540m f15292c;

    /* JADX INFO: renamed from: d */
    public C1446e.b f15293d;

    /* JADX INFO: renamed from: e */
    public C3534g f15294e = new C3534g(this);

    /* JADX INFO: renamed from: f */
    public int f15295f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f15296g = false;

    /* JADX INFO: renamed from: h */
    public C3533f f15297h = new C3533f(this);

    /* JADX INFO: renamed from: i */
    public C3533f f15298i = new C3533f(this);

    /* JADX INFO: renamed from: j */
    public b f15299j = b.NONE;

    /* JADX INFO: renamed from: d2.p$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15300a;

        static {
            int[] iArr = new int[C1445d.a.values().length];
            f15300a = iArr;
            try {
                iArr[C1445d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15300a[C1445d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15300a[C1445d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15300a[C1445d.a.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15300a[C1445d.a.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: d2.p$b */
    public enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public AbstractC3543p(C1446e c1446e) {
        this.f15291b = c1446e;
    }

    @Override // p064d2.InterfaceC3531d
    /* JADX INFO: renamed from: a */
    public void mo18690a(InterfaceC3531d interfaceC3531d) {
    }

    /* JADX INFO: renamed from: b */
    public final void m18749b(C3533f c3533f, C3533f c3533f2, int i10) {
        c3533f.f15249l.add(c3533f2);
        c3533f.f15243f = i10;
        c3533f2.f15248k.add(c3533f);
    }

    /* JADX INFO: renamed from: c */
    public final void m18750c(C3533f c3533f, C3533f c3533f2, int i10, C3534g c3534g) {
        c3533f.f15249l.add(c3533f2);
        c3533f.f15249l.add(this.f15294e);
        c3533f.f15245h = i10;
        c3533f.f15246i = c3534g;
        c3533f2.f15248k.add(c3533f);
        c3534g.f15248k.add(c3533f);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo18691d();

    /* JADX INFO: renamed from: e */
    public abstract void mo18692e();

    /* JADX INFO: renamed from: f */
    public abstract void mo18693f();

    /* JADX INFO: renamed from: g */
    public final int m18751g(int i10, int i11) {
        if (i11 == 0) {
            C1446e c1446e = this.f15291b;
            int i12 = c1446e.f5992A;
            int iMax = Math.max(c1446e.f6078z, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            C1446e c1446e2 = this.f15291b;
            int i13 = c1446e2.f5998D;
            int iMax2 = Math.max(c1446e2.f5996C, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: h */
    public final C3533f m18752h(C1445d c1445d) {
        C1445d c1445d2 = c1445d.f5977f;
        if (c1445d2 == null) {
            return null;
        }
        C1446e c1446e = c1445d2.f5975d;
        int i10 = a.f15300a[c1445d2.f5976e.ordinal()];
        if (i10 == 1) {
            return c1446e.f6036e.f15297h;
        }
        if (i10 == 2) {
            return c1446e.f6036e.f15298i;
        }
        if (i10 == 3) {
            return c1446e.f6038f.f15297h;
        }
        if (i10 == 4) {
            return c1446e.f6038f.f15273k;
        }
        if (i10 != 5) {
            return null;
        }
        return c1446e.f6038f.f15298i;
    }

    /* JADX INFO: renamed from: i */
    public final C3533f m18753i(C1445d c1445d, int i10) {
        C1445d c1445d2 = c1445d.f5977f;
        if (c1445d2 == null) {
            return null;
        }
        C1446e c1446e = c1445d2.f5975d;
        AbstractC3543p abstractC3543p = i10 == 0 ? c1446e.f6036e : c1446e.f6038f;
        int i11 = a.f15300a[c1445d2.f5976e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return abstractC3543p.f15298i;
        }
        return abstractC3543p.f15297h;
    }

    /* JADX INFO: renamed from: j */
    public long mo18694j() {
        C3534g c3534g = this.f15294e;
        if (c3534g.f15247j) {
            return c3534g.f15244g;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public boolean m18754k() {
        return this.f15296g;
    }

    /* JADX INFO: renamed from: l */
    public final void m18755l(int i10, int i11) {
        int i12 = this.f15290a;
        if (i12 == 0) {
            this.f15294e.mo18715d(m18751g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f15294e.mo18715d(Math.min(m18751g(this.f15294e.f15259m, i10), i11));
            return;
        }
        if (i12 == 2) {
            C1446e c1446eM7781K = this.f15291b.m7781K();
            if (c1446eM7781K != null) {
                C3534g c3534g = (i10 == 0 ? c1446eM7781K.f6036e : c1446eM7781K.f6038f).f15294e;
                if (c3534g.f15247j) {
                    this.f15294e.mo18715d(m18751g((int) ((c3534g.f15244g * (i10 == 0 ? this.f15291b.f5994B : this.f15291b.f6000E)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        C1446e c1446e = this.f15291b;
        AbstractC3543p abstractC3543p = c1446e.f6036e;
        C1446e.b bVar = abstractC3543p.f15293d;
        C1446e.b bVar2 = C1446e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && abstractC3543p.f15290a == 3) {
            C3541n c3541n = c1446e.f6038f;
            if (c3541n.f15293d == bVar2 && c3541n.f15290a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            abstractC3543p = c1446e.f6038f;
        }
        if (abstractC3543p.f15294e.f15247j) {
            float fM7866v = c1446e.m7866v();
            this.f15294e.mo18715d(i10 == 1 ? (int) ((abstractC3543p.f15294e.f15244g / fM7866v) + 0.5f) : (int) ((fM7866v * abstractC3543p.f15294e.f15244g) + 0.5f));
        }
    }

    /* JADX INFO: renamed from: m */
    public abstract boolean mo18695m();

    /* JADX INFO: renamed from: n */
    public void m18756n(InterfaceC3531d interfaceC3531d, C1445d c1445d, C1445d c1445d2, int i10) {
        C3533f c3533fM18752h = m18752h(c1445d);
        C3533f c3533fM18752h2 = m18752h(c1445d2);
        if (c3533fM18752h.f15247j && c3533fM18752h2.f15247j) {
            int iM7744f = c3533fM18752h.f15244g + c1445d.m7744f();
            int iM7744f2 = c3533fM18752h2.f15244g - c1445d2.m7744f();
            int i11 = iM7744f2 - iM7744f;
            if (!this.f15294e.f15247j && this.f15293d == C1446e.b.MATCH_CONSTRAINT) {
                m18755l(i10, i11);
            }
            C3534g c3534g = this.f15294e;
            if (c3534g.f15247j) {
                if (c3534g.f15244g == i11) {
                    this.f15297h.mo18715d(iM7744f);
                    this.f15298i.mo18715d(iM7744f2);
                    return;
                }
                float fM7872y = i10 == 0 ? this.f15291b.m7872y() : this.f15291b.m7795R();
                if (c3533fM18752h == c3533fM18752h2) {
                    iM7744f = c3533fM18752h.f15244g;
                    iM7744f2 = c3533fM18752h2.f15244g;
                    fM7872y = 0.5f;
                }
                this.f15297h.mo18715d((int) (iM7744f + 0.5f + (((iM7744f2 - iM7744f) - this.f15294e.f15244g) * fM7872y)));
                this.f15298i.mo18715d(this.f15297h.f15244g + this.f15294e.f15244g);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m18757o(InterfaceC3531d interfaceC3531d) {
    }

    /* JADX INFO: renamed from: p */
    public void m18758p(InterfaceC3531d interfaceC3531d) {
    }
}
