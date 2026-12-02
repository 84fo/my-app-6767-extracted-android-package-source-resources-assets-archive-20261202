package p038c2;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p064d2.C3529b;
import p064d2.C3532e;
import p064d2.C3535h;
import p064d2.C3536i;
import p609z1.C13642d;
import p609z1.C13643e;
import p609z1.C13647i;

/* JADX INFO: renamed from: c2.f */
/* JADX INFO: loaded from: classes.dex */
public class C1447f extends C1454m {

    /* JADX INFO: renamed from: O0 */
    public int f6088O0;

    /* JADX INFO: renamed from: S0 */
    public int f6092S0;

    /* JADX INFO: renamed from: T0 */
    public int f6093T0;

    /* JADX INFO: renamed from: U0 */
    public int f6094U0;

    /* JADX INFO: renamed from: V0 */
    public int f6095V0;

    /* JADX INFO: renamed from: M0 */
    public C3529b f6086M0 = new C3529b(this);

    /* JADX INFO: renamed from: N0 */
    public C3532e f6087N0 = new C3532e(this);

    /* JADX INFO: renamed from: P0 */
    public C3529b.b f6089P0 = null;

    /* JADX INFO: renamed from: Q0 */
    public boolean f6090Q0 = false;

    /* JADX INFO: renamed from: R0 */
    public C13642d f6091R0 = new C13642d();

    /* JADX INFO: renamed from: W0 */
    public int f6096W0 = 0;

    /* JADX INFO: renamed from: X0 */
    public int f6097X0 = 0;

    /* JADX INFO: renamed from: Y0 */
    public C1444c[] f6098Y0 = new C1444c[4];

    /* JADX INFO: renamed from: Z0 */
    public C1444c[] f6099Z0 = new C1444c[4];

    /* JADX INFO: renamed from: a1 */
    public boolean f6100a1 = false;

    /* JADX INFO: renamed from: b1 */
    public boolean f6101b1 = false;

    /* JADX INFO: renamed from: c1 */
    public boolean f6102c1 = false;

    /* JADX INFO: renamed from: d1 */
    public int f6103d1 = 0;

    /* JADX INFO: renamed from: e1 */
    public int f6104e1 = 0;

    /* JADX INFO: renamed from: f1 */
    public int f6105f1 = 257;

    /* JADX INFO: renamed from: g1 */
    public boolean f6106g1 = false;

    /* JADX INFO: renamed from: h1 */
    public boolean f6107h1 = false;

    /* JADX INFO: renamed from: i1 */
    public boolean f6108i1 = false;

    /* JADX INFO: renamed from: j1 */
    public int f6109j1 = 0;

    /* JADX INFO: renamed from: k1 */
    public WeakReference<C1445d> f6110k1 = null;

    /* JADX INFO: renamed from: l1 */
    public WeakReference<C1445d> f6111l1 = null;

    /* JADX INFO: renamed from: m1 */
    public WeakReference<C1445d> f6112m1 = null;

    /* JADX INFO: renamed from: n1 */
    public WeakReference<C1445d> f6113n1 = null;

    /* JADX INFO: renamed from: o1 */
    public HashSet<C1446e> f6114o1 = new HashSet<>();

    /* JADX INFO: renamed from: p1 */
    public C3529b.a f6115p1 = new C3529b.a();

