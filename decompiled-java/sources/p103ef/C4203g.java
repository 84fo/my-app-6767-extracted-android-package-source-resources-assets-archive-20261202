package p103ef;

import cf.C1602f0;
import cf.C1606h0;
import cf.C1625r;
import cf.C1627s;
import cf.C1629t;
import cf.C1631u;
import cf.EnumC1591b0;
import cf.EnumC1622p0;
import cf.EnumC1633v;
import cf.EnumC1641z;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import gf.C5927a;
import gf.C5928b;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import p075df.C3782a;
import p075df.C3785b;
import p075df.C3788c;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10684d0;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13199a;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: ef.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4203g {

    /* JADX INFO: renamed from: a */
    public static final C5927a f17285a;

    /* JADX INFO: renamed from: b */
    public static final C5927a f17286b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13212g0<C3782a, C13224m0> f17287c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13210f0<C13224m0> f17288d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13225n<C3788c, C13222l0> f17289e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC13223m<C13222l0> f17290f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC13225n<C3785b, C13222l0> f17291g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC13223m<C13222l0> f17292h;

    /* JADX INFO: renamed from: ef.g$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17293a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f17294b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f17295c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f17296d;

        static {
            int[] iArr = new int[EnumC1633v.values().length];
            f17296d = iArr;
            try {
                iArr[EnumC1633v.IEEE_P1363.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17296d[EnumC1633v.DER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC1641z.values().length];
            f17295c = iArr2;
            try {
                iArr2[EnumC1641z.NIST_P256.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17295c[EnumC1641z.NIST_P384.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17295c[EnumC1641z.NIST_P521.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[EnumC1622p0.values().length];
            f17294b = iArr3;
            try {
                iArr3[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17294b[EnumC1622p0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17294b[EnumC1622p0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f17294b[EnumC1622p0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr4 = new int[EnumC1591b0.values().length];
            f17293a = iArr4;
            try {
                iArr4[EnumC1591b0.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f17293a[EnumC1591b0.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f17293a[EnumC1591b0.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
        f17285a = c5927aM50633h;
        C5927a c5927aM50633h2 = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.EcdsaPublicKey");
        f17286b = c5927aM50633h2;
        f17287c = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: ef.a
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C4203g.m20697o((C3782a) abstractC10709x);
            }
        }, C3782a.class, C13224m0.class);
        f17288d = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: ef.b
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C4203g.m20692j((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f17289e = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: ef.c
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C4203g.m20699q((C3788c) abstractC10697l, c10684d0);
            }
        }, C3788c.class, C13222l0.class);
        f17290f = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: ef.d
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C4203g.m20694l((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h2, C13222l0.class);
        f17291g = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: ef.e
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C4203g.m20698p((C3785b) abstractC10697l, c10684d0);
            }
        }, C3785b.class, C13222l0.class);
        f17292h = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: ef.f
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C4203g.m20693k((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: g */
    public static int m20689g(C3782a.c cVar) throws GeneralSecurityException {
        if (C3782a.c.f15898c.equals(cVar)) {
            return 33;
        }
        if (C3782a.c.f15899d.equals(cVar)) {
            return 49;
        }
        if (C3782a.c.f15900e.equals(cVar)) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType " + cVar);
    }

    /* JADX INFO: renamed from: h */
    public static C1627s m20690h(C3782a c3782a) {
        return C1627s.m8761h0().m8770G(m20703u(c3782a.m19391d())).m8768D(m20702t(c3782a.m19390c())).m8769F(m20705w(c3782a.m19392e())).build();
    }

    /* JADX INFO: renamed from: i */
    public static C1631u m20691i(C3788c c3788c) throws GeneralSecurityException {
        int iM20689g = m20689g(c3788c.m19413d().m19390c());
        ECPoint eCPointM19414e = c3788c.m19414e();
        return C1631u.m8832i0().m8842D(m20690h(c3788c.m19413d())).m8843F(AbstractC2785h.m13912e(C13199a.m50399c(eCPointM19414e.getAffineX(), iM20689g))).m8844G(AbstractC2785h.m13912e(C13199a.m50399c(eCPointM19414e.getAffineY(), iM20689g))).build();
    }

    /* JADX INFO: renamed from: j */
    public static C3782a m20692j(C13224m0 c13224m0) throws GeneralSecurityException {
        if (c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            try {
                C1625r c1625rM8737d0 = C1625r.m8737d0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
                return C3782a.m19388b().m19396c(m20701s(c1625rM8737d0.m8738b0().m8764g0())).m19397d(m20706x(c1625rM8737d0.m8738b0().m8763f0())).m19395b(m20700r(c1625rM8737d0.m8738b0().m8762d0())).m19398e(m20707y(c13224m0.m50582d().m8549e0())).m19394a();
            } catch (C2768b0 e10) {
                throw new GeneralSecurityException("Parsing EcdsaParameters failed: ", e10);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
    }

    /* JADX INFO: renamed from: k */
    public static C3785b m20693k(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePrivateKey: " + c13222l0.m50574f());
        }
        try {
            C1629t c1629tM8782g0 = C1629t.m8782g0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1629tM8782g0.m8787e0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            C1631u c1631uM8786d0 = c1629tM8782g0.m8786d0();
            if (c1631uM8786d0.m8837f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return C3785b.m19400d().m19408c(C3788c.m19411c().m19418d(C3782a.m19388b().m19396c(m20701s(c1631uM8786d0.m8836e0().m8764g0())).m19397d(m20706x(c1631uM8786d0.m8836e0().m8763f0())).m19395b(m20700r(c1631uM8786d0.m8836e0().m8762d0())).m19398e(m20707y(c13222l0.m50573e())).m19394a()).m19419e(new ECPoint(C13199a.m50397a(c1631uM8786d0.m8838g0().m13926v()), C13199a.m50397a(c1631uM8786d0.m8839h0().m13926v()))).m19417c(c13222l0.m50571c()).m19415a()).m19407b(C5928b.m26156a(C13199a.m50397a(c1629tM8782g0.m8785c0().m13926v()), C10684d0.m42102b(c10684d0))).m19406a();
        } catch (C2768b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPrivateKey failed");
        }
    }

    /* JADX INFO: renamed from: l */
    public static C3788c m20694l(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.EcdsaPublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: " + c13222l0.m50574f());
        }
        try {
            C1631u c1631uM8833j0 = C1631u.m8833j0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1631uM8833j0.m8837f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return C3788c.m19411c().m19418d(C3782a.m19388b().m19396c(m20701s(c1631uM8833j0.m8836e0().m8764g0())).m19397d(m20706x(c1631uM8833j0.m8836e0().m8763f0())).m19395b(m20700r(c1631uM8833j0.m8836e0().m8762d0())).m19398e(m20707y(c13222l0.m50573e())).m19394a()).m19419e(new ECPoint(C13199a.m50397a(c1631uM8833j0.m8838g0().m13926v()), C13199a.m50397a(c1631uM8833j0.m8839h0().m13926v()))).m19417c(c13222l0.m50571c()).m19415a();
        } catch (C2768b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing EcdsaPublicKey failed");
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m20695m() {
        m20696n(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: n */
    public static void m20696n(C13206d0 c13206d0) {
        c13206d0.m50422m(f17287c);
        c13206d0.m50421l(f17288d);
        c13206d0.m50420k(f17289e);
        c13206d0.m50419j(f17290f);
        c13206d0.m50420k(f17291g);
        c13206d0.m50419j(f17292h);
    }

    /* JADX INFO: renamed from: o */
    public static C13224m0 m20697o(C3782a c3782a) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey").m8555G(C1625r.m8736c0().m8740D(m20690h(c3782a)).build().mo13726b()).m8553D(m20704v(c3782a.m19393f())).build());
    }

    /* JADX INFO: renamed from: p */
    public static C13222l0 m20698p(C3785b c3785b, C10684d0 c10684d0) throws GeneralSecurityException {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", C1629t.m8781f0().m8790F(m20691i(c3785b.mo19401c())).m8789D(AbstractC2785h.m13912e(C13199a.m50399c(c3785b.m19403f().m26157b(C10684d0.m42102b(c10684d0)), m20689g(c3785b.m19402e().m19390c())))).build().mo13726b(), C1602f0.c.ASYMMETRIC_PRIVATE, m20704v(c3785b.m19402e().m19393f()), c3785b.mo19409a());
    }

    /* JADX INFO: renamed from: q */
    public static C13222l0 m20699q(C3788c c3788c, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", m20691i(c3788c).mo13726b(), C1602f0.c.ASYMMETRIC_PUBLIC, m20704v(c3788c.m19413d().m19393f()), c3788c.mo19409a());
    }

    /* JADX INFO: renamed from: r */
    public static C3782a.c m20700r(EnumC1641z enumC1641z) throws GeneralSecurityException {
        int i10 = a.f17295c[enumC1641z.ordinal()];
        if (i10 == 1) {
            return C3782a.c.f15898c;
        }
        if (i10 == 2) {
            return C3782a.c.f15899d;
        }
        if (i10 == 3) {
            return C3782a.c.f15900e;
        }
        throw new GeneralSecurityException("Unable to parse EllipticCurveType: " + enumC1641z.getNumber());
    }

    /* JADX INFO: renamed from: s */
    public static C3782a.d m20701s(EnumC1591b0 enumC1591b0) throws GeneralSecurityException {
        int i10 = a.f17293a[enumC1591b0.ordinal()];
        if (i10 == 1) {
            return C3782a.d.f15903b;
        }
        if (i10 == 2) {
            return C3782a.d.f15904c;
        }
        if (i10 == 3) {
            return C3782a.d.f15905d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + enumC1591b0.getNumber());
    }

    /* JADX INFO: renamed from: t */
    public static EnumC1641z m20702t(C3782a.c cVar) throws GeneralSecurityException {
        if (C3782a.c.f15898c.equals(cVar)) {
            return EnumC1641z.NIST_P256;
        }
        if (C3782a.c.f15899d.equals(cVar)) {
            return EnumC1641z.NIST_P384;
        }
        if (C3782a.c.f15900e.equals(cVar)) {
            return EnumC1641z.NIST_P521;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType " + cVar);
    }

    /* JADX INFO: renamed from: u */
    public static EnumC1591b0 m20703u(C3782a.d dVar) throws GeneralSecurityException {
        if (C3782a.d.f15903b.equals(dVar)) {
            return EnumC1591b0.SHA256;
        }
        if (C3782a.d.f15904c.equals(dVar)) {
            return EnumC1591b0.SHA384;
        }
        if (C3782a.d.f15905d.equals(dVar)) {
            return EnumC1591b0.SHA512;
        }
        throw new GeneralSecurityException("Unable to serialize HashType " + dVar);
    }

    /* JADX INFO: renamed from: v */
    public static EnumC1622p0 m20704v(C3782a.f fVar) throws GeneralSecurityException {
        if (C3782a.f.f15910b.equals(fVar)) {
            return EnumC1622p0.TINK;
        }
        if (C3782a.f.f15911c.equals(fVar)) {
            return EnumC1622p0.CRUNCHY;
        }
        if (C3782a.f.f15913e.equals(fVar)) {
            return EnumC1622p0.RAW;
        }
        if (C3782a.f.f15912d.equals(fVar)) {
            return EnumC1622p0.LEGACY;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + fVar);
    }

    /* JADX INFO: renamed from: w */
    public static EnumC1633v m20705w(C3782a.e eVar) throws GeneralSecurityException {
        if (C3782a.e.f15907b.equals(eVar)) {
            return EnumC1633v.IEEE_P1363;
        }
        if (C3782a.e.f15908c.equals(eVar)) {
            return EnumC1633v.DER;
        }
        throw new GeneralSecurityException("Unable to serialize SignatureEncoding " + eVar);
    }

    /* JADX INFO: renamed from: x */
    public static C3782a.e m20706x(EnumC1633v enumC1633v) throws GeneralSecurityException {
        int i10 = a.f17296d[enumC1633v.ordinal()];
        if (i10 == 1) {
            return C3782a.e.f15907b;
        }
        if (i10 == 2) {
            return C3782a.e.f15908c;
        }
        throw new GeneralSecurityException("Unable to parse EcdsaSignatureEncoding: " + enumC1633v.getNumber());
    }

    /* JADX INFO: renamed from: y */
    public static C3782a.f m20707y(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f17294b[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C3782a.f.f15910b;
        }
        if (i10 == 2) {
            return C3782a.f.f15911c;
        }
        if (i10 == 3) {
            return C3782a.f.f15912d;
        }
        if (i10 == 4) {
            return C3782a.f.f15913e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }
}
