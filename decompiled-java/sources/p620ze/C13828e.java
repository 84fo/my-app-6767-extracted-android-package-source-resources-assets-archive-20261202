package p620ze;

import af.C0166e;
import af.C0168g;
import cf.C1587a;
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
import re.InterfaceC10698m;
import re.InterfaceC10708w;
import ye.AbstractC13214h0;
import ye.C13200a0;
import ye.C13221l;
import ye.C13227o;
import ye.C13240w;
import ye.C13243z;

/* JADX INFO: renamed from: ze.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C13828e {

    /* JADX INFO: renamed from: a */
    public static final C13240w.a<C13829f> f50254a = new C13240w.a() { // from class: ze.b
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C13828e.m52370d((C13829f) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: b */
    public static final AbstractC13214h0<C13824a, InterfaceC13830g> f50255b = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: ze.c
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C13828e.m52371e((C13824a) abstractC10697l);
        }
    }, C13824a.class, InterfaceC13830g.class);

    /* JADX INFO: renamed from: c */
    public static final AbstractC13214h0<C13824a, InterfaceC10708w> f50256c = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: ze.d
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C13828e.m52372f((C13824a) abstractC10697l);
        }
    }, C13824a.class, InterfaceC10708w.class);

    /* JADX INFO: renamed from: d */
    public static final InterfaceC10698m<InterfaceC10708w> f50257d = C13227o.m50592e("type.googleapis.com/google.crypto.tink.AesCmacKey", InterfaceC10708w.class, C1602f0.c.SYMMETRIC, C1587a.m8350h0());

    /* JADX INFO: renamed from: d */
    public static C13824a m52370d(C13829f c13829f, Integer num) throws GeneralSecurityException {
        m52375i(c13829f);
        return C13824a.m52358b().m52366e(c13829f).m52364c(C5929c.m26159b(c13829f.m52378d())).m52365d(num).m52362a();
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC13830g m52371e(C13824a c13824a) throws GeneralSecurityException {
        m52375i(c13824a.m52361e());
        return new C0168g(c13824a);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC10708w m52372f(C13824a c13824a) throws GeneralSecurityException {
        m52375i(c13824a.m52361e());
        return C5208t.m24205c(c13824a);
    }

    /* JADX INFO: renamed from: g */
    public static Map<String, AbstractC10709x> m52373g() {
        HashMap map = new HashMap();
        C13829f c13829f = C13849z.f50316e;
        map.put("AES_CMAC", c13829f);
        map.put("AES256_CMAC", c13829f);
        map.put("AES256_CMAC_RAW", C13829f.m52376b().m52382b(32).m52383c(16).m52384d(C13829f.c.f50267e).m52381a());
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: h */
    public static void m52374h(boolean z10) {
        if (!C12572b.b.f45920a.mo48126a()) {
            throw new GeneralSecurityException("Registering AES CMAC is not supported in FIPS mode");
        }
        C0166e.m483h();
        C13240w.m50646f().m50648b(f50254a, C13829f.class);
        C13200a0.m50400c().m50403d(f50255b);
        C13200a0.m50400c().m50403d(f50256c);
        C13243z.m50655a().m50657c(m52373g());
        C13221l.m50561d().m50567g(f50257d, z10);
    }

    /* JADX INFO: renamed from: i */
    public static void m52375i(C13829f c13829f) throws GeneralSecurityException {
        if (c13829f.m52378d() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }
}