    /* JADX INFO: renamed from: U1 */
    public static boolean m7877U1(int i10, C1446e c1446e, C3529b.b bVar, C3529b.a aVar, int i11) {
        int i12;
        int i13;
        if (bVar == null) {
            return false;
        }
        if (c1446e.m7803V() == 8 || (c1446e instanceof C1449h) || (c1446e instanceof C1442a)) {
            aVar.f15221e = 0;
            aVar.f15222f = 0;
            return false;
        }
        aVar.f15217a = c1446e.m7761A();
        aVar.f15218b = c1446e.m7799T();
        aVar.f15219c = c1446e.m7805W();
        aVar.f15220d = c1446e.m7870x();
        aVar.f15225i = false;
        aVar.f15226j = i11;
        C1446e.b bVar2 = aVar.f15217a;
        C1446e.b bVar3 = C1446e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar2 == bVar3;
        boolean z11 = aVar.f15218b == bVar3;
        boolean z12 = z10 && c1446e.f6035d0 > 0.0f;
        boolean z13 = z11 && c1446e.f6035d0 > 0.0f;
        if (z10 && c1446e.m7813a0(0) && c1446e.f6072w == 0 && !z12) {
            aVar.f15217a = C1446e.b.WRAP_CONTENT;
            if (z11 && c1446e.f6074x == 0) {
                aVar.f15217a = C1446e.b.FIXED;
            }
            z10 = false;
        }
        if (z11 && c1446e.m7813a0(1) && c1446e.f6074x == 0 && !z13) {
            aVar.f15218b = C1446e.b.WRAP_CONTENT;
            if (z10 && c1446e.f6072w == 0) {
                aVar.f15218b = C1446e.b.FIXED;
            }
            z11 = false;
        }
        if (c1446e.mo7726n0()) {
            aVar.f15217a = C1446e.b.FIXED;
            z10 = false;
        }
        if (c1446e.mo7727o0()) {
            aVar.f15218b = C1446e.b.FIXED;
            z11 = false;
        }
        if (z12) {
            if (c1446e.f6076y[0] == 4) {
                aVar.f15217a = C1446e.b.FIXED;
            } else if (!z11) {
                C1446e.b bVar4 = aVar.f15218b;
                C1446e.b bVar5 = C1446e.b.FIXED;
                if (bVar4 == bVar5) {
                    i13 = aVar.f15220d;
                } else {
                    aVar.f15217a = C1446e.b.WRAP_CONTENT;
                    bVar.mo1711b(c1446e, aVar);
                    i13 = aVar.f15222f;
                }
                aVar.f15217a = bVar5;
                aVar.f15219c = (int) (c1446e.m7866v() * i13);
            }
        }
        if (z13) {
            if (c1446e.f6076y[1] == 4) {
                aVar.f15218b = C1446e.b.FIXED;
            } else if (!z10) {
                C1446e.b bVar6 = aVar.f15217a;
                C1446e.b bVar7 = C1446e.b.FIXED;
                if (bVar6 == bVar7) {
                    i12 = aVar.f15219c;
                } else {
                    aVar.f15218b = C1446e.b.WRAP_CONTENT;
                    bVar.mo1711b(c1446e, aVar);
                    i12 = aVar.f15221e;
                }
                aVar.f15218b = bVar7;
                if (c1446e.m7868w() == -1) {
                    aVar.f15220d = (int) (i12 / c1446e.m7866v());
                } else {
                    aVar.f15220d = (int) (c1446e.m7866v() * i12);
                }
            }
        }
        bVar.mo1711b(c1446e, aVar);
        c1446e.m7843l1(aVar.f15221e);
        c1446e.m7786M0(aVar.f15222f);
        c1446e.m7784L0(aVar.f15224h);
        c1446e.m7764B0(aVar.f15223g);
        aVar.f15226j = C3529b.a.f15214k;
        return aVar.f15225i;
    }

    /* JADX INFO: renamed from: A1 */
    public void m7878A1(C1445d c1445d) {
        WeakReference<C1445d> weakReference = this.f6111l1;
        if (weakReference == null || weakReference.get() == null || c1445d.m7743e() > this.f6111l1.get().m7743e()) {
            this.f6111l1 = new WeakReference<>(c1445d);
        }
    }

    /* JADX INFO: renamed from: B1 */
    public final void m7879B1(C1445d c1445d, C13647i c13647i) {
        this.f6091R0.m51967h(c13647i, this.f6091R0.m51976q(c1445d), 0, 5);
    }

