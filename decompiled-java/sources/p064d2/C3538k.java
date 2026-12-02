package p064d2;

import java.util.Iterator;
import p038c2.C1442a;
import p038c2.C1446e;

/* JADX INFO: renamed from: d2.k */
/* JADX INFO: loaded from: classes.dex */
public class C3538k extends AbstractC3543p {
    public C3538k(C1446e c1446e) {
        super(c1446e);
    }

    /* JADX INFO: renamed from: q */
    private void m18731q(C3533f c3533f) {
        this.f15297h.f15248k.add(c3533f);
        c3533f.f15249l.add(this.f15297h);
    }

    @Override // p064d2.AbstractC3543p, p064d2.InterfaceC3531d
    /* JADX INFO: renamed from: a */
    public void mo18690a(InterfaceC3531d interfaceC3531d) {
        C1442a c1442a = (C1442a) this.f15291b;
        int iM7730w1 = c1442a.m7730w1();
        Iterator<C3533f> it = this.f15297h.f15249l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = it.next().f15244g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iM7730w1 == 0 || iM7730w1 == 2) {
            this.f15297h.mo18715d(i11 + c1442a.m7731x1());
        } else {
            this.f15297h.mo18715d(i10 + c1442a.m7731x1());
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: d */
    public void mo18691d() {
        C1446e c1446e = this.f15291b;
        if (c1446e instanceof C1442a) {
            this.f15297h.f15239b = true;
            C1442a c1442a = (C1442a) c1446e;
            int iM7730w1 = c1442a.m7730w1();
            boolean zM7729v1 = c1442a.m7729v1();
            int i10 = 0;
            if (iM7730w1 == 0) {
                this.f15297h.f15242e = C3533f.a.LEFT;
                while (i10 < c1442a.f6169M0) {
                    C1446e c1446e2 = c1442a.f6168L0[i10];
                    if (zM7729v1 || c1446e2.m7803V() != 8) {
                        C3533f c3533f = c1446e2.f6036e.f15297h;
                        c3533f.f15248k.add(this.f15297h);
                        this.f15297h.f15249l.add(c3533f);
                    }
                    i10++;
                }
                m18731q(this.f15291b.f6036e.f15297h);
                m18731q(this.f15291b.f6036e.f15298i);
                return;
            }
            if (iM7730w1 == 1) {
                this.f15297h.f15242e = C3533f.a.RIGHT;
                while (i10 < c1442a.f6169M0) {
                    C1446e c1446e3 = c1442a.f6168L0[i10];
                    if (zM7729v1 || c1446e3.m7803V() != 8) {
                        C3533f c3533f2 = c1446e3.f6036e.f15298i;
                        c3533f2.f15248k.add(this.f15297h);
                        this.f15297h.f15249l.add(c3533f2);
                    }
                    i10++;
                }
                m18731q(this.f15291b.f6036e.f15297h);
                m18731q(this.f15291b.f6036e.f15298i);
                return;
            }
            if (iM7730w1 == 2) {
                this.f15297h.f15242e = C3533f.a.TOP;
                while (i10 < c1442a.f6169M0) {
                    C1446e c1446e4 = c1442a.f6168L0[i10];
                    if (zM7729v1 || c1446e4.m7803V() != 8) {
                        C3533f c3533f3 = c1446e4.f6038f.f15297h;
                        c3533f3.f15248k.add(this.f15297h);
                        this.f15297h.f15249l.add(c3533f3);
                    }
                    i10++;
                }
                m18731q(this.f15291b.f6038f.f15297h);
                m18731q(this.f15291b.f6038f.f15298i);
                return;
            }
            if (iM7730w1 != 3) {
                return;
            }
            this.f15297h.f15242e = C3533f.a.BOTTOM;
            while (i10 < c1442a.f6169M0) {
                C1446e c1446e5 = c1442a.f6168L0[i10];
                if (zM7729v1 || c1446e5.m7803V() != 8) {
                    C3533f c3533f4 = c1446e5.f6038f.f15298i;
                    c3533f4.f15248k.add(this.f15297h);
                    this.f15297h.f15249l.add(c3533f4);
                }
                i10++;
            }
            m18731q(this.f15291b.f6038f.f15297h);
            m18731q(this.f15291b.f6038f.f15298i);
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: e */
    public void mo18692e() {
        C1446e c1446e = this.f15291b;
        if (c1446e instanceof C1442a) {
            int iM7730w1 = ((C1442a) c1446e).m7730w1();
            if (iM7730w1 == 0 || iM7730w1 == 1) {
                this.f15291b.m7848n1(this.f15297h.f15244g);
            } else {
                this.f15291b.m7850o1(this.f15297h.f15244g);
            }
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: f */
    public void mo18693f() {
        this.f15292c = null;
        this.f15297h.m18714c();
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: m */
    public boolean mo18695m() {
        return false;
    }
}
