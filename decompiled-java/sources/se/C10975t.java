package se;

import cf.C1602f0;
import cf.C1613l;
import gf.C5929c;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p131ff.C5191c;
import p458te.C11348p;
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

/* JADX INFO: renamed from: se.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C10975t {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C10966q, InterfaceC10677a> f40580a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: se.r
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5191c.m24140c((C10966q) abstractC10697l);
        }
    }, C10966q.class, InterfaceC10677a.class);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC10698m<InterfaceC10677a> f40581b = C13227o.m50592e(m43235c(), InterfaceC10677a.class, C1602f0.c.SYMMETRIC, C1613l.m8650f0());

    /* JADX INFO: renamed from: c */
    public static final C13241x.a<C10978u> f40582c = new C10939h();

    /* JADX INFO: renamed from: d */
    public static final C13240w.a<C10978u> f40583d = new C13240w.a() { // from class: se.s
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C10975t.m43234b((C10978u) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: e */
    public static final C12572b.b f40584e = C12572b.b.f45921b;

    /* JADX INFO: renamed from: b */
    public static C10966q m43234b(C10978u c10978u, Integer num) throws GeneralSecurityException {
        m43238f(c10978u);
        return C10966q.m43206b().m43214e(c10978u).m43212c(num).m43213d(C5929c.m26159b(c10978u.m43246d())).m43210a();
    }

    /* JADX INFO: renamed from: c */
    public static String m43235c() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    /* JADX INFO: renamed from: d */
    public static Map<String, AbstractC10709x> m43236d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_GCM", C10947j1.f40481a);
        C10978u.b bVarM43252d = C10978u.m43244b().m43250b(12).m43251c(16).m43252d(16);
        C10978u.c cVar = C10978u.c.f40603d;
        map.put("AES128_GCM_RAW", bVarM43252d.m43253e(cVar).m43249a());
        map.put("AES256_GCM", C10947j1.f40482b);
        map.put("AES256_GCM_RAW", C10978u.m43244b().m43250b(12).m43251c(32).m43252d(16).m43253e(cVar).m43249a());
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: e */
    public static void m43237e(boolean z10) throws GeneralSecurityException {
        C12572b.b bVar = f40584e;
        if (!bVar.mo48126a()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        C11348p.m44391g();
        C13200a0.m50400c().m50403d(f40580a);
        C13243z.m50655a().m50657c(m43236d());
        C13241x.m50651b().m50652a(f40582c, C10978u.class);
        C13240w.m50646f().m50648b(f40583d, C10978u.class);
        C13221l.m50561d().m50568h(f40581b, bVar, z10);
    }

    /* JADX INFO: renamed from: f */
    public static final void m43238f(C10978u c10978u) throws GeneralSecurityException {
        if (c10978u.m43246d() == 24) {
            throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
        }
    }
}
