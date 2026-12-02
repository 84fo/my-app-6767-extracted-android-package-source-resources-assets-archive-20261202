package p531wg;

import java.util.Arrays;

/* JADX INFO: renamed from: wg.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C12583b implements Cloneable {

    /* JADX INFO: renamed from: a */
    public int f45956a;

    /* JADX INFO: renamed from: b */
    public int f45957b;

    /* JADX INFO: renamed from: c */
    public int f45958c;

    /* JADX INFO: renamed from: d */
    public int[] f45959d;

    public C12583b(int i10, int i11) {
        if (i10 < 1 || i11 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f45956a = i10;
        this.f45957b = i11;
        int i12 = (i10 + 31) / 32;
        this.f45958c = i12;
        this.f45959d = new int[i12 * i11];
    }

    /* JADX INFO: renamed from: a */
    public final String m48169a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f45957b * (this.f45956a + 1));
        for (int i10 = 0; i10 < this.f45957b; i10++) {
            for (int i11 = 0; i11 < this.f45956a; i11++) {
                sb2.append(m48171c(i11, i10) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12583b clone() {
        return new C12583b(this.f45956a, this.f45957b, this.f45958c, (int[]) this.f45959d.clone());
    }

    /* JADX INFO: renamed from: c */
    public boolean m48171c(int i10, int i11) {
        return ((this.f45959d[(i11 * this.f45958c) + (i10 / 32)] >>> (i10 & 31)) & 1) != 0;
    }

    /* JADX INFO: renamed from: e */
    public void m48172e(int i10, int i11, int i12, int i13) {
        if (i11 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i13 < 1 || i12 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i14 = i12 + i10;
        int i15 = i13 + i11;
        if (i15 > this.f45957b || i14 > this.f45956a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i11 < i15) {
            int i16 = this.f45958c * i11;
            for (int i17 = i10; i17 < i14; i17++) {
                int[] iArr = this.f45959d;
                int i18 = (i17 / 32) + i16;
                iArr[i18] = iArr[i18] | (1 << (i17 & 31));
            }
            i11++;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C12583b)) {
            return false;
        }
        C12583b c12583b = (C12583b) obj;
        return this.f45956a == c12583b.f45956a && this.f45957b == c12583b.f45957b && this.f45958c == c12583b.f45958c && Arrays.equals(this.f45959d, c12583b.f45959d);
    }

    /* JADX INFO: renamed from: f */
    public String m48173f(String str, String str2) {
        return m48169a(str, str2, "\n");
    }

    public int hashCode() {
        int i10 = this.f45956a;
        return (((((((i10 * 31) + i10) * 31) + this.f45957b) * 31) + this.f45958c) * 31) + Arrays.hashCode(this.f45959d);
    }

    public String toString() {
        return m48173f("X ", "  ");
    }

    public C12583b(int i10, int i11, int i12, int[] iArr) {
        this.f45956a = i10;
        this.f45957b = i11;
        this.f45958c = i12;
        this.f45959d = iArr;
    }
}
