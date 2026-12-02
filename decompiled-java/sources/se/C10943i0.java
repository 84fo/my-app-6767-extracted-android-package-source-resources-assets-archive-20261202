package se;

import cf.C1602f0;
import cf.C1606h0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10692h0;
import re.C10695j;
import re.InterfaceC10677a;
import ye.C13200a0;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13240w;

/* JADX INFO: renamed from: se.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10943i0 implements InterfaceC10677a {

    /* JADX INFO: renamed from: d */
    public static final byte[] f40471d = new byte[0];

    /* JADX INFO: renamed from: e */
    public static final Set<String> f40472e = m43120g();

    /* JADX INFO: renamed from: a */
    public final String f40473a;

    /* JADX INFO: renamed from: b */
    public final AbstractC10709x f40474b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC10677a f40475c;

    @Deprecated
    public C10943i0(C1606h0 c1606h0, InterfaceC10677a interfaceC10677a) {
        if (m43119f(c1606h0.m8550f0())) {
            this.f40473a = c1606h0.m8550f0();
            this.f40474b = m43122e(c1606h0);
            this.f40475c = interfaceC10677a;
        } else {
            throw new IllegalArgumentException("Unsupported DEK key type: " + c1606h0.m8550f0() + ". Only Tink AEAD key types are supported.");
        }
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC10677a m43118d(AbstractC10924c abstractC10924c, InterfaceC10677a interfaceC10677a) throws GeneralSecurityException {
        try {
            return new C10943i0(C1606h0.m8546j0(C10692h0.m42108b(abstractC10924c), C2809p.m14392b()), interfaceC10677a);
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m43119f(String str) {
        return f40472e.contains(str);
    }

    /* JADX INFO: renamed from: g */
    public static Set<String> m43120g() {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        AbstractC10697l abstractC10697lM50649c = C13240w.m50646f().m50649c(this.f40474b, null);
        byte[] bArrMo24131a = this.f40475c.mo24131a(((C13222l0) C13206d0.m50412c().m50423n(abstractC10697lM50649c, C13222l0.class, C10695j.m42114a())).m50575g().m13926v(), f40471d);
        if (bArrMo24131a.length <= 4096) {
            return m43121c(bArrMo24131a, ((InterfaceC10677a) C13200a0.m50400c().m50402b(abstractC10697lM50649c, InterfaceC10677a.class)).mo24131a(bArr, bArr2));
        }
        throw new GeneralSecurityException("length of encrypted DEK too large");
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i10 = byteBufferWrap.getInt();
            if (i10 <= 0 || i10 > 4096 || i10 > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i10];
            byteBufferWrap.get(bArr3, 0, i10);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((InterfaceC10677a) C13200a0.m50400c().m50402b(C13206d0.m50412c().m50415f(C13222l0.m50569b(this.f40473a, AbstractC2785h.m13912e(this.f40475c.mo24132b(bArr3, f40471d)), C1602f0.c.SYMMETRIC, EnumC1622p0.RAW, null), C10695j.m42114a()), InterfaceC10677a.class)).mo24132b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m43121c(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC10709x m43122e(C1606h0 c1606h0) {
        return C10692h0.m42107a(C1606h0.m8545i0(c1606h0).m8553D(EnumC1622p0.RAW).build().m13732n());
    }
}
