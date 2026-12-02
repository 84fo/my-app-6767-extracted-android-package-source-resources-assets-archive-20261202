package p458te;

import cf.C1594c0;
import cf.C1596d;
import cf.C1597d0;
import cf.C1599e;
import cf.C1600e0;
import cf.C1601f;
import cf.C1602f0;
import cf.C1603g;
import cf.C1605h;
import cf.C1606h0;
import cf.EnumC1591b0;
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
import se.C10933f;
import se.C10948k;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: te.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C11326e {

    /* JADX INFO: renamed from: a */
    public static final C5927a f41711a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC13212g0<C10948k, C13224m0> f41712b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13210f0<C13224m0> f41713c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13225n<C10933f, C13222l0> f41714d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13223m<C13222l0> f41715e;

    /* JADX INFO: renamed from: te.e$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41716a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f41717b;

        static {
            int[] iArr = new int[EnumC1591b0.values().length];
            f41717b = iArr;
            try {
                iArr[EnumC1591b0.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41717b[EnumC1591b0.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41717b[EnumC1591b0.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41717b[EnumC1591b0.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41717b[EnumC1591b0.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[EnumC1622p0.values().length];
            f41716a = iArr2;
            try {
                iArr2[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f41716a[EnumC1622p0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f41716a[EnumC1622p0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f41716a[EnumC1622p0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        f41711a = c5927aM50633h;
        f41712b = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: te.a
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C11326e.m44345k((C10948k) abstractC10709x);
            }
        }, C10948k.class, C13224m0.class);
        f41713c = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: te.b
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C11326e.m44341g((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f41714d = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: te.c
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C11326e.m44344j((C10933f) abstractC10697l, c10684d0);
            }
        }, C10933f.class, C13222l0.class);
        f41715e = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: te.d
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C11326e.m44340f((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C1600e0 m44339e(C10948k c10948k) {
        return C1600e0.m8483f0().m8489F(c10948k.m43142g()).m8488D(m44347m(c10948k.m43139d())).build();
    }

    /* JADX INFO: renamed from: f */
    public static C10933f m44340f(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
        }
        try {
            C1596d c1596dM8442g0 = C1596d.m8442g0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1596dM8442g0.m8446e0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (c1596dM8442g0.m8444c0().m8498f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (c1596dM8442g0.m8445d0().m8425f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            return C10933f.m43101b().m43111f(C10948k.m43137b().m43146b(c1596dM8442g0.m8444c0().m8496d0().size()).m43148d(c1596dM8442g0.m8445d0().m8423d0().size()).m43149e(c1596dM8442g0.m8444c0().m8497e0().m8536c0()).m43150f(c1596dM8442g0.m8445d0().m8424e0().m8486e0()).m43147c(m44346l(c1596dM8442g0.m8445d0().m8424e0().m8485d0())).m43151g(m44349o(c13222l0.m50573e())).m43145a()).m43108c(C5929c.m26158a(c1596dM8442g0.m8444c0().m8496d0().m13926v(), C10684d0.m42102b(c10684d0))).m43109d(C5929c.m26158a(c1596dM8442g0.m8445d0().m8423d0().m13926v(), C10684d0.m42102b(c10684d0))).m43110e(c13222l0.m50571c()).m43106a();
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
        }
    }

    /* JADX INFO: renamed from: g */
    public static C10948k m44341g(C13224m0 c13224m0) throws GeneralSecurityException {
        if (!c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
        }
        try {
            C1599e c1599eM8472f0 = C1599e.m8472f0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
            if (c1599eM8472f0.m8474d0().m8461f0() == 0) {
                return C10948k.m43137b().m43146b(c1599eM8472f0.m8473c0().m8526d0()).m43148d(c1599eM8472f0.m8474d0().m8459d0()).m43149e(c1599eM8472f0.m8473c0().m8527e0().m8536c0()).m43150f(c1599eM8472f0.m8474d0().m8460e0().m8486e0()).m43147c(m44346l(c1599eM8472f0.m8474d0().m8460e0().m8485d0())).m43151g(m44349o(c13224m0.m50582d().m8549e0())).m43145a();
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m44342h() {
        m44343i(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: i */
    public static void m44343i(C13206d0 c13206d0) {
        c13206d0.m50422m(f41712b);
        c13206d0.m50421l(f41713c);
        c13206d0.m50420k(f41714d);
        c13206d0.m50419j(f41715e);
    }

    /* JADX INFO: renamed from: j */
    public static C13222l0 m44344j(C10933f c10933f, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", C1596d.m8441f0().m8449D(C1601f.m8494g0().m8501F(C1605h.m8535d0().m8538D(c10933f.m43105f().m43141f()).build()).m8500D(AbstractC2785h.m13912e(c10933f.m43102c().m26161d(C10684d0.m42102b(c10684d0)))).build()).m8450F(C1594c0.m8419g0().m8428F(m44339e(c10933f.m43105f())).m8427D(AbstractC2785h.m13912e(c10933f.m43103d().m26161d(C10684d0.m42102b(c10684d0)))).build()).build().mo13726b(), C1602f0.c.SYMMETRIC, m44348n(c10933f.m43105f().m43143h()), c10933f.mo19409a());
    }

    /* JADX INFO: renamed from: k */
    public static C13224m0 m44345k(C10948k c10948k) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey").m8555G(C1599e.m8471e0().m8477D(C1603g.m8523f0().m8529F(C1605h.m8535d0().m8538D(c10948k.m43141f()).build()).m8528D(c10948k.m43138c()).build()).m8478F(C1597d0.m8455g0().m8463F(m44339e(c10948k)).m8462D(c10948k.m43140e()).build()).build().mo13726b()).m8553D(m44348n(c10948k.m43143h())).build());
    }

    /* JADX INFO: renamed from: l */
    public static C10948k.c m44346l(EnumC1591b0 enumC1591b0) throws GeneralSecurityException {
        int i10 = a.f41717b[enumC1591b0.ordinal()];
        if (i10 == 1) {
            return C10948k.c.f40505b;
        }
        if (i10 == 2) {
            return C10948k.c.f40506c;
        }
        if (i10 == 3) {
            return C10948k.c.f40507d;
        }
        if (i10 == 4) {
            return C10948k.c.f40508e;
        }
        if (i10 == 5) {
            return C10948k.c.f40509f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + enumC1591b0.getNumber());
    }

    /* JADX INFO: renamed from: m */
    public static EnumC1591b0 m44347m(C10948k.c cVar) throws GeneralSecurityException {
        if (C10948k.c.f40505b.equals(cVar)) {
            return EnumC1591b0.SHA1;
        }
        if (C10948k.c.f40506c.equals(cVar)) {
            return EnumC1591b0.SHA224;
        }
        if (C10948k.c.f40507d.equals(cVar)) {
            return EnumC1591b0.SHA256;
        }
        if (C10948k.c.f40508e.equals(cVar)) {
            return EnumC1591b0.SHA384;
        }
        if (C10948k.c.f40509f.equals(cVar)) {
            return EnumC1591b0.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + cVar);
    }

    /* JADX INFO: renamed from: n */
    public static EnumC1622p0 m44348n(C10948k.d dVar) throws GeneralSecurityException {
        if (C10948k.d.f40511b.equals(dVar)) {
            return EnumC1622p0.TINK;
        }
        if (C10948k.d.f40512c.equals(dVar)) {
            return EnumC1622p0.CRUNCHY;
        }
        if (C10948k.d.f40513d.equals(dVar)) {
            return EnumC1622p0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + dVar);
    }

    /* JADX INFO: renamed from: o */
    public static C10948k.d m44349o(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f41716a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C10948k.d.f40511b;
        }
        if (i10 == 2 || i10 == 3) {
            return C10948k.d.f40512c;
        }
        if (i10 == 4) {
            return C10948k.d.f40513d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }
}
