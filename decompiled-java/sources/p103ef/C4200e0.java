package p103ef;

import cf.C1602f0;
import cf.C1606h0;
import cf.C1634v0;
import cf.C1636w0;
import cf.C1638x0;
import cf.C1640y0;
import cf.EnumC1591b0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import gf.C5927a;
import gf.C5928b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import p075df.C3820r0;
import p075df.C3822s0;
import p075df.C3824t0;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10684d0;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13199a;
import ye.C13206d0;
import ye.C13213h;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: ef.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4200e0 {

    /* JADX INFO: renamed from: a */
    public static final C5927a f17266a;

    /* JADX INFO: renamed from: b */
    public static final C5927a f17267b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13212g0<C3820r0, C13224m0> f17268c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13210f0<C13224m0> f17269d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13225n<C3824t0, C13222l0> f17270e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC13223m<C13222l0> f17271f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC13225n<C3822s0, C13222l0> f17272g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC13223m<C13222l0> f17273h;

    /* JADX INFO: renamed from: i */
    public static final C13213h<EnumC1622p0, C3820r0.d> f17274i;

    /* JADX INFO: renamed from: j */
    public static final C13213h<EnumC1591b0, C3820r0.c> f17275j;

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
        f17266a = c5927aM50633h;
        C5927a c5927aM50633h2 = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");
        f17267b = c5927aM50633h2;
        f17268c = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: ef.y
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C4200e0.m20679r((C3820r0) abstractC10709x);
            }
        }, C3820r0.class, C13224m0.class);
        f17269d = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: ef.z
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C4200e0.m20674m((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f17270e = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: ef.a0
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C4200e0.m20681t((C3824t0) abstractC10697l, c10684d0);
            }
        }, C3824t0.class, C13222l0.class);
        f17271f = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: ef.b0
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C4200e0.m20676o((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h2, C13222l0.class);
        f17272g = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: ef.c0
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C4200e0.m20680s((C3822s0) abstractC10697l, c10684d0);
            }
        }, C3822s0.class, C13222l0.class);
        f17273h = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: ef.d0
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C4200e0.m20675n((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
        f17274i = C13213h.m50493a().m50496a(EnumC1622p0.RAW, C3820r0.d.f16041e).m50496a(EnumC1622p0.TINK, C3820r0.d.f16038b).m50496a(EnumC1622p0.CRUNCHY, C3820r0.d.f16039c).m50496a(EnumC1622p0.LEGACY, C3820r0.d.f16040d).m50497b();
        f17275j = C13213h.m50493a().m50496a(EnumC1591b0.SHA256, C3820r0.c.f16034b).m50496a(EnumC1591b0.SHA384, C3820r0.c.f16035c).m50496a(EnumC1591b0.SHA512, C3820r0.c.f16036d).m50497b();
    }

    /* JADX INFO: renamed from: g */
    public static BigInteger m20668g(AbstractC2785h abstractC2785h) {
        return C13199a.m50397a(abstractC2785h.m13926v());
    }

    /* JADX INFO: renamed from: h */
    public static C5928b m20669h(AbstractC2785h abstractC2785h, C10684d0 c10684d0) {
        return C5928b.m26156a(C13199a.m50397a(abstractC2785h.m13926v()), c10684d0);
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC2785h m20670i(BigInteger bigInteger) {
        return AbstractC2785h.m13912e(C13199a.m50398b(bigInteger));
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC2785h m20671j(C5928b c5928b, C10684d0 c10684d0) {
        return m20670i(c5928b.m26157b(c10684d0));
    }

    /* JADX INFO: renamed from: k */
    public static C1636w0 m20672k(C3820r0 c3820r0) {
        C1636w0.b bVarM8889h0 = C1636w0.m8889h0();
        C13213h<EnumC1591b0, C3820r0.c> c13213h = f17275j;
        return bVarM8889h0.m8898G((EnumC1591b0) c13213h.m50495c(c3820r0.m19511g())).m8896D((EnumC1591b0) c13213h.m50495c(c3820r0.m19507c())).m8897F(c3820r0.m19510f()).build();
    }

    /* JADX INFO: renamed from: l */
    public static C1640y0 m20673l(C3824t0 c3824t0) {
        return C1640y0.m8964j0().m8977G(m20672k(c3824t0.m19538e())).m8976F(m20670i(c3824t0.m19537d())).m8975D(m20670i(c3824t0.m19538e().m19509e())).m8978H(0).build();
    }

    /* JADX INFO: renamed from: m */
    public static C3820r0 m20674m(C13224m0 c13224m0) throws GeneralSecurityException {
        if (!c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
        }
        try {
            C1634v0 c1634v0M8870h0 = C1634v0.m8870h0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
            C3820r0.b bVarM19506b = C3820r0.m19506b();
            C13213h<EnumC1591b0, C3820r0.c> c13213h = f17275j;
            return bVarM19506b.m19518f(c13213h.m50494b(c1634v0M8870h0.m8874e0().m8892g0())).m19514b(c13213h.m50494b(c1634v0M8870h0.m8874e0().m8890e0())).m19516d(m20668g(c1634v0M8870h0.m8875f0())).m19515c(c1634v0M8870h0.m8873d0()).m19517e(c1634v0M8870h0.m8874e0().m8891f0()).m19519g(f17274i.m50494b(c13224m0.m50582d().m8549e0())).m19513a();
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing RsaSsaPssParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public static C3822s0 m20675n(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: " + c13222l0.m50574f());
        }
        try {
            C1638x0 c1638x0M8923r0 = C1638x0.m8923r0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1638x0M8923r0.m8938p0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            C1640y0 c1640y0M8936n0 = c1638x0M8923r0.m8936n0();
            if (c1640y0M8936n0.m8974i0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerM20668g = m20668g(c1640y0M8936n0.m8972g0());
            int iBitLength = bigIntegerM20668g.bitLength();
            BigInteger bigIntegerM20668g2 = m20668g(c1640y0M8936n0.m8971f0());
            C3820r0.b bVarM19506b = C3820r0.m19506b();
            C13213h<EnumC1591b0, C3820r0.c> c13213h = f17275j;
            C3824t0 c3824t0M19539a = C3824t0.m19536c().m19543e(bVarM19506b.m19518f(c13213h.m50494b(c1640y0M8936n0.m8973h0().m8892g0())).m19514b(c13213h.m50494b(c1640y0M8936n0.m8973h0().m8890e0())).m19516d(bigIntegerM20668g2).m19515c(iBitLength).m19517e(c1640y0M8936n0.m8973h0().m8891f0()).m19519g(f17274i.m50494b(c13222l0.m50573e())).m19513a()).m19542d(bigIntegerM20668g).m19541c(c13222l0.m50571c()).m19539a();
            C10684d0 c10684d0M42102b = C10684d0.m42102b(c10684d0);
            return C3822s0.m19521d().m19535f(c3824t0M19539a).m19533d(m20669h(c1638x0M8923r0.m8935m0(), c10684d0M42102b), m20669h(c1638x0M8923r0.m8937o0(), c10684d0M42102b)).m19534e(m20669h(c1638x0M8923r0.m8932j0(), c10684d0M42102b)).m19532c(m20669h(c1638x0M8923r0.m8933k0(), c10684d0M42102b), m20669h(c1638x0M8923r0.m8934l0(), c10684d0M42102b)).m19531b(m20669h(c1638x0M8923r0.m8931i0(), c10684d0M42102b)).m19530a();
        } catch (C2768b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPssPrivateKey failed");
        }
    }

    /* JADX INFO: renamed from: o */
    public static C3824t0 m20676o(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: " + c13222l0.m50574f());
        }
        try {
            C1640y0 c1640y0M8965k0 = C1640y0.m8965k0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1640y0M8965k0.m8974i0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerM20668g = m20668g(c1640y0M8965k0.m8972g0());
            int iBitLength = bigIntegerM20668g.bitLength();
            C3820r0.b bVarM19506b = C3820r0.m19506b();
            C13213h<EnumC1591b0, C3820r0.c> c13213h = f17275j;
            return C3824t0.m19536c().m19543e(bVarM19506b.m19518f(c13213h.m50494b(c1640y0M8965k0.m8973h0().m8892g0())).m19514b(c13213h.m50494b(c1640y0M8965k0.m8973h0().m8890e0())).m19516d(m20668g(c1640y0M8965k0.m8971f0())).m19515c(iBitLength).m19517e(c1640y0M8965k0.m8973h0().m8891f0()).m19519g(f17274i.m50494b(c13222l0.m50573e())).m19513a()).m19542d(bigIntegerM20668g).m19541c(c13222l0.m50571c()).m19539a();
        } catch (C2768b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPssPublicKey failed");
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m20677p() {
        m20678q(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: q */
    public static void m20678q(C13206d0 c13206d0) {
        c13206d0.m50422m(f17268c);
        c13206d0.m50421l(f17269d);
        c13206d0.m50420k(f17270e);
        c13206d0.m50419j(f17271f);
        c13206d0.m50420k(f17272g);
        c13206d0.m50419j(f17273h);
    }

    /* JADX INFO: renamed from: r */
    public static C13224m0 m20679r(C3820r0 c3820r0) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey").m8555G(C1634v0.m8869g0().m8878F(m20672k(c3820r0)).m8877D(c3820r0.m19508d()).m8879G(m20670i(c3820r0.m19509e())).build().mo13726b()).m8553D((EnumC1622p0) f17274i.m50495c(c3820r0.m19512h())).build());
    }

    /* JADX INFO: renamed from: s */
    public static C13222l0 m20680s(C3822s0 c3822s0, C10684d0 c10684d0) throws GeneralSecurityException {
        C10684d0 c10684d0M42102b = C10684d0.m42102b(c10684d0);
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", C1638x0.m8922q0().m8947P(0).m8945M(m20673l(c3822s0.mo19401c())).m8941F(m20671j(c3822s0.m19528k(), c10684d0M42102b)).m8944J(m20671j(c3822s0.m19526i(), c10684d0M42102b)).m8946O(m20671j(c3822s0.m19527j(), c10684d0M42102b)).m8942G(m20671j(c3822s0.m19524g(), c10684d0M42102b)).m8943H(m20671j(c3822s0.m19525h(), c10684d0M42102b)).m8940D(m20671j(c3822s0.m19522e(), c10684d0M42102b)).build().mo13726b(), C1602f0.c.ASYMMETRIC_PRIVATE, (EnumC1622p0) f17274i.m50495c(c3822s0.m19523f().m19512h()), c3822s0.mo19409a());
    }

    /* JADX INFO: renamed from: t */
    public static C13222l0 m20681t(C3824t0 c3824t0, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", m20673l(c3824t0).mo13726b(), C1602f0.c.ASYMMETRIC_PUBLIC, (EnumC1622p0) f17274i.m50495c(c3824t0.m19538e().m19512h()), c3824t0.mo19409a());
    }
}
