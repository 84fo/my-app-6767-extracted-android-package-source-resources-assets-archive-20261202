package p064d2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: d2.f */
/* JADX INFO: loaded from: classes.dex */
public class C3533f implements InterfaceC3531d {

    /* JADX INFO: renamed from: d */
    public AbstractC3543p f15241d;

    /* JADX INFO: renamed from: f */
    public int f15243f;

    /* JADX INFO: renamed from: g */
    public int f15244g;

    /* JADX INFO: renamed from: a */
    public InterfaceC3531d f15238a = null;

    /* JADX INFO: renamed from: b */
    public boolean f15239b = false;

    /* JADX INFO: renamed from: c */
    public boolean f15240c = false;

    /* JADX INFO: renamed from: e */
    public a f15242e = a.UNKNOWN;

    /* JADX INFO: renamed from: h */
    public int f15245h = 1;

    /* JADX INFO: renamed from: i */
    public C3534g f15246i = null;

    /* JADX INFO: renamed from: j */
    public boolean f15247j = false;

    /* JADX INFO: renamed from: k */
    public List<InterfaceC3531d> f15248k = new ArrayList();

    /* JADX INFO: renamed from: l */
    public List<C3533f> f15249l = new ArrayList();

    /* JADX INFO: renamed from: d2.f$a */
    public enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public C3533f(AbstractC3543p abstractC3543p) {
        this.f15241d = abstractC3543p;
    }

    @Override // p064d2.InterfaceC3531d
    /* JADX INFO: renamed from: a */
    public void mo18690a(InterfaceC3531d interfaceC3531d) {
        Iterator<C3533f> it = this.f15249l.iterator();
        while (it.hasNext()) {
            if (!it.next().f15247j) {
                return;
            }
        }
        this.f15240c = true;
        InterfaceC3531d interfaceC3531d2 = this.f15238a;
        if (interfaceC3531d2 != null) {
            interfaceC3531d2.mo18690a(this);
        }
        if (this.f15239b) {
            this.f15241d.mo18690a(this);
            return;
        }
        C3533f c3533f = null;
        int i10 = 0;
        for (C3533f c3533f2 : this.f15249l) {
            if (!(c3533f2 instanceof C3534g)) {
                i10++;
                c3533f = c3533f2;
            }
        }
        if (c3533f != null && i10 == 1 && c3533f.f15247j) {
            C3534g c3534g = this.f15246i;
            if (c3534g != null) {
                if (!c3534g.f15247j) {
                    return;
                } else {
                    this.f15243f = this.f15245h * c3534g.f15244g;
                }
            }
            mo18715d(c3533f.f15244g + this.f15243f);
        }
        InterfaceC3531d interfaceC3531d3 = this.f15238a;
        if (interfaceC3531d3 != null) {
            interfaceC3531d3.mo18690a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18713b(InterfaceC3531d interfaceC3531d) {
        this.f15248k.add(interfaceC3531d);
        if (this.f15247j) {
            interfaceC3531d.mo18690a(interfaceC3531d);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m18714c() {
        this.f15249l.clear();
        this.f15248k.clear();
        this.f15247j = false;
        this.f15244g = 0;
        this.f15240c = false;
        this.f15239b = false;
    }

    /* JADX INFO: renamed from: d */
    public void mo18715d(int i10) {
        if (this.f15247j) {
            return;
        }
        this.f15247j = true;
        this.f15244g = i10;
        for (InterfaceC3531d interfaceC3531d : this.f15248k) {
            interfaceC3531d.mo18690a(interfaceC3531d);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f15241d.f15291b.m7862t());
        sb2.append(":");
        sb2.append(this.f15242e);
        sb2.append("(");
        sb2.append(this.f15247j ? Integer.valueOf(this.f15244g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f15249l.size());
        sb2.append(":d=");
        sb2.append(this.f15248k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
