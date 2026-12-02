package p609z1;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;

/* JADX INFO: renamed from: z1.b */
/* JADX INFO: loaded from: classes.dex */
public class C13640b implements C13642d.a {

    /* JADX INFO: renamed from: e */
    public a f49797e;

    /* JADX INFO: renamed from: a */
    public C13647i f49793a = null;

    /* JADX INFO: renamed from: b */
    public float f49794b = 0.0f;

    /* JADX INFO: renamed from: c */
    public boolean f49795c = false;

    /* JADX INFO: renamed from: d */
    public ArrayList<C13647i> f49796d = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public boolean f49798f = false;

    /* JADX INFO: renamed from: z1.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        float mo51912a(C13647i c13647i);

        /* JADX INFO: renamed from: b */
        C13647i mo51913b(int i10);

        /* JADX INFO: renamed from: c */
        void mo51914c(C13647i c13647i, float f10);

        void clear();

        /* JADX INFO: renamed from: d */
        void mo51915d();

        /* JADX INFO: renamed from: e */
        float mo51916e(C13640b c13640b, boolean z10);

        /* JADX INFO: renamed from: f */
        void mo51917f(C13647i c13647i, float f10, boolean z10);

        /* JADX INFO: renamed from: g */
        boolean mo51918g(C13647i c13647i);

        /* JADX INFO: renamed from: h */
        int mo51919h();

        /* JADX INFO: renamed from: i */
        float mo51920i(int i10);

        /* JADX INFO: renamed from: j */
        float mo51921j(C13647i c13647i, boolean z10);

