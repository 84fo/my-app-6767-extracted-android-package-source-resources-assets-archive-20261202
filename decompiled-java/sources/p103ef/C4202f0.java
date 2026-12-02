package p103ef;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPrivateCrtKeySpec;
import p075df.C3820r0;
import p075df.C3822s0;
import p131ff.C5188a0;
import p131ff.C5193e;
import p530we.C12572b;
import re.C10695j;
import re.InterfaceC10711z;

/* JADX INFO: renamed from: ef.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4202f0 implements InterfaceC10711z {

    /* JADX INFO: renamed from: g */
    public static final C12572b.b f17276g = C12572b.b.f45921b;

    /* JADX INFO: renamed from: h */
    public static final byte[] f17277h = new byte[0];

    /* JADX INFO: renamed from: i */
    public static final byte[] f17278i = {0};

    /* JADX INFO: renamed from: a */
    public final RSAPrivateCrtKey f17279a;

    /* JADX INFO: renamed from: b */
    public final String f17280b;

    /* JADX INFO: renamed from: c */
    public final PSSParameterSpec f17281c;

    /* JADX INFO: renamed from: d */
    public final byte[] f17282d;

    /* JADX INFO: renamed from: e */
    public final byte[] f17283e;

    /* JADX INFO: renamed from: f */
    public final Provider f17284f;

    public C4202f0(RSAPrivateCrtKey rSAPrivateCrtKey, C3820r0.c cVar, C3820r0.c cVar2, int i10, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!f17276g.mo48126a()) {
            throw new GeneralSecurityException("Cannot use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        C5188a0.m24125c(rSAPrivateCrtKey.getModulus().bitLength());
        C5188a0.m24126d(rSAPrivateCrtKey.getPublicExponent());
        this.f17279a = rSAPrivateCrtKey;
        this.f17280b = C4204g0.m20710d(cVar);
        this.f17281c = C4204g0.m20713g(cVar, cVar2, i10);
        this.f17282d = bArr;
        this.f17283e = bArr2;
        this.f17284f = provider;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10711z m20682b(C3822s0 c3822s0) throws NoSuchAlgorithmException, NoSuchProviderException {
        Provider providerM20708b = C4204g0.m20708b();
        if (providerM20708b == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", providerM20708b);
        C3820r0 c3820r0M19523f = c3822s0.m19523f();
        return new C4202f0((RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(c3822s0.mo19401c().m19537d(), c3820r0M19523f.m19509e(), c3822s0.m19528k().m26157b(C10695j.m42114a()), c3822s0.m19526i().m26157b(C10695j.m42114a()), c3822s0.m19527j().m26157b(C10695j.m42114a()), c3822s0.m19524g().m26157b(C10695j.m42114a()), c3822s0.m19525h().m26157b(C10695j.m42114a()), c3822s0.m19522e().m26157b(C10695j.m42114a()))), c3820r0M19523f.m19511g(), c3820r0M19523f.m19507c(), c3820r0M19523f.m19510f(), c3822s0.m19410b().m26155d(), c3820r0M19523f.m19512h().equals(C3820r0.d.f16040d) ? f17278i : f17277h, providerM20708b);
    }

    @Override // re.InterfaceC10711z
    /* JADX INFO: renamed from: a */
    public byte[] mo19446a(byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature signature = Signature.getInstance(this.f17280b, this.f17284f);
        signature.initSign(this.f17279a);
        signature.setParameter(this.f17281c);
        signature.update(bArr);
        byte[] bArr2 = this.f17283e;
        if (bArr2.length > 0) {
            signature.update(bArr2);
        }
        byte[] bArrSign = signature.sign();
        byte[] bArr3 = this.f17282d;
        return bArr3.length == 0 ? bArrSign : C5193e.m24147a(bArr3, bArrSign);
    }
}
