package p075df;

import cf.C1602f0;
import cf.C1629t;
import cf.C1631u;
import gf.C5928b;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p103ef.C4203g;
import p131ff.C5195g;
import p131ff.C5196h;
import p131ff.C5199k;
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

/* JADX INFO: renamed from: df.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C3797g {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C3785b, InterfaceC10711z> f15940a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: df.d
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5195g.m24155b((C3785b) abstractC10697l);
        }
    }, C3785b.class, InterfaceC10711z.class);

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C3788c, InterfaceC10678a0> f15941b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: df.e
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5196h.m24157b((C3788c) abstractC10697l);
        }
    }, C3788c.class, InterfaceC10678a0.class);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC10710y<InterfaceC10711z> f15942c = C13227o.m50593f(m19438c(), InterfaceC10711z.class, C1629t.m8783h0());

    /* JADX INFO: renamed from: d */
    public static final InterfaceC10698m<InterfaceC10678a0> f15943d = C13227o.m50592e(C3799h.m19447a(), InterfaceC10678a0.class, C1602f0.c.ASYMMETRIC_PUBLIC, C1631u.m8834k0());

    /* JADX INFO: renamed from: e */
    public static final C13240w.a<C3782a> f15944e = new C13240w.a() { // from class: df.f
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C3797g.m19437b((C3782a) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: f */
    public static final C12572b.b f15945f = C12572b.b.f45921b;

    /* JADX INFO: renamed from: b */
    public static C3785b m19437b(C3782a c3782a, Integer num) throws GeneralSecurityException {
        KeyPair keyPairM24173f = C5199k.m24173f(c3782a.m19390c().m19399a());
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairM24173f.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairM24173f.getPrivate();
        return C3785b.m19400d().m19408c(C3788c.m19411c().m19418d(c3782a).m19417c(num).m19419e(eCPublicKey.getW()).m19415a()).m19407b(C5928b.m26156a(eCPrivateKey.getS(), C10695j.m42114a())).m19406a();
    }

    /* JADX INFO: renamed from: c */
    public static String m19438c() {
        return "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey";
    }

    /* JADX INFO: renamed from: d */
    public static Map<String, AbstractC10709x> m19439d() {
        HashMap map = new HashMap();
        map.put("ECDSA_P256", C3794e0.f15926a);
        map.put("ECDSA_P256_IEEE_P1363", C3794e0.f15929d);
        map.put("ECDSA_P256_RAW", C3782a.m19388b().m19396c(C3782a.d.f15903b).m19395b(C3782a.c.f15898c).m19397d(C3782a.e.f15907b).m19398e(C3782a.f.f15913e).m19394a());
        map.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", C3794e0.f15931f);
        map.put("ECDSA_P384", C3794e0.f15927b);
        map.put("ECDSA_P384_IEEE_P1363", C3794e0.f15930e);
        C3782a.b bVarM19396c = C3782a.m19388b().m19396c(C3782a.d.f15905d);
        C3782a.c cVar = C3782a.c.f15899d;
        C3782a.b bVarM19395b = bVarM19396c.m19395b(cVar);
        C3782a.e eVar = C3782a.e.f15908c;
        C3782a.b bVarM19397d = bVarM19395b.m19397d(eVar);
        C3782a.f fVar = C3782a.f.f15910b;
        map.put("ECDSA_P384_SHA512", bVarM19397d.m19398e(fVar).m19394a());
        map.put("ECDSA_P384_SHA384", C3782a.m19388b().m19396c(C3782a.d.f15904c).m19395b(cVar).m19397d(eVar).m19398e(fVar).m19394a());
        map.put("ECDSA_P521", C3794e0.f15928c);
        map.put("ECDSA_P521_IEEE_P1363", C3794e0.f15932g);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: e */
    public static void m19440e(boolean z10) throws GeneralSecurityException {
        C12572b.b bVar = f15945f;
        if (!bVar.mo48126a()) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
        }
        C4203g.m20695m();
        C13243z.m50655a().m50657c(m19439d());
        C13200a0.m50400c().m50403d(f15940a);
        C13200a0.m50400c().m50403d(f15941b);
        C13240w.m50646f().m50648b(f15944e, C3782a.class);
        C13221l.m50561d().m50568h(f15942c, bVar, z10);
        C13221l.m50561d().m50568h(f15943d, bVar, false);
    }
}
