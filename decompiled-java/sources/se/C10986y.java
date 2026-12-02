package se;

import cf.C1602f0;
import cf.C1617n;
import gf.C5929c;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import p458te.C11358u;
import p476ue.C11686a;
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

/* JADX INFO: renamed from: se.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C10986y {

    /* JADX INFO: renamed from: a */
    public static final AbstractC13214h0<C10980v, InterfaceC10677a> f40630a = AbstractC13214h0.m50498b(new AbstractC13214h0.b() { // from class: se.w
        @Override // ye.AbstractC13214h0.b
        /* JADX INFO: renamed from: a */
        public final Object mo19420a(AbstractC10697l abstractC10697l) {
            return C11686a.m45290d((C10980v) abstractC10697l);
        }
    }, C10980v.class, InterfaceC10677a.class);

    /* JADX INFO: renamed from: b */
    public static final C13240w.a<C10988z> f40631b = new C13240w.a() { // from class: se.x
        @Override // ye.C13240w.a
        /* JADX INFO: renamed from: a */
        public final AbstractC10697l mo19435a(AbstractC10709x abstractC10709x, Integer num) {
            return C10986y.m43275c((C10988z) abstractC10709x, num);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final C13241x.a<C10988z> f40632c = new C10939h();

    /* JADX INFO: renamed from: d */
    public static final InterfaceC10698m<InterfaceC10677a> f40633d = C13227o.m50592e("type.googleapis.com/google.crypto.tink.AesGcmSivKey", InterfaceC10677a.class, C1602f0.c.SYMMETRIC, C1617n.m8684f0());

    /* JADX INFO: renamed from: b */
    public static boolean m43274b() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C10980v m43275c(C10988z c10988z, Integer num) {
        return C10980v.m43264b().m43272e(c10988z).m43270c(num).m43271d(C5929c.m26159b(c10988z.m43279c())).m43268a();
    }

    /* JADX INFO: renamed from: d */
    public static Map<String, AbstractC10709x> m43276d() throws InvalidAlgorithmParameterException {
        HashMap map = new HashMap();
        C10988z.b bVarM43282b = C10988z.m43278b().m43282b(16);
        C10988z.c cVar = C10988z.c.f40638b;
        map.put("AES128_GCM_SIV", bVarM43282b.m43283c(cVar).m43281a());
        C10988z.b bVarM43282b2 = C10988z.m43278b().m43282b(16);
        C10988z.c cVar2 = C10988z.c.f40640d;
        map.put("AES128_GCM_SIV_RAW", bVarM43282b2.m43283c(cVar2).m43281a());
        map.put("AES256_GCM_SIV", C10988z.m43278b().m43282b(32).m43283c(cVar).m43281a());
        map.put("AES256_GCM_SIV_RAW", C10988z.m43278b().m43282b(32).m43283c(cVar2).m43281a());
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: e */
    public static void m43277e(boolean z10) throws GeneralSecurityException {
        if (!C12572b.b.f45920a.mo48126a()) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        C11358u.m44419g();
        if (m43274b()) {
            C13200a0.m50400c().m50403d(f40630a);
            C13243z.m50655a().m50657c(m43276d());
            C13241x.m50651b().m50652a(f40632c, C10988z.class);
            C13240w.m50646f().m50648b(f40631b, C10988z.class);
            C13221l.m50561d().m50567g(f40633d, z10);
        }
    }
}
