package p038c2;

import p609z1.C13642d;

/* JADX INFO: renamed from: c2.k */
/* JADX INFO: loaded from: classes.dex */
public class C1452k {

    /* JADX INFO: renamed from: a */
    public static boolean[] f6170a = new boolean[3];

    /* JADX INFO: renamed from: a */
    public static void m7983a(C1447f c1447f, C13642d c13642d, C1446e c1446e) {
        c1446e.f6066t = -1;
        c1446e.f6068u = -1;
        C1446e.b bVar = c1447f.f6027Z[0];
        C1446e.b bVar2 = C1446e.b.WRAP_CONTENT;
        if (bVar != bVar2 && c1446e.f6027Z[0] == C1446e.b.MATCH_PARENT) {
            int i10 = c1446e.f6016O.f5978g;
            int iM7805W = c1447f.m7805W() - c1446e.f6018Q.f5978g;
            C1445d c1445d = c1446e.f6016O;
            c1445d.f5980i = c13642d.m51976q(c1445d);
            C1445d c1445d2 = c1446e.f6018Q;
            c1445d2.f5980i = c13642d.m51976q(c1445d2);
            c13642d.m51965f(c1446e.f6016O.f5980i, i10);
            c13642d.m51965f(c1446e.f6018Q.f5980i, iM7805W);
            c1446e.f6066t = 2;
            c1446e.m7792P0(i10, iM7805W);
        }
        if (c1447f.f6027Z[1] == bVar2 || c1446e.f6027Z[1] != C1446e.b.MATCH_PARENT) {
            return;
        }
        int i11 = c1446e.f6017P.f5978g;
        int iM7870x = c1447f.m7870x() - c1446e.f6019R.f5978g;
        C1445d c1445d3 = c1446e.f6017P;
        c1445d3.f5980i = c13642d.m51976q(c1445d3);
        C1445d c1445d4 = c1446e.f6019R;
        c1445d4.f5980i = c13642d.m51976q(c1445d4);
        c13642d.m51965f(c1446e.f6017P.f5980i, i11);
        c13642d.m51965f(c1446e.f6019R.f5980i, iM7870x);
        if (c1446e.f6051l0 > 0 || c1446e.m7803V() == 8) {
            C1445d c1445d5 = c1446e.f6020S;
            c1445d5.f5980i = c13642d.m51976q(c1445d5);
            c13642d.m51965f(c1446e.f6020S.f5980i, c1446e.f6051l0 + i11);
        }
        c1446e.f6068u = 2;
        c1446e.m7829g1(i11, iM7870x);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m7984b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
