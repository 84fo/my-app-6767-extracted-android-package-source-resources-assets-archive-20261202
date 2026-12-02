package se;

import cf.C1602f0;
import cf.C1606h0;
import cf.C1618n0;
import cf.C1620o0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import gf.C5927a;
import java.security.GeneralSecurityException;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10684d0;
import re.C10692h0;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: se.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10989z0 {

    /* JADX INFO: renamed from: a */
    public static final C5927a f40642a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC13212g0<C10979u0, C13224m0> f40643b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13210f0<C13224m0> f40644c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13225n<C10976t0, C13222l0> f40645d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13223m<C13222l0> f40646e;

    /* JADX INFO: renamed from: se.z0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f40647a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f40647a = iArr;
            try {
                iArr[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f40647a[EnumC1622p0.RAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        f40642a = c5927aM50633h;
        f40643b = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: se.v0
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C10989z0.m43294k((C10979u0) abstractC10709x);
            }
        }, C10979u0.class, C13224m0.class);
        f40644c = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: se.w0
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C10989z0.m43290g((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f40645d = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: se.x0
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C10989z0.m43293j((C10976t0) abstractC10697l, c10684d0);
            }
        }, C10976t0.class, C13222l0.class);
        f40646e = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: se.y0
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C10989z0.m43288e((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C10976t0 m43288e(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
        }
        try {
            C1618n0 c1618n0M8692e0 = C1618n0.m8692e0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1618n0M8692e0.m8695c0() == 0) {
                return C10976t0.m43239b(m43289f(c1618n0M8692e0.m8694b0(), c13222l0.m50573e()), c13222l0.m50571c());
            }
            throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got " + c1618n0M8692e0);
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static C10979u0 m43289f(C1620o0 c1620o0, EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        C10979u0.c cVar;
        AbstractC10709x abstractC10709xM42107a = C10692h0.m42107a(C1606h0.m8544h0().m8554F(c1620o0.m8712d0().m8550f0()).m8555G(c1620o0.m8712d0().m8551g0()).m8553D(EnumC1622p0.RAW).build().m13732n());
        if (abstractC10709xM42107a instanceof C10978u) {
            cVar = C10979u0.c.f40613b;
        } else if (abstractC10709xM42107a instanceof C10931e0) {
            cVar = C10979u0.c.f40615d;
        } else if (abstractC10709xM42107a instanceof C10977t1) {
            cVar = C10979u0.c.f40614c;
        } else if (abstractC10709xM42107a instanceof C10948k) {
            cVar = C10979u0.c.f40616e;
        } else if (abstractC10709xM42107a instanceof C10963p) {
            cVar = C10979u0.c.f40617f;
        } else {
            if (!(abstractC10709xM42107a instanceof C10988z)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing " + abstractC10709xM42107a);
            }
            cVar = C10979u0.c.f40618g;
        }
        return C10979u0.m43254b().m43263f(m43297n(enumC1622p0)).m43262e(c1620o0.m8713e0()).m43260c((AbstractC10924c) abstractC10709xM42107a).m43261d(cVar).m43259a();
    }

    /* JADX INFO: renamed from: g */
    public static C10979u0 m43290g(C13224m0 c13224m0) throws GeneralSecurityException {
        if (c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            try {
                return m43289f(C1620o0.m8711g0(c13224m0.m50582d().m8551g0(), C2809p.m14392b()), c13224m0.m50582d().m8549e0());
            } catch (C2768b0 e10) {
                throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
    }

    /* JADX INFO: renamed from: h */
    public static void m43291h() {
        m43292i(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: i */
    public static void m43292i(C13206d0 c13206d0) {
        c13206d0.m50422m(f40643b);
        c13206d0.m50421l(f40644c);
        c13206d0.m50420k(f40645d);
        c13206d0.m50419j(f40646e);
    }

    /* JADX INFO: renamed from: j */
    public static C13222l0 m43293j(C10976t0 c10976t0, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", C1618n0.m8691d0().m8697D(m43295l(c10976t0.m43241d())).build().mo13726b(), C1602f0.c.REMOTE, m43296m(c10976t0.m43241d().m43257e()), c10976t0.mo19409a());
    }

    /* JADX INFO: renamed from: k */
    public static C13224m0 m43294k(C10979u0 c10979u0) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey").m8555G(m43295l(c10979u0).mo13726b()).m8553D(m43296m(c10979u0.m43257e())).build());
    }

    /* JADX INFO: renamed from: l */
    public static C1620o0 m43295l(C10979u0 c10979u0) throws GeneralSecurityException {
        try {
            return C1620o0.m8710f0().m8717F(c10979u0.m43256d()).m8716D(C1606h0.m8546j0(C10692h0.m42108b(c10979u0.m43255c()), C2809p.m14392b())).build();
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: m */
    public static EnumC1622p0 m43296m(C10979u0.d dVar) throws GeneralSecurityException {
        if (C10979u0.d.f40620b.equals(dVar)) {
            return EnumC1622p0.TINK;
        }
        if (C10979u0.d.f40621c.equals(dVar)) {
            return EnumC1622p0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + dVar);
    }

    /* JADX INFO: renamed from: n */
    public static C10979u0.d m43297n(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f40647a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C10979u0.d.f40620b;
        }
        if (i10 == 2) {
            return C10979u0.d.f40621c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }
}
