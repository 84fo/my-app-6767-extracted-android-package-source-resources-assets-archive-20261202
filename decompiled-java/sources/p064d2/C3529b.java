package p064d2;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import p038c2.C1442a;
import p038c2.C1445d;
import p038c2.C1446e;
import p038c2.C1447f;
import p038c2.C1449h;
import p038c2.C1452k;
import p038c2.C1453l;
import p038c2.InterfaceC1450i;
import p609z1.C13642d;

/* JADX INFO: renamed from: d2.b */
/* JADX INFO: loaded from: classes.dex */
public class C3529b {

    /* JADX INFO: renamed from: a */
    public final ArrayList<C1446e> f15211a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public a f15212b = new a();

    /* JADX INFO: renamed from: c */
    public C1447f f15213c;

    /* JADX INFO: renamed from: d2.b$a */
    public static class a {

        /* JADX INFO: renamed from: k */
        public static int f15214k = 0;

        /* JADX INFO: renamed from: l */
        public static int f15215l = 1;

        /* JADX INFO: renamed from: m */
        public static int f15216m = 2;

        /* JADX INFO: renamed from: a */
        public C1446e.b f15217a;

        /* JADX INFO: renamed from: b */
        public C1446e.b f15218b;

        /* JADX INFO: renamed from: c */
        public int f15219c;

        /* JADX INFO: renamed from: d */
        public int f15220d;

        /* JADX INFO: renamed from: e */
        public int f15221e;

        /* JADX INFO: renamed from: f */
        public int f15222f;

        /* JADX INFO: renamed from: g */
        public int f15223g;

        /* JADX INFO: renamed from: h */
        public boolean f15224h;

        /* JADX INFO: renamed from: i */
        public boolean f15225i;

        /* JADX INFO: renamed from: j */
        public int f15226j;
    }

