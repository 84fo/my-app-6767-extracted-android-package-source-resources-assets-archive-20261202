package p458te;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: te.d0 */
/* JADX INFO: loaded from: classes2.dex */
public class C11325d0 extends AbstractC11327e0 {
    public C11325d0(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    @Override // p458te.AbstractC11327e0
    /* JADX INFO: renamed from: b */
    public int[] mo44331b(int[] iArr, int i10) {
        if (iArr.length != mo44334e() / 4) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        C11321b0.m44325e(iArr2, this.f41718a);
        iArr2[12] = i10;
        System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
        return iArr2;
    }

    @Override // p458te.AbstractC11327e0
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ byte[] mo44332c(byte[] bArr, ByteBuffer byteBuffer) {
        return super.mo44332c(bArr, byteBuffer);
    }

    @Override // p458te.AbstractC11327e0
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ void mo44333d(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        super.mo44333d(byteBuffer, bArr, bArr2);
    }

    @Override // p458te.AbstractC11327e0
    /* JADX INFO: renamed from: e */
    public int mo44334e() {
        return 12;
    }
}
