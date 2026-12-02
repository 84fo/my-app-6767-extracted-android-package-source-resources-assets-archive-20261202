package p128fb;

import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: renamed from: fb.t2 */
/* JADX INFO: loaded from: classes.dex */
public class C5116t2 extends AbstractC5122u2 {

    /* JADX INFO: renamed from: f */
    public final C5098q2 f20413f;

    /* JADX INFO: renamed from: g */
    public final Character f20414g;

    /* JADX INFO: renamed from: h */
    public volatile AbstractC5122u2 f20415h;

    public C5116t2(C5098q2 c5098q2, Character ch2) {
        this.f20413f = c5098q2;
        if (ch2 != null && c5098q2.m24015c('=')) {
            throw new IllegalArgumentException(C5090p0.m24006a("Padding character %s was already in alphabet", ch2));
        }
        this.f20414g = ch2;
    }

    @Override // p128fb.AbstractC5122u2
    /* JADX INFO: renamed from: a */
    public void mo24018a(Appendable appendable, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        C5078n0.m24000e(0, i11, bArr.length);
        while (i12 < i11) {
            m24022g(appendable, bArr, i12, Math.min(this.f20413f.f20374f, i11 - i12));
            i12 += this.f20413f.f20374f;
        }
    }

    @Override // p128fb.AbstractC5122u2
    /* JADX INFO: renamed from: b */
    public final int mo24020b(int i10) {
        C5098q2 c5098q2 = this.f20413f;
        return c5098q2.f20373e * C5134w2.m24033a(i10, c5098q2.f20374f, RoundingMode.CEILING);
    }

    @Override // p128fb.AbstractC5122u2
    /* JADX INFO: renamed from: c */
    public final AbstractC5122u2 mo24021c() {
        AbstractC5122u2 abstractC5122u2Mo24019f = this.f20415h;
        if (abstractC5122u2Mo24019f == null) {
            C5098q2 c5098q2 = this.f20413f;
            C5098q2 c5098q2M24014b = c5098q2.m24014b();
            abstractC5122u2Mo24019f = c5098q2M24014b == c5098q2 ? this : mo24019f(c5098q2M24014b, this.f20414g);
            this.f20415h = abstractC5122u2Mo24019f;
        }
        return abstractC5122u2Mo24019f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5116t2) {
            C5116t2 c5116t2 = (C5116t2) obj;
            if (this.f20413f.equals(c5116t2.f20413f) && Objects.equals(this.f20414g, c5116t2.f20414g)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC5122u2 mo24019f(C5098q2 c5098q2, Character ch2) {
        return new C5116t2(c5098q2, ch2);
    }

    /* JADX INFO: renamed from: g */
    public final void m24022g(Appendable appendable, byte[] bArr, int i10, int i11) {
        C5078n0.m24000e(i10, i10 + i11, bArr.length);
        int i12 = 0;
        C5078n0.m23998c(i11 <= this.f20413f.f20374f);
        long j10 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            j10 = (j10 | ((long) (bArr[i10 + i13] & 255))) << 8;
        }
        int i14 = (i11 + 1) * 8;
        C5098q2 c5098q2 = this.f20413f;
        while (i12 < i11 * 8) {
            long j11 = j10 >>> ((i14 - c5098q2.f20372d) - i12);
            C5098q2 c5098q3 = this.f20413f;
            appendable.append(c5098q3.m24013a(((int) j11) & c5098q3.f20371c));
            i12 += this.f20413f.f20372d;
        }
        if (this.f20414g != null) {
            while (i12 < this.f20413f.f20374f * 8) {
                this.f20414g.getClass();
                appendable.append('=');
                i12 += this.f20413f.f20372d;
            }
        }
    }

    public final int hashCode() {
        Character ch2 = this.f20414g;
        return Objects.hashCode(ch2) ^ this.f20413f.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BaseEncoding.");
        sb2.append(this.f20413f);
        if (8 % this.f20413f.f20372d != 0) {
            if (this.f20414g == null) {
                sb2.append(".omitPadding()");
            } else {
                sb2.append(".withPadChar('");
                sb2.append(this.f20414g);
                sb2.append("')");
            }
        }
        return sb2.toString();
    }

    public C5116t2(String str, String str2, Character ch2) {
        this(new C5098q2(str, str2.toCharArray()), ch2);
    }
}
