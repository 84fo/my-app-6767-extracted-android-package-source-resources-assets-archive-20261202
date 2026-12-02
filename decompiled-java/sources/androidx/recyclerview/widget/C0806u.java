package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import p519w1.C12402g;
import p519w1.C12405j;
import p549x2.C12776e;
import p549x2.InterfaceC12775d;

/* JADX INFO: renamed from: androidx.recyclerview.widget.u */
/* JADX INFO: loaded from: classes.dex */
public class C0806u {

    /* JADX INFO: renamed from: a */
    public final C12405j<RecyclerView.AbstractC0760g0, a> f3683a = new C12405j<>();

    /* JADX INFO: renamed from: b */
    public final C12402g<RecyclerView.AbstractC0760g0> f3684b = new C12402g<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.u$a */
    public static class a {

        /* JADX INFO: renamed from: d */
        public static InterfaceC12775d<a> f3685d = new C12776e(20);

        /* JADX INFO: renamed from: a */
        public int f3686a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC0767n.c f3687b;

        /* JADX INFO: renamed from: c */
        public RecyclerView.AbstractC0767n.c f3688c;

        /* JADX INFO: renamed from: a */
        public static void m4829a() {
            while (f3685d.mo48579b() != null) {
            }
        }

        /* JADX INFO: renamed from: b */
        public static a m4830b() {
            a aVarMo48579b = f3685d.mo48579b();
            return aVarMo48579b == null ? new a() : aVarMo48579b;
        }

        /* JADX INFO: renamed from: c */
        public static void m4831c(a aVar) {
            aVar.f3686a = 0;
            aVar.f3687b = null;
            aVar.f3688c = null;
            f3685d.mo48578a(aVar);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.u$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo4141a(RecyclerView.AbstractC0760g0 abstractC0760g0, RecyclerView.AbstractC0767n.c cVar, RecyclerView.AbstractC0767n.c cVar2);

        /* JADX INFO: renamed from: b */
        void mo4142b(RecyclerView.AbstractC0760g0 abstractC0760g0);

        /* JADX INFO: renamed from: c */
        void mo4143c(RecyclerView.AbstractC0760g0 abstractC0760g0, @NonNull RecyclerView.AbstractC0767n.c cVar, RecyclerView.AbstractC0767n.c cVar2);

        /* JADX INFO: renamed from: d */
        void mo4144d(RecyclerView.AbstractC0760g0 abstractC0760g0, @NonNull RecyclerView.AbstractC0767n.c cVar, @NonNull RecyclerView.AbstractC0767n.c cVar2);
    }

    /* JADX INFO: renamed from: a */
    public void m4812a(RecyclerView.AbstractC0760g0 abstractC0760g0, RecyclerView.AbstractC0767n.c cVar) {
        a aVarM4830b = this.f3683a.get(abstractC0760g0);
        if (aVarM4830b == null) {
            aVarM4830b = a.m4830b();
            this.f3683a.put(abstractC0760g0, aVarM4830b);
        }
        aVarM4830b.f3686a |= 2;
        aVarM4830b.f3687b = cVar;
    }

    /* JADX INFO: renamed from: b */
    public void m4813b(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        a aVarM4830b = this.f3683a.get(abstractC0760g0);
        if (aVarM4830b == null) {
            aVarM4830b = a.m4830b();
            this.f3683a.put(abstractC0760g0, aVarM4830b);
        }
        aVarM4830b.f3686a |= 1;
    }

    /* JADX INFO: renamed from: c */
    public void m4814c(long j10, RecyclerView.AbstractC0760g0 abstractC0760g0) {
        this.f3684b.m47884k(j10, abstractC0760g0);
    }

    /* JADX INFO: renamed from: d */
    public void m4815d(RecyclerView.AbstractC0760g0 abstractC0760g0, RecyclerView.AbstractC0767n.c cVar) {
        a aVarM4830b = this.f3683a.get(abstractC0760g0);
        if (aVarM4830b == null) {
            aVarM4830b = a.m4830b();
            this.f3683a.put(abstractC0760g0, aVarM4830b);
        }
        aVarM4830b.f3688c = cVar;
        aVarM4830b.f3686a |= 8;
    }

