package p331ob;

import p329o9.C9177s;

/* JADX INFO: renamed from: ob.te */
/* JADX INFO: loaded from: classes.dex */
public final class C9538te {

    /* JADX INFO: renamed from: a */
    public final C9570ve f35967a;

    /* JADX INFO: renamed from: b */
    public int f35968b = 1;

    /* JADX INFO: renamed from: c */
    public long f35969c = m38203d();

    public C9538te(C9570ve c9570ve) {
        this.f35967a = c9570ve;
    }

    /* JADX INFO: renamed from: a */
    public final void m38200a() {
        this.f35968b++;
        this.f35969c = m38203d();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m38201b() {
        return this.f35967a.mo38005e().mo46534a() >= this.f35969c;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long m38202c() {
        return this.f35969c;
    }

    /* JADX INFO: renamed from: d */
    public final long m38203d() {
        C9570ve c9570ve = this.f35967a;
        C9177s.m37507l(c9570ve);
        long jLongValue = ((Long) C9277e5.f35271v.m37699b(null)).longValue();
        long jLongValue2 = ((Long) C9277e5.f35273w.m37699b(null)).longValue();
        for (int i10 = 1; i10 < this.f35968b; i10++) {
            jLongValue += jLongValue;
            if (jLongValue >= jLongValue2) {
                break;
            }
        }
        return c9570ve.mo38005e().mo46534a() + Math.min(jLongValue, jLongValue2);
    }
}
