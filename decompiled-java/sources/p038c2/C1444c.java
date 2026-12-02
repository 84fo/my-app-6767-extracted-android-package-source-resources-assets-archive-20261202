package p038c2;

import java.util.ArrayList;

/* JADX INFO: renamed from: c2.c */
/* JADX INFO: loaded from: classes.dex */
public class C1444c {

    /* JADX INFO: renamed from: a */
    public C1446e f5950a;

    /* JADX INFO: renamed from: b */
    public C1446e f5951b;

    /* JADX INFO: renamed from: c */
    public C1446e f5952c;

    /* JADX INFO: renamed from: d */
    public C1446e f5953d;

    /* JADX INFO: renamed from: e */
    public C1446e f5954e;

    /* JADX INFO: renamed from: f */
    public C1446e f5955f;

    /* JADX INFO: renamed from: g */
    public C1446e f5956g;

    /* JADX INFO: renamed from: h */
    public ArrayList<C1446e> f5957h;

    /* JADX INFO: renamed from: i */
    public int f5958i;

    /* JADX INFO: renamed from: j */
    public int f5959j;

    /* JADX INFO: renamed from: k */
    public float f5960k = 0.0f;

    /* JADX INFO: renamed from: l */
    public int f5961l;

    /* JADX INFO: renamed from: m */
    public int f5962m;

    /* JADX INFO: renamed from: n */
    public int f5963n;

    /* JADX INFO: renamed from: o */
    public boolean f5964o;

    /* JADX INFO: renamed from: p */
    public int f5965p;

    /* JADX INFO: renamed from: q */
    public boolean f5966q;

    /* JADX INFO: renamed from: r */
    public boolean f5967r;

    /* JADX INFO: renamed from: s */
    public boolean f5968s;

    /* JADX INFO: renamed from: t */
    public boolean f5969t;

    /* JADX INFO: renamed from: u */
    public boolean f5970u;

    /* JADX INFO: renamed from: v */
    public boolean f5971v;

    public C1444c(C1446e c1446e, int i10, boolean z10) {
        this.f5950a = c1446e;
        this.f5965p = i10;
        this.f5966q = z10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7736c(C1446e c1446e, int i10) {
        if (c1446e.m7803V() == 8 || c1446e.f6027Z[i10] != C1446e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = c1446e.f6076y[i10];
        return i11 == 0 || i11 == 3;
    }

    /* JADX INFO: renamed from: a */
    public void m7737a() {
        if (!this.f5971v) {
            m7738b();
        }
        this.f5971v = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m7738b() {
        int i10 = this.f5965p * 2;
        C1446e c1446e = this.f5950a;
        this.f5964o = true;
        C1446e c1446e2 = c1446e;
        boolean z10 = false;
        while (!z10) {
            this.f5958i++;
            C1446e[] c1446eArr = c1446e.f6003F0;
            int i11 = this.f5965p;
            C1446e c1446e3 = null;
            c1446eArr[i11] = null;
            c1446e.f6001E0[i11] = null;
            if (c1446e.m7803V() != 8) {
                this.f5961l++;
                C1446e.b bVarM7864u = c1446e.m7864u(this.f5965p);
                C1446e.b bVar = C1446e.b.MATCH_CONSTRAINT;
                if (bVarM7864u != bVar) {
                    this.f5962m += c1446e.m7769E(this.f5965p);
                }
                int iM7744f = this.f5962m + c1446e.f6024W[i10].m7744f();
                this.f5962m = iM7744f;
                int i12 = i10 + 1;
                this.f5962m = iM7744f + c1446e.f6024W[i12].m7744f();
                int iM7744f2 = this.f5963n + c1446e.f6024W[i10].m7744f();
                this.f5963n = iM7744f2;
                this.f5963n = iM7744f2 + c1446e.f6024W[i12].m7744f();
                if (this.f5951b == null) {
                    this.f5951b = c1446e;
                }
                this.f5953d = c1446e;
                C1446e.b[] bVarArr = c1446e.f6027Z;
                int i13 = this.f5965p;
                if (bVarArr[i13] == bVar) {
                    int i14 = c1446e.f6076y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f5959j++;
                        float f10 = c1446e.f5999D0[i13];
                        if (f10 > 0.0f) {
                            this.f5960k += f10;
                        }
                        if (m7736c(c1446e, i13)) {
                            if (f10 < 0.0f) {
                                this.f5967r = true;
                            } else {
                                this.f5968s = true;
                            }
                            if (this.f5957h == null) {
                                this.f5957h = new ArrayList<>();
                            }
                            this.f5957h.add(c1446e);
                        }
                        if (this.f5955f == null) {
                            this.f5955f = c1446e;
                        }
                        C1446e c1446e4 = this.f5956g;
                        if (c1446e4 != null) {
                            c1446e4.f6001E0[this.f5965p] = c1446e;
                        }
                        this.f5956g = c1446e;
                    }
                    if (this.f5965p == 0) {
                        if (c1446e.f6072w != 0 || c1446e.f6078z != 0 || c1446e.f5992A != 0) {
                            this.f5964o = false;
                        }
                    } else if (c1446e.f6074x != 0 || c1446e.f5996C != 0 || c1446e.f5998D != 0) {
                        this.f5964o = false;
                    }
                    if (c1446e.f6035d0 != 0.0f) {
                        this.f5964o = false;
                        this.f5970u = true;
                    }
                }
            }
            if (c1446e2 != c1446e) {
                c1446e2.f6003F0[this.f5965p] = c1446e;
            }
            C1445d c1445d = c1446e.f6024W[i10 + 1].f5977f;
            if (c1445d != null) {
                C1446e c1446e5 = c1445d.f5975d;
                C1445d c1445d2 = c1446e5.f6024W[i10].f5977f;
                if (c1445d2 != null && c1445d2.f5975d == c1446e) {
                    c1446e3 = c1446e5;
                }
            }
            if (c1446e3 == null) {
                c1446e3 = c1446e;
                z10 = true;
            }
            c1446e2 = c1446e;
            c1446e = c1446e3;
        }
        C1446e c1446e6 = this.f5951b;
        if (c1446e6 != null) {
            this.f5962m -= c1446e6.f6024W[i10].m7744f();
        }
        C1446e c1446e7 = this.f5953d;
        if (c1446e7 != null) {
            this.f5962m -= c1446e7.f6024W[i10 + 1].m7744f();
        }
        this.f5952c = c1446e;
        if (this.f5965p == 0 && this.f5966q) {
            this.f5954e = c1446e;
        } else {
            this.f5954e = this.f5950a;
        }
        this.f5969t = this.f5968s && this.f5967r;
    }
}
