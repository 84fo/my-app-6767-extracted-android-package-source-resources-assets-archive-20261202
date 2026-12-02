package p075df;

import cf.C1602f0;
import cf.C1630t0;
import cf.C1632u0;
import com.google.mlkit.vision.barcode.common.Barcode;
import gf.C5928b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.HashMap;
import java.util.Map;
import p103ef.C4220w;
import p131ff.C5201m;
import p131ff.C5210v;
import p131ff.C5211w;
import p530we.C12572b;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10695j;
import re.InterfaceC10678a0;
import re.InterfaceC10698m;
import re.InterfaceC10710y;
import re.InterfaceC10711z;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13221l;
import ye.C13227o;
import ye.C13240w;
import ye.C13243z;

/* JADX INFO: renamed from: df.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3816p0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C3806k0, InterfaceC10711z> f16013a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: df.m0
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5210v.m24208b((C3806k0) abstractC10697l);
        }
    }, C3806k0.class, InterfaceC10711z.class);

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C3808l0, InterfaceC10678a0> f16014b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: df.n0
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5211w.m24210b((C3808l0) abstractC10697l);
        }
    }, C3808l0.class, InterfaceC10678a0.class);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC10710y<InterfaceC10711z> f16015c = C13227o.m50593f(m19502c(), InterfaceC10711z.class, C1630t0.m8802s0());

    /* JADX INFO: renamed from: d */
    public static final InterfaceC10698m<InterfaceC10678a0> f16016d = C13227o.m50592e(C3818q0.m19505a(), InterfaceC10678a0.class, C1602f0.c.ASYMMETRIC_PUBLIC, C1632u0.m8852k0());

    /* JADX INFO: renamed from: e */
    public static final C13240w.a<C3804j0> f16017e = new C13240w.a() { // from class: df.o0
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C3816p0.m19501b((C3804j0) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: f */
    public static final C12572b.b f16018f = C12572b.b.f45921b;

    /* JADX INFO: renamed from: b */
    public static C3806k0 m19501b(C3804j0 c3804j0, Integer num) throws GeneralSecurityException {
        KeyPairGenerator keyPairGeneratorM24185a = C5201m.f20631g.m24185a("RSA");
        keyPairGeneratorM24185a.initialize(new RSAKeyGenParameterSpec(c3804j0.m19459d(), new BigInteger(1, c3804j0.m19460e().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGeneratorM24185a.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        return C3806k0.m19468d().m19482f(C3808l0.m19483c().m19490e(c3804j0).m19489d(rSAPublicKey.getModulus()).m19488c(num).m19486a()).m19480d(C5928b.m26156a(rSAPrivateCrtKey.getPrimeP(), C10695j.m42114a()), C5928b.m26156a(rSAPrivateCrtKey.getPrimeQ(), C10695j.m42114a())).m19481e(C5928b.m26156a(rSAPrivateCrtKey.getPrivateExponent(), C10695j.m42114a())).m19479c(C5928b.m26156a(rSAPrivateCrtKey.getPrimeExponentP(), C10695j.m42114a()), C5928b.m26156a(rSAPrivateCrtKey.getPrimeExponentQ(), C10695j.m42114a())).m19478b(C5928b.m26156a(rSAPrivateCrtKey.getCrtCoefficient(), C10695j.m42114a())).m19477a();
    }

    /* JADX INFO: renamed from: c */
    public static String m19502c() {
        return "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey";
    }

    /* JADX INFO: renamed from: d */
    public static Map<String, AbstractC10709x> m19503d() {
        HashMap map = new HashMap();
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4", C3794e0.f15935j);
        C3804j0.b bVarM19464c = C3804j0.m19457b().m19463b(C3804j0.c.f15973b).m19464c(3072);
        BigInteger bigInteger = C3804j0.f15962e;
        C3804j0.b bVarM19465d = bVarM19464c.m19465d(bigInteger);
        C3804j0.d dVar = C3804j0.d.f15980e;
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", bVarM19465d.m19466e(dVar).m19462a());
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", C3794e0.f15936k);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4", C3794e0.f15937l);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", C3804j0.m19457b().m19463b(C3804j0.c.f15975d).m19464c(Barcode.FORMAT_AZTEC).m19465d(bigInteger).m19466e(dVar).m19462a());
        return map;
    }

    /* JADX INFO: renamed from: e */
    public static void m19504e(boolean z10) throws GeneralSecurityException {
        C12572b.b bVar = f16018f;
        if (!bVar.mo48126a()) {
            throw new GeneralSecurityException("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
        }
        C4220w.m20748p();
        C13243z.m50655a().m50657c(m19503d());
        C13200a0.m50400c().m50403d(f16013a);
        C13200a0.m50400c().m50403d(f16014b);
        C13240w.m50646f().m50648b(f16017e, C3804j0.class);
        C13221l.m50561d().m50568h(f16015c, bVar, z10);
        C13221l.m50561d().m50568h(f16016d, bVar, false);
    }
}
