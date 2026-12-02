package p128fb;

import java.io.IOException;

/* JADX INFO: renamed from: fb.s2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5110s2 extends C5116t2 {
    public C5110s2(C5098q2 c5098q2, Character ch2) {
        super(c5098q2, ch2);
        C5078n0.m23998c(c5098q2.f20370b.length == 64);
    }

    @Override // p128fb.C5116t2, p128fb.AbstractC5122u2
    /* JADX INFO: renamed from: a */
    public final void mo24018a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        C5078n0.m24000e(0, i11, bArr.length);
        for (int i13 = i11; i13 >= 3; i13 -= 3) {
            int i14 = bArr[i12] & 255;
            int i15 = ((bArr[i12 + 1] & 255) << 8) | (i14 << 16) | (bArr[i12 + 2] & 255);
            appendable.append(this.f20413f.m24013a(i15 >>> 18));
            appendable.append(this.f20413f.m24013a((i15 >>> 12) & 63));
            appendable.append(this.f20413f.m24013a((i15 >>> 6) & 63));
            appendable.append(this.f20413f.m24013a(i15 & 63));
            i12 += 3;
        }
        if (i12 < i11) {
            m24022g(appendable, bArr, i12, i11 - i12);
        }
    }

    @Override // p128fb.C5116t2
    /* JADX INFO: renamed from: f */
    public final AbstractC5122u2 mo24019f(C5098q2 c5098q2, Character ch2) {
        return new C5110s2(c5098q2, ch2);
    }

    public C5110s2(String str, String str2, Character ch2) {
        this(new C5098q2(str, str2.toCharArray()), ch2);
    }
}
