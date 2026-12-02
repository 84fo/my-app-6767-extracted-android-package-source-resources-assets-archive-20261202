package p131ff;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;
import p075df.C3804j0;
import p075df.C3806k0;
import p530we.C12572b;
import re.C10695j;
import re.InterfaceC10678a0;
import re.InterfaceC10711z;

/* JADX INFO: renamed from: ff.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C5210v implements InterfaceC10711z {

    /* JADX INFO: renamed from: f */
    public static final C12572b.b f20659f = C12572b.b.f45921b;

    /* JADX INFO: renamed from: g */
    public static final byte[] f20660g = new byte[0];

    /* JADX INFO: renamed from: h */
    public static final byte[] f20661h = {0};

    /* JADX INFO: renamed from: i */
    public static final byte[] f20662i = {1, 2, 3};

    /* JADX INFO: renamed from: a */
    public final RSAPrivateCrtKey f20663a;

    /* JADX INFO: renamed from: b */
    public final RSAPublicKey f20664b;

    /* JADX INFO: renamed from: c */
    public final String f20665c;

    /* JADX INFO: renamed from: d */
    public final byte[] f20666d;

    /* JADX INFO: renamed from: e */
    public final byte[] f20667e;

    public C5210v(RSAPrivateCrtKey rSAPrivateCrtKey, EnumC5203o enumC5203o, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!f20659f.mo48126a()) {
            throw new GeneralSecurityException("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        }
        C5188a0.m24127e(enumC5203o);
        C5188a0.m24125c(rSAPrivateCrtKey.getModulus().bitLength());
        C5188a0.m24126d(rSAPrivateCrtKey.getPublicExponent());
        this.f20663a = rSAPrivateCrtKey;
        this.f20665c = C5214z.m24227g(enumC5203o);
        this.f20664b = (RSAPublicKey) C5201m.f20632h.m24185a("RSA").generatePublic(new RSAPublicKeySpec(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent()));
        this.f20666d = bArr;
        this.f20667e = bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10711z m24208b(C3806k0 c3806k0) throws GeneralSecurityException {
        C5210v c5210v = new C5210v((RSAPrivateCrtKey) C5201m.f20632h.m24185a("RSA").generatePrivate(new RSAPrivateCrtKeySpec(c3806k0.mo19401c().m19484d(), c3806k0.m19470f().m19460e(), c3806k0.m19475k().m26157b(C10695j.m42114a()), c3806k0.m19473i().m26157b(C10695j.m42114a()), c3806k0.m19474j().m26157b(C10695j.m42114a()), c3806k0.m19471g().m26157b(C10695j.m42114a()), c3806k0.m19472h().m26157b(C10695j.m42114a()), c3806k0.m19469e().m26157b(C10695j.m42114a()))), (EnumC5203o) C5211w.f20671d.m50495c(c3806k0.m19470f().m19458c()), c3806k0.m19410b().m26155d(), c3806k0.m19470f().m19461f().equals(C3804j0.d.f15979d) ? f20661h : f20660g);
        InterfaceC10678a0 interfaceC10678a0M24210b = C5211w.m24210b(c3806k0.mo19401c());
        try {
            byte[] bArr = f20662i;
            interfaceC10678a0M24210b.mo19452a(c5210v.mo19446a(bArr), bArr);
            return c5210v;
        } catch (GeneralSecurityException e10) {
            throw new GeneralSecurityException("RsaSsaPkcs1 signing with private key followed by verifying with public key failed. The key may be corrupted.", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    private byte[] m24209c(byte[] bArr) throws SignatureException, InvalidKeyException {
        C5201m<InterfaceC5202n.g, Signature> c5201m = C5201m.f20628d;
        Signature signatureM24185a = c5201m.m24185a(this.f20665c);
        signatureM24185a.initSign(this.f20663a);
        signatureM24185a.update(bArr);
        byte[] bArr2 = this.f20667e;
        if (bArr2.length > 0) {
            signatureM24185a.update(bArr2);
        }
        byte[] bArrSign = signatureM24185a.sign();
        Signature signatureM24185a2 = c5201m.m24185a(this.f20665c);
        signatureM24185a2.initVerify(this.f20664b);
        signatureM24185a2.update(bArr);
        byte[] bArr3 = this.f20667e;
        if (bArr3.length > 0) {
            signatureM24185a2.update(bArr3);
        }
        if (signatureM24185a2.verify(bArrSign)) {
            return bArrSign;
        }
        throw new RuntimeException("Security bug: RSA signature computation error");
    }

    @Override // re.InterfaceC10711z
    /* JADX INFO: renamed from: a */
    public byte[] mo19446a(byte[] bArr) throws SignatureException, InvalidKeyException {
        byte[] bArrM24209c = m24209c(bArr);
        byte[] bArr2 = this.f20666d;
        return bArr2.length == 0 ? bArrM24209c : C5193e.m24147a(bArr2, bArrM24209c);
    }
}
