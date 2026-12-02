package p103ef;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import p075df.C3820r0;
import p075df.C3824t0;
import p131ff.C5188a0;
import p530we.C12572b;
import re.InterfaceC10678a0;
import ye.C13203c;
import ye.C13236s0;

/* JADX INFO: renamed from: ef.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4204g0 implements InterfaceC10678a0 {

    /* JADX INFO: renamed from: g */
    public static final C12572b.b f17297g = C12572b.b.f45921b;

    /* JADX INFO: renamed from: h */
    public static final byte[] f17298h = new byte[0];

    /* JADX INFO: renamed from: i */
    public static final byte[] f17299i = {0};

    /* JADX INFO: renamed from: a */
    public final RSAPublicKey f17300a;

    /* JADX INFO: renamed from: b */
    public final String f17301b;

    /* JADX INFO: renamed from: c */
    public final PSSParameterSpec f17302c;

    /* JADX INFO: renamed from: d */
    public final byte[] f17303d;

    /* JADX INFO: renamed from: e */
    public final byte[] f17304e;

    /* JADX INFO: renamed from: f */
    public final Provider f17305f;

    public C4204g0(RSAPublicKey rSAPublicKey, C3820r0.c cVar, C3820r0.c cVar2, int i10, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!f17297g.mo48126a()) {
            throw new GeneralSecurityException("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        if (!cVar.equals(cVar2)) {
            throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
        }
        C5188a0.m24125c(rSAPublicKey.getModulus().bitLength());
        C5188a0.m24126d(rSAPublicKey.getPublicExponent());
        this.f17300a = rSAPublicKey;
        this.f17301b = m20710d(cVar);
        this.f17302c = m20713g(cVar, cVar2, i10);
        this.f17303d = bArr;
        this.f17304e = bArr2;
        this.f17305f = provider;
    }

    /* JADX INFO: renamed from: b */
    public static Provider m20708b() {
        if (!C13236s0.m50629d() || C13236s0.m50628c().intValue() > 23) {
            return C13203c.m50407a();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10678a0 m20709c(C3824t0 c3824t0) throws NoSuchProviderException {
        Provider providerM20708b = m20708b();
        if (providerM20708b == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA", providerM20708b).generatePublic(new RSAPublicKeySpec(c3824t0.m19537d(), c3824t0.m19538e().m19509e()));
        C3820r0 c3820r0M19538e = c3824t0.m19538e();
        return new C4204g0(rSAPublicKey, c3820r0M19538e.m19511g(), c3820r0M19538e.m19507c(), c3820r0M19538e.m19510f(), c3824t0.mo19412b().m26155d(), c3824t0.m19538e().m19512h().equals(C3820r0.d.f16040d) ? f17299i : f17298h, providerM20708b);
    }

    /* JADX INFO: renamed from: d */
    public static String m20710d(C3820r0.c cVar) {
        if (cVar == C3820r0.c.f16034b) {
            return "SHA256withRSA/PSS";
        }
        if (cVar == C3820r0.c.f16035c) {
            return "SHA384withRSA/PSS";
        }
        if (cVar == C3820r0.c.f16036d) {
            return "SHA512withRSA/PSS";
        }
        throw new IllegalArgumentException("Unsupported hash: " + cVar);
    }

    /* JADX INFO: renamed from: e */
    public static String m20711e(C3820r0.c cVar) {
        if (cVar == C3820r0.c.f16034b) {
            return "SHA-256";
        }
        if (cVar == C3820r0.c.f16035c) {
            return "SHA-384";
        }
        if (cVar == C3820r0.c.f16036d) {
            return "SHA-512";
        }
        throw new IllegalArgumentException("Unsupported MD hash: " + cVar);
    }

    /* JADX INFO: renamed from: f */
    public static MGF1ParameterSpec m20712f(C3820r0.c cVar) {
        if (cVar == C3820r0.c.f16034b) {
            return MGF1ParameterSpec.SHA256;
        }
        if (cVar == C3820r0.c.f16035c) {
            return MGF1ParameterSpec.SHA384;
        }
        if (cVar == C3820r0.c.f16036d) {
            return MGF1ParameterSpec.SHA512;
        }
        throw new IllegalArgumentException("Unsupported MGF1 hash: " + cVar);
    }

    /* JADX INFO: renamed from: g */
    public static PSSParameterSpec m20713g(C3820r0.c cVar, C3820r0.c cVar2, int i10) {
        return new PSSParameterSpec(m20711e(cVar), "MGF1", m20712f(cVar2), i10, 1);
    }

    @Override // re.InterfaceC10678a0
    /* JADX INFO: renamed from: a */
    public void mo19452a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!C13236s0.m50630e(this.f17303d, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        Signature signature = Signature.getInstance(this.f17301b, this.f17305f);
        signature.initVerify(this.f17300a);
        signature.setParameter(this.f17302c);
        signature.update(bArr2);
        byte[] bArr3 = this.f17304e;
        if (bArr3.length > 0) {
            signature.update(bArr3);
        }
        byte[] bArr4 = this.f17303d;
        if (!signature.verify(bArr, bArr4.length, bArr.length - bArr4.length)) {
            throw new GeneralSecurityException("signature verification failed");
        }
    }
}
