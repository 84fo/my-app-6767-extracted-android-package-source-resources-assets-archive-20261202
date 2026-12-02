package se;

import cf.C1596d;
import cf.C1602f0;
import gf.C5929c;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p131ff.C5200l;
import p458te.C11326e;
import p530we.C12572b;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.InterfaceC10677a;
import re.InterfaceC10698m;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13221l;
import ye.C13227o;
import ye.C13240w;
import ye.C13241x;
import ye.C13243z;

/* JADX INFO: renamed from: se.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C10945j {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C10933f, InterfaceC10677a> f40476a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: se.g
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5200l.m24183c((C10933f) abstractC10697l);
        }
    }, C10933f.class, InterfaceC10677a.class);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC10698m<InterfaceC10677a> f40477b = C13227o.m50592e(m43124b(), InterfaceC10677a.class, C1602f0.c.SYMMETRIC, C1596d.m8443h0());

    /* JADX INFO: renamed from: c */
    public static final C13241x.a<C10948k> f40478c = new C10939h();

    /* JADX INFO: renamed from: d */
    public static final C13240w.a<C10948k> f40479d = new C13240w.a() { // from class: se.i
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C10945j.m43123a((C10948k) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: e */
    public static final C12572b.b f40480e = C12572b.b.f45921b;

    /* JADX INFO: renamed from: a */
    public static C10933f m43123a(C10948k c10948k, Integer num) throws GeneralSecurityException {
        m43127e(c10948k);
        return C10933f.m43101b().m43111f(c10948k).m43110e(num).m43108c(C5929c.m26159b(c10948k.m43138c())).m43109d(C5929c.m26159b(c10948k.m43140e())).m43106a();
    }

    /* JADX INFO: renamed from: b */
    public static String m43124b() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    /* JADX INFO: renamed from: c */
    public static Map<String, AbstractC10709x> m43125c() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", C10947j1.f40485e);
        C10948k.b bVarM43149e = C10948k.m43137b().m43146b(16).m43148d(32).m43150f(16).m43149e(16);
        C10948k.c cVar = C10948k.c.f40507d;
        C10948k.b bVarM43147c = bVarM43149e.m43147c(cVar);
        C10948k.d dVar = C10948k.d.f40513d;
        map.put("AES128_CTR_HMAC_SHA256_RAW", bVarM43147c.m43151g(dVar).m43145a());
        map.put("AES256_CTR_HMAC_SHA256", C10947j1.f40486f);
        map.put("AES256_CTR_HMAC_SHA256_RAW", C10948k.m43137b().m43146b(32).m43148d(32).m43150f(32).m43149e(16).m43147c(cVar).m43151g(dVar).m43145a());
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: d */
    public static void m43126d(boolean z10) throws GeneralSecurityException {
        C12572b.b bVar = f40480e;
        if (!bVar.mo48126a()) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        C11326e.m44342h();
        C13200a0.m50400c().m50403d(f40476a);
        C13243z.m50655a().m50657c(m43125c());
        C13241x.m50651b().m50652a(f40478c, C10948k.class);
        C13240w.m50646f().m50648b(f40479d, C10948k.class);
        C13221l.m50561d().m50568h(f40477b, bVar, z10);
    }

    /* JADX INFO: renamed from: e */
    public static void m43127e(C10948k c10948k) throws GeneralSecurityException {
        if (c10948k.m43138c() != 16 && c10948k.m43138c() != 32) {
            throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
        }
    }
}
