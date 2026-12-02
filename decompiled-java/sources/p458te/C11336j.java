package p458te;

import cf.C1602f0;
import cf.C1606h0;
import cf.C1607i;
import cf.C1609j;
import cf.C1611k;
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
import se.C10951l;
import se.C10963p;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: te.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C11336j {

    /* JADX INFO: renamed from: a */
    public static final C5927a f41723a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC13212g0<C10963p, C13224m0> f41724b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13210f0<C13224m0> f41725c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13225n<C10951l, C13222l0> f41726d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13223m<C13222l0> f41727e;

    /* JADX INFO: renamed from: te.j$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41728a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f41728a = iArr;
            try {
                iArr[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41728a[EnumC1622p0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41728a[EnumC1622p0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41728a[EnumC1622p0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f41723a = c5927aM50633h;
        f41724b = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: te.f
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C11336j.m44367k((C10963p) abstractC10709x);
            }
        }, C10963p.class, C13224m0.class);
        f41725c = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: te.g
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C11336j.m44363g((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f41726d = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: te.h
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C11336j.m44366j((C10951l) abstractC10697l, c10684d0);
            }
        }, C10951l.class, C13222l0.class);
        f41727e = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: te.i
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C11336j.m44362f((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C1611k m44361e(C10963p c10963p) throws GeneralSecurityException {
        if (c10963p.m43194e() == 16) {
            return C1611k.m8619d0().m8622D(c10963p.m43192c()).build();
        }
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", Integer.valueOf(c10963p.m43194e())));
    }

    /* JADX INFO: renamed from: f */
    public static C10951l m44362f(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
        }
        try {
            C1607i c1607iM8560g0 = C1607i.m8560g0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1607iM8560g0.m8565e0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return C10951l.m43157b().m43165e(C10963p.m43191b().m43198c(c1607iM8560g0.m8563c0().size()).m43197b(c1607iM8560g0.m8564d0().m8621c0()).m43199d(16).m43200e(m44369m(c13222l0.m50573e())).m43196a()).m43164d(C5929c.m26158a(c1607iM8560g0.m8563c0().m13926v(), C10684d0.m42102b(c10684d0))).m43163c(c13222l0.m50571c()).m43161a();
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("Parsing AesEaxcKey failed");
        }
    }

    /* JADX INFO: renamed from: g */
    public static C10963p m44363g(C13224m0 c13224m0) throws GeneralSecurityException {
        if (c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            try {
                C1609j c1609jM8574f0 = C1609j.m8574f0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
                return C10963p.m43191b().m43198c(c1609jM8574f0.m8577c0()).m43197b(c1609jM8574f0.m8578d0().m8621c0()).m43199d(16).m43200e(m44369m(c13224m0.m50582d().m8549e0())).m43196a();
            } catch (C2768b0 e10) {
                throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e10);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
    }

    /* JADX INFO: renamed from: h */
    public static void m44364h() {
        m44365i(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: i */
    public static void m44365i(C13206d0 c13206d0) {
        c13206d0.m50422m(f41724b);
        c13206d0.m50421l(f41725c);
        c13206d0.m50420k(f41726d);
        c13206d0.m50419j(f41727e);
    }

    /* JADX INFO: renamed from: j */
    public static C13222l0 m44366j(C10951l c10951l, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.AesEaxKey", C1607i.m8559f0().m8568F(m44361e(c10951l.m43160e())).m8567D(AbstractC2785h.m13912e(c10951l.m43158c().m26161d(C10684d0.m42102b(c10684d0)))).build().mo13726b(), C1602f0.c.SYMMETRIC, m44368l(c10951l.m43160e().m43195f()), c10951l.mo19409a());
    }

    /* JADX INFO: renamed from: k */
    public static C13224m0 m44367k(C10963p c10963p) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.AesEaxKey").m8555G(C1609j.m8573e0().m8580F(m44361e(c10963p)).m8579D(c10963p.m43193d()).build().mo13726b()).m8553D(m44368l(c10963p.m43195f())).build());
    }

    /* JADX INFO: renamed from: l */
    public static EnumC1622p0 m44368l(C10963p.c cVar) throws GeneralSecurityException {
        if (C10963p.c.f40555b.equals(cVar)) {
            return EnumC1622p0.TINK;
        }
        if (C10963p.c.f40556c.equals(cVar)) {
            return EnumC1622p0.CRUNCHY;
        }
        if (C10963p.c.f40557d.equals(cVar)) {
            return EnumC1622p0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    /* JADX INFO: renamed from: m */
    public static C10963p.c m44369m(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f41728a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C10963p.c.f40555b;
        }
        if (i10 == 2 || i10 == 3) {
            return C10963p.c.f40556c;
        }
        if (i10 == 4) {
            return C10963p.c.f40557d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }
}
