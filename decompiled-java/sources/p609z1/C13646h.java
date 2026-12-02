package p609z1;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: z1.h */
/* JADX INFO: loaded from: classes.dex */
public class C13646h extends C13640b {

    /* JADX INFO: renamed from: g */
    public int f49830g;

    /* JADX INFO: renamed from: h */
    public C13647i[] f49831h;

    /* JADX INFO: renamed from: i */
    public C13647i[] f49832i;

    /* JADX INFO: renamed from: j */
    public int f49833j;

    /* JADX INFO: renamed from: k */
    public b f49834k;

    /* JADX INFO: renamed from: l */
    public C13641c f49835l;

    /* JADX INFO: renamed from: z1.h$a */
    public class a implements Comparator<C13647i> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C13647i c13647i, C13647i c13647i2) {
            return c13647i.f49843c - c13647i2.f49843c;
        }
    }

    /* JADX INFO: renamed from: z1.h$b */
    public class b {

        /* JADX INFO: renamed from: a */
        public C13647i f49837a;

        /* JADX INFO: renamed from: b */
        public C13646h f49838b;

        public b(C13646h c13646h) {
            this.f49838b = c13646h;
        }

        /* JADX INFO: renamed from: a */
        public boolean m51991a(C13647i c13647i, float f10) {
            boolean z10 = true;
            if (!this.f49837a.f49841a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = c13647i.f49849i[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f49837a.f49849i[i10] = f12;
                    } else {
                        this.f49837a.f49849i[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f49837a.f49849i;
                float f13 = fArr[i11] + (c13647i.f49849i[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f49837a.f49849i[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                C13646h.this.m51989G(this.f49837a);
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public void m51992b(C13647i c13647i) {
            this.f49837a = c13647i;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m51993c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f49837a.f49849i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m51994d(C13647i c13647i) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = c13647i.f49849i[i10];
                float f11 = this.f49837a.f49849i[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m51995e() {
            Arrays.fill(this.f49837a.f49849i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f49837a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f49837a.f49849i[i10] + " ";
                }
            }
            return str + "] " + this.f49837a;
        }
    }

    public C13646h(C13641c c13641c) {
        super(c13641c);
        this.f49830g = Barcode.FORMAT_ITF;
        this.f49831h = new C13647i[Barcode.FORMAT_ITF];
        this.f49832i = new C13647i[Barcode.FORMAT_ITF];
        this.f49833j = 0;
        this.f49834k = new b(this);
        this.f49835l = c13641c;
    }

    @Override // p609z1.C13640b
    /* JADX INFO: renamed from: B */
    public void mo51924B(C13642d c13642d, C13640b c13640b, boolean z10) {
        C13647i c13647i = c13640b.f49793a;
        if (c13647i == null) {
            return;
        }
        C13640b.a aVar = c13640b.f49797e;
        int iMo51919h = aVar.mo51919h();
        for (int i10 = 0; i10 < iMo51919h; i10++) {
            C13647i c13647iMo51913b = aVar.mo51913b(i10);
            float fMo51920i = aVar.mo51920i(i10);
            this.f49834k.m51992b(c13647iMo51913b);
            if (this.f49834k.m51991a(c13647i, fMo51920i)) {
                m51988F(c13647iMo51913b);
            }
            this.f49794b += c13640b.f49794b * fMo51920i;
        }
        m51989G(c13647i);
    }

    /* JADX INFO: renamed from: F */
    public final void m51988F(C13647i c13647i) {
        int i10;
        int i11 = this.f49833j + 1;
        C13647i[] c13647iArr = this.f49831h;
        if (i11 > c13647iArr.length) {
            C13647i[] c13647iArr2 = (C13647i[]) Arrays.copyOf(c13647iArr, c13647iArr.length * 2);
            this.f49831h = c13647iArr2;
            this.f49832i = (C13647i[]) Arrays.copyOf(c13647iArr2, c13647iArr2.length * 2);
        }
        C13647i[] c13647iArr3 = this.f49831h;
        int i12 = this.f49833j;
        c13647iArr3[i12] = c13647i;
        int i13 = i12 + 1;
        this.f49833j = i13;
        if (i13 > 1 && c13647iArr3[i12].f49843c > c13647i.f49843c) {
            int i14 = 0;
            while (true) {
                i10 = this.f49833j;
                if (i14 >= i10) {
                    break;
                }
                this.f49832i[i14] = this.f49831h[i14];
                i14++;
            }
            Arrays.sort(this.f49832i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f49833j; i15++) {
                this.f49831h[i15] = this.f49832i[i15];
            }
        }
        c13647i.f49841a = true;
        c13647i.m51997a(this);
    }

    /* JADX INFO: renamed from: G */
    public final void m51989G(C13647i c13647i) {
        int i10 = 0;
        while (i10 < this.f49833j) {
            if (this.f49831h[i10] == c13647i) {
                while (true) {
                    int i11 = this.f49833j;
                    if (i10 >= i11 - 1) {
                        this.f49833j = i11 - 1;
                        c13647i.f49841a = false;
                        return;
                    } else {
                        C13647i[] c13647iArr = this.f49831h;
                        int i12 = i10 + 1;
                        c13647iArr[i10] = c13647iArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // p609z1.C13640b, p609z1.C13642d.a
    /* JADX INFO: renamed from: a */
    public C13647i mo51927a(C13642d c13642d, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f49833j; i11++) {
            C13647i c13647i = this.f49831h[i11];
            if (!zArr[c13647i.f49843c]) {
                this.f49834k.m51992b(c13647i);
                if (i10 == -1) {
                    if (this.f49834k.m51993c()) {
                        i10 = i11;
                    }
                } else if (this.f49834k.m51994d(this.f49831h[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f49831h[i10];
    }

    @Override // p609z1.C13640b, p609z1.C13642d.a
    /* JADX INFO: renamed from: b */
    public void mo51928b(C13647i c13647i) {
        this.f49834k.m51992b(c13647i);
        this.f49834k.m51995e();
        c13647i.f49849i[c13647i.f49845e] = 1.0f;
        m51988F(c13647i);
    }

    @Override // p609z1.C13640b, p609z1.C13642d.a
    public void clear() {
        this.f49833j = 0;
        this.f49794b = 0.0f;
    }

    @Override // p609z1.C13640b, p609z1.C13642d.a
    public boolean isEmpty() {
        return this.f49833j == 0;
    }

    @Override // p609z1.C13640b
    public String toString() {
        String str = BuildConfig.FLAVOR + " goal -> (" + this.f49794b + ") : ";
        for (int i10 = 0; i10 < this.f49833j; i10++) {
            this.f49834k.m51992b(this.f49831h[i10]);
            str = str + this.f49834k + " ";
        }
        return str;
    }
}
