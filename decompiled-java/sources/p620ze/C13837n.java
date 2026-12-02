package p620ze;

import af.C0169h;
import af.C0174m;
import cf.C1594c0;
import cf.C1602f0;
import gf.C5929c;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p131ff.C5208t;
import p530we.C12572b;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10700o;
import re.InterfaceC10698m;
import re.InterfaceC10708w;
import se.C10939h;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13221l;
import ye.C13227o;
import ye.C13234r0;
import ye.C13240w;
import ye.C13241x;
import ye.C13243z;

/* JADX INFO: renamed from: ze.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C13837n {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C13832i, InterfaceC13830g> f50278a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: ze.j
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return new C0169h((C13832i) abstractC10697l);
        }
    }, C13832i.class, InterfaceC13830g.class);

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C13832i, InterfaceC10708w> f50279b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: ze.k
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5208t.m24206d((C13832i) abstractC10697l);
        }
    }, C13832i.class, InterfaceC10708w.class);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC10698m<InterfaceC10708w> f50280c = C13227o.m50592e("type.googleapis.com/google.crypto.tink.HmacKey", InterfaceC10708w.class, C1602f0.c.SYMMETRIC, C1594c0.m8421i0());

    /* JADX INFO: renamed from: d */
    public static final C13241x.a<C13838o> f50281d = new C10939h();

    /* JADX INFO: renamed from: e */
    public static final C13240w.a<C13838o> f50282e = new C13240w.a() { // from class: ze.l
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C13837n.m52397b((C13838o) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: f */
    public static final C12572b.b f50283f = C12572b.b.f45921b;

    /* JADX INFO: renamed from: b */
    public static C13832i m52397b(C13838o c13838o, Integer num) {
        return C13832i.m52387b().m52395e(c13838o).m52394d(C5929c.m26159b(c13838o.m52404e())).m52393c(num).m52391a();
    }

    /* JADX INFO: renamed from: c */
    public static final C10700o m52398c() {
        return (C10700o) C13234r0.m50622a(new C13234r0.a() { // from class: ze.m
            @Override // ye.C13234r0.a
            public final Object get() {
                return C10700o.m42131a(C13838o.m52401b().m52410c(32).m52411d(16).m52409b(C13838o.c.f50294d).m52412e(C13838o.d.f50298b).m52408a());
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static Map<String, AbstractC10709x> m52399d() {
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", C13849z.f50312a);
        C13838o.b bVarM52411d = C13838o.m52401b().m52410c(32).m52411d(16);
        C13838o.d dVar = C13838o.d.f50301e;
        C13838o.b bVarM52412e = bVarM52411d.m52412e(dVar);
        C13838o.c cVar = C13838o.c.f50294d;
        map.put("HMAC_SHA256_128BITTAG_RAW", bVarM52412e.m52409b(cVar).m52408a());
        C13838o.b bVarM52411d2 = C13838o.m52401b().m52410c(32).m52411d(32);
        C13838o.d dVar2 = C13838o.d.f50298b;
        map.put("HMAC_SHA256_256BITTAG", bVarM52411d2.m52412e(dVar2).m52409b(cVar).m52408a());
        map.put("HMAC_SHA256_256BITTAG_RAW", C13838o.m52401b().m52410c(32).m52411d(32).m52412e(dVar).m52409b(cVar).m52408a());
        C13838o.b bVarM52412e2 = C13838o.m52401b().m52410c(64).m52411d(16).m52412e(dVar2);
        C13838o.c cVar2 = C13838o.c.f50296f;
        map.put("HMAC_SHA512_128BITTAG", bVarM52412e2.m52409b(cVar2).m52408a());
        map.put("HMAC_SHA512_128BITTAG_RAW", C13838o.m52401b().m52410c(64).m52411d(16).m52412e(dVar).m52409b(cVar2).m52408a());
        map.put("HMAC_SHA512_256BITTAG", C13838o.m52401b().m52410c(64).m52411d(32).m52412e(dVar2).m52409b(cVar2).m52408a());
        map.put("HMAC_SHA512_256BITTAG_RAW", C13838o.m52401b().m52410c(64).m52411d(32).m52412e(dVar).m52409b(cVar2).m52408a());
        map.put("HMAC_SHA512_512BITTAG", C13849z.f50315d);
        map.put("HMAC_SHA512_512BITTAG_RAW", C13838o.m52401b().m52410c(64).m52411d(64).m52412e(dVar).m52409b(cVar2).m52408a());
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: e */
    public static void m52400e(boolean z10) throws GeneralSecurityException {
        C12572b.b bVar = f50283f;
        if (!bVar.mo48126a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        C0174m.m498h();
        C13200a0.m50400c().m50403d(f50278a);
        C13200a0.m50400c().m50403d(f50279b);
        C13243z.m50655a().m50657c(m52399d());
        C13240w.m50646f().m50648b(f50282e, C13838o.class);
        C13241x.m50651b().m50652a(f50281d, C13838o.class);
        C13221l.m50561d().m50568h(f50280c, bVar, z10);
    }
}
