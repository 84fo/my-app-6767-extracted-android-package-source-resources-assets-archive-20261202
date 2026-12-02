package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2311a4 extends C2398i3 {

    /* JADX INFO: renamed from: b */
    public static final boolean f9069b = C2314a7.m11613B();

    /* JADX INFO: renamed from: a */
    public Object f9070a;

    public /* synthetic */ AbstractC2311a4(C2585z3 c2585z3) {
    }

    /* JADX INFO: renamed from: u */
    public static int m11551u(InterfaceC2565x5 interfaceC2565x5) {
        int iZzn = interfaceC2565x5.zzn();
        return m11552v(iZzn) + iZzn;
    }

    /* JADX INFO: renamed from: v */
    public static int m11552v(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: w */
    public static int m11553w(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: a */
    public final void m11554a() {
        if (mo11555c() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (mo11555c() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo11555c();

    /* JADX INFO: renamed from: d */
    public abstract void mo11556d(byte b);

    /* JADX INFO: renamed from: e */
    public abstract void mo11557e(int i10, boolean z10);

    /* JADX INFO: renamed from: f */
    public abstract void mo11558f(int i10, AbstractC2508s3 abstractC2508s3);

    /* JADX INFO: renamed from: g */
    public abstract void mo11559g(int i10, int i11);

    /* JADX INFO: renamed from: h */
    public abstract void mo11560h(int i10);

    /* JADX INFO: renamed from: i */
    public abstract void mo11561i(int i10, long j10);

    /* JADX INFO: renamed from: j */
    public abstract void mo11562j(long j10);

    /* JADX INFO: renamed from: k */
    public abstract void mo11563k(int i10, int i11);

    /* JADX INFO: renamed from: l */
    public abstract void mo11564l(int i10);

    /* JADX INFO: renamed from: m */
    public abstract void mo11565m(int i10, InterfaceC2565x5 interfaceC2565x5);

    /* JADX INFO: renamed from: n */
    public abstract void mo11566n(int i10, AbstractC2508s3 abstractC2508s3);

    /* JADX INFO: renamed from: o */
    public abstract void mo11567o(int i10, String str);

    /* JADX INFO: renamed from: p */
    public abstract void mo11568p(int i10, int i11);

    /* JADX INFO: renamed from: q */
    public abstract void mo11569q(int i10, int i11);

    /* JADX INFO: renamed from: r */
    public abstract void mo11570r(int i10);

    /* JADX INFO: renamed from: s */
    public abstract void mo11571s(int i10, long j10);

    /* JADX INFO: renamed from: t */
    public abstract void mo11572t(long j10);
}
