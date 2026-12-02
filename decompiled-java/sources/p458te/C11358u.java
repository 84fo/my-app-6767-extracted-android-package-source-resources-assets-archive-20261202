package p458te;

import cf.C1602f0;
import cf.C1606h0;
import cf.C1617n;
import cf.C1619o;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10684d0;
import se.C10980v;
import se.C10988z;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: te.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C11358u {

    /* JADX INFO: renamed from: a */
    public static final C5927a f41751a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC13212g0<C10988z, C13224m0> f41752b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13210f0<C13224m0> f41753c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13225n<C10980v, C13222l0> f41754d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13223m<C13222l0> f41755e;

    /* JADX INFO: renamed from: te.u$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41756a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f41756a = iArr;
            try {
                iArr[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41756a[EnumC1622p0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41756a[EnumC1622p0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41756a[EnumC1622p0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        f41751a = c5927aM50633h;
        f41752b = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: te.q
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C11358u.m44422j((C10988z) abstractC10709x);
            }
        }, C10988z.class, C13224m0.class);
        f41753c = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: te.r
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C11358u.m44418f((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f41754d = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: te.s
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C11358u.m44421i((C10980v) abstractC10697l, c10684d0);
            }
        }, C10980v.class, C13222l0.class);
        f41755e = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: te.t
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C11358u.m44417e((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C10980v m44417e(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
        }
        try {
            C1617n c1617nM8683e0 = C1617n.m8683e0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1617nM8683e0.m8687c0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return C10980v.m43264b().m43272e(C10988z.m43278b().m43282b(c1617nM8683e0.m8686b0().size()).m43283c(m44424l(c13222l0.m50573e())).m43281a()).m43271d(C5929c.m26158a(c1617nM8683e0.m8686b0().m13926v(), C10684d0.m42102b(c10684d0))).m43270c(c13222l0.m50571c()).m43268a();
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    /* JADX INFO: renamed from: f */
    public static C10988z m44418f(C13224m0 c13224m0) throws GeneralSecurityException {
        if (!c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
        }
        try {
            C1619o c1619oM8701e0 = C1619o.m8701e0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
            if (c1619oM8701e0.m8704c0() == 0) {
                return C10988z.m43278b().m43282b(c1619oM8701e0.m8703b0()).m43283c(m44424l(c13224m0.m50582d().m8549e0())).m43281a();
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m44419g() {
        m44420h(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: h */
    public static void m44420h(C13206d0 c13206d0) {
        c13206d0.m50422m(f41752b);
        c13206d0.m50421l(f41753c);
        c13206d0.m50420k(f41754d);
        c13206d0.m50419j(f41755e);
    }

    /* JADX INFO: renamed from: i */
    public static C13222l0 m44421i(C10980v c10980v, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.AesGcmSivKey", C1617n.m8682d0().m8688D(AbstractC2785h.m13912e(c10980v.m43265c().m26161d(C10684d0.m42102b(c10684d0)))).build().mo13726b(), C1602f0.c.SYMMETRIC, m44423k(c10980v.m43267e().m43280d()), c10980v.mo19409a());
    }

    /* JADX INFO: renamed from: j */
    public static C13224m0 m44422j(C10988z c10988z) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.AesGcmSivKey").m8555G(C1619o.m8700d0().m8705D(c10988z.m43279c()).build().mo13726b()).m8553D(m44423k(c10988z.m43280d())).build());
    }

    /* JADX INFO: renamed from: k */
    public static EnumC1622p0 m44423k(C10988z.c cVar) throws GeneralSecurityException {
        if (C10988z.c.f40638b.equals(cVar)) {
            return EnumC1622p0.TINK;
        }
        if (C10988z.c.f40639c.equals(cVar)) {
            return EnumC1622p0.CRUNCHY;
        }
        if (C10988z.c.f40640d.equals(cVar)) {
            return EnumC1622p0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    /* JADX INFO: renamed from: l */
    public static C10988z.c m44424l(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f41756a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C10988z.c.f40638b;
        }
        if (i10 == 2 || i10 == 3) {
            return C10988z.c.f40639c;
        }
        if (i10 == 4) {
            return C10988z.c.f40640d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }
}