        /* JADX INFO: renamed from: k */
        void mo51922k(float f10);
    }

    public C13640b() {
    }

    /* JADX INFO: renamed from: A */
    public void m51923A(C13642d c13642d, C13647i c13647i, boolean z10) {
        if (c13647i == null || !c13647i.f49847g) {
            return;
        }
        this.f49794b += c13647i.f49846f * this.f49797e.mo51912a(c13647i);
        this.f49797e.mo51921j(c13647i, z10);
        if (z10) {
            c13647i.m51999d(this);
        }
        if (C13642d.f49805u && this.f49797e.mo51919h() == 0) {
            this.f49798f = true;
            c13642d.f49811b = true;
        }
    }

    /* JADX INFO: renamed from: B */
    public void mo51924B(C13642d c13642d, C13640b c13640b, boolean z10) {
        this.f49794b += c13640b.f49794b * this.f49797e.mo51916e(c13640b, z10);
        if (z10) {
            c13640b.f49793a.m51999d(this);
        }
        if (C13642d.f49805u && this.f49793a != null && this.f49797e.mo51919h() == 0) {
            this.f49798f = true;
            c13642d.f49811b = true;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m51925C(C13642d c13642d, C13647i c13647i, boolean z10) {
        if (c13647i == null || !c13647i.f49854n) {
            return;
        }
        float fMo51912a = this.f49797e.mo51912a(c13647i);
        this.f49794b += c13647i.f49856p * fMo51912a;
        this.f49797e.mo51921j(c13647i, z10);
        if (z10) {
            c13647i.m51999d(this);
        }
        this.f49797e.mo51917f(c13642d.f49824o.f49802d[c13647i.f49855o], fMo51912a, z10);
        if (C13642d.f49805u && this.f49797e.mo51919h() == 0) {
            this.f49798f = true;
            c13642d.f49811b = true;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m51926D(C13642d c13642d) {
        if (c13642d.f49817h.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int iMo51919h = this.f49797e.mo51919h();
            for (int i10 = 0; i10 < iMo51919h; i10++) {
                C13647i c13647iMo51913b = this.f49797e.mo51913b(i10);
                if (c13647iMo51913b.f49844d != -1 || c13647iMo51913b.f49847g || c13647iMo51913b.f49854n) {
                    this.f49796d.add(c13647iMo51913b);
                }
            }
            int size = this.f49796d.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    C13647i c13647i = this.f49796d.get(i11);
                    if (c13647i.f49847g) {
                        m51923A(c13642d, c13647i, true);
                    } else if (c13647i.f49854n) {
                        m51925C(c13642d, c13647i, true);
                    } else {
                        mo51924B(c13642d, c13642d.f49817h[c13647i.f49844d], true);
                    }
                }
                this.f49796d.clear();
            } else {
                z10 = true;
            }
        }
        if (C13642d.f49805u && this.f49793a != null && this.f49797e.mo51919h() == 0) {
            this.f49798f = true;
            c13642d.f49811b = true;
        }
    }

    @Override // p609z1.C13642d.a
    /* JADX INFO: renamed from: a */
    public C13647i mo51927a(C13642d c13642d, boolean[] zArr) {
        return m51949w(zArr, null);
    }

    @Override // p609z1.C13642d.a
    /* JADX INFO: renamed from: b */
    public void mo51928b(C13647i c13647i) {
        int i10 = c13647i.f49845e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f49797e.mo51914c(c13647i, f10);
    }

    @Override // p609z1.C13642d.a
    /* JADX INFO: renamed from: c */
    public void mo51929c(C13642d.a aVar) {
        if (aVar instanceof C13640b) {
            C13640b c13640b = (C13640b) aVar;
            this.f49793a = null;
            this.f49797e.clear();
            for (int i10 = 0; i10 < c13640b.f49797e.mo51919h(); i10++) {
                this.f49797e.mo51917f(c13640b.f49797e.mo51913b(i10), c13640b.f49797e.mo51920i(i10), true);
            }
        }
    }

    @Override // p609z1.C13642d.a
    public void clear() {
        this.f49797e.clear();
        this.f49793a = null;
        this.f49794b = 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public C13640b m51930d(C13642d c13642d, int i10) {
        this.f49797e.mo51914c(c13642d.m51974o(i10, "ep"), 1.0f);
        this.f49797e.mo51914c(c13642d.m51974o(i10, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C13640b m51931e(C13647i c13647i, int i10) {
        this.f49797e.mo51914c(c13647i, i10);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public boolean m51932f(C13642d c13642d) {
        boolean z10;
        C13647i c13647iM51933g = m51933g(c13642d);
        if (c13647iM51933g == null) {
            z10 = true;
        } else {
            m51950x(c13647iM51933g);
            z10 = false;
        }
        if (this.f49797e.mo51919h() == 0) {
            this.f49798f = true;
        }
        return z10;
    }

    /* JADX INFO: renamed from: g */
    public C13647i m51933g(C13642d c13642d) {
        int iMo51919h = this.f49797e.mo51919h();
        C13647i c13647i = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        C13647i c13647i2 = null;
        for (int i10 = 0; i10 < iMo51919h; i10++) {
            float fMo51920i = this.f49797e.mo51920i(i10);
            C13647i c13647iMo51913b = this.f49797e.mo51913b(i10);
            if (c13647iMo51913b.f49850j == C13647i.a.UNRESTRICTED) {
                if (c13647i == null || f10 > fMo51920i) {
                    boolean zM51947u = m51947u(c13647iMo51913b, c13642d);
                    z10 = zM51947u;
                    f10 = fMo51920i;
                    c13647i = c13647iMo51913b;
                } else if (!z10 && m51947u(c13647iMo51913b, c13642d)) {
                    f10 = fMo51920i;
                    c13647i = c13647iMo51913b;
                    z10 = true;
                }
            } else if (c13647i == null && fMo51920i < 0.0f) {
                if (c13647i2 == null || f11 > fMo51920i) {
                    boolean zM51947u2 = m51947u(c13647iMo51913b, c13642d);
                    z11 = zM51947u2;
                    f11 = fMo51920i;
                    c13647i2 = c13647iMo51913b;
                } else if (!z11 && m51947u(c13647iMo51913b, c13642d)) {
                    f11 = fMo51920i;
                    c13647i2 = c13647iMo51913b;
                    z11 = true;
                }
            }
        }
        return c13647i != null ? c13647i : c13647i2;
    }

    @Override // p609z1.C13642d.a
    public C13647i getKey() {
        return this.f49793a;
    }

    /* JADX INFO: renamed from: h */
    public C13640b m51934h(C13647i c13647i, C13647i c13647i2, int i10, float f10, C13647i c13647i3, C13647i c13647i4, int i11) {
        if (c13647i2 == c13647i3) {
            this.f49797e.mo51914c(c13647i, 1.0f);
            this.f49797e.mo51914c(c13647i4, 1.0f);
            this.f49797e.mo51914c(c13647i2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f49797e.mo51914c(c13647i, 1.0f);
            this.f49797e.mo51914c(c13647i2, -1.0f);
            this.f49797e.mo51914c(c13647i3, -1.0f);
            this.f49797e.mo51914c(c13647i4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f49794b = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= 0.0f) {
                this.f49797e.mo51914c(c13647i, -1.0f);
                this.f49797e.mo51914c(c13647i2, 1.0f);
                this.f49794b = i10;
                return this;
            }
            if (f10 >= 1.0f) {
                this.f49797e.mo51914c(c13647i4, -1.0f);
                this.f49797e.mo51914c(c13647i3, 1.0f);
                this.f49794b = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            this.f49797e.mo51914c(c13647i, f11 * 1.0f);
            this.f49797e.mo51914c(c13647i2, f11 * (-1.0f));
            this.f49797e.mo51914c(c13647i3, (-1.0f) * f10);
            this.f49797e.mo51914c(c13647i4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f49794b = ((-i10) * f11) + (i11 * f10);
                return this;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C13640b m51935i(C13647i c13647i, int i10) {
        this.f49793a = c13647i;
        float f10 = i10;
        c13647i.f49846f = f10;
        this.f49794b = f10;
        this.f49798f = true;
        return this;
    }

    @Override // p609z1.C13642d.a
    public boolean isEmpty() {
        return this.f49793a == null && this.f49794b == 0.0f && this.f49797e.mo51919h() == 0;
    }

    /* JADX INFO: renamed from: j */
    public C13640b m51936j(C13647i c13647i, C13647i c13647i2, float f10) {
        this.f49797e.mo51914c(c13647i, -1.0f);
        this.f49797e.mo51914c(c13647i2, f10);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C13640b m51937k(C13647i c13647i, C13647i c13647i2, C13647i c13647i3, C13647i c13647i4, float f10) {
        this.f49797e.mo51914c(c13647i, -1.0f);
        this.f49797e.mo51914c(c13647i2, 1.0f);
        this.f49797e.mo51914c(c13647i3, f10);
        this.f49797e.mo51914c(c13647i4, -f10);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C13640b m51938l(float f10, float f11, float f12, C13647i c13647i, C13647i c13647i2, C13647i c13647i3, C13647i c13647i4) {
        this.f49794b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f49797e.mo51914c(c13647i, 1.0f);
            this.f49797e.mo51914c(c13647i2, -1.0f);
            this.f49797e.mo51914c(c13647i4, 1.0f);
            this.f49797e.mo51914c(c13647i3, -1.0f);
            return this;
        }
        if (f10 == 0.0f) {
            this.f49797e.mo51914c(c13647i, 1.0f);
            this.f49797e.mo51914c(c13647i2, -1.0f);
            return this;
        }
        if (f12 == 0.0f) {
            this.f49797e.mo51914c(c13647i3, 1.0f);
            this.f49797e.mo51914c(c13647i4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.f49797e.mo51914c(c13647i, 1.0f);
        this.f49797e.mo51914c(c13647i2, -1.0f);
        this.f49797e.mo51914c(c13647i4, f13);
        this.f49797e.mo51914c(c13647i3, -f13);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C13640b m51939m(C13647i c13647i, int i10) {
        if (i10 < 0) {
            this.f49794b = i10 * (-1);
            this.f49797e.mo51914c(c13647i, 1.0f);
            return this;
        }
        this.f49794b = i10;
        this.f49797e.mo51914c(c13647i, -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C13640b m51940n(C13647i c13647i, C13647i c13647i2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f49794b = i10;
        }
        if (z10) {
            this.f49797e.mo51914c(c13647i, 1.0f);
            this.f49797e.mo51914c(c13647i2, -1.0f);
            return this;
        }
        this.f49797e.mo51914c(c13647i, -1.0f);
        this.f49797e.mo51914c(c13647i2, 1.0f);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C13640b m51941o(C13647i c13647i, C13647i c13647i2, C13647i c13647i3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f49794b = i10;
        }
        if (z10) {
            this.f49797e.mo51914c(c13647i, 1.0f);
            this.f49797e.mo51914c(c13647i2, -1.0f);
            this.f49797e.mo51914c(c13647i3, -1.0f);
            return this;
        }
        this.f49797e.mo51914c(c13647i, -1.0f);
        this.f49797e.mo51914c(c13647i2, 1.0f);
        this.f49797e.mo51914c(c13647i3, 1.0f);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C13640b m51942p(C13647i c13647i, C13647i c13647i2, C13647i c13647i3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f49794b = i10;
        }
        if (z10) {
            this.f49797e.mo51914c(c13647i, 1.0f);
            this.f49797e.mo51914c(c13647i2, -1.0f);
            this.f49797e.mo51914c(c13647i3, 1.0f);
            return this;
        }
        this.f49797e.mo51914c(c13647i, -1.0f);
        this.f49797e.mo51914c(c13647i2, 1.0f);
        this.f49797e.mo51914c(c13647i3, -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C13640b m51943q(C13647i c13647i, C13647i c13647i2, C13647i c13647i3, C13647i c13647i4, float f10) {
        this.f49797e.mo51914c(c13647i3, 0.5f);
        this.f49797e.mo51914c(c13647i4, 0.5f);
        this.f49797e.mo51914c(c13647i, -0.5f);
        this.f49797e.mo51914c(c13647i2, -0.5f);
        this.f49794b = -f10;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public void m51944r() {
        float f10 = this.f49794b;
        if (f10 < 0.0f) {
            this.f49794b = f10 * (-1.0f);
            this.f49797e.mo51915d();
        }
    }

    /* JADX INFO: renamed from: s */
    public boolean m51945s() {
        C13647i c13647i = this.f49793a;
        if (c13647i != null) {
            return c13647i.f49850j == C13647i.a.UNRESTRICTED || this.f49794b >= 0.0f;
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public boolean m51946t(C13647i c13647i) {
        return this.f49797e.mo51918g(c13647i);
    }

    public String toString() {
        return m51952z();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m51947u(C13647i c13647i, C13642d c13642d) {
        return c13647i.f49853m <= 1;
    }

    /* JADX INFO: renamed from: v */
    public C13647i m51948v(C13647i c13647i) {
        return m51949w(null, c13647i);
    }

    /* JADX INFO: renamed from: w */
    public final C13647i m51949w(boolean[] zArr, C13647i c13647i) {
        C13647i.a aVar;
        int iMo51919h = this.f49797e.mo51919h();
        C13647i c13647i2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iMo51919h; i10++) {
            float fMo51920i = this.f49797e.mo51920i(i10);
            if (fMo51920i < 0.0f) {
                C13647i c13647iMo51913b = this.f49797e.mo51913b(i10);
                if ((zArr == null || !zArr[c13647iMo51913b.f49843c]) && c13647iMo51913b != c13647i && (((aVar = c13647iMo51913b.f49850j) == C13647i.a.SLACK || aVar == C13647i.a.ERROR) && fMo51920i < f10)) {
                    f10 = fMo51920i;
                    c13647i2 = c13647iMo51913b;
                }
            }
        }
        return c13647i2;
    }

    /* JADX INFO: renamed from: x */
    public void m51950x(C13647i c13647i) {
        C13647i c13647i2 = this.f49793a;
        if (c13647i2 != null) {
            this.f49797e.mo51914c(c13647i2, -1.0f);
            this.f49793a.f49844d = -1;
            this.f49793a = null;
        }
        float fMo51921j = this.f49797e.mo51921j(c13647i, true) * (-1.0f);
        this.f49793a = c13647i;
        if (fMo51921j == 1.0f) {
            return;
        }
        this.f49794b /= fMo51921j;
        this.f49797e.mo51922k(fMo51921j);
    }

    /* JADX INFO: renamed from: y */
    public void m51951y() {
        this.f49793a = null;
        this.f49797e.clear();
        this.f49794b = 0.0f;
        this.f49798f = false;
    }

    /* JADX INFO: renamed from: z */
    public String m51952z() {
        boolean z10;
        String str = (this.f49793a == null ? BuildConfig.FLAVOR + "0" : BuildConfig.FLAVOR + this.f49793a) + " = ";
        if (this.f49794b != 0.0f) {
            str = str + this.f49794b;
            z10 = true;
        } else {
            z10 = false;
        }
        int iMo51919h = this.f49797e.mo51919h();
        for (int i10 = 0; i10 < iMo51919h; i10++) {
            C13647i c13647iMo51913b = this.f49797e.mo51913b(i10);
            if (c13647iMo51913b != null) {
                float fMo51920i = this.f49797e.mo51920i(i10);
                if (fMo51920i != 0.0f) {
                    String string = c13647iMo51913b.toString();
                    if (z10) {
                        if (fMo51920i > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fMo51920i *= -1.0f;
                        }
                    } else if (fMo51920i < 0.0f) {
                        str = str + "- ";
                        fMo51920i *= -1.0f;
                    }
                    str = fMo51920i == 1.0f ? str + string : str + fMo51920i + " " + string;
                    z10 = true;
                }
            }
        }
        if (z10) {
            return str;
        }
        return str + "0.0";
    }

    public C13640b(C13641c c13641c) {
        this.f49797e = new C13639a(this, c13641c);
    }
}
