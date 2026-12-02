package p609z1;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: z1.a */
/* JADX INFO: loaded from: classes.dex */
public class C13639a implements C13640b.a {

    /* JADX INFO: renamed from: l */
    public static float f49781l = 0.001f;

    /* JADX INFO: renamed from: b */
    public final C13640b f49783b;

    /* JADX INFO: renamed from: c */
    public final C13641c f49784c;

    /* JADX INFO: renamed from: a */
    public int f49782a = 0;

    /* JADX INFO: renamed from: d */
    public int f49785d = 8;

    /* JADX INFO: renamed from: e */
    public C13647i f49786e = null;

    /* JADX INFO: renamed from: f */
    public int[] f49787f = new int[8];

    /* JADX INFO: renamed from: g */
    public int[] f49788g = new int[8];

    /* JADX INFO: renamed from: h */
    public float[] f49789h = new float[8];

    /* JADX INFO: renamed from: i */
    public int f49790i = -1;

    /* JADX INFO: renamed from: j */
    public int f49791j = -1;

    /* JADX INFO: renamed from: k */
    public boolean f49792k = false;

    public C13639a(C13640b c13640b, C13641c c13641c) {
        this.f49783b = c13640b;
        this.f49784c = c13641c;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: a */
    public final float mo51912a(C13647i c13647i) {
        int i10 = this.f49790i;
        for (int i11 = 0; i10 != -1 && i11 < this.f49782a; i11++) {
            if (this.f49787f[i10] == c13647i.f49843c) {
                return this.f49789h[i10];
            }
            i10 = this.f49788g[i10];
        }
        return 0.0f;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: b */
    public C13647i mo51913b(int i10) {
        int i11 = this.f49790i;
        for (int i12 = 0; i11 != -1 && i12 < this.f49782a; i12++) {
            if (i12 == i10) {
                return this.f49784c.f49802d[this.f49787f[i11]];
            }
            i11 = this.f49788g[i11];
        }
        return null;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: c */
    public final void mo51914c(C13647i c13647i, float f10) {
        if (f10 == 0.0f) {
            mo51921j(c13647i, true);
            return;
        }
        int i10 = this.f49790i;
        if (i10 == -1) {
            this.f49790i = 0;
            this.f49789h[0] = f10;
            this.f49787f[0] = c13647i.f49843c;
            this.f49788g[0] = -1;
            c13647i.f49853m++;
            c13647i.m51997a(this.f49783b);
            this.f49782a++;
            if (this.f49792k) {
                return;
            }
            int i11 = this.f49791j + 1;
            this.f49791j = i11;
            int[] iArr = this.f49787f;
            if (i11 >= iArr.length) {
                this.f49792k = true;
                this.f49791j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f49782a; i13++) {
            int i14 = this.f49787f[i10];
            int i15 = c13647i.f49843c;
            if (i14 == i15) {
                this.f49789h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f49788g[i10];
        }
        int length = this.f49791j;
        int i16 = length + 1;
        if (this.f49792k) {
            int[] iArr2 = this.f49787f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f49787f;
        if (length >= iArr3.length && this.f49782a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f49787f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f49787f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f49785d * 2;
            this.f49785d = i18;
            this.f49792k = false;
            this.f49791j = length - 1;
            this.f49789h = Arrays.copyOf(this.f49789h, i18);
            this.f49787f = Arrays.copyOf(this.f49787f, this.f49785d);
            this.f49788g = Arrays.copyOf(this.f49788g, this.f49785d);
        }
        this.f49787f[length] = c13647i.f49843c;
        this.f49789h[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f49788g;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f49788g[length] = this.f49790i;
            this.f49790i = length;
        }
        c13647i.f49853m++;
        c13647i.m51997a(this.f49783b);
        int i19 = this.f49782a + 1;
        this.f49782a = i19;
        if (!this.f49792k) {
            this.f49791j++;
        }
        int[] iArr7 = this.f49787f;
        if (i19 >= iArr7.length) {
            this.f49792k = true;
        }
        if (this.f49791j >= iArr7.length) {
            this.f49792k = true;
            this.f49791j = iArr7.length - 1;
        }
    }

    @Override // p609z1.C13640b.a
    public final void clear() {
        int i10 = this.f49790i;
        for (int i11 = 0; i10 != -1 && i11 < this.f49782a; i11++) {
            C13647i c13647i = this.f49784c.f49802d[this.f49787f[i10]];
            if (c13647i != null) {
                c13647i.m51999d(this.f49783b);
            }
            i10 = this.f49788g[i10];
        }
        this.f49790i = -1;
        this.f49791j = -1;
        this.f49792k = false;
        this.f49782a = 0;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: d */
    public void mo51915d() {
        int i10 = this.f49790i;
        for (int i11 = 0; i10 != -1 && i11 < this.f49782a; i11++) {
            float[] fArr = this.f49789h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f49788g[i10];
        }
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: e */
    public float mo51916e(C13640b c13640b, boolean z10) {
        float fMo51912a = mo51912a(c13640b.f49793a);
        mo51921j(c13640b.f49793a, z10);
        C13640b.a aVar = c13640b.f49797e;
        int iMo51919h = aVar.mo51919h();
        for (int i10 = 0; i10 < iMo51919h; i10++) {
            C13647i c13647iMo51913b = aVar.mo51913b(i10);
            mo51917f(c13647iMo51913b, aVar.mo51912a(c13647iMo51913b) * fMo51912a, z10);
        }
        return fMo51912a;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: f */
    public void mo51917f(C13647i c13647i, float f10, boolean z10) {
        float f11 = f49781l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f49790i;
            if (i10 == -1) {
                this.f49790i = 0;
                this.f49789h[0] = f10;
                this.f49787f[0] = c13647i.f49843c;
                this.f49788g[0] = -1;
                c13647i.f49853m++;
                c13647i.m51997a(this.f49783b);
                this.f49782a++;
                if (this.f49792k) {
                    return;
                }
                int i11 = this.f49791j + 1;
                this.f49791j = i11;
                int[] iArr = this.f49787f;
                if (i11 >= iArr.length) {
                    this.f49792k = true;
                    this.f49791j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f49782a; i13++) {
                int i14 = this.f49787f[i10];
                int i15 = c13647i.f49843c;
                if (i14 == i15) {
                    float[] fArr = this.f49789h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f49781l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f49790i) {
                            this.f49790i = this.f49788g[i10];
                        } else {
                            int[] iArr2 = this.f49788g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            c13647i.m51999d(this.f49783b);
                        }
                        if (this.f49792k) {
                            this.f49791j = i10;
                        }
                        c13647i.f49853m--;
                        this.f49782a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f49788g[i10];
            }
            int length = this.f49791j;
            int i16 = length + 1;
            if (this.f49792k) {
                int[] iArr3 = this.f49787f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f49787f;
            if (length >= iArr4.length && this.f49782a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f49787f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f49787f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f49785d * 2;
                this.f49785d = i18;
                this.f49792k = false;
                this.f49791j = length - 1;
                this.f49789h = Arrays.copyOf(this.f49789h, i18);
                this.f49787f = Arrays.copyOf(this.f49787f, this.f49785d);
                this.f49788g = Arrays.copyOf(this.f49788g, this.f49785d);
            }
            this.f49787f[length] = c13647i.f49843c;
            this.f49789h[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f49788g;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f49788g[length] = this.f49790i;
                this.f49790i = length;
            }
            c13647i.f49853m++;
            c13647i.m51997a(this.f49783b);
            this.f49782a++;
            if (!this.f49792k) {
                this.f49791j++;
            }
            int i19 = this.f49791j;
            int[] iArr8 = this.f49787f;
            if (i19 >= iArr8.length) {
                this.f49792k = true;
                this.f49791j = iArr8.length - 1;
            }
        }
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: g */
    public boolean mo51918g(C13647i c13647i) {
        int i10 = this.f49790i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f49782a; i11++) {
            if (this.f49787f[i10] == c13647i.f49843c) {
                return true;
            }
            i10 = this.f49788g[i10];
        }
        return false;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: h */
    public int mo51919h() {
        return this.f49782a;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: i */
    public float mo51920i(int i10) {
        int i11 = this.f49790i;
        for (int i12 = 0; i11 != -1 && i12 < this.f49782a; i12++) {
            if (i12 == i10) {
                return this.f49789h[i11];
            }
            i11 = this.f49788g[i11];
        }
        return 0.0f;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: j */
    public final float mo51921j(C13647i c13647i, boolean z10) {
        if (this.f49786e == c13647i) {
            this.f49786e = null;
        }
        int i10 = this.f49790i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f49782a) {
            if (this.f49787f[i10] == c13647i.f49843c) {
                if (i10 == this.f49790i) {
                    this.f49790i = this.f49788g[i10];
                } else {
                    int[] iArr = this.f49788g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    c13647i.m51999d(this.f49783b);
                }
                c13647i.f49853m--;
                this.f49782a--;
                this.f49787f[i10] = -1;
                if (this.f49792k) {
                    this.f49791j = i10;
                }
                return this.f49789h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f49788g[i10];
        }
        return 0.0f;
    }

    @Override // p609z1.C13640b.a
    /* JADX INFO: renamed from: k */
    public void mo51922k(float f10) {
        int i10 = this.f49790i;
        for (int i11 = 0; i10 != -1 && i11 < this.f49782a; i11++) {
            float[] fArr = this.f49789h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f49788g[i10];
        }
    }

    public String toString() {
        int i10 = this.f49790i;
        String str = BuildConfig.FLAVOR;
        for (int i11 = 0; i10 != -1 && i11 < this.f49782a; i11++) {
            str = ((str + " -> ") + this.f49789h[i10] + " : ") + this.f49784c.f49802d[this.f49787f[i10]];
            i10 = this.f49788g[i10];
        }
        return str;
    }
}
