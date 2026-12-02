package p064d2;

import java.util.ArrayList;
import p038c2.C1447f;

/* JADX INFO: renamed from: d2.m */
/* JADX INFO: loaded from: classes.dex */
public class C3540m {

    /* JADX INFO: renamed from: h */
    public static int f15265h;

    /* JADX INFO: renamed from: c */
    public AbstractC3543p f15268c;

    /* JADX INFO: renamed from: d */
    public AbstractC3543p f15269d;

    /* JADX INFO: renamed from: f */
    public int f15271f;

    /* JADX INFO: renamed from: g */
    public int f15272g;

    /* JADX INFO: renamed from: a */
    public int f15266a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f15267b = false;

    /* JADX INFO: renamed from: e */
    public ArrayList<AbstractC3543p> f15270e = new ArrayList<>();

    public C3540m(AbstractC3543p abstractC3543p, int i10) {
        this.f15268c = null;
        this.f15269d = null;
        int i11 = f15265h;
        this.f15271f = i11;
        f15265h = i11 + 1;
        this.f15268c = abstractC3543p;
        this.f15269d = abstractC3543p;
        this.f15272g = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m18734a(AbstractC3543p abstractC3543p) {
        this.f15270e.add(abstractC3543p);
        this.f15269d = abstractC3543p;
    }

    /* JADX INFO: renamed from: b */
    public long m18735b(C1447f c1447f, int i10) {
        long jMo18694j;
        int i11;
        AbstractC3543p abstractC3543p = this.f15268c;
        if (abstractC3543p instanceof C3530c) {
            if (((C3530c) abstractC3543p).f15295f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(abstractC3543p instanceof C3539l)) {
                return 0L;
            }
        } else if (!(abstractC3543p instanceof C3541n)) {
            return 0L;
        }
        C3533f c3533f = (i10 == 0 ? c1447f.f6036e : c1447f.f6038f).f15297h;
        C3533f c3533f2 = (i10 == 0 ? c1447f.f6036e : c1447f.f6038f).f15298i;
        boolean zContains = abstractC3543p.f15297h.f15249l.contains(c3533f);
        boolean zContains2 = this.f15268c.f15298i.f15249l.contains(c3533f2);
        long jMo18694j2 = this.f15268c.mo18694j();
        if (zContains && zContains2) {
            long jM18737d = m18737d(this.f15268c.f15297h, 0L);
            long jM18736c = m18736c(this.f15268c.f15298i, 0L);
            long j10 = jM18737d - jMo18694j2;
            AbstractC3543p abstractC3543p2 = this.f15268c;
            int i12 = abstractC3543p2.f15298i.f15243f;
            if (j10 >= (-i12)) {
                j10 += (long) i12;
            }
            int i13 = abstractC3543p2.f15297h.f15243f;
            long j11 = ((-jM18736c) - jMo18694j2) - ((long) i13);
            if (j11 >= i13) {
                j11 -= (long) i13;
            }
            float fM7854q = abstractC3543p2.f15291b.m7854q(i10);
            float f10 = fM7854q > 0.0f ? (long) ((j11 / fM7854q) + (j10 / (1.0f - fM7854q))) : 0L;
            long j12 = ((long) ((f10 * fM7854q) + 0.5f)) + jMo18694j2 + ((long) ((f10 * (1.0f - fM7854q)) + 0.5f));
            AbstractC3543p abstractC3543p3 = this.f15268c;
            jMo18694j = ((long) abstractC3543p3.f15297h.f15243f) + j12;
            i11 = abstractC3543p3.f15298i.f15243f;
        } else {
            if (zContains) {
                C3533f c3533f3 = this.f15268c.f15297h;
                return Math.max(m18737d(c3533f3, c3533f3.f15243f), ((long) this.f15268c.f15297h.f15243f) + jMo18694j2);
            }
            if (zContains2) {
                C3533f c3533f4 = this.f15268c.f15298i;
                return Math.max(-m18736c(c3533f4, c3533f4.f15243f), ((long) (-this.f15268c.f15298i.f15243f)) + jMo18694j2);
            }
            AbstractC3543p abstractC3543p4 = this.f15268c;
            jMo18694j = ((long) abstractC3543p4.f15297h.f15243f) + abstractC3543p4.mo18694j();
            i11 = this.f15268c.f15298i.f15243f;
        }
        return jMo18694j - ((long) i11);
    }

    /* JADX INFO: renamed from: c */
    public final long m18736c(C3533f c3533f, long j10) {
        AbstractC3543p abstractC3543p = c3533f.f15241d;
        if (abstractC3543p instanceof C3538k) {
            return j10;
        }
        int size = c3533f.f15248k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC3531d interfaceC3531d = c3533f.f15248k.get(i10);
            if (interfaceC3531d instanceof C3533f) {
                C3533f c3533f2 = (C3533f) interfaceC3531d;
                if (c3533f2.f15241d != abstractC3543p) {
                    jMin = Math.min(jMin, m18736c(c3533f2, ((long) c3533f2.f15243f) + j10));
                }
            }
        }
        if (c3533f != abstractC3543p.f15298i) {
            return jMin;
        }
        long jMo18694j = j10 - abstractC3543p.mo18694j();
        return Math.min(Math.min(jMin, m18736c(abstractC3543p.f15297h, jMo18694j)), jMo18694j - ((long) abstractC3543p.f15297h.f15243f));
    }

    /* JADX INFO: renamed from: d */
    public final long m18737d(C3533f c3533f, long j10) {
        AbstractC3543p abstractC3543p = c3533f.f15241d;
        if (abstractC3543p instanceof C3538k) {
            return j10;
        }
        int size = c3533f.f15248k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC3531d interfaceC3531d = c3533f.f15248k.get(i10);
            if (interfaceC3531d instanceof C3533f) {
                C3533f c3533f2 = (C3533f) interfaceC3531d;
                if (c3533f2.f15241d != abstractC3543p) {
                    jMax = Math.max(jMax, m18737d(c3533f2, ((long) c3533f2.f15243f) + j10));
                }
            }
        }
        if (c3533f != abstractC3543p.f15297h) {
            return jMax;
        }
        long jMo18694j = j10 + abstractC3543p.mo18694j();
        return Math.max(Math.max(jMax, m18737d(abstractC3543p.f15298i, jMo18694j)), jMo18694j - ((long) abstractC3543p.f15298i.f15243f));
    }
}
