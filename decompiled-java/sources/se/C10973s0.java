package se;

import cf.C1602f0;
import cf.C1606h0;
import cf.C1614l0;
import cf.C1616m0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import gf.C5927a;
import java.security.GeneralSecurityException;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10684d0;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: se.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10973s0 {

    /* JADX INFO: renamed from: a */
    public static final C5927a f40570a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC13212g0<C10958n0, C13224m0> f40571b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13210f0<C13224m0> f40572c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13225n<C10955m0, C13222l0> f40573d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13223m<C13222l0> f40574e;

    /* JADX INFO: renamed from: se.s0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40575a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f40575a = iArr;
            try {
                iArr[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f40575a[EnumC1622p0.RAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        f40570a = c5927aM50633h;
        f40571b = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: se.o0
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C10973s0.m43224j((C10958n0) abstractC10709x);
            }
        }, C10958n0.class, C13224m0.class);
        f40572c = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: se.p0
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C10973s0.m43220f((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f40573d = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: se.q0
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C10973s0.m43223i((C10955m0) abstractC10697l, c10684d0);
            }
        }, C10955m0.class, C13222l0.class);
        f40574e = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: se.r0
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C10973s0.m43219e((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C10955m0 m43219e(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
        }
        try {
            C1614l0 c1614l0M8658e0 = C1614l0.m8658e0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1614l0M8658e0.m8661c0() == 0) {
                return C10955m0.m43172b(C10958n0.m43175b(c1614l0M8658e0.m8660b0().m8677c0(), m43226l(c13222l0.m50573e())), c13222l0.m50571c());
            }
            throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got " + c1614l0M8658e0);
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static C10958n0 m43220f(C13224m0 c13224m0) throws GeneralSecurityException {
        if (c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            try {
                return C10958n0.m43175b(C1616m0.m8676e0(c13224m0.m50582d().m8551g0(), C2809p.m14392b()).m8677c0(), m43226l(c13224m0.m50582d().m8549e0()));
            } catch (C2768b0 e10) {
                throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e10);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
    }

    /* JADX INFO: renamed from: g */
    public static void m43221g() {
        m43222h(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: h */
    public static void m43222h(C13206d0 c13206d0) {
        c13206d0.m50422m(f40571b);
        c13206d0.m50421l(f40572c);
        c13206d0.m50420k(f40573d);
        c13206d0.m50419j(f40574e);
    }

    /* JADX INFO: renamed from: i */
    public static C13222l0 m43223i(C10955m0 c10955m0, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.KmsAeadKey", C1614l0.m8657d0().m8663D(C1616m0.m8675d0().m8679D(c10955m0.m43174d().m43176c()).build()).build().mo13726b(), C1602f0.c.REMOTE, m43225k(c10955m0.m43174d().m43177d()), c10955m0.mo19409a());
    }

    /* JADX INFO: renamed from: j */
    public static C13224m0 m43224j(C10958n0 c10958n0) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.KmsAeadKey").m8555G(C1616m0.m8675d0().m8679D(c10958n0.m43176c()).build().mo13726b()).m8553D(m43225k(c10958n0.m43177d())).build());
    }

    /* JADX INFO: renamed from: k */
    public static EnumC1622p0 m43225k(C10958n0.a aVar) throws GeneralSecurityException {
        if (C10958n0.a.f40534b.equals(aVar)) {
            return EnumC1622p0.TINK;
        }
        if (C10958n0.a.f40535c.equals(aVar)) {
            return EnumC1622p0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + aVar);
    }

    /* JADX INFO: renamed from: l */
    public static C10958n0.a m43226l(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f40575a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C10958n0.a.f40534b;
        }
        if (i10 == 2) {
            return C10958n0.a.f40535c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }
}
