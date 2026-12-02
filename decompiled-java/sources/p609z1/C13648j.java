package p609z1;

import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import java.util.Arrays;

/* JADX INFO: renamed from: z1.j */
/* JADX INFO: loaded from: classes.dex */
public class C13648j implements C13640b.a {

    /* JADX INFO: renamed from: n */
    public static float f49864n = 0.001f;

    /* JADX INFO: renamed from: a */
    public final int f49865a = -1;

    /* JADX INFO: renamed from: b */
    public int f49866b = 16;

    /* JADX INFO: renamed from: c */
    public int f49867c = 16;

    /* JADX INFO: renamed from: d */
    public int[] f49868d = new int[16];

    /* JADX INFO: renamed from: e */
    public int[] f49869e = new int[16];

    /* JADX INFO: renamed from: f */
    public int[] f49870f = new int[16];

    /* JADX INFO: renamed from: g */
    public float[] f49871g = new float[16];

    /* JADX INFO: renamed from: h */
    public int[] f49872h = new int[16];

    /* JADX INFO: renamed from: i */
    public int[] f49873i = new int[16];

    /* JADX INFO: renamed from: j */
    public int f49874j = 0;

    /* JADX INFO: renamed from: k */
    public int f49875k = -1;

    /* JADX INFO: renamed from: l */
    public final C13640b f49876l;

    /* JADX INFO: renamed from: m */
    public final C13641c f49877m;