    /* JADX INFO: renamed from: C1 */
    public final void m7880C1(C1445d c1445d, C13647i c13647i) {
        this.f6091R0.m51967h(this.f6091R0.m51976q(c1445d), c13647i, 0, 5);
    }

    /* JADX INFO: renamed from: D1 */
    public final void m7881D1(C1446e c1446e) {
        int i10 = this.f6097X0 + 1;
        C1444c[] c1444cArr = this.f6098Y0;
        if (i10 >= c1444cArr.length) {
            this.f6098Y0 = (C1444c[]) Arrays.copyOf(c1444cArr, c1444cArr.length * 2);
        }
        this.f6098Y0[this.f6097X0] = new C1444c(c1446e, 1, m7895R1());
        this.f6097X0++;
    }

    /* JADX INFO: renamed from: E1 */
    public void m7882E1(C1445d c1445d) {
        WeakReference<C1445d> weakReference = this.f6112m1;
        if (weakReference == null || weakReference.get() == null || c1445d.m7743e() > this.f6112m1.get().m7743e()) {
            this.f6112m1 = new WeakReference<>(c1445d);
        }
    }

    /* JADX INFO: renamed from: F1 */
    public void m7883F1(C1445d c1445d) {
        WeakReference<C1445d> weakReference = this.f6110k1;
        if (weakReference == null || weakReference.get() == null || c1445d.m7743e() > this.f6110k1.get().m7743e()) {
            this.f6110k1 = new WeakReference<>(c1445d);
        }
    }

    /* JADX INFO: renamed from: G1 */
    public boolean m7884G1(boolean z10) {
        return this.f6087N0.m18704f(z10);
    }

    /* JADX INFO: renamed from: H1 */
    public boolean m7885H1(boolean z10) {
        return this.f6087N0.m18705g(z10);
    }

    /* JADX INFO: renamed from: I1 */
    public boolean m7886I1(boolean z10, int i10) {
        return this.f6087N0.m18706h(z10, i10);
    }

    /* JADX INFO: renamed from: J1 */
    public void m7887J1(C13643e c13643e) {
        this.f6091R0.m51980v(c13643e);
    }

    /* JADX INFO: renamed from: K1 */
    public C3529b.b m7888K1() {
        return this.f6089P0;
    }

    /* JADX INFO: renamed from: L1 */
    public int m7889L1() {
        return this.f6105f1;
    }

    /* JADX INFO: renamed from: M1 */
    public C13642d m7890M1() {
        return this.f6091R0;
    }

