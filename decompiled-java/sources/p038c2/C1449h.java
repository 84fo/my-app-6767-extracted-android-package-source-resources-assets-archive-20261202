package p038c2;

import p609z1.C13642d;
import p609z1.C13647i;

/* JADX INFO: renamed from: c2.h */
/* JADX INFO: loaded from: classes.dex */
public class C1449h extends C1446e {

    /* JADX INFO: renamed from: L0 */
    public float f6159L0 = -1.0f;

    /* JADX INFO: renamed from: M0 */
    public int f6160M0 = -1;

    /* JADX INFO: renamed from: N0 */
    public int f6161N0 = -1;

    /* JADX INFO: renamed from: O0 */
    public boolean f6162O0 = true;

    /* JADX INFO: renamed from: P0 */
    public C1445d f6163P0 = this.f6017P;

    /* JADX INFO: renamed from: Q0 */
    public int f6164Q0 = 0;

    /* JADX INFO: renamed from: R0 */
    public int f6165R0 = 0;

    /* JADX INFO: renamed from: S0 */
    public boolean f6166S0;

    /* JADX INFO: renamed from: c2.h$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6167a;

        static {
            int[] iArr = new int[C1445d.a.values().length];
            f6167a = iArr;
            try {
                iArr[C1445d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6167a[C1445d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6167a[C1445d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6167a[C1445d.a.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6167a[C1445d.a.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6167a[C1445d.a.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6167a[C1445d.a.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6167a[C1445d.a.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6167a[C1445d.a.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C1449h() {
        this.f6025X.clear();
        this.f6025X.add(this.f6163P0);
        int length = this.f6024W.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f6024W[i10] = this.f6163P0;
        }
    }

    /* JADX INFO: renamed from: A1 */
    public void m7968A1(float f10) {
        if (f10 > -1.0f) {
            this.f6159L0 = f10;
            this.f6160M0 = -1;
            this.f6161N0 = -1;
        }
    }

