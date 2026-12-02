package p128fb;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;

/* JADX INFO: renamed from: fb.r2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5104r2 extends C5116t2 {

    /* JADX INFO: renamed from: i */
    public final char[] f20379i;

    public C5104r2(C5098q2 c5098q2) {
        super(c5098q2, null);
        this.f20379i = new char[Barcode.FORMAT_UPC_A];
        C5078n0.m23998c(c5098q2.f20370b.length == 16);
        for (int i10 = 0; i10 < 256; i10++) {
            this.f20379i[i10] = c5098q2.m24013a(i10 >>> 4);
            this.f20379i[i10 | Barcode.FORMAT_QR_CODE] = c5098q2.m24013a(i10 & 15);
        }
    }

    @Override // p128fb.C5116t2, p128fb.AbstractC5122u2
    /* JADX INFO: renamed from: a */
    public final void mo24018a(Appendable appendable, byte[] bArr, int i10, int i11) throws IOException {
        C5078n0.m24000e(0, i11, bArr.length);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = bArr[i12] & 255;
            appendable.append(this.f20379i[i13]);
            appendable.append(this.f20379i[i13 | Barcode.FORMAT_QR_CODE]);
        }
    }

    @Override // p128fb.C5116t2
    /* JADX INFO: renamed from: f */
    public final AbstractC5122u2 mo24019f(C5098q2 c5098q2, Character ch2) {
        return new C5104r2(c5098q2);
    }

    public C5104r2(String str, String str2) {
        this(new C5098q2("base16()", "0123456789ABCDEF".toCharArray()));
    }
}
