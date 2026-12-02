package p609z1;

import java.util.Arrays;
import java.util.HashMap;
import p038c2.C1445d;
import p038c2.C1446e;

/* JADX INFO: renamed from: z1.d */
/* JADX INFO: loaded from: classes.dex */
public class C13642d {

    /* JADX INFO: renamed from: s */
    public static boolean f49803s = false;

    /* JADX INFO: renamed from: t */
    public static boolean f49804t = true;

    /* JADX INFO: renamed from: u */
    public static boolean f49805u = true;

    /* JADX INFO: renamed from: v */
    public static boolean f49806v = true;

    /* JADX INFO: renamed from: w */
    public static boolean f49807w = false;

    /* JADX INFO: renamed from: x */
    public static long f49808x;

    /* JADX INFO: renamed from: y */
    public static long f49809y;

    /* JADX INFO: renamed from: e */
    public a f49814e;

    /* JADX INFO: renamed from: o */
    public final C13641c f49824o;

    /* JADX INFO: renamed from: r */
    public a f49827r;

    /* JADX INFO: renamed from: a */
    public int f49810a = 1000;

    /* JADX INFO: renamed from: b */
    public boolean f49811b = false;

    /* JADX INFO: renamed from: c */
    public int f49812c = 0;

    /* JADX INFO: renamed from: d */
    public HashMap<String, C13647i> f49813d = null;

    /* JADX INFO: renamed from: f */
    public int f49815f = 32;

    /* JADX INFO: renamed from: g */
    public int f49816g = 32;

    /* JADX INFO: renamed from: i */
    public boolean f49818i = false;

    /* JADX INFO: renamed from: j */
    public boolean f49819j = false;

    /* JADX INFO: renamed from: k */
    public boolean[] f49820k = new boolean[32];

    /* JADX INFO: renamed from: l */
    public int f49821l = 1;

    /* JADX INFO: renamed from: m */
    public int f49822m = 0;

    /* JADX INFO: renamed from: n */
    public int f49823n = 32;

    /* JADX INFO: renamed from: p */
    public C13647i[] f49825p = new C13647i[1000];

    /* JADX INFO: renamed from: q */
    public int f49826q = 0;

    /* JADX INFO: renamed from: h */
    public C13640b[] f49817h = new C13640b[32];

    /* JADX INFO: renamed from: z1.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        C13647i mo51927a(C13642d c13642d, boolean[] zArr);

        /* JADX INFO: renamed from: b */
        void mo51928b(C13647i c13647i);

        /* JADX INFO: renamed from: c */
        void mo51929c(a aVar);

        void clear();

        C13647i getKey();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: z1.d$b */
    public static class b extends C13640b {
        public b(C13641c c13641c) {
            this.f49797e = new C13648j(this, c13641c);
        }
    }

    public C13642d() {
        m51958D();
        C13641c c13641c = new C13641c();
        this.f49824o = c13641c;
        this.f49814e = new C13646h(c13641c);
        if (f49807w) {
            this.f49827r = new b(c13641c);
        } else {
            this.f49827r = new C13640b(c13641c);
        }
    }

    /* JADX INFO: renamed from: s */
    public static C13640b m51953s(C13642d c13642d, C13647i c13647i, C13647i c13647i2, float f10) {
        return c13642d.m51977r().m51936j(c13647i, c13647i2, f10);
    }

    /* JADX INFO: renamed from: x */
    public static C13643e m51954x() {
        return null;
    }

    /* JADX INFO: renamed from: A */
    public void m51955A() {
        if (this.f49814e.isEmpty()) {
            m51973n();
            return;
        }
        if (!this.f49818i && !this.f49819j) {
            m51956B(this.f49814e);
            return;
        }
        for (int i10 = 0; i10 < this.f49822m; i10++) {
            if (!this.f49817h[i10].f49798f) {
                m51956B(this.f49814e);
                return;
            }
        }
        m51973n();
    }

    /* JADX INFO: renamed from: B */
    public void m51956B(a aVar) {
        m51979u(aVar);
        m51957C(aVar, false);
        m51973n();
    }