    /* JADX INFO: renamed from: B1 */
    public void m7969B1(int i10) {
        if (this.f6164Q0 == i10) {
            return;
        }
        this.f6164Q0 = i10;
        this.f6025X.clear();
        if (this.f6164Q0 == 1) {
            this.f6163P0 = this.f6016O;
        } else {
            this.f6163P0 = this.f6017P;
        }
        this.f6025X.add(this.f6163P0);
        int length = this.f6024W.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.f6024W[i11] = this.f6163P0;
        }
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: g */
    public void mo7724g(C13642d c13642d, boolean z10) {
        C1447f c1447f = (C1447f) m7781K();
        if (c1447f == null) {
            return;
        }
        C1445d c1445dMo7849o = c1447f.mo7849o(C1445d.a.LEFT);
        C1445d c1445dMo7849o2 = c1447f.mo7849o(C1445d.a.RIGHT);
        C1446e c1446e = this.f6029a0;
        boolean z11 = c1446e != null && c1446e.f6027Z[0] == C1446e.b.WRAP_CONTENT;
        if (this.f6164Q0 == 0) {
            c1445dMo7849o = c1447f.mo7849o(C1445d.a.TOP);
            c1445dMo7849o2 = c1447f.mo7849o(C1445d.a.BOTTOM);
            C1446e c1446e2 = this.f6029a0;
            z11 = c1446e2 != null && c1446e2.f6027Z[1] == C1446e.b.WRAP_CONTENT;
        }
        if (this.f6166S0 && this.f6163P0.m7752n()) {
            C13647i c13647iM51976q = c13642d.m51976q(this.f6163P0);
            c13642d.m51965f(c13647iM51976q, this.f6163P0.m7743e());
            if (this.f6160M0 != -1) {
                if (z11) {
                    c13642d.m51967h(c13642d.m51976q(c1445dMo7849o2), c13647iM51976q, 0, 5);
                }
            } else if (this.f6161N0 != -1 && z11) {
                C13647i c13647iM51976q2 = c13642d.m51976q(c1445dMo7849o2);
                c13642d.m51967h(c13647iM51976q, c13642d.m51976q(c1445dMo7849o), 0, 5);
                c13642d.m51967h(c13647iM51976q2, c13647iM51976q, 0, 5);
            }
            this.f6166S0 = false;
            return;
        }
        if (this.f6160M0 != -1) {
            C13647i c13647iM51976q3 = c13642d.m51976q(this.f6163P0);
            c13642d.m51964e(c13647iM51976q3, c13642d.m51976q(c1445dMo7849o), this.f6160M0, 8);
            if (z11) {
                c13642d.m51967h(c13642d.m51976q(c1445dMo7849o2), c13647iM51976q3, 0, 5);
                return;
            }
            return;
        }
        if (this.f6161N0 == -1) {
            if (this.f6159L0 != -1.0f) {
                c13642d.m51963d(C13642d.m51953s(c13642d, c13642d.m51976q(this.f6163P0), c13642d.m51976q(c1445dMo7849o2), this.f6159L0));
                return;
            }
            return;
        }
        C13647i c13647iM51976q4 = c13642d.m51976q(this.f6163P0);
        C13647i c13647iM51976q5 = c13642d.m51976q(c1445dMo7849o2);
        c13642d.m51964e(c13647iM51976q4, c13647iM51976q5, -this.f6161N0, 8);
        if (z11) {
            c13642d.m51967h(c13647iM51976q4, c13642d.m51976q(c1445dMo7849o), 0, 5);
            c13642d.m51967h(c13647iM51976q5, c13647iM51976q4, 0, 5);
        }
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: h */
    public boolean mo7725h() {
        return true;
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: n0 */
    public boolean mo7726n0() {
        return this.f6166S0;
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: o */
    public C1445d mo7849o(C1445d.a aVar) {
        int i10 = a.f6167a[aVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            if (this.f6164Q0 == 1) {
                return this.f6163P0;
            }
            return null;
        }
        if ((i10 == 3 || i10 == 4) && this.f6164Q0 == 0) {
            return this.f6163P0;
        }
        return null;
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: o0 */
    public boolean mo7727o0() {
        return this.f6166S0;
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: r1 */
    public void mo7859r1(C13642d c13642d, boolean z10) {
        if (m7781K() == null) {
            return;
        }
        int iM51982y = c13642d.m51982y(this.f6163P0);
        if (this.f6164Q0 == 1) {
            m7848n1(iM51982y);
            m7850o1(0);
            m7786M0(m7781K().m7870x());
            m7843l1(0);
            return;
        }
        m7848n1(0);
        m7850o1(iM51982y);
        m7843l1(m7781K().m7805W());
        m7786M0(0);
    }

    /* JADX INFO: renamed from: s1 */
    public C1445d m7970s1() {
        return this.f6163P0;
    }

    /* JADX INFO: renamed from: t1 */
    public int m7971t1() {
        return this.f6164Q0;
    }

    /* JADX INFO: renamed from: u1 */
    public int m7972u1() {
        return this.f6160M0;
    }

    /* JADX INFO: renamed from: v1 */
    public int m7973v1() {
        return this.f6161N0;
    }

    /* JADX INFO: renamed from: w1 */
    public float m7974w1() {
        return this.f6159L0;
    }

    /* JADX INFO: renamed from: x1 */
    public void m7975x1(int i10) {
        this.f6163P0.m7758t(i10);
        this.f6166S0 = true;
    }

    /* JADX INFO: renamed from: y1 */
    public void m7976y1(int i10) {
        if (i10 > -1) {
            this.f6159L0 = -1.0f;
            this.f6160M0 = i10;
            this.f6161N0 = -1;
        }
    }

    /* JADX INFO: renamed from: z1 */
    public void m7977z1(int i10) {
        if (i10 > -1) {
            this.f6159L0 = -1.0f;
            this.f6160M0 = -1;
            this.f6161N0 = i10;
        }
    }
}
