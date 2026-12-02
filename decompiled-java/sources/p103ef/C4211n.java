package p103ef;

import cf.C1602f0;
import cf.C1606h0;
import cf.C1635w;
import cf.C1637x;
import cf.C1639y;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import p075df.C3801i;
import p075df.C3803j;
import p075df.C3813o;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10684d0;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13206d0;
import ye.C13213h;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: ef.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C4211n {

    /* JADX INFO: renamed from: a */
    public static final C5927a f17306a;

    /* JADX INFO: renamed from: b */
    public static final C5927a f17307b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13212g0<C3801i, C13224m0> f17308c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13210f0<C13224m0> f17309d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13225n<C3813o, C13222l0> f17310e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC13223m<C13222l0> f17311f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC13225n<C3803j, C13222l0> f17312g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC13223m<C13222l0> f17313h;

    /* JADX INFO: renamed from: i */
    public static final C13213h<EnumC1622p0, C3801i.a> f17314i;

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
        f17306a = c5927aM50633h;
        C5927a c5927aM50633h2 = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.Ed25519PublicKey");
        f17307b = c5927aM50633h2;
        f17308c = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: ef.h
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C4211n.m20726m((C3801i) abstractC10709x);
            }
        }, C3801i.class, C13224m0.class);
        f17309d = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: ef.i
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C4211n.m20721h((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f17310e = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: ef.j
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C4211n.m20728o((C3813o) abstractC10697l, c10684d0);
            }
        }, C3813o.class, C13222l0.class);
        f17311f = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: ef.k
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C4211n.m20723j((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h2, C13222l0.class);
        f17312g = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: ef.l
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C4211n.m20727n((C3803j) abstractC10697l, c10684d0);
            }
        }, C3803j.class, C13222l0.class);
        f17313h = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: ef.m
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C4211n.m20722i((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
        f17314i = C13213h.m50493a().m50496a(EnumC1622p0.RAW, C3801i.a.f15954e).m50496a(EnumC1622p0.TINK, C3801i.a.f15951b).m50496a(EnumC1622p0.CRUNCHY, C3801i.a.f15952c).m50496a(EnumC1622p0.LEGACY, C3801i.a.f15953d).m50497b();
    }

    /* JADX INFO: renamed from: g */
    public static C1639y m20720g(C3813o c3813o) {
        return C1639y.m8951e0().m8957D(AbstractC2785h.m13912e(c3813o.m19498f().m26155d())).build();
    }

    /* JADX INFO: renamed from: h */
    public static C3801i m20721h(C13224m0 c13224m0) throws GeneralSecurityException {
        if (!c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
        }
        try {
            if (C1635w.m8882c0(c13224m0.m50582d().m8551g0(), C2809p.m14392b()).m8883b0() == 0) {
                return C3801i.m19448b(f17314i.m50494b(c13224m0.m50582d().m8549e0()));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing Ed25519Parameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static C3803j m20722i(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parsePrivateKey: " + c13222l0.m50574f());
        }
        try {
            C1637x c1637xM8903g0 = C1637x.m8903g0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1637xM8903g0.m8908e0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            C1639y c1639yM8907d0 = c1637xM8903g0.m8907d0();
            if (c1639yM8907d0.m8956d0() == 0) {
                return C3803j.m19453d(C3813o.m19495c(f17314i.m50494b(c13222l0.m50573e()), C5927a.m26152a(c1639yM8907d0.m8955c0().m13926v()), c13222l0.m50571c()), C5929c.m26158a(c1637xM8903g0.m8906c0().m13926v(), C10684d0.m42102b(c10684d0)));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("Parsing Ed25519PrivateKey failed");
        }
    }

    /* JADX INFO: renamed from: j */
    public static C3813o m20723j(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.Ed25519PublicKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to Ed25519ProtoSerialization.parsePublicKey: " + c13222l0.m50574f());
        }
        try {
            C1639y c1639yM8952f0 = C1639y.m8952f0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1639yM8952f0.m8956d0() == 0) {
                return C3813o.m19495c(f17314i.m50494b(c13222l0.m50573e()), C5927a.m26152a(c1639yM8952f0.m8955c0().m13926v()), c13222l0.m50571c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("Parsing Ed25519PublicKey failed");
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m20724k() {
        m20725l(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: l */
    public static void m20725l(C13206d0 c13206d0) {
        c13206d0.m50422m(f17308c);
        c13206d0.m50421l(f17309d);
        c13206d0.m50420k(f17310e);
        c13206d0.m50419j(f17311f);
        c13206d0.m50420k(f17312g);
        c13206d0.m50419j(f17313h);
    }

    /* JADX INFO: renamed from: m */
    public static C13224m0 m20726m(C3801i c3801i) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey").m8555G(C1635w.m8881a0().mo13726b()).m8553D((EnumC1622p0) f17314i.m50495c(c3801i.m19449c())).build());
    }

    /* JADX INFO: renamed from: n */
    public static C13222l0 m20727n(C3803j c3803j, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", C1637x.m8902f0().m8911F(m20720g(c3803j.mo19401c())).m8910D(AbstractC2785h.m13912e(c3803j.m19455f().m26161d(C10684d0.m42102b(c10684d0)))).build().mo13726b(), C1602f0.c.ASYMMETRIC_PRIVATE, (EnumC1622p0) f17314i.m50495c(c3803j.m19454e().m19449c()), c3803j.mo19409a());
    }

    /* JADX INFO: renamed from: o */
    public static C13222l0 m20728o(C3813o c3813o, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", m20720g(c3813o).mo13726b(), C1602f0.c.ASYMMETRIC_PUBLIC, (EnumC1622p0) f17314i.m50495c(c3813o.m19497e().m19449c()), c3813o.mo19409a());
    }
}
