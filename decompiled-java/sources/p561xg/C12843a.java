package p561xg;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;

/* JADX INFO: renamed from: xg.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C12843a {

    /* JADX INFO: renamed from: h */
    public static final C12843a f47091h = new C12843a(4201, Barcode.FORMAT_AZTEC, 1);

    /* JADX INFO: renamed from: i */
    public static final C12843a f47092i = new C12843a(1033, Barcode.FORMAT_UPC_E, 1);

    /* JADX INFO: renamed from: j */
    public static final C12843a f47093j;

    /* JADX INFO: renamed from: k */
    public static final C12843a f47094k;

    /* JADX INFO: renamed from: l */
    public static final C12843a f47095l;

    /* JADX INFO: renamed from: m */
    public static final C12843a f47096m;

    /* JADX INFO: renamed from: n */
    public static final C12843a f47097n;

    /* JADX INFO: renamed from: o */
    public static final C12843a f47098o;

    /* JADX INFO: renamed from: a */
    public final int[] f47099a;

    /* JADX INFO: renamed from: b */
    public final int[] f47100b;

    /* JADX INFO: renamed from: c */
    public final C12844b f47101c;

    /* JADX INFO: renamed from: d */
    public final C12844b f47102d;

    /* JADX INFO: renamed from: e */
    public final int f47103e;

    /* JADX INFO: renamed from: f */
    public final int f47104f;

    /* JADX INFO: renamed from: g */
    public final int f47105g;

    static {
        C12843a c12843a = new C12843a(67, 64, 1);
        f47093j = c12843a;
        f47094k = new C12843a(19, 16, 1);
        f47095l = new C12843a(285, Barcode.FORMAT_QR_CODE, 0);
        C12843a c12843a2 = new C12843a(MlKitException.LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE, Barcode.FORMAT_QR_CODE, 1);
        f47096m = c12843a2;
        f47097n = c12843a2;
        f47098o = c12843a;
    }

    public C12843a(int i10, int i11, int i12) {
        this.f47104f = i10;
        this.f47103e = i11;
        this.f47105g = i12;
        this.f47099a = new int[i11];
        this.f47100b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f47099a[i14] = i13;
            i13 *= 2;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f47100b[this.f47099a[i15]] = i15;
        }
        this.f47101c = new C12844b(this, new int[]{0});
        this.f47102d = new C12844b(this, new int[]{1});
    }

    /* JADX INFO: renamed from: a */
    public static int m49160a(int i10, int i11) {
        return i10 ^ i11;
    }

    /* JADX INFO: renamed from: b */
    public C12844b m49161b(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f47101c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new C12844b(this, iArr);
    }

    /* JADX INFO: renamed from: c */
    public int m49162c(int i10) {
        return this.f47099a[i10];
    }

    /* JADX INFO: renamed from: d */
    public int m49163d() {
        return this.f47105g;
    }

    /* JADX INFO: renamed from: e */
    public C12844b m49164e() {
        return this.f47101c;
    }

    /* JADX INFO: renamed from: f */
    public int m49165f(int i10) {
        if (i10 != 0) {
            return this.f47099a[(this.f47103e - this.f47100b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: renamed from: g */
    public int m49166g(int i10) {
        if (i10 != 0) {
            return this.f47100b[i10];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: h */
    public int m49167h(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f47099a;
        int[] iArr2 = this.f47100b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f47103e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f47104f) + ',' + this.f47103e + ')';
    }
}
