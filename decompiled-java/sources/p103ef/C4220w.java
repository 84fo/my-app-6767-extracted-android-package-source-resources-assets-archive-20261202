package p103ef;

import cf.C1602f0;
import cf.C1606h0;
import cf.C1626r0;
import cf.C1628s0;
import cf.C1630t0;
import cf.C1632u0;
import cf.EnumC1591b0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import gf.C5927a;
import gf.C5928b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import p075df.C3804j0;
import p075df.C3806k0;
import p075df.C3808l0;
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

/* JADX INFO: renamed from: ef.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C4220w {

    /* JADX INFO: renamed from: a */
    public static final C5927a f17322a;

    /* JADX INFO: renamed from: b */
    public static final C5927a f17323b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13212g0<C3804j0, C13224m0> f17324c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13210f0<C13224m0> f17325d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13225n<C3808l0, C13222l0> f17326e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC13223m<C13222l0> f17327f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC13225n<C3806k0, C13222l0> f17328g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC13223m<C13222l0> f17329h;

    /* JADX INFO: renamed from: i */
    public static final C13213h<EnumC1622p0, C3804j0.d> f17330i;

    /* JADX INFO: renamed from: j */
    public static final C13213h<EnumC1591b0, C3804j0.c> f17331j;

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
        f17322a = c5927aM50633h;
        C5927a c5927aM50633h2 = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");
        f17323b = c5927aM50633h2;
        f17324c = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: ef.q
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C4220w.m20750r((C3804j0) abstractC10709x);
            }
        }, C3804j0.class, C13224m0.class);
        f17325d = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: ef.r
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C4220w.m20745m((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f17326e = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: ef.s
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C4220w.m20752t((C3808l0) abstractC10697l, c10684d0);
            }
        }, C3808l0.class, C13222l0.class);
        f17327f = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: ef.t
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C4220w.m20747o((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h2, C13222l0.class);
        f17328g = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: ef.u
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C4220w.m20751s((C3806k0) abstractC10697l, c10684d0);
            }
        }, C3806k0.class, C13222l0.class);
        f17329h = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: ef.v
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C4220w.m20746n((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
        f17330i = C13213h.m50493a().m50496a(EnumC1622p0.RAW, C3804j0.d.f15980e).m50496a(EnumC1622p0.TINK, C3804j0.d.f15977b).m50496a(EnumC1622p0.CRUNCHY, C3804j0.d.f15978c).m50496a(EnumC1622p0.LEGACY, C3804j0.d.f15979d).m50497b();
        f17331j = C13213h.m50493a().m50496a(EnumC1591b0.SHA256, C3804j0.c.f15973b).m50496a(EnumC1591b0.SHA384, C3804j0.c.f15974c).m50496a(EnumC1591b0.SHA512, C3804j0.c.f15975d).m50497b();
    }

    /* JADX INFO: renamed from: g */
    public static BigInteger m20739g(AbstractC2785h abstractC2785h) {
        return C13199a.m50397a(abstractC2785h.m13926v());
    }

    /* JADX INFO: renamed from: h */
    public static C5928b m20740h(AbstractC2785h abstractC2785h, C10684d0 c10684d0) {
        return C5928b.m26156a(C13199a.m50397a(abstractC2785h.m13926v()), c10684d0);
    }

    /* JADX INFO: renamed from: i */
    public static AbstractC2785h m20741i(BigInteger bigInteger) {
        return AbstractC2785h.m13912e(C13199a.m50398b(bigInteger));
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC2785h m20742j(C5928b c5928b, C10684d0 c10684d0) {
        return m20741i(c5928b.m26157b(c10684d0));
    }

    /* JADX INFO: renamed from: k */
    public static C1628s0 m20743k(C3804j0 c3804j0) {
        return C1628s0.m8774d0().m8777D((EnumC1591b0) f17331j.m50495c(c3804j0.m19458c())).build();
    }

    /* JADX INFO: renamed from: l */
    public static C1632u0 m20744l(C3808l0 c3808l0) {
        return C1632u0.m8850i0().m8862G(m20743k(c3808l0.m19485e())).m8861F(m20741i(c3808l0.m19484d())).m8860D(m20741i(c3808l0.m19485e().m19460e())).build();
    }

    /* JADX INFO: renamed from: m */
    public static C3804j0 m20745m(C13224m0 c13224m0) throws GeneralSecurityException {
        if (c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            try {
                C1626r0 c1626r0M8746h0 = C1626r0.m8746h0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
                return C3804j0.m19457b().m19463b(f17331j.m50494b(c1626r0M8746h0.m8748e0().m8776c0())).m19465d(m20739g(c1626r0M8746h0.m8749f0())).m19464c(c1626r0M8746h0.m8747d0()).m19466e(f17330i.m50494b(c13224m0.m50582d().m8549e0())).m19462a();
            } catch (C2768b0 e10) {
                throw new GeneralSecurityException("Parsing RsaSsaPkcs1Parameters failed: ", e10);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
    }

    /* JADX INFO: renamed from: n */
    public static C3806k0 m20746n(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePrivateKey: " + c13222l0.m50574f());
        }
        try {
            C1630t0 c1630t0M8801r0 = C1630t0.m8801r0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1630t0M8801r0.m8811p0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            C1632u0 c1632u0M8809n0 = c1630t0M8801r0.m8809n0();
            if (c1632u0M8809n0.m8857h0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerM20739g = m20739g(c1632u0M8809n0.m8855f0());
            C3808l0 c3808l0M19486a = C3808l0.m19483c().m19490e(C3804j0.m19457b().m19463b(f17331j.m50494b(c1632u0M8809n0.m8856g0().m8776c0())).m19465d(m20739g(c1632u0M8809n0.m8854e0())).m19464c(bigIntegerM20739g.bitLength()).m19466e(f17330i.m50494b(c13222l0.m50573e())).m19462a()).m19489d(bigIntegerM20739g).m19488c(c13222l0.m50571c()).m19486a();
            C10684d0 c10684d0M42102b = C10684d0.m42102b(c10684d0);
            return C3806k0.m19468d().m19482f(c3808l0M19486a).m19480d(m20740h(c1630t0M8801r0.m8808m0(), c10684d0M42102b), m20740h(c1630t0M8801r0.m8810o0(), c10684d0M42102b)).m19481e(m20740h(c1630t0M8801r0.m8805j0(), c10684d0M42102b)).m19479c(m20740h(c1630t0M8801r0.m8806k0(), c10684d0M42102b), m20740h(c1630t0M8801r0.m8807l0(), c10684d0M42102b)).m19478b(m20740h(c1630t0M8801r0.m8804i0(), c10684d0M42102b)).m19477a();
        } catch (C2768b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPkcs1PrivateKey failed");
        }
    }

    /* JADX INFO: renamed from: o */
    public static C3808l0 m20747o(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePublicKey: " + c13222l0.m50574f());
        }
        try {
            C1632u0 c1632u0M8851j0 = C1632u0.m8851j0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1632u0M8851j0.m8857h0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigIntegerM20739g = m20739g(c1632u0M8851j0.m8855f0());
            return C3808l0.m19483c().m19490e(C3804j0.m19457b().m19463b(f17331j.m50494b(c1632u0M8851j0.m8856g0().m8776c0())).m19465d(m20739g(c1632u0M8851j0.m8854e0())).m19464c(bigIntegerM20739g.bitLength()).m19466e(f17330i.m50494b(c13222l0.m50573e())).m19462a()).m19489d(bigIntegerM20739g).m19488c(c13222l0.m50571c()).m19486a();
        } catch (C2768b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing RsaSsaPkcs1PublicKey failed");
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m20748p() {
        m20749q(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: q */
    public static void m20749q(C13206d0 c13206d0) {
        c13206d0.m50422m(f17324c);
        c13206d0.m50421l(f17325d);
        c13206d0.m50420k(f17326e);
        c13206d0.m50419j(f17327f);
        c13206d0.m50420k(f17328g);
        c13206d0.m50419j(f17329h);
    }

    /* JADX INFO: renamed from: r */
    public static C13224m0 m20750r(C3804j0 c3804j0) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey").m8555G(C1626r0.m8745g0().m8754F(m20743k(c3804j0)).m8753D(c3804j0.m19459d()).m8755G(m20741i(c3804j0.m19460e())).build().mo13726b()).m8553D((EnumC1622p0) f17330i.m50495c(c3804j0.m19461f())).build());
    }

    /* JADX INFO: renamed from: s */
    public static C13222l0 m20751s(C3806k0 c3806k0, C10684d0 c10684d0) throws GeneralSecurityException {
        C10684d0 c10684d0M42102b = C10684d0.m42102b(c10684d0);
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", C1630t0.m8800q0().m8826P(0).m8824M(m20744l(c3806k0.mo19401c())).m8820F(m20742j(c3806k0.m19475k(), c10684d0M42102b)).m8823J(m20742j(c3806k0.m19473i(), c10684d0M42102b)).m8825O(m20742j(c3806k0.m19474j(), c10684d0M42102b)).m8821G(m20742j(c3806k0.m19471g(), c10684d0M42102b)).m8822H(m20742j(c3806k0.m19472h(), c10684d0M42102b)).m8819D(m20742j(c3806k0.m19469e(), c10684d0M42102b)).build().mo13726b(), C1602f0.c.ASYMMETRIC_PRIVATE, (EnumC1622p0) f17330i.m50495c(c3806k0.m19470f().m19461f()), c3806k0.mo19409a());
    }

    /* JADX INFO: renamed from: t */
    public static C13222l0 m20752t(C3808l0 c3808l0, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", m20744l(c3808l0).mo13726b(), C1602f0.c.ASYMMETRIC_PUBLIC, (EnumC1622p0) f17330i.m50495c(c3808l0.m19485e().m19461f()), c3808l0.mo19409a());
    }
}
