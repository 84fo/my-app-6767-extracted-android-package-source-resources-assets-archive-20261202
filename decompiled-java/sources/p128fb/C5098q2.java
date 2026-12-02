package p128fb;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: renamed from: fb.q2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5098q2 {

    /* JADX INFO: renamed from: a */
    public final String f20369a;

    /* JADX INFO: renamed from: b */
    public final char[] f20370b;

    /* JADX INFO: renamed from: c */
    public final int f20371c;

    /* JADX INFO: renamed from: d */
    public final int f20372d;

    /* JADX INFO: renamed from: e */
    public final int f20373e;

    /* JADX INFO: renamed from: f */
    public final int f20374f;

    /* JADX INFO: renamed from: g */
    public final byte[] f20375g;

    /* JADX INFO: renamed from: h */
    public final boolean f20376h;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5098q2(String str, char[] cArr) {
        byte[] bArr = new byte[Barcode.FORMAT_ITF];
        Arrays.fill(bArr, (byte) -1);
        for (int i10 = 0; i10 < cArr.length; i10++) {
            char c10 = cArr[i10];
            boolean z10 = true;
            C5078n0.m23999d(c10 < 128, "Non-ASCII character: %s", c10);
            if (bArr[c10] != -1) {
                z10 = false;
            }
            C5078n0.m23999d(z10, "Duplicate character: %s", c10);
            bArr[c10] = (byte) i10;
        }
        this(str, cArr, bArr, false);
    }

    /* JADX INFO: renamed from: a */
    public final char m24013a(int i10) {
        return this.f20370b[i10];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX INFO: renamed from: b */
    public final C5098q2 m24014b() {
        int i10;
        boolean z10;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            char[] cArr = this.f20370b;
            if (i12 >= cArr.length) {
                return this;
            }
            if (C5006b0.m23870a(cArr[i12])) {
                int i13 = 0;
                while (true) {
                    if (i13 >= cArr.length) {
                        z10 = false;
                        break;
                    }
                    char c10 = cArr[i13];
                    if (c10 >= 'A' && c10 <= 'Z') {
                        z10 = true;
                        break;
                    }
                    i13++;
                }
                C5078n0.m24001f(!z10, "Cannot call upperCase() on a mixed-case alphabet");
                char[] cArr2 = new char[this.f20370b.length];
                while (true) {
                    char[] cArr3 = this.f20370b;
                    if (i11 >= cArr3.length) {
                        break;
                    }
                    char c11 = cArr3[i11];
                    if (C5006b0.m23870a(c11)) {
                        c11 ^= 32;
                    }
                    cArr2[i11] = (char) c11;
                    i11++;
                }
                C5098q2 c5098q2 = new C5098q2(this.f20369a.concat(".upperCase()"), cArr2);
                if (!this.f20376h || c5098q2.f20376h) {
                    return c5098q2;
                }
                byte[] bArr = c5098q2.f20375g;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                for (i10 = 65; i10 <= 90; i10++) {
                    int i14 = i10 | 32;
                    byte[] bArr2 = c5098q2.f20375g;
                    byte b = bArr2[i10];
                    byte b10 = bArr2[i14];
                    if (b == -1) {
                        bArrCopyOf[i10] = b10;
                    } else {
                        char c12 = (char) i10;
                        char c13 = (char) i14;
                        if (b10 != -1) {
                            throw new IllegalStateException(C5090p0.m24006a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c12), Character.valueOf(c13)));
                        }
                        bArrCopyOf[i14] = b;
                    }
                }
                return new C5098q2(c5098q2.f20369a.concat(".ignoreCase()"), c5098q2.f20370b, bArrCopyOf, true);
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m24015c(char c10) {
        byte[] bArr = this.f20375g;
        return bArr.length > 61 && bArr[61] != -1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5098q2) {
            C5098q2 c5098q2 = (C5098q2) obj;
            if (this.f20376h == c5098q2.f20376h && Arrays.equals(this.f20370b, c5098q2.f20370b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f20370b) + (true != this.f20376h ? 1237 : 1231);
    }

    public final String toString() {
        return this.f20369a;
    }

    public C5098q2(String str, char[] cArr, byte[] bArr, boolean z10) {
        this.f20369a = str;
        cArr.getClass();
        this.f20370b = cArr;
        try {
            int length = cArr.length;
            int iM24034b = C5134w2.m24034b(length, RoundingMode.UNNECESSARY);
            this.f20372d = iM24034b;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iM24034b);
            int i10 = 1 << (3 - iNumberOfTrailingZeros);
            this.f20373e = i10;
            this.f20374f = iM24034b >> iNumberOfTrailingZeros;
            this.f20371c = length - 1;
            this.f20375g = bArr;
            boolean[] zArr = new boolean[i10];
            for (int i11 = 0; i11 < this.f20374f; i11++) {
                zArr[C5134w2.m24033a(i11 * 8, this.f20372d, RoundingMode.CEILING)] = true;
            }
            this.f20376h = z10;
        } catch (ArithmeticException e10) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e10);
        }
    }
}
