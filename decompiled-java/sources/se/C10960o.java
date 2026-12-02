package se;

import cf.C1602f0;
import cf.C1607i;
import gf.C5929c;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p131ff.C5189b;
import p458te.C11336j;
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
import ye.C13243z;

/* JADX INFO: renamed from: se.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C10960o {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C10951l, InterfaceC10677a> f40539a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: se.m
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C5189b.m24128c((C10951l) abstractC10697l);
        }
    }, C10951l.class, InterfaceC10677a.class);

    /* JADX INFO: renamed from: b */
    public static final InterfaceC10698m<InterfaceC10677a> f40540b = C13227o.m50592e(m43184c(), InterfaceC10677a.class, C1602f0.c.SYMMETRIC, C1607i.m8561h0());

    /* JADX INFO: renamed from: c */
    public static final C13240w.a<C10963p> f40541c = new C13240w.a() { // from class: se.n
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C10960o.m43183b((C10963p) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: b */
    public static C10951l m43183b(C10963p c10963p, Integer num) throws GeneralSecurityException {
        m43187f(c10963p);
        return C10951l.m43157b().m43165e(c10963p).m43163c(num).m43164d(C5929c.m26159b(c10963p.m43193d())).m43161a();
    }

    /* JADX INFO: renamed from: c */
    public static String m43184c() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    /* JADX INFO: renamed from: d */
    public static Map<String, AbstractC10709x> m43185d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_EAX", C10947j1.f40483c);
        C10963p.b bVarM43199d = C10963p.m43191b().m43197b(16).m43198c(16).m43199d(16);
        C10963p.c cVar = C10963p.c.f40557d;
        map.put("AES128_EAX_RAW", bVarM43199d.m43200e(cVar).m43196a());
        map.put("AES256_EAX", C10947j1.f40484d);
        map.put("AES256_EAX_RAW", C10963p.m43191b().m43197b(16).m43198c(32).m43199d(16).m43200e(cVar).m43196a());
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: e */
    public static void m43186e(boolean z10) throws GeneralSecurityException {
        if (!C12572b.b.f45920a.mo48126a()) {
            throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
        }
        C11336j.m44364h();
        C13200a0.m50400c().m50403d(f40539a);
        C13243z.m50655a().m50657c(m43185d());
        C13240w.m50646f().m50648b(f40541c, C10963p.class);
        C13221l.m50561d().m50567g(f40540b, z10);
    }

    /* JADX INFO: renamed from: f */
    public static final void m43187f(C10963p c10963p) throws GeneralSecurityException {
        if (c10963p.m43193d() == 24) {
            throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
        }
    }
}
