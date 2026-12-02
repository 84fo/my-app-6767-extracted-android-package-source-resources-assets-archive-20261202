package p103ef;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;
import p075df.C3804j0;
import p075df.C3808l0;
import p131ff.C5188a0;
import p530we.C12572b;
import re.InterfaceC10678a0;
import ye.C13203c;
import ye.C13236s0;

/* JADX INFO: renamed from: ef.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C4221x implements InterfaceC10678a0 {

    /* JADX INFO: renamed from: f */
    public static final C12572b.b f17332f = C12572b.b.f45921b;

    /* JADX INFO: renamed from: g */
    public static final byte[] f17333g = new byte[0];

    /* JADX INFO: renamed from: h */
    public static final byte[] f17334h = {0};

    /* JADX INFO: renamed from: a */
    public final RSAPublicKey f17335a;

    /* JADX INFO: renamed from: b */
    public final String f17336b;

    /* JADX INFO: renamed from: c */
    public final byte[] f17337c;

    /* JADX INFO: renamed from: d */
    public final byte[] f17338d;

    /* JADX INFO: renamed from: e */
    public final Provider f17339e;

    public C4221x(RSAPublicKey rSAPublicKey, C3804j0.c cVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!f17332f.mo48126a()) {
            throw new GeneralSecurityException("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        C5188a0.m24125c(rSAPublicKey.getModulus().bitLength());
        C5188a0.m24126d(rSAPublicKey.getPublicExponent());
        this.f17335a = rSAPublicKey;
        this.f17336b = m20755d(cVar);
        this.f17337c = bArr;
        this.f17338d = bArr2;
        this.f17339e = provider;
    }

    /* JADX INFO: renamed from: b */
    private static Provider m20753b() {
        if (!C13236s0.m50629d() || C13236s0.m50628c().intValue() > 21) {
            return C13203c.m50407a();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10678a0 m20754c(C3808l0 c3808l0) throws NoSuchProviderException {
        Provider providerM20753b = m20753b();
        if (providerM20753b != null) {
            return new C4221x((RSAPublicKey) KeyFactory.getInstance("RSA", providerM20753b).generatePublic(new RSAPublicKeySpec(c3808l0.m19484d(), c3808l0.m19485e().m19460e())), c3808l0.m19485e().m19458c(), c3808l0.mo19412b().m26155d(), c3808l0.m19485e().m19461f().equals(C3804j0.d.f15979d) ? f17334h : f17333g, providerM20753b);
        }
        throw new NoSuchProviderException("RSA-PKCS1.5 using Conscrypt is not supported.");
    }

    /* JADX INFO: renamed from: d */
    public static String m20755d(C3804j0.c cVar) throws GeneralSecurityException {
        if (cVar == C3804j0.c.f15973b) {
            return "SHA256withRSA";
        }
        if (cVar == C3804j0.c.f15974c) {
            return "SHA384withRSA";
        }
        if (cVar == C3804j0.c.f15975d) {
            return "SHA512withRSA";
        }
        throw new GeneralSecurityException("unknown hash type");
    }

    @Override // re.InterfaceC10678a0
    /* JADX INFO: renamed from: a */
    public void mo19452a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        boolean zVerify;
        if (!C13236s0.m50630e(this.f17337c, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        Signature signature = Signature.getInstance(this.f17336b, this.f17339e);
        signature.initVerify(this.f17335a);
        signature.update(bArr2);
        byte[] bArr3 = this.f17338d;
        if (bArr3.length > 0) {
            signature.update(bArr3);
        }
        try {
            zVerify = signature.verify(Arrays.copyOfRange(bArr, this.f17337c.length, bArr.length));
        } catch (RuntimeException unused) {
            zVerify = false;
        }
        if (!zVerify) {
            throw new GeneralSecurityException("Invalid signature");
        }
    }
}
