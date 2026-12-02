package p458te;

import cf.C1602f0;
import cf.C1606h0;
import cf.C1613l;
import cf.C1615m;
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
import se.C10966q;
import se.C10978u;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: te.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C11348p {

    /* JADX INFO: renamed from: a */
    public static final C5927a f41736a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC13212g0<C10978u, C13224m0> f41737b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13210f0<C13224m0> f41738c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13225n<C10966q, C13222l0> f41739d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13223m<C13222l0> f41740e;

    /* JADX INFO: renamed from: te.p$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41741a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f41741a = iArr;
            try {
                iArr[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41741a[EnumC1622p0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41741a[EnumC1622p0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41741a[EnumC1622p0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.AesGcmKey");
        f41736a = c5927aM50633h;
        f41737b = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: te.l
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C11348p.m44394j((C10978u) abstractC10709x);
            }
        }, C10978u.class, C13224m0.class);
        f41738c = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: te.m
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C11348p.m44390f((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f41739d = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: te.n
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C11348p.m44393i((C10966q) abstractC10697l, c10684d0);
            }
        }, C10966q.class, C13222l0.class);
        f41740e = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: te.o
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C11348p.m44389e((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C10966q m44389e(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
        }
        try {
            C1613l c1613lM8649e0 = C1613l.m8649e0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1613lM8649e0.m8653c0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return C10966q.m43206b().m43214e(C10978u.m43244b().m43251c(c1613lM8649e0.m8652b0().size()).m43250b(12).m43252d(16).m43253e(m44396l(c13222l0.m50573e())).m43249a()).m43213d(C5929c.m26158a(c1613lM8649e0.m8652b0().m13926v(), C10684d0.m42102b(c10684d0))).m43212c(c13222l0.m50571c()).m43210a();
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("Parsing AesGcmKey failed");
        }
    }

    /* JADX INFO: renamed from: f */
    public static C10978u m44390f(C13224m0 c13224m0) throws GeneralSecurityException {
        if (!c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
        }
        try {
            C1615m c1615mM8667e0 = C1615m.m8667e0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
            if (c1615mM8667e0.m8670c0() == 0) {
                return C10978u.m43244b().m43251c(c1615mM8667e0.m8669b0()).m43250b(12).m43252d(16).m43253e(m44396l(c13224m0.m50582d().m8549e0())).m43249a();
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m44391g() {
        m44392h(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: h */
    public static void m44392h(C13206d0 c13206d0) {
        c13206d0.m50422m(f41737b);
        c13206d0.m50421l(f41738c);
        c13206d0.m50420k(f41739d);
        c13206d0.m50419j(f41740e);
    }

    /* JADX INFO: renamed from: i */
    public static C13222l0 m44393i(C10966q c10966q, C10684d0 c10684d0) throws GeneralSecurityException {
        m44397m(c10966q.m43209e());
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.AesGcmKey", C1613l.m8648d0().m8654D(AbstractC2785h.m13912e(c10966q.m43207c().m26161d(C10684d0.m42102b(c10684d0)))).build().mo13726b(), C1602f0.c.SYMMETRIC, m44395k(c10966q.m43209e().m43248f()), c10966q.mo19409a());
    }

    /* JADX INFO: renamed from: j */
    public static C13224m0 m44394j(C10978u c10978u) throws GeneralSecurityException {
        m44397m(c10978u);
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.AesGcmKey").m8555G(C1615m.m8666d0().m8671D(c10978u.m43246d()).build().mo13726b()).m8553D(m44395k(c10978u.m43248f())).build());
    }

    /* JADX INFO: renamed from: k */
    public static EnumC1622p0 m44395k(C10978u.c cVar) throws GeneralSecurityException {
        if (C10978u.c.f40601b.equals(cVar)) {
            return EnumC1622p0.TINK;
        }
        if (C10978u.c.f40602c.equals(cVar)) {
            return EnumC1622p0.CRUNCHY;
        }
        if (C10978u.c.f40603d.equals(cVar)) {
            return EnumC1622p0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    /* JADX INFO: renamed from: l */
    public static C10978u.c m44396l(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f41741a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C10978u.c.f40601b;
        }
        if (i10 == 2 || i10 == 3) {
            return C10978u.c.f40602c;
        }
        if (i10 == 4) {
            return C10978u.c.f40603d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }

    /* JADX INFO: renamed from: m */
    public static void m44397m(C10978u c10978u) throws GeneralSecurityException {
        if (c10978u.m43247e() != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", Integer.valueOf(c10978u.m43247e())));
        }
        if (c10978u.m43245c() != 12) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", Integer.valueOf(c10978u.m43245c())));
        }
    }
}
