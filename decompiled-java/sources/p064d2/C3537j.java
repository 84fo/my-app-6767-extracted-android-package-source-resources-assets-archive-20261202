package p064d2;

import p038c2.C1446e;
import p038c2.C1449h;

/* JADX INFO: renamed from: d2.j */
/* JADX INFO: loaded from: classes.dex */
public class C3537j extends AbstractC3543p {
    public C3537j(C1446e c1446e) {
        super(c1446e);
        c1446e.f6036e.mo18693f();
        c1446e.f6038f.mo18693f();
        this.f15295f = ((C1449h) c1446e).m7971t1();
    }

    @Override // p064d2.AbstractC3543p, p064d2.InterfaceC3531d
    /* JADX INFO: renamed from: a */
    public void mo18690a(InterfaceC3531d interfaceC3531d) {
        C3533f c3533f = this.f15297h;
        if (c3533f.f15240c && !c3533f.f15247j) {
            this.f15297h.mo18715d((int) ((c3533f.f15249l.get(0).f15244g * ((C1449h) this.f15291b).m7974w1()) + 0.5f));
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: d */
    public void mo18691d() {
        C1449h c1449h = (C1449h) this.f15291b;
        int iM7972u1 = c1449h.m7972u1();
        int iM7973v1 = c1449h.m7973v1();
        c1449h.m7974w1();
        if (c1449h.m7971t1() == 1) {
            if (iM7972u1 != -1) {
                this.f15297h.f15249l.add(this.f15291b.f6029a0.f6036e.f15297h);
                this.f15291b.f6029a0.f6036e.f15297h.f15248k.add(this.f15297h);
                this.f15297h.f15243f = iM7972u1;
            } else if (iM7973v1 != -1) {
                this.f15297h.f15249l.add(this.f15291b.f6029a0.f6036e.f15298i);
                this.f15291b.f6029a0.f6036e.f15298i.f15248k.add(this.f15297h);
                this.f15297h.f15243f = -iM7973v1;
            } else {
                C3533f c3533f = this.f15297h;
                c3533f.f15239b = true;
                c3533f.f15249l.add(this.f15291b.f6029a0.f6036e.f15298i);
                this.f15291b.f6029a0.f6036e.f15298i.f15248k.add(this.f15297h);
            }
            m18730q(this.f15291b.f6036e.f15297h);
            m18730q(this.f15291b.f6036e.f15298i);
            return;
        }
        if (iM7972u1 != -1) {
            this.f15297h.f15249l.add(this.f15291b.f6029a0.f6038f.f15297h);
            this.f15291b.f6029a0.f6038f.f15297h.f15248k.add(this.f15297h);
            this.f15297h.f15243f = iM7972u1;
        } else if (iM7973v1 != -1) {
            this.f15297h.f15249l.add(this.f15291b.f6029a0.f6038f.f15298i);
            this.f15291b.f6029a0.f6038f.f15298i.f15248k.add(this.f15297h);
            this.f15297h.f15243f = -iM7973v1;
        } else {
            C3533f c3533f2 = this.f15297h;
            c3533f2.f15239b = true;
            c3533f2.f15249l.add(this.f15291b.f6029a0.f6038f.f15298i);
            this.f15291b.f6029a0.f6038f.f15298i.f15248k.add(this.f15297h);
        }
        m18730q(this.f15291b.f6038f.f15297h);
        m18730q(this.f15291b.f6038f.f15298i);
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: e */
    public void mo18692e() {
        if (((C1449h) this.f15291b).m7971t1() == 1) {
            this.f15291b.m7848n1(this.f15297h.f15244g);
        } else {
            this.f15291b.m7850o1(this.f15297h.f15244g);
        }
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: f */
    public void mo18693f() {
        this.f15297h.m18714c();
    }

    @Override // p064d2.AbstractC3543p
    /* JADX INFO: renamed from: m */
    public boolean mo18695m() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final void m18730q(C3533f c3533f) {
        this.f15297h.f15248k.add(c3533f);
        c3533f.f15249l.add(this.f15297h);
    }
}