    /* JADX INFO: renamed from: d2.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo1710a();

        /* JADX INFO: renamed from: b */
        void mo1711b(C1446e c1446e, a aVar);
    }

    public C3529b(C1447f c1447f) {
        this.f15213c = c1447f;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18685a(b bVar, C1446e c1446e, int i10) {
        this.f15212b.f15217a = c1446e.m7761A();
        this.f15212b.f15218b = c1446e.m7799T();
        this.f15212b.f15219c = c1446e.m7805W();
        this.f15212b.f15220d = c1446e.m7870x();
        a aVar = this.f15212b;
        aVar.f15225i = false;
        aVar.f15226j = i10;
        C1446e.b bVar2 = aVar.f15217a;
        C1446e.b bVar3 = C1446e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar2 == bVar3;
        boolean z11 = aVar.f15218b == bVar3;
        boolean z12 = z10 && c1446e.f6035d0 > 0.0f;
        boolean z13 = z11 && c1446e.f6035d0 > 0.0f;
        if (z12 && c1446e.f6076y[0] == 4) {
            aVar.f15217a = C1446e.b.FIXED;
        }
        if (z13 && c1446e.f6076y[1] == 4) {
            aVar.f15218b = C1446e.b.FIXED;
        }
        bVar.mo1711b(c1446e, aVar);
        c1446e.m7843l1(this.f15212b.f15221e);
        c1446e.m7786M0(this.f15212b.f15222f);
        c1446e.m7784L0(this.f15212b.f15224h);
        c1446e.m7764B0(this.f15212b.f15223g);
        a aVar2 = this.f15212b;
        aVar2.f15226j = a.f15214k;
        return aVar2.f15225i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[PHI: r10
      0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    public final void m18686b(C1447f c1447f) {
        boolean z10;
        C3539l c3539l;
        C3541n c3541n;
        int size = c1447f.f6184L0.size();
        boolean zM7898V1 = c1447f.m7898V1(64);
        b bVarM7888K1 = c1447f.m7888K1();
        for (int i10 = 0; i10 < size; i10++) {
            C1446e c1446e = c1447f.f6184L0.get(i10);
            if (!(c1446e instanceof C1449h) && !(c1446e instanceof C1442a) && !c1446e.m7842l0() && (!zM7898V1 || (c3539l = c1446e.f6036e) == null || (c3541n = c1446e.f6038f) == null || !c3539l.f15294e.f15247j || !c3541n.f15294e.f15247j)) {
                C1446e.b bVarM7864u = c1446e.m7864u(0);
                C1446e.b bVarM7864u2 = c1446e.m7864u(1);
                C1446e.b bVar = C1446e.b.MATCH_CONSTRAINT;
                boolean z11 = bVarM7864u == bVar && c1446e.f6072w != 1 && bVarM7864u2 == bVar && c1446e.f6074x != 1;
                if (!z11 && c1447f.m7898V1(1) && !(c1446e instanceof C1453l)) {
                    if (bVarM7864u == bVar && c1446e.f6072w == 0 && bVarM7864u2 != bVar && !c1446e.m7833i0()) {
                        z11 = true;
                    }
                    if (bVarM7864u2 == bVar && c1446e.f6074x == 0 && bVarM7864u != bVar && !c1446e.m7833i0()) {
                        z11 = true;
                    }
                    z10 = (!(bVarM7864u == bVar || bVarM7864u2 == bVar) || c1446e.f6035d0 <= 0.0f) ? z11 : true;
                }
                if (!z10) {
                    m18685a(bVarM7888K1, c1446e, a.f15214k);
                }
            }
        }
        bVarM7888K1.mo1710a();
    }

    /* JADX INFO: renamed from: c */
    public final void m18687c(C1447f c1447f, String str, int i10, int i11, int i12) {
        c1447f.getClass();
        int iM7777I = c1447f.m7777I();
        int iM7775H = c1447f.m7775H();
        c1447f.m7816b1(0);
        c1447f.m7814a1(0);
        c1447f.m7843l1(i11);
        c1447f.m7786M0(i12);
        c1447f.m7816b1(iM7777I);
        c1447f.m7814a1(iM7775H);
        this.f15213c.m7902Z1(i10);
        this.f15213c.mo7906t1();
    }

    /* JADX INFO: renamed from: d */
    public long m18688d(C1447f c1447f, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        boolean zM7886I1;
        int i19;
        int i20;
        int i21;
        boolean z10;
        int i22;
        boolean z11;
        C3529b c3529b = this;
        b bVarM7888K1 = c1447f.m7888K1();
        int size = c1447f.f6184L0.size();
        int iM7805W = c1447f.m7805W();
        int iM7870x = c1447f.m7870x();
        boolean zM7984b = C1452k.m7984b(i10, Barcode.FORMAT_ITF);
        boolean z12 = zM7984b || C1452k.m7984b(i10, 64);
        if (z12) {
            for (int i23 = 0; i23 < size; i23++) {
                C1446e c1446e = c1447f.f6184L0.get(i23);
                C1446e.b bVarM7761A = c1446e.m7761A();
                C1446e.b bVar = C1446e.b.MATCH_CONSTRAINT;
                boolean z13 = (bVarM7761A == bVar) && (c1446e.m7799T() == bVar) && c1446e.m7866v() > 0.0f;
                if ((c1446e.m7833i0() && z13) || ((c1446e.m7839k0() && z13) || (c1446e instanceof C1453l) || c1446e.m7833i0() || c1446e.m7839k0())) {
                    z12 = false;
                    break;
                }
            }
        }
        if (z12) {
            boolean z14 = C13642d.f49803s;
        }
        boolean z15 = z12 & ((i13 == 1073741824 && i15 == 1073741824) || zM7984b);
        int i24 = 2;
        if (z15) {
            int iMin = Math.min(c1447f.m7773G(), i14);
            int iMin2 = Math.min(c1447f.m7771F(), i16);
            if (i13 == 1073741824 && c1447f.m7805W() != iMin) {
                c1447f.m7843l1(iMin);
                c1447f.m7892O1();
            }
            if (i15 == 1073741824 && c1447f.m7870x() != iMin2) {
                c1447f.m7786M0(iMin2);
                c1447f.m7892O1();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zM7886I1 = c1447f.m7884G1(zM7984b);
                i19 = 2;
            } else {
                boolean zM7885H1 = c1447f.m7885H1(zM7984b);
                if (i13 == 1073741824) {
                    zM7885H1 &= c1447f.m7886I1(zM7984b, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i15 == 1073741824) {
                    zM7886I1 = c1447f.m7886I1(zM7984b, 1) & zM7885H1;
                    i19++;
                } else {
                    zM7886I1 = zM7885H1;
                }
            }
            if (zM7886I1) {
                c1447f.mo7856q1(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            zM7886I1 = false;
            i19 = 0;
        }
        if (zM7886I1 && i19 == 2) {
            return 0L;
        }
        int iM7889L1 = c1447f.m7889L1();
        if (size > 0) {
            m18686b(c1447f);
        }
        m18689e(c1447f);
        int size2 = c3529b.f15211a.size();
        if (size > 0) {
            c3529b.m18687c(c1447f, "First pass", 0, iM7805W, iM7870x);
            i20 = iM7805W;
            i21 = iM7870x;
        } else {
            i20 = iM7805W;
            i21 = iM7870x;
        }
        if (size2 > 0) {
            C1446e.b bVarM7761A2 = c1447f.m7761A();
            C1446e.b bVar2 = C1446e.b.WRAP_CONTENT;
            boolean z16 = bVarM7761A2 == bVar2;
            boolean z17 = c1447f.m7799T() == bVar2;
            int iMax = Math.max(c1447f.m7805W(), c3529b.f15213c.m7777I());
            int iMax2 = Math.max(c1447f.m7870x(), c3529b.f15213c.m7775H());
            int i25 = 0;
            boolean zM7990G1 = false;
            while (i25 < size2) {
                C1446e c1446e2 = c3529b.f15211a.get(i25);
                if (c1446e2 instanceof C1453l) {
                    int iM7805W2 = c1446e2.m7805W();
                    int iM7870x2 = c1446e2.m7870x();
                    boolean zM18685a = c3529b.m18685a(bVarM7888K1, c1446e2, a.f15215l) | zM7990G1;
                    int iM7805W3 = c1446e2.m7805W();
                    int iM7870x3 = c1446e2.m7870x();
                    if (iM7805W3 != iM7805W2) {
                        c1446e2.m7843l1(iM7805W3);
                        if (z16 && c1446e2.m7785M() > iMax) {
                            iMax = Math.max(iMax, c1446e2.m7785M() + c1446e2.mo7849o(C1445d.a.RIGHT).m7744f());
                        }
                        z11 = true;
                    } else {
                        z11 = zM18685a;
                    }
                    if (iM7870x3 != iM7870x2) {
                        c1446e2.m7786M0(iM7870x3);
                        if (z17 && c1446e2.m7857r() > iMax2) {
                            iMax2 = Math.max(iMax2, c1446e2.m7857r() + c1446e2.mo7849o(C1445d.a.BOTTOM).m7744f());
                        }
                        z11 = true;
                    }
                    zM7990G1 = z11 | ((C1453l) c1446e2).m7990G1();
                }
                i25++;
                i20 = i20;
                i24 = 2;
            }
            int i26 = i20;
            int i27 = i24;
            int i28 = 0;
            while (i28 < i27) {
                int i29 = 0;
                while (i29 < size2) {
                    C1446e c1446e3 = c3529b.f15211a.get(i29);
                    if (((c1446e3 instanceof InterfaceC1450i) && !(c1446e3 instanceof C1453l)) || (c1446e3 instanceof C1449h) || c1446e3.m7803V() == 8 || ((z15 && c1446e3.f6036e.f15294e.f15247j && c1446e3.f6038f.f15294e.f15247j) || (c1446e3 instanceof C1453l))) {
                        z10 = z15;
                        i22 = size2;
                    } else {
                        int iM7805W4 = c1446e3.m7805W();
                        int iM7870x4 = c1446e3.m7870x();
                        z10 = z15;
                        int iM7851p = c1446e3.m7851p();
                        int i30 = a.f15215l;
                        i22 = size2;
                        if (i28 == 1) {
                            i30 = a.f15216m;
                        }
                        boolean zM18685a2 = c3529b.m18685a(bVarM7888K1, c1446e3, i30) | zM7990G1;
                        int iM7805W5 = c1446e3.m7805W();
                        int iM7870x5 = c1446e3.m7870x();
                        if (iM7805W5 != iM7805W4) {
                            c1446e3.m7843l1(iM7805W5);
                            if (z16 && c1446e3.m7785M() > iMax) {
                                iMax = Math.max(iMax, c1446e3.m7785M() + c1446e3.mo7849o(C1445d.a.RIGHT).m7744f());
                            }
                            zM18685a2 = true;
                        }
                        if (iM7870x5 != iM7870x4) {
                            c1446e3.m7786M0(iM7870x5);
                            if (z17 && c1446e3.m7857r() > iMax2) {
                                iMax2 = Math.max(iMax2, c1446e3.m7857r() + c1446e3.mo7849o(C1445d.a.BOTTOM).m7744f());
                            }
                            zM18685a2 = true;
                        }
                        zM7990G1 = (!c1446e3.m7811Z() || iM7851p == c1446e3.m7851p()) ? zM18685a2 : true;
                    }
                    i29++;
                    c3529b = this;
                    size2 = i22;
                    z15 = z10;
                }
                boolean z18 = z15;
                int i31 = size2;
                if (!zM7990G1) {
                    break;
                }
                i28++;
                m18687c(c1447f, "intermediate pass", i28, i26, i21);
                c3529b = this;
                size2 = i31;
                z15 = z18;
                i27 = 2;
                zM7990G1 = false;
            }
        }
        c1447f.m7901Y1(iM7889L1);
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public void m18689e(C1447f c1447f) {
        this.f15211a.clear();
        int size = c1447f.f6184L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            C1446e c1446e = c1447f.f6184L0.get(i10);
            C1446e.b bVarM7761A = c1446e.m7761A();
            C1446e.b bVar = C1446e.b.MATCH_CONSTRAINT;
            if (bVarM7761A == bVar || c1446e.m7799T() == bVar) {
                this.f15211a.add(c1446e);
            }
        }
        c1447f.m7892O1();
    }
}
