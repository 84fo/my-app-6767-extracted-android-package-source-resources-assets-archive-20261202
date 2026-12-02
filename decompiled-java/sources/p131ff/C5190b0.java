package p131ff;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p458te.C11335i0;
import re.C10695j;
import re.InterfaceC10677a;
import se.C10965p1;
import ye.C13236s0;

/* JADX INFO: renamed from: ff.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5190b0 implements InterfaceC10677a {

    /* JADX INFO: renamed from: a */
    public final C11335i0 f20561a;

    /* JADX INFO: renamed from: b */
    public final byte[] f20562b;

    public C5190b0(byte[] bArr, byte[] bArr2) {
        this.f20561a = new C11335i0(bArr);
        this.f20562b = bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m24137c(C10965p1 c10965p1) {
        return new C5190b0(c10965p1.m43203c().m26161d(C10695j.m42114a()), c10965p1.m43204d().m26155d());
    }

    /* JADX INFO: renamed from: d */
    private byte[] m24138d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 24);
        return this.f20561a.mo44352a(ByteBuffer.wrap(bArr, 24, bArr.length - 24), bArrCopyOf, bArr2);
    }

    /* JADX INFO: renamed from: e */
    private byte[] m24139e(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 40);
        byte[] bArrM24207a = C5209u.m24207a(24);
        byteBufferAllocate.put(bArrM24207a);
        this.f20561a.mo44353b(byteBufferAllocate, bArrM24207a, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrM24139e = m24139e(bArr, bArr2);
        byte[] bArr3 = this.f20562b;
        return bArr3.length == 0 ? bArrM24139e : C5193e.m24147a(bArr3, bArrM24139e);
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f20562b;
        if (bArr3.length == 0) {
            return m24138d(bArr, bArr2);
        }
        if (C13236s0.m50630e(bArr3, bArr)) {
            return m24138d(Arrays.copyOfRange(bArr, this.f20562b.length, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }
}