    /* JADX INFO: renamed from: N1 */
    public boolean m7891N1() {
        return false;
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: O */
    public void mo7789O(StringBuilder sb2) {
        sb2.append(this.f6056o + ":{\n");
        sb2.append("  actualWidth:" + this.f6031b0);
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f6033c0);
        sb2.append("\n");
        ArrayList<C1446e> arrayListM8007s1 = m8007s1();
        int size = arrayListM8007s1.size();
        int i10 = 0;
        while (i10 < size) {
            C1446e c1446e = arrayListM8007s1.get(i10);
            i10++;
            c1446e.mo7789O(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }

    /* JADX INFO: renamed from: O1 */
    public void m7892O1() {
        this.f6087N0.m18708j();
    }

    /* JADX INFO: renamed from: P1 */
    public void m7893P1() {
        this.f6087N0.m18709k();
    }

    /* JADX INFO: renamed from: Q1 */
    public boolean m7894Q1() {
        return this.f6108i1;
    }

    /* JADX INFO: renamed from: R1 */
    public boolean m7895R1() {
        return this.f6090Q0;
    }

    /* JADX INFO: renamed from: S1 */
    public boolean m7896S1() {
        return this.f6107h1;
    }

    /* JADX INFO: renamed from: T1 */
    public long m7897T1(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f6092S0 = i17;
        this.f6093T0 = i18;
        return this.f6086M0.m18688d(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    /* JADX INFO: renamed from: V1 */
    public boolean m7898V1(int i10) {
        return (this.f6105f1 & i10) == i10;
    }

    /* JADX INFO: renamed from: W1 */
    public final void m7899W1() {
        this.f6096W0 = 0;
        this.f6097X0 = 0;
    }

    /* JADX INFO: renamed from: X1 */
    public void m7900X1(C3529b.b bVar) {
        this.f6089P0 = bVar;
        this.f6087N0.m18712n(bVar);
    }

    /* JADX INFO: renamed from: Y1 */
    public void m7901Y1(int i10) {
        this.f6105f1 = i10;
        C13642d.f49803s = m7898V1(Barcode.FORMAT_UPC_A);
    }

    /* JADX INFO: renamed from: Z1 */
    public void m7902Z1(int i10) {
        this.f6088O0 = i10;
    }

    /* JADX INFO: renamed from: a2 */
    public void m7903a2(boolean z10) {
        this.f6090Q0 = z10;
    }

    /* JADX INFO: renamed from: b2 */
    public boolean m7904b2(C13642d c13642d, boolean[] zArr) {
        zArr[2] = false;
        boolean zM7898V1 = m7898V1(64);
        mo7859r1(c13642d, zM7898V1);
        int size = this.f6184L0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C1446e c1446e = this.f6184L0.get(i10);
            c1446e.mo7859r1(c13642d, zM7898V1);
            if (c1446e.m7817c0()) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: c2 */
    public void m7905c2() {
        this.f6086M0.m18689e(this);
    }

    @Override // p038c2.C1446e
    /* JADX INFO: renamed from: q1 */
    public void mo7856q1(boolean z10, boolean z11) {
        super.mo7856q1(z10, z11);
        int size = this.f6184L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f6184L0.get(i10).mo7856q1(z10, z11);
        }
    }

    @Override // p038c2.C1454m, p038c2.C1446e
    /* JADX INFO: renamed from: t0 */
    public void mo7863t0() {
        this.f6091R0.m51959E();
        this.f6092S0 = 0;
        this.f6094U0 = 0;
        this.f6093T0 = 0;
        this.f6095V0 = 0;
        this.f6106g1 = false;
        super.mo7863t0();
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0214  */
    /* JADX WARN: Code duplicated, block: B:122:0x021d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0226 A[LOOP:5: B:123:0x0224->B:124:0x0226, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:157:0x0308  */
    /* JADX WARN: Code duplicated, block: B:164:0x0329 A[PHI: r13 r19
      0x0329: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]
      0x0329: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x032d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0330  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // p038c2.C1454m
    /* JADX INFO: renamed from: t1 */
    public void mo7906t1() {
        int i10;
        int i11;
        boolean z10;
        int i12;
        ?? r18;
        char c10;
        ?? M7908x1;
        int i13;
        ?? M7904b2;
        ?? r19;
        int iMax;
        ?? r110;
        ?? r13;
        int iMax2;
        ?? r111;
        ?? r14;
        int i14;
        ?? r112;
        ?? r15;
        ?? r16;
        C1446e.b bVar;
        C1446e.b bVar2;
        ?? r10;
        C1446e.b bVar3;
        int i15 = 0;
        this.f6039f0 = 0;
        this.f6041g0 = 0;
        this.f6107h1 = false;
        this.f6108i1 = false;
        int size = this.f6184L0.size();
        int iMax3 = Math.max(0, m7805W());
        int iMax4 = Math.max(0, m7870x());
        C1446e.b[] bVarArr = this.f6027Z;
        boolean z11 = true;
        C1446e.b bVar4 = bVarArr[1];
        C1446e.b bVar5 = bVarArr[0];
        if (this.f6088O0 == 0 && C1452k.m7984b(this.f6105f1, 1)) {
            C3535h.m18724h(this, m7888K1());
            for (int i16 = 0; i16 < size; i16++) {
                C1446e c1446e = this.f6184L0.get(i16);
                if (c1446e.m7845m0() && !(c1446e instanceof C1449h) && !(c1446e instanceof C1442a) && !(c1446e instanceof C1453l) && !c1446e.m7842l0()) {
                    C1446e.b bVarM7864u = c1446e.m7864u(0);
                    C1446e.b bVarM7864u2 = c1446e.m7864u(1);
                    C1446e.b bVar6 = C1446e.b.MATCH_CONSTRAINT;
                    if (bVarM7864u != bVar6 || c1446e.f6072w == 1 || bVarM7864u2 != bVar6 || c1446e.f6074x == 1) {
                        m7877U1(0, c1446e, this.f6089P0, new C3529b.a(), C3529b.a.f15214k);
                    }
                }
            }
        }
        char c11 = 2;
        if (size <= 2 || !((bVar5 == (bVar3 = C1446e.b.WRAP_CONTENT) || bVar4 == bVar3) && C1452k.m7984b(this.f6105f1, Barcode.FORMAT_UPC_E) && C3536i.m18728c(this, m7888K1()))) {
            i10 = iMax4;
            i11 = iMax3;
            z10 = false;
        } else {
            if (bVar5 == bVar3) {
                if (iMax3 >= m7805W() || iMax3 <= 0) {
                    iMax3 = m7805W();
                } else {
                    m7843l1(iMax3);
                    this.f6107h1 = true;
                }
            }
            if (bVar4 == bVar3) {
                if (iMax4 >= m7870x() || iMax4 <= 0) {
                    iMax4 = m7870x();
                } else {
                    m7786M0(iMax4);
                    this.f6108i1 = true;
                }
            }
            i10 = iMax4;
            i11 = iMax3;
            z10 = true;
        }
        boolean z12 = m7898V1(64) || m7898V1(Barcode.FORMAT_ITF);
        C13642d c13642d = this.f6091R0;
        c13642d.f49818i = false;
        c13642d.f49819j = false;
        if (this.f6105f1 != 0 && z12) {
            c13642d.f49819j = true;
        }
        ArrayList<C1446e> arrayList = this.f6184L0;
        C1446e.b bVarM7761A = m7761A();
        C1446e.b bVar7 = C1446e.b.WRAP_CONTENT;
        boolean z13 = bVarM7761A == bVar7 || m7799T() == bVar7;
        m7899W1();
        for (int i17 = 0; i17 < size; i17++) {
            C1446e c1446e2 = this.f6184L0.get(i17);
            if (c1446e2 instanceof C1454m) {
                ((C1454m) c1446e2).mo7906t1();
            }
        }
        boolean zM7898V1 = m7898V1(64);
        ?? r17 = z10;
        int i18 = 0;
        ?? r113 = 1;
        while (r113 != 0) {
            int i19 = i18 + 1;
            try {
                this.f6091R0.m51959E();
                m7899W1();
                m7844m(this.f6091R0);
                int i20 = i15;
                while (i20 < size) {
                    i12 = i15;
                    try {
                        c10 = c11;
                        try {
                            this.f6184L0.get(i20).m7844m(this.f6091R0);
                            i20++;
                            i15 = i12;
                            c11 = c10;
                        } catch (Exception e10) {
                            e = e10;
                            r18 = z11;
                            M7908x1 = r113;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            if (M7908x1 != 0) {
                                M7904b2 = m7904b2(this.f6091R0, C1452k.f6170a);
                            } else {
                                mo7859r1(this.f6091R0, zM7898V1);
                                for (i13 = i12; i13 < size; i13++) {
                                    this.f6184L0.get(i13).mo7859r1(this.f6091R0, zM7898V1);
                                }
                                M7904b2 = i12;
                            }
                            if (z13) {
                                r19 = M7904b2 == true ? 1 : 0;
                            } else {
                                r19 = M7904b2 == true ? 1 : 0;
                            }
                            iMax = Math.max(this.f6053m0, m7805W());
                            r13 = r17;
                            r110 = r19;
                            if (iMax > m7805W()) {
                                m7843l1(iMax);
                                this.f6027Z[i12] = C1446e.b.FIXED;
                                ?? r114 = r18;
                                r110 = r114 == true ? 1 : 0;
                                r13 = r114;
                            }
                            iMax2 = Math.max(this.f6055n0, m7870x());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > m7870x()) {
                                m7786M0(iMax2);
                                this.f6027Z[r18] = C1446e.b.FIXED;
                                ?? r115 = r18;
                                r111 = r115 == true ? 1 : 0;
                                r14 = r115;
                            }
                            if (r14 == 0) {
                                bVar = this.f6027Z[i12];
                                bVar2 = C1446e.b.WRAP_CONTENT;
                                if (bVar == bVar2) {
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                } else {
                                    r10 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                }
                                if (this.f6027Z[r10] == bVar2) {
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    i14 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                i14 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i19 > i14) {
                                r16 = i12;
                            } else {
                                r16 = r112;
                            }
                            i18 = i19;
                            i15 = i12;
                            c11 = c10;
                            z11 = true;
                            r17 = r15;
                            r113 = r16;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        c10 = c11;
                    }
                }
                i12 = i15;
                c10 = c11;
                M7908x1 = m7908x1(this.f6091R0);
                WeakReference<C1445d> weakReference = this.f6110k1;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z11;
                } else {
                    boolean z14 = z11;
                    try {
                        m7880C1(this.f6110k1.get(), this.f6091R0.m51976q(this.f6017P));
                        this.f6110k1 = null;
                        r18 = z14;
                    } catch (Exception e12) {
                        e = e12;
                        M7908x1 = M7908x1;
                        r18 = z14;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference<C1445d> weakReference2 = this.f6112m1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    m7879B1(this.f6112m1.get(), this.f6091R0.m51976q(this.f6019R));
                    this.f6112m1 = null;
                }
                WeakReference<C1445d> weakReference3 = this.f6111l1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    m7880C1(this.f6111l1.get(), this.f6091R0.m51976q(this.f6016O));
                    this.f6111l1 = null;
                }
                WeakReference<C1445d> weakReference4 = this.f6113n1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    m7879B1(this.f6113n1.get(), this.f6091R0.m51976q(this.f6018Q));
                    this.f6113n1 = null;
                }
                if (M7908x1 != 0) {
                    this.f6091R0.m51955A();
                }
            } catch (Exception e13) {
                e = e13;
                i12 = i15;
                r18 = z11;
                c10 = c11;
                M7908x1 = r113;
            }
            if (M7908x1 != 0) {
                M7904b2 = m7904b2(this.f6091R0, C1452k.f6170a);
            } else {
                mo7859r1(this.f6091R0, zM7898V1);
                while (i13 < size) {
                    this.f6184L0.get(i13).mo7859r1(this.f6091R0, zM7898V1);
                }
                M7904b2 = i12;
            }
            if (z13 || i19 >= 8 || !C1452k.f6170a[c10]) {
                r19 = M7904b2 == true ? 1 : 0;
            } else {
                int i21 = i12;
                int iMax5 = i21;
                int iMax6 = iMax5;
                ?? r11 = M7904b2;
                while (i21 < size) {
                    C1446e c1446e3 = this.f6184L0.get(i21);
                    iMax5 = Math.max(iMax5, c1446e3.f6039f0 + c1446e3.m7805W());
                    iMax6 = Math.max(iMax6, c1446e3.f6041g0 + c1446e3.m7870x());
                    i21++;
                    r11 = r11 == true ? 1 : 0;
                }
                ?? r116 = r11;
                int iMax7 = Math.max(this.f6053m0, iMax5);
                int iMax8 = Math.max(this.f6055n0, iMax6);
                C1446e.b bVar8 = C1446e.b.WRAP_CONTENT;
                r17 = r17;
                r19 = r116;
                if (bVar5 == bVar8) {
                    r17 = r17;
                    r19 = r116;
                    if (m7805W() < iMax7) {
                        m7843l1(iMax7);
                        this.f6027Z[i12] = bVar8;
                        ?? r117 = r18;
                        r19 = r117 == true ? 1 : 0;
                        r17 = r117;
                    }
                }
                if (bVar4 == bVar8 && m7870x() < iMax8) {
                    m7786M0(iMax8);
                    this.f6027Z[r18] = bVar8;
                    r17 = r18;
                    r19 = r17 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.f6053m0, m7805W());
            r13 = r17;
            r110 = r19;
            if (iMax > m7805W()) {
                m7843l1(iMax);
                this.f6027Z[i12] = C1446e.b.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.f6055n0, m7870x());
            r14 = r13;
            r111 = r110;
            if (iMax2 > m7870x()) {
                m7786M0(iMax2);
                this.f6027Z[r18] = C1446e.b.FIXED;
                ?? r119 = r18;
                r111 = r119 == true ? 1 : 0;
                r14 = r119;
            }
            if (r14 == 0) {
                bVar = this.f6027Z[i12];
                bVar2 = C1446e.b.WRAP_CONTENT;
                if (bVar == bVar2 || i11 <= 0 || m7805W() <= i11) {
                    r10 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r12 = r18;
                    this.f6107h1 = r12;
                    this.f6027Z[i12] = C1446e.b.FIXED;
                    m7843l1(i11);
                    boolean z15 = r12 == true ? 1 : 0;
                    r111 = z15 ? 1 : 0;
                    r10 = r12;
                    r14 = z15;
                }
                if (this.f6027Z[r10] == bVar2 || i10 <= 0 || m7870x() <= i10) {
                    i14 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.f6108i1 = r10;
                    this.f6027Z[r10] = C1446e.b.FIXED;
                    m7786M0(i10);
                    i14 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                i14 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i19 > i14) {
                r16 = i12;
            } else {
                r16 = r112;
            }
            i18 = i19;
            i15 = i12;
            c11 = c10;
            z11 = true;
            r17 = r15;
            r113 = r16;
        }
        int i22 = i15;
        this.f6184L0 = arrayList;
        if (r17 != 0) {
            C1446e.b[] bVarArr2 = this.f6027Z;
            bVarArr2[i22] = bVar5;
            bVarArr2[1] = bVar4;
        }
        mo7869w0(this.f6091R0.m51981w());
    }

    /* JADX INFO: renamed from: w1 */
    public void m7907w1(C1446e c1446e, int i10) {
        if (i10 == 0) {
            m7909y1(c1446e);
        } else if (i10 == 1) {
            m7881D1(c1446e);
        }
    }

    /* JADX INFO: renamed from: x1 */
    public boolean m7908x1(C13642d c13642d) {
        C1447f c1447f;
        C13642d c13642d2;
        boolean zM7898V1 = m7898V1(64);
        mo7724g(c13642d, zM7898V1);
        int size = this.f6184L0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C1446e c1446e = this.f6184L0.get(i10);
            c1446e.m7800T0(0, false);
            c1446e.m7800T0(1, false);
            if (c1446e instanceof C1442a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                C1446e c1446e2 = this.f6184L0.get(i11);
                if (c1446e2 instanceof C1442a) {
                    ((C1442a) c1446e2).m7733z1();
                }
            }
        }
        this.f6114o1.clear();
        for (int i12 = 0; i12 < size; i12++) {
            C1446e c1446e3 = this.f6184L0.get(i12);
            if (c1446e3.m7825f()) {
                if (c1446e3 instanceof C1453l) {
                    this.f6114o1.add(c1446e3);
                } else {
                    c1446e3.mo7724g(c13642d, zM7898V1);
                }
            }
        }
        while (this.f6114o1.size() > 0) {
            int size2 = this.f6114o1.size();
            Iterator<C1446e> it = this.f6114o1.iterator();
            while (it.hasNext()) {
                C1453l c1453l = (C1453l) it.next();
                if (c1453l.m8002w1(this.f6114o1)) {
                    c1453l.mo7724g(c13642d, zM7898V1);
                    this.f6114o1.remove(c1453l);
                    break;
                }
            }
            if (size2 == this.f6114o1.size()) {
                Iterator<C1446e> it2 = this.f6114o1.iterator();
                while (it2.hasNext()) {
                    it2.next().mo7724g(c13642d, zM7898V1);
                }
                this.f6114o1.clear();
            }
        }
        if (C13642d.f49803s) {
            HashSet<C1446e> hashSet = new HashSet<>();
            for (int i13 = 0; i13 < size; i13++) {
                C1446e c1446e4 = this.f6184L0.get(i13);
                if (!c1446e4.m7825f()) {
                    hashSet.add(c1446e4);
                }
            }
            c1447f = this;
            c13642d2 = c13642d;
            c1447f.m7822e(this, c13642d2, hashSet, m7761A() == C1446e.b.WRAP_CONTENT ? 0 : 1, false);
            for (C1446e c1446e5 : hashSet) {
                C1452k.m7983a(this, c13642d2, c1446e5);
                c1446e5.mo7724g(c13642d2, zM7898V1);
            }
        } else {
            c1447f = this;
            c13642d2 = c13642d;
            for (int i14 = 0; i14 < size; i14++) {
                C1446e c1446e6 = c1447f.f6184L0.get(i14);
                if (c1446e6 instanceof C1447f) {
                    C1446e.b[] bVarArr = c1446e6.f6027Z;
                    C1446e.b bVar = bVarArr[0];
                    C1446e.b bVar2 = bVarArr[1];
                    C1446e.b bVar3 = C1446e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        c1446e6.m7794Q0(C1446e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        c1446e6.m7831h1(C1446e.b.FIXED);
                    }
                    c1446e6.mo7724g(c13642d2, zM7898V1);
                    if (bVar == bVar3) {
                        c1446e6.m7794Q0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        c1446e6.m7831h1(bVar2);
                    }
                } else {
                    C1452k.m7983a(this, c13642d2, c1446e6);
                    if (!c1446e6.m7825f()) {
                        c1446e6.mo7724g(c13642d2, zM7898V1);
                    }
                }
            }
        }
        if (c1447f.f6096W0 > 0) {
            C1443b.m7735b(this, c13642d2, null, 0);
        }
        if (c1447f.f6097X0 > 0) {
            C1443b.m7735b(this, c13642d2, null, 1);
        }
        return true;
    }

    /* JADX INFO: renamed from: y1 */
    public final void m7909y1(C1446e c1446e) {
        int i10 = this.f6096W0 + 1;
        C1444c[] c1444cArr = this.f6099Z0;
        if (i10 >= c1444cArr.length) {
            this.f6099Z0 = (C1444c[]) Arrays.copyOf(c1444cArr, c1444cArr.length * 2);
        }
        this.f6099Z0[this.f6096W0] = new C1444c(c1446e, 0, m7895R1());
        this.f6096W0++;
    }

    /* JADX INFO: renamed from: z1 */
    public void m7910z1(C1445d c1445d) {
        WeakReference<C1445d> weakReference = this.f6113n1;
        if (weakReference == null || weakReference.get() == null || c1445d.m7743e() > this.f6113n1.get().m7743e()) {
            this.f6113n1 = new WeakReference<>(c1445d);
        }
    }
}
