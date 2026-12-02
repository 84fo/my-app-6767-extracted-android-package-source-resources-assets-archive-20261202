package p458te;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import p131ff.C5193e;

/* JADX INFO: renamed from: te.e0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11327e0 {

    /* JADX INFO: renamed from: a */
    public int[] f41718a;

    /* JADX INFO: renamed from: b */
    public final int f41719b;

    public AbstractC11327e0(byte[] bArr, int i10) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f41718a = C11321b0.m44328h(bArr);
        this.f41719b = i10;
    }

    /* JADX INFO: renamed from: a */
    public ByteBuffer m44350a(byte[] bArr, int i10) {
        int[] iArrMo44331b = mo44331b(C11321b0.m44328h(bArr), i10);
        int[] iArr = (int[]) iArrMo44331b.clone();
        C11321b0.m44326f(iArr);
        for (int i11 = 0; i11 < iArrMo44331b.length; i11++) {
            iArrMo44331b[i11] = iArrMo44331b[i11] + iArr[i11];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo44331b, 0, 16);
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: b */
    public abstract int[] mo44331b(int[] iArr, int i10);

    /* JADX INFO: renamed from: c */
    public byte[] mo44332c(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        m44351f(bArr, byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: d */
    public void mo44333d(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        m44351f(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo44334e();

    /* JADX INFO: renamed from: f */
    public final void m44351f(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != mo44334e()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + mo44334e());
        }
        int iRemaining = byteBuffer2.remaining();
        int i10 = iRemaining / 64;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            ByteBuffer byteBufferM44350a = m44350a(bArr, this.f41719b + i12);
            if (i12 == i10) {
                C5193e.m24149c(byteBuffer, byteBuffer2, byteBufferM44350a, iRemaining % 64);
            } else {
                C5193e.m24149c(byteBuffer, byteBuffer2, byteBufferM44350a, 64);
            }
        }
    }
}