    public C13648j(C13640b c13640b, C13641c c13641c) {
        this.f49876l = c13640b;
        this.f49877m = c13641c;
        clear();
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: a */
    public float mo51912a(C13647i c13647i) {
        int iM52009p = m52009p(c13647i);
        if (iM52009p != -1) {
            return this.f49871g[iM52009p];
        }
        return 0.0f;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: b */
    public C13647i mo51913b(int i10) {
        int i11 = this.f49874j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f49875k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f49877m.f49802d[this.f49870f[i12]];
            }
            i12 = this.f49873i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: c */
    public void mo51914c(C13647i c13647i, float f10) {
        float f11 = f49864n;
        if (f10 > (-f11) && f10 < f11) {
            mo51921j(c13647i, true);
            return;
        }
        if (this.f49874j == 0) {
            m52006m(0, c13647i, f10);
            m52005l(c13647i, 0);
            this.f49875k = 0;
            return;
        }
        int iM52009p = m52009p(c13647i);
        if (iM52009p != -1) {
            this.f49871g[iM52009p] = f10;
            return;
        }
        if (this.f49874j + 1 >= this.f49866b) {
            m52008o();
        }
        int i10 = this.f49874j;
        int i11 = this.f49875k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f49870f[i11];
            int i15 = c13647i.f49843c;
            if (i14 == i15) {
                this.f49871g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f49873i[i11];
            if (i11 == -1) {
                break;
            }
        }
        m52010q(i12, c13647i, f10);
    }

    @Override // p609z1.C13640b.a
    public void clear() {
        int i10 = this.f49874j;
        for (int i11 = 0; i11 < i10; i11++) {
            C13647i c13647iMo51913b = mo51913b(i11);
            if (c13647iMo51913b != null) {
                c13647iMo51913b.m51999d(this.f49876l);
            }
        }
        for (int i12 = 0; i12 < this.f49866b; i12++) {
            this.f49870f[i12] = -1;
            this.f49869e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f49867c; i13++) {
            this.f49868d[i13] = -1;
        }
        this.f49874j = 0;
        this.f49875k = -1;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: d */
    public void mo51915d() {
        int i10 = this.f49874j;
        int i11 = this.f49875k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f49871g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f49873i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: e */
    public float mo51916e(C13640b c13640b, boolean z10) {
        float fMo51912a = mo51912a(c13640b.f49793a);
        mo51921j(c13640b.f49793a, z10);
        C13648j c13648j = (C13648j) c13640b.f49797e;
        int iMo51919h = c13648j.mo51919h();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iMo51919h) {
            int i12 = c13648j.f49870f[i11];
            if (i12 != -1) {
                mo51917f(this.f49877m.f49802d[i12], c13648j.f49871g[i11] * fMo51912a, z10);
                i10++;
            }
            i11++;
        }
        return fMo51912a;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: f */
    public void mo51917f(C13647i c13647i, float f10, boolean z10) {
        float f11 = f49864n;
        if (f10 <= (-f11) || f10 >= f11) {
            int iM52009p = m52009p(c13647i);
            if (iM52009p == -1) {
                mo51914c(c13647i, f10);
                return;
            }
            float[] fArr = this.f49871g;
            float f12 = fArr[iM52009p] + f10;
            fArr[iM52009p] = f12;
            float f13 = f49864n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iM52009p] = 0.0f;
            mo51921j(c13647i, z10);
        }
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: g */
    public boolean mo51918g(C13647i c13647i) {
        return m52009p(c13647i) != -1;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: h */
    public int mo51919h() {
        return this.f49874j;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: i */
    public float mo51920i(int i10) {
        int i11 = this.f49874j;
        int i12 = this.f49875k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f49871g[i12];
            }
            i12 = this.f49873i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: j */
    public float mo51921j(C13647i c13647i, boolean z10) {
        int iM52009p = m52009p(c13647i);
        if (iM52009p == -1) {
            return 0.0f;
        }
        m52011r(c13647i);
        float f10 = this.f49871g[iM52009p];
        if (this.f49875k == iM52009p) {
            this.f49875k = this.f49873i[iM52009p];
        }
        this.f49870f[iM52009p] = -1;
        int[] iArr = this.f49872h;
        int i10 = iArr[iM52009p];
        if (i10 != -1) {
            int[] iArr2 = this.f49873i;
            iArr2[i10] = iArr2[iM52009p];
        }
        int i11 = this.f49873i[iM52009p];
        if (i11 != -1) {
            iArr[i11] = iArr[iM52009p];
        }
        this.f49874j--;
        c13647i.f49853m--;
        if (z10) {
            c13647i.m51999d(this.f49876l);
        }
        return f10;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: k */
    public void mo51922k(float f10) {
        int i10 = this.f49874j;
        int i11 = this.f49875k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f49871g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f49873i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m52005l(C13647i c13647i, int i10) {
        int[] iArr;
        int i11 = c13647i.f49843c % this.f49867c;
        int[] iArr2 = this.f49868d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f49869e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f49869e[i10] = -1;
    }

    /* JADX INFO: renamed from: m */
    public final void m52006m(int i10, C13647i c13647i, float f10) {
        this.f49870f[i10] = c13647i.f49843c;
        this.f49871g[i10] = f10;
        this.f49872h[i10] = -1;
        this.f49873i[i10] = -1;
        c13647i.m51997a(this.f49876l);
        c13647i.f49853m++;
        this.f49874j++;
    }

    /* JADX INFO: renamed from: n */
    public final int m52007n() {
        for (int i10 = 0; i10 < this.f49866b; i10++) {
            if (this.f49870f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    public final void m52008o() {
        int i10 = this.f49866b * 2;
        this.f49870f = Arrays.copyOf(this.f49870f, i10);
        this.f49871g = Arrays.copyOf(this.f49871g, i10);
        this.f49872h = Arrays.copyOf(this.f49872h, i10);
        this.f49873i = Arrays.copyOf(this.f49873i, i10);
        this.f49869e = Arrays.copyOf(this.f49869e, i10);
        for (int i11 = this.f49866b; i11 < i10; i11++) {
            this.f49870f[i11] = -1;
            this.f49869e[i11] = -1;
        }
        this.f49866b = i10;
    }

    /* JADX INFO: renamed from: p */
    public int m52009p(C13647i c13647i) {
        if (this.f49874j != 0 && c13647i != null) {
            int i10 = c13647i.f49843c;
            int i11 = this.f49868d[i10 % this.f49867c];
            if (i11 == -1) {
                return -1;
            }
            if (this.f49870f[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.f49869e[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.f49870f[i11] != i10);
            if (i11 != -1 && this.f49870f[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public final void m52010q(int i10, C13647i c13647i, float f10) {
        int iM52007n = m52007n();
        m52006m(iM52007n, c13647i, f10);
        if (i10 != -1) {
            this.f49872h[iM52007n] = i10;
            int[] iArr = this.f49873i;
            iArr[iM52007n] = iArr[i10];
            iArr[i10] = iM52007n;
        } else {
            this.f49872h[iM52007n] = -1;
            if (this.f49874j > 0) {
                this.f49873i[iM52007n] = this.f49875k;
                this.f49875k = iM52007n;
            } else {
                this.f49873i[iM52007n] = -1;
            }
        }
        int i11 = this.f49873i[iM52007n];
        if (i11 != -1) {
            this.f49872h[i11] = iM52007n;
        }
        m52005l(c13647i, iM52007n);
    }

    /* JADX INFO: renamed from: r */
    public final void m52011r(C13647i c13647i) {
        int[] iArr;
        int i10;
        int i11 = c13647i.f49843c;
        int i12 = i11 % this.f49867c;
        int[] iArr2 = this.f49868d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f49870f[i13] == i11) {
            int[] iArr3 = this.f49869e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f49869e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f49870f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f49870f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.f49874j;
        for (int i11 = 0; i11 < i10; i11++) {
            C13647i c13647iMo51913b = mo51913b(i11);
            if (c13647iMo51913b != null) {
                String str2 = str + c13647iMo51913b + " = " + mo51920i(i11) + " ";
                int iM52009p = m52009p(c13647iMo51913b);
                String str3 = str2 + "[p: ";
                String str4 = (this.f49872h[iM52009p] != -1 ? str3 + this.f49877m.f49802d[this.f49870f[this.f49872h[iM52009p]]] : str3 + PayloadNotificationChannel.SOUND_NONE) + ", n: ";
                str = (this.f49873i[iM52009p] != -1 ? str4 + this.f49877m.f49802d[this.f49870f[this.f49873i[iM52009p]]] : str4 + PayloadNotificationChannel.SOUND_NONE) + "]";
            }
        }
        return str + " }";
    }
}