    /* JADX INFO: renamed from: e */
    public void m4816e(RecyclerView.AbstractC0760g0 abstractC0760g0, RecyclerView.AbstractC0767n.c cVar) {
        a aVarM4830b = this.f3683a.get(abstractC0760g0);
        if (aVarM4830b == null) {
            aVarM4830b = a.m4830b();
            this.f3683a.put(abstractC0760g0, aVarM4830b);
        }
        aVarM4830b.f3687b = cVar;
        aVarM4830b.f3686a |= 4;
    }

    /* JADX INFO: renamed from: f */
    public void m4817f() {
        this.f3683a.clear();
        this.f3684b.m47878a();
    }

    /* JADX INFO: renamed from: g */
    public RecyclerView.AbstractC0760g0 m4818g(long j10) {
        return this.f3684b.m47881e(j10);
    }

    /* JADX INFO: renamed from: h */
    public boolean m4819h(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        a aVar = this.f3683a.get(abstractC0760g0);
        return (aVar == null || (aVar.f3686a & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public boolean m4820i(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        a aVar = this.f3683a.get(abstractC0760g0);
        return (aVar == null || (aVar.f3686a & 4) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public void m4821j() {
        a.m4829a();
    }

    /* JADX INFO: renamed from: k */
    public void m4822k(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        m4827p(abstractC0760g0);
    }

    /* JADX INFO: renamed from: l */
    public final RecyclerView.AbstractC0767n.c m4823l(RecyclerView.AbstractC0760g0 abstractC0760g0, int i10) {
        a aVarM47908j;
        RecyclerView.AbstractC0767n.c cVar;
        int iM47902d = this.f3683a.m47902d(abstractC0760g0);
        if (iM47902d >= 0 && (aVarM47908j = this.f3683a.m47908j(iM47902d)) != null) {
            int i11 = aVarM47908j.f3686a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVarM47908j.f3686a = i12;
                if (i10 == 4) {
                    cVar = aVarM47908j.f3687b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarM47908j.f3688c;
                }
                if ((i12 & 12) == 0) {
                    this.f3683a.m47906h(iM47902d);
                    a.m4831c(aVarM47908j);
                }
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public RecyclerView.AbstractC0767n.c m4824m(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        return m4823l(abstractC0760g0, 8);
    }

    /* JADX INFO: renamed from: n */
    public RecyclerView.AbstractC0767n.c m4825n(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        return m4823l(abstractC0760g0, 4);
    }

    /* JADX INFO: renamed from: o */
    public void m4826o(b bVar) {
        for (int size = this.f3683a.getSize() - 1; size >= 0; size--) {
            RecyclerView.AbstractC0760g0 abstractC0760g0M47904f = this.f3683a.m47904f(size);
            a aVarM47906h = this.f3683a.m47906h(size);
            int i10 = aVarM47906h.f3686a;
            if ((i10 & 3) == 3) {
                bVar.mo4142b(abstractC0760g0M47904f);
            } else if ((i10 & 1) != 0) {
                RecyclerView.AbstractC0767n.c cVar = aVarM47906h.f3687b;
                if (cVar == null) {
                    bVar.mo4142b(abstractC0760g0M47904f);
                } else {
                    bVar.mo4143c(abstractC0760g0M47904f, cVar, aVarM47906h.f3688c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.mo4141a(abstractC0760g0M47904f, aVarM47906h.f3687b, aVarM47906h.f3688c);
            } else if ((i10 & 12) == 12) {
                bVar.mo4144d(abstractC0760g0M47904f, aVarM47906h.f3687b, aVarM47906h.f3688c);
            } else if ((i10 & 4) != 0) {
                bVar.mo4143c(abstractC0760g0M47904f, aVarM47906h.f3687b, null);
            } else if ((i10 & 8) != 0) {
                bVar.mo4141a(abstractC0760g0M47904f, aVarM47906h.f3687b, aVarM47906h.f3688c);
            }
            a.m4831c(aVarM47906h);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m4827p(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        a aVar = this.f3683a.get(abstractC0760g0);
        if (aVar == null) {
            return;
        }
        aVar.f3686a &= -2;
    }

    /* JADX INFO: renamed from: q */
    public void m4828q(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        for (int iM47887p = this.f3684b.m47887p() - 1; iM47887p >= 0; iM47887p--) {
            if (abstractC0760g0 == this.f3684b.m47888q(iM47887p)) {
                this.f3684b.m47886o(iM47887p);
                break;
            }
        }
        a aVarRemove = this.f3683a.remove(abstractC0760g0);
        if (aVarRemove != null) {
            a.m4831c(aVarRemove);
        }
    }
}