    /* JADX INFO: renamed from: C */
    public final int m51957C(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f49821l; i10++) {
            this.f49820k[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 < this.f49821l * 2) {
                if (aVar.getKey() != null) {
                    this.f49820k[aVar.getKey().f49843c] = true;
                }
                C13647i c13647iMo51927a = aVar.mo51927a(this, this.f49820k);
                if (c13647iMo51927a != null) {
                    boolean[] zArr = this.f49820k;
                    int i12 = c13647iMo51927a.f49843c;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (c13647iMo51927a != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.f49822m; i14++) {
                        C13640b c13640b = this.f49817h[i14];
                        if (c13640b.f49793a.f49850j != C13647i.a.UNRESTRICTED && !c13640b.f49798f && c13640b.m51946t(c13647iMo51927a)) {
                            float fMo51912a = c13640b.f49797e.mo51912a(c13647iMo51927a);
                            if (fMo51912a < 0.0f) {
                                float f11 = (-c13640b.f49794b) / fMo51912a;
                                if (f11 < f10) {
                                    i13 = i14;
                                    f10 = f11;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        C13640b c13640b2 = this.f49817h[i13];
                        c13640b2.f49793a.f49844d = -1;
                        c13640b2.m51950x(c13647iMo51927a);
                        C13647i c13647i = c13640b2.f49793a;
                        c13647i.f49844d = i13;
                        c13647i.m52003m(this, c13640b2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    /* JADX INFO: renamed from: D */
    public final void m51958D() {
        int i10 = 0;
        if (f49807w) {
            while (i10 < this.f49822m) {
                C13640b c13640b = this.f49817h[i10];
                if (c13640b != null) {
                    this.f49824o.f49799a.mo51984a(c13640b);
                }
                this.f49817h[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f49822m) {
            C13640b c13640b2 = this.f49817h[i10];
            if (c13640b2 != null) {
                this.f49824o.f49800b.mo51984a(c13640b2);
            }
            this.f49817h[i10] = null;
            i10++;
        }
    }

    /* JADX INFO: renamed from: E */
    public void m51959E() {
        C13641c c13641c;
        int i10 = 0;
        while (true) {
            c13641c = this.f49824o;
            C13647i[] c13647iArr = c13641c.f49802d;
            if (i10 >= c13647iArr.length) {
                break;
            }
            C13647i c13647i = c13647iArr[i10];
            if (c13647i != null) {
                c13647i.m52000e();
            }
            i10++;
        }
        c13641c.f49801c.mo51986c(this.f49825p, this.f49826q);
        this.f49826q = 0;
        Arrays.fill(this.f49824o.f49802d, (Object) null);
        HashMap<String, C13647i> map = this.f49813d;
        if (map != null) {
            map.clear();
        }
        this.f49812c = 0;
        this.f49814e.clear();
        this.f49821l = 1;
        for (int i11 = 0; i11 < this.f49822m; i11++) {
            C13640b c13640b = this.f49817h[i11];
            if (c13640b != null) {
                c13640b.f49795c = false;
            }
        }
        m51958D();
        this.f49822m = 0;
        if (f49807w) {
            this.f49827r = new b(this.f49824o);
        } else {
            this.f49827r = new C13640b(this.f49824o);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C13647i m51960a(C13647i.a aVar, String str) {
        C13647i c13647iMo51985b = this.f49824o.f49801c.mo51985b();
        if (c13647iMo51985b == null) {
            c13647iMo51985b = new C13647i(aVar, str);
            c13647iMo51985b.m52002k(aVar, str);
        } else {
            c13647iMo51985b.m52000e();
            c13647iMo51985b.m52002k(aVar, str);
        }
        int i10 = this.f49826q;
        int i11 = this.f49810a;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            this.f49810a = i12;
            this.f49825p = (C13647i[]) Arrays.copyOf(this.f49825p, i12);
        }
        C13647i[] c13647iArr = this.f49825p;
        int i13 = this.f49826q;
        this.f49826q = i13 + 1;
        c13647iArr[i13] = c13647iMo51985b;
        return c13647iMo51985b;
    }

    /* JADX INFO: renamed from: b */
    public void m51961b(C1446e c1446e, C1446e c1446e2, float f10, int i10) {
        C1445d.a aVar = C1445d.a.LEFT;
        C13647i c13647iM51976q = m51976q(c1446e.mo7849o(aVar));
        C1445d.a aVar2 = C1445d.a.TOP;
        C13647i c13647iM51976q2 = m51976q(c1446e.mo7849o(aVar2));
        C1445d.a aVar3 = C1445d.a.RIGHT;
        C13647i c13647iM51976q3 = m51976q(c1446e.mo7849o(aVar3));
        C1445d.a aVar4 = C1445d.a.BOTTOM;
        C13647i c13647iM51976q4 = m51976q(c1446e.mo7849o(aVar4));
        C13647i c13647iM51976q5 = m51976q(c1446e2.mo7849o(aVar));
        C13647i c13647iM51976q6 = m51976q(c1446e2.mo7849o(aVar2));
        C13647i c13647iM51976q7 = m51976q(c1446e2.mo7849o(aVar3));
        C13647i c13647iM51976q8 = m51976q(c1446e2.mo7849o(aVar4));
        C13640b c13640bM51977r = m51977r();
        double d10 = f10;
        double d11 = i10;
        c13640bM51977r.m51943q(c13647iM51976q2, c13647iM51976q4, c13647iM51976q6, c13647iM51976q8, (float) (Math.sin(d10) * d11));
        m51963d(c13640bM51977r);
        C13640b c13640bM51977r2 = m51977r();
        c13640bM51977r2.m51943q(c13647iM51976q, c13647iM51976q3, c13647iM51976q5, c13647iM51976q7, (float) (Math.cos(d10) * d11));
        m51963d(c13640bM51977r2);
    }

    /* JADX INFO: renamed from: c */
    public void m51962c(C13647i c13647i, C13647i c13647i2, int i10, float f10, C13647i c13647i3, C13647i c13647i4, int i11, int i12) {
        C13640b c13640bM51977r = m51977r();
        c13640bM51977r.m51934h(c13647i, c13647i2, i10, f10, c13647i3, c13647i4, i11);
        if (i12 != 8) {
            c13640bM51977r.m51930d(this, i12);
        }
        m51963d(c13640bM51977r);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    /* JADX INFO: renamed from: d */
    public void m51963d(C13640b c13640b) {
        C13647i c13647iM51948v;
        if (c13640b == null) {
            return;
        }
        boolean z10 = true;
        if (this.f49822m + 1 >= this.f49823n || this.f49821l + 1 >= this.f49816g) {
            m51983z();
        }
        boolean z11 = false;
        if (!c13640b.f49798f) {
            c13640b.m51926D(this);
            if (c13640b.isEmpty()) {
                return;
            }
            c13640b.m51944r();
            if (c13640b.m51932f(this)) {
                C13647i c13647iM51975p = m51975p();
                c13640b.f49793a = c13647iM51975p;
                int i10 = this.f49822m;
                m51971l(c13640b);
                if (this.f49822m == i10 + 1) {
                    this.f49827r.mo51929c(c13640b);
                    m51957C(this.f49827r, true);
                    if (c13647iM51975p.f49844d == -1) {
                        if (c13640b.f49793a == c13647iM51975p && (c13647iM51948v = c13640b.m51948v(c13647iM51975p)) != null) {
                            c13640b.m51950x(c13647iM51948v);
                        }
                        if (!c13640b.f49798f) {
                            c13640b.f49793a.m52003m(this, c13640b);
                        }
                        if (f49807w) {
                            this.f49824o.f49799a.mo51984a(c13640b);
                        } else {
                            this.f49824o.f49800b.mo51984a(c13640b);
                        }
                        this.f49822m--;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!c13640b.m51945s()) {
                return;
            } else {
                z11 = z10;
            }
        }
        if (z11) {
            return;
        }
        m51971l(c13640b);
    }

    /* JADX INFO: renamed from: e */
    public C13640b m51964e(C13647i c13647i, C13647i c13647i2, int i10, int i11) {
        if (f49804t && i11 == 8 && c13647i2.f49847g && c13647i.f49844d == -1) {
            c13647i.m52001h(this, c13647i2.f49846f + i10);
            return null;
        }
        C13640b c13640bM51977r = m51977r();
        c13640bM51977r.m51940n(c13647i, c13647i2, i10);
        if (i11 != 8) {
            c13640bM51977r.m51930d(this, i11);
        }
        m51963d(c13640bM51977r);
        return c13640bM51977r;
    }

    /* JADX INFO: renamed from: f */
    public void m51965f(C13647i c13647i, int i10) {
        if (f49804t && c13647i.f49844d == -1) {
            float f10 = i10;
            c13647i.m52001h(this, f10);
            for (int i11 = 0; i11 < this.f49812c + 1; i11++) {
                C13647i c13647i2 = this.f49824o.f49802d[i11];
                if (c13647i2 != null && c13647i2.f49854n && c13647i2.f49855o == c13647i.f49843c) {
                    c13647i2.m52001h(this, c13647i2.f49856p + f10);
                }
            }
            return;
        }
        int i12 = c13647i.f49844d;
        if (i12 == -1) {
            C13640b c13640bM51977r = m51977r();
            c13640bM51977r.m51935i(c13647i, i10);
            m51963d(c13640bM51977r);
            return;
        }
        C13640b c13640b = this.f49817h[i12];
        if (c13640b.f49798f) {
            c13640b.f49794b = i10;
            return;
        }
        if (c13640b.f49797e.mo51919h() == 0) {
            c13640b.f49798f = true;
            c13640b.f49794b = i10;
        } else {
            C13640b c13640bM51977r2 = m51977r();
            c13640bM51977r2.m51939m(c13647i, i10);
            m51963d(c13640bM51977r2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m51966g(C13647i c13647i, C13647i c13647i2, int i10, boolean z10) {
        C13640b c13640bM51977r = m51977r();
        C13647i c13647iM51978t = m51978t();
        c13647iM51978t.f49845e = 0;
        c13640bM51977r.m51941o(c13647i, c13647i2, c13647iM51978t, i10);
        m51963d(c13640bM51977r);
    }

    /* JADX INFO: renamed from: h */
    public void m51967h(C13647i c13647i, C13647i c13647i2, int i10, int i11) {
        C13640b c13640bM51977r = m51977r();
        C13647i c13647iM51978t = m51978t();
        c13647iM51978t.f49845e = 0;
        c13640bM51977r.m51941o(c13647i, c13647i2, c13647iM51978t, i10);
        if (i11 != 8) {
            m51972m(c13640bM51977r, (int) (c13640bM51977r.f49797e.mo51912a(c13647iM51978t) * (-1.0f)), i11);
        }
        m51963d(c13640bM51977r);
    }

    /* JADX INFO: renamed from: i */
    public void m51968i(C13647i c13647i, C13647i c13647i2, int i10, boolean z10) {
        C13640b c13640bM51977r = m51977r();
        C13647i c13647iM51978t = m51978t();
        c13647iM51978t.f49845e = 0;
        c13640bM51977r.m51942p(c13647i, c13647i2, c13647iM51978t, i10);
        m51963d(c13640bM51977r);
    }

    /* JADX INFO: renamed from: j */
    public void m51969j(C13647i c13647i, C13647i c13647i2, int i10, int i11) {
        C13640b c13640bM51977r = m51977r();
        C13647i c13647iM51978t = m51978t();
        c13647iM51978t.f49845e = 0;
        c13640bM51977r.m51942p(c13647i, c13647i2, c13647iM51978t, i10);
        if (i11 != 8) {
            m51972m(c13640bM51977r, (int) (c13640bM51977r.f49797e.mo51912a(c13647iM51978t) * (-1.0f)), i11);
        }
        m51963d(c13640bM51977r);
    }

    /* JADX INFO: renamed from: k */
    public void m51970k(C13647i c13647i, C13647i c13647i2, C13647i c13647i3, C13647i c13647i4, float f10, int i10) {
        C13640b c13640bM51977r = m51977r();
        c13640bM51977r.m51937k(c13647i, c13647i2, c13647i3, c13647i4, f10);
        if (i10 != 8) {
            c13640bM51977r.m51930d(this, i10);
        }
        m51963d(c13640bM51977r);
    }

    /* JADX INFO: renamed from: l */
    public final void m51971l(C13640b c13640b) {
        int i10;
        if (f49805u && c13640b.f49798f) {
            c13640b.f49793a.m52001h(this, c13640b.f49794b);
        } else {
            C13640b[] c13640bArr = this.f49817h;
            int i11 = this.f49822m;
            c13640bArr[i11] = c13640b;
            C13647i c13647i = c13640b.f49793a;
            c13647i.f49844d = i11;
            this.f49822m = i11 + 1;
            c13647i.m52003m(this, c13640b);
        }
        if (f49805u && this.f49811b) {
            int i12 = 0;
            while (i12 < this.f49822m) {
                if (this.f49817h[i12] == null) {
                    System.out.println("WTF");
                }
                C13640b c13640b2 = this.f49817h[i12];
                if (c13640b2 != null && c13640b2.f49798f) {
                    c13640b2.f49793a.m52001h(this, c13640b2.f49794b);
                    if (f49807w) {
                        this.f49824o.f49799a.mo51984a(c13640b2);
                    } else {
                        this.f49824o.f49800b.mo51984a(c13640b2);
                    }
                    this.f49817h[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f49822m;
                        if (i13 >= i10) {
                            break;
                        }
                        C13640b[] c13640bArr2 = this.f49817h;
                        int i15 = i13 - 1;
                        C13640b c13640b3 = c13640bArr2[i13];
                        c13640bArr2[i15] = c13640b3;
                        C13647i c13647i2 = c13640b3.f49793a;
                        if (c13647i2.f49844d == i13) {
                            c13647i2.f49844d = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f49817h[i14] = null;
                    }
                    this.f49822m = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f49811b = false;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m51972m(C13640b c13640b, int i10, int i11) {
        c13640b.m51931e(m51974o(i11, null), i10);
    }

    /* JADX INFO: renamed from: n */
    public final void m51973n() {
        for (int i10 = 0; i10 < this.f49822m; i10++) {
            C13640b c13640b = this.f49817h[i10];
            c13640b.f49793a.f49846f = c13640b.f49794b;
        }
    }

    /* JADX INFO: renamed from: o */
    public C13647i m51974o(int i10, String str) {
        if (this.f49821l + 1 >= this.f49816g) {
            m51983z();
        }
        C13647i c13647iM51960a = m51960a(C13647i.a.ERROR, str);
        int i11 = this.f49812c + 1;
        this.f49812c = i11;
        this.f49821l++;
        c13647iM51960a.f49843c = i11;
        c13647iM51960a.f49845e = i10;
        this.f49824o.f49802d[i11] = c13647iM51960a;
        this.f49814e.mo51928b(c13647iM51960a);
        return c13647iM51960a;
    }

    /* JADX INFO: renamed from: p */
    public C13647i m51975p() {
        if (this.f49821l + 1 >= this.f49816g) {
            m51983z();
        }
        C13647i c13647iM51960a = m51960a(C13647i.a.SLACK, null);
        int i10 = this.f49812c + 1;
        this.f49812c = i10;
        this.f49821l++;
        c13647iM51960a.f49843c = i10;
        this.f49824o.f49802d[i10] = c13647iM51960a;
        return c13647iM51960a;
    }

    /* JADX INFO: renamed from: q */
    public C13647i m51976q(Object obj) {
        C13647i c13647iM7747i = null;
        if (obj == null) {
            return null;
        }
        if (this.f49821l + 1 >= this.f49816g) {
            m51983z();
        }
        if (obj instanceof C1445d) {
            C1445d c1445d = (C1445d) obj;
            c13647iM7747i = c1445d.m7747i();
            if (c13647iM7747i == null) {
                c1445d.m7757s(this.f49824o);
                c13647iM7747i = c1445d.m7747i();
            }
            int i10 = c13647iM7747i.f49843c;
            if (i10 != -1 && i10 <= this.f49812c && this.f49824o.f49802d[i10] != null) {
                return c13647iM7747i;
            }
            if (i10 != -1) {
                c13647iM7747i.m52000e();
            }
            int i11 = this.f49812c + 1;
            this.f49812c = i11;
            this.f49821l++;
            c13647iM7747i.f49843c = i11;
            c13647iM7747i.f49850j = C13647i.a.UNRESTRICTED;
            this.f49824o.f49802d[i11] = c13647iM7747i;
        }
        return c13647iM7747i;
    }

    /* JADX INFO: renamed from: r */
    public C13640b m51977r() {
        C13640b c13640bMo51985b;
        if (f49807w) {
            c13640bMo51985b = this.f49824o.f49799a.mo51985b();
            if (c13640bMo51985b == null) {
                c13640bMo51985b = new b(this.f49824o);
                f49809y++;
            } else {
                c13640bMo51985b.m51951y();
            }
        } else {
            c13640bMo51985b = this.f49824o.f49800b.mo51985b();
            if (c13640bMo51985b == null) {
                c13640bMo51985b = new C13640b(this.f49824o);
                f49808x++;
            } else {
                c13640bMo51985b.m51951y();
            }
        }
        C13647i.m51996c();
        return c13640bMo51985b;
    }

    /* JADX INFO: renamed from: t */
    public C13647i m51978t() {
        if (this.f49821l + 1 >= this.f49816g) {
            m51983z();
        }
        C13647i c13647iM51960a = m51960a(C13647i.a.SLACK, null);
        int i10 = this.f49812c + 1;
        this.f49812c = i10;
        this.f49821l++;
        c13647iM51960a.f49843c = i10;
        this.f49824o.f49802d[i10] = c13647iM51960a;
        return c13647iM51960a;
    }

    /* JADX INFO: renamed from: u */
    public final int m51979u(a aVar) {
        float f10;
        for (int i10 = 0; i10 < this.f49822m; i10++) {
            C13640b c13640b = this.f49817h[i10];
            if (c13640b.f49793a.f49850j != C13647i.a.UNRESTRICTED) {
                float f11 = 0.0f;
                if (c13640b.f49794b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11++;
                        float f12 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (true) {
                            if (i12 >= this.f49822m) {
                                break;
                            }
                            C13640b c13640b2 = this.f49817h[i12];
                            if (c13640b2.f49793a.f49850j == C13647i.a.UNRESTRICTED || c13640b2.f49798f || c13640b2.f49794b >= f11) {
                                f10 = f11;
                            } else if (f49806v) {
                                int iMo51919h = c13640b2.f49797e.mo51919h();
                                int i16 = 0;
                                while (i16 < iMo51919h) {
                                    C13647i c13647iMo51913b = c13640b2.f49797e.mo51913b(i16);
                                    float fMo51912a = c13640b2.f49797e.mo51912a(c13647iMo51913b);
                                    if (fMo51912a > f11) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f13 = c13647iMo51913b.f49848h[i17] / fMo51912a;
                                            if ((f13 < f12 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i14 = c13647iMo51913b.f49843c;
                                                i13 = i12;
                                                f12 = f13;
                                            }
                                        }
                                    }
                                    i16++;
                                    f11 = f11;
                                }
                                f10 = f11;
                            } else {
                                f10 = f11;
                                for (int i18 = 1; i18 < this.f49821l; i18++) {
                                    C13647i c13647i = this.f49824o.f49802d[i18];
                                    float fMo51912a2 = c13640b2.f49797e.mo51912a(c13647i);
                                    if (fMo51912a2 > f10) {
                                        for (int i19 = 0; i19 < 9; i19++) {
                                            float f14 = c13647i.f49848h[i19] / fMo51912a2;
                                            if ((f14 < f12 && i19 == i15) || i19 > i15) {
                                                i15 = i19;
                                                i13 = i12;
                                                i14 = i18;
                                                f12 = f14;
                                            }
                                        }
                                    }
                                }
                            }
                            i12++;
                            f11 = f10;
                        }
                        float f15 = f11;
                        if (i13 != -1) {
                            C13640b c13640b3 = this.f49817h[i13];
                            c13640b3.f49793a.f49844d = -1;
                            c13640b3.m51950x(this.f49824o.f49802d[i14]);
                            C13647i c13647i2 = c13640b3.f49793a;
                            c13647i2.f49844d = i13;
                            c13647i2.m52003m(this, c13640b3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f49821l / 2) {
                            z10 = true;
                        }
                        f11 = f15;
                    }
                    return i11;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: v */
    public void m51980v(C13643e c13643e) {
    }

    /* JADX INFO: renamed from: w */
    public C13641c m51981w() {
        return this.f49824o;
    }

    /* JADX INFO: renamed from: y */
    public int m51982y(Object obj) {
        C13647i c13647iM7747i = ((C1445d) obj).m7747i();
        if (c13647iM7747i != null) {
            return (int) (c13647iM7747i.f49846f + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public final void m51983z() {
        int i10 = this.f49815f * 2;
        this.f49815f = i10;
        this.f49817h = (C13640b[]) Arrays.copyOf(this.f49817h, i10);
        C13641c c13641c = this.f49824o;
        c13641c.f49802d = (C13647i[]) Arrays.copyOf(c13641c.f49802d, this.f49815f);
        int i11 = this.f49815f;
        this.f49820k = new boolean[i11];
        this.f49816g = i11;
        this.f49823n = i11;
    }
}
