package p131ff;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p458te.C11329f0;
import re.C10695j;
import re.InterfaceC10677a;
import se.C10919a0;
import ye.C13236s0;

/* JADX INFO: renamed from: ff.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5194f implements InterfaceC10677a {

    /* JADX INFO: renamed from: a */
    public final C11329f0 f20574a;

    /* JADX INFO: renamed from: b */
    public final byte[] f20575b;

    public C5194f(byte[] bArr, byte[] bArr2) {
        this.f20574a = new C11329f0(bArr);
        this.f20575b = bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m24152c(C10919a0 c10919a0) {
        return new C5194f(c10919a0.m43088c().m26161d(C10695j.m42114a()), c10919a0.m43089d().m26155d());
    }

    /* JADX INFO: renamed from: d */
    private byte[] m24153d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        return this.f20574a.mo44352a(ByteBuffer.wrap(bArr, 12, bArr.length - 12), bArrCopyOf, bArr2);
    }

    /* JADX INFO: renamed from: e */
    private byte[] m24154e(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
        byte[] bArrM24207a = C5209u.m24207a(12);
        byteBufferAllocate.put(bArrM24207a);
        this.f20574a.mo44353b(byteBufferAllocate, bArrM24207a, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrM24154e = m24154e(bArr, bArr2);
        byte[] bArr3 = this.f20575b;
        return bArr3.length == 0 ? bArrM24154e : C5193e.m24147a(bArr3, bArrM24154e);
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f20575b;
        if (bArr3.length == 0) {
            return m24153d(bArr, bArr2);
        }
        if (C13236s0.m50630e(bArr3, bArr)) {
            return m24153d(Arrays.copyOfRange(bArr, this.f20575b.length, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }
}
