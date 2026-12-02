package p075df;

import cf.C1602f0;
import cf.C1638x0;
import cf.C1640y0;
import com.google.mlkit.vision.barcode.common.Barcode;
import gf.C5928b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p103ef.C4200e0;
import p131ff.C5201m;
import p131ff.C5212x;
import p131ff.C5213y;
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

/* JADX INFO: renamed from: df.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3832x0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C3822s0, InterfaceC10711z> f16064a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: df.u0
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5212x.m24214b((C3822s0) abstractC10697l);
        }
    }, C3822s0.class, InterfaceC10711z.class);

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C3824t0, InterfaceC10678a0> f16065b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: df.v0
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5213y.m24218b((C3824t0) abstractC10697l);
        }
    }, C3824t0.class, InterfaceC10678a0.class);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC10710y<InterfaceC10711z> f16066c = C13227o.m50593f(m19546c(), InterfaceC10711z.class, C1638x0.m8924s0());

    /* JADX INFO: renamed from: d */
    public static final InterfaceC10698m<InterfaceC10678a0> f16067d = C13227o.m50592e(C3834y0.m19549a(), InterfaceC10678a0.class, C1602f0.c.ASYMMETRIC_PUBLIC, C1640y0.m8966l0());

    /* JADX INFO: renamed from: e */
    public static final C13240w.a<C3820r0> f16068e = new C13240w.a() { // from class: df.w0
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C3832x0.m19545b((C3820r0) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: f */
    public static final C12572b.b f16069f = C12572b.b.f45921b;

    /* JADX INFO: renamed from: b */
    public static C3822s0 m19545b(C3820r0 c3820r0, Integer num) throws GeneralSecurityException {
        KeyPairGenerator keyPairGeneratorM24185a = C5201m.f20631g.m24185a("RSA");
        keyPairGeneratorM24185a.initialize(new RSAKeyGenParameterSpec(c3820r0.m19508d(), new BigInteger(1, c3820r0.m19509e().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGeneratorM24185a.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        return C3822s0.m19521d().m19535f(C3824t0.m19536c().m19543e(c3820r0).m19542d(rSAPublicKey.getModulus()).m19541c(num).m19539a()).m19533d(C5928b.m26156a(rSAPrivateCrtKey.getPrimeP(), C10695j.m42114a()), C5928b.m26156a(rSAPrivateCrtKey.getPrimeQ(), C10695j.m42114a())).m19534e(C5928b.m26156a(rSAPrivateCrtKey.getPrivateExponent(), C10695j.m42114a())).m19532c(C5928b.m26156a(rSAPrivateCrtKey.getPrimeExponentP(), C10695j.m42114a()), C5928b.m26156a(rSAPrivateCrtKey.getPrimeExponentQ(), C10695j.m42114a())).m19531b(C5928b.m26156a(rSAPrivateCrtKey.getCrtCoefficient(), C10695j.m42114a())).m19530a();
    }

    /* JADX INFO: renamed from: c */
    public static String m19546c() {
        return "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey";
    }

    /* JADX INFO: renamed from: d */
    public static Map<String, AbstractC10709x> m19547d() {
        HashMap map = new HashMap();
        C3820r0.b bVarM19506b = C3820r0.m19506b();
        C3820r0.c cVar = C3820r0.c.f16034b;
        C3820r0.b bVarM19515c = bVarM19506b.m19518f(cVar).m19514b(cVar).m19517e(32).m19515c(3072);
        BigInteger bigInteger = C3820r0.f16019g;
        C3820r0.b bVarM19516d = bVarM19515c.m19516d(bigInteger);
        C3820r0.d dVar = C3820r0.d.f16038b;
        map.put("RSA_SSA_PSS_3072_SHA256_F4", bVarM19516d.m19519g(dVar).m19513a());
        C3820r0.b bVarM19516d2 = C3820r0.m19506b().m19518f(cVar).m19514b(cVar).m19517e(32).m19515c(3072).m19516d(bigInteger);
        C3820r0.d dVar2 = C3820r0.d.f16041e;
        map.put("RSA_SSA_PSS_3072_SHA256_F4_RAW", bVarM19516d2.m19519g(dVar2).m19513a());
        map.put("RSA_SSA_PSS_3072_SHA256_SHA256_32_F4", C3794e0.f15938m);
        C3820r0.b bVarM19506b2 = C3820r0.m19506b();
        C3820r0.c cVar2 = C3820r0.c.f16036d;
        map.put("RSA_SSA_PSS_4096_SHA512_F4", bVarM19506b2.m19518f(cVar2).m19514b(cVar2).m19517e(64).m19515c(Barcode.FORMAT_AZTEC).m19516d(bigInteger).m19519g(dVar).m19513a());
        map.put("RSA_SSA_PSS_4096_SHA512_F4_RAW", C3820r0.m19506b().m19518f(cVar2).m19514b(cVar2).m19517e(64).m19515c(Barcode.FORMAT_AZTEC).m19516d(bigInteger).m19519g(dVar2).m19513a());
        map.put("RSA_SSA_PSS_4096_SHA512_SHA512_64_F4", C3794e0.f15939n);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: e */
    public static void m19548e(boolean z10) throws GeneralSecurityException {
        C12572b.b bVar = f16069f;
        if (!bVar.mo48126a()) {
            throw new GeneralSecurityException("Can not use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        C4200e0.m20677p();
        C13243z.m50655a().m50657c(m19547d());
        C13200a0.m50400c().m50403d(f16064a);
        C13200a0.m50400c().m50403d(f16065b);
        C13240w.m50646f().m50648b(f16068e, C3820r0.class);
        C13221l.m50561d().m50568h(f16066c, bVar, z10);
        C13221l.m50561d().m50568h(f16067d, bVar, false);
    }
}
