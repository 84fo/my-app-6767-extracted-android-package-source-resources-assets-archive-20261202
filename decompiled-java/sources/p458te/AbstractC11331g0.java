package p458te;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import javax.crypto.AEADBadTagException;
import p530we.C12572b;

/* JADX INFO: renamed from: te.g0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11331g0 {

    /* JADX INFO: renamed from: c */
    public static final C12572b.b f41720c = C12572b.b.f45920a;

    /* JADX INFO: renamed from: a */
    public final AbstractC11327e0 f41721a;

    /* JADX INFO: renamed from: b */
    public final AbstractC11327e0 f41722b;

    public AbstractC11331g0(byte[] bArr) throws GeneralSecurityException {
        if (!f41720c.mo48126a()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.f41721a = mo44354e(bArr, 1);
        this.f41722b = mo44354e(bArr, 0);
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m44355d(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i10 = iRemaining % 16;
        int i11 = (i10 == 0 ? iRemaining : (iRemaining + 16) - i10) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i11 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i11);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    /* JADX INFO: renamed from: a */
    public byte[] mo44352a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            C11339k0.m44382f(m44356c(bArr), m44355d(bArr2, byteBuffer), bArr3);
            byteBuffer.position(iPosition);
            return this.f41721a.mo44332c(bArr, byteBuffer);
        } catch (GeneralSecurityException e10) {
            throw new AEADBadTagException(e10.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo44353b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBuffer.position();
        this.f41721a.mo44333d(byteBuffer, bArr, bArr2);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] bArrM44377a = C11339k0.m44377a(m44356c(bArr), m44355d(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrM44377a);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m44356c(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        this.f41722b.m44350a(bArr, 0).get(bArr2);
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public abstract AbstractC11327e0 mo44354e(byte[] bArr, int i10);
}
