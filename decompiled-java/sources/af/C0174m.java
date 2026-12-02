package af;

import cf.C1594c0;
import cf.C1597d0;
import cf.C1600e0;
import cf.C1602f0;
import cf.C1606h0;
import cf.EnumC1591b0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import p620ze.C13832i;
import p620ze.C13838o;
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

/* JADX INFO: renamed from: af.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C0174m {

    /* JADX INFO: renamed from: a */
    public static final C5927a f515a;

    /* JADX INFO: renamed from: b */
    public static final C13213h<EnumC1622p0, C13838o.d> f516b;

    /* JADX INFO: renamed from: c */
    public static final C13213h<EnumC1591b0, C13838o.c> f517c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13212g0<C13838o, C13224m0> f518d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13210f0<C13224m0> f519e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC13225n<C13832i, C13222l0> f520f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC13223m<C13222l0> f521g;

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.HmacKey");
        f515a = c5927aM50633h;
        f516b = C13213h.m50493a().m50496a(EnumC1622p0.RAW, C13838o.d.f50301e).m50496a(EnumC1622p0.TINK, C13838o.d.f50298b).m50496a(EnumC1622p0.LEGACY, C13838o.d.f50300d).m50496a(EnumC1622p0.CRUNCHY, C13838o.d.f50299c).m50497b();
        f517c = C13213h.m50493a().m50496a(EnumC1591b0.SHA1, C13838o.c.f50292b).m50496a(EnumC1591b0.SHA224, C13838o.c.f50293c).m50496a(EnumC1591b0.SHA256, C13838o.c.f50294d).m50496a(EnumC1591b0.SHA384, C13838o.c.f50295e).m50496a(EnumC1591b0.SHA512, C13838o.c.f50296f).m50497b();
        f518d = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: af.i
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C0174m.m501k((C13838o) abstractC10709x);
            }
        }, C13838o.class, C13224m0.class);
        f519e = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: af.j
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C0174m.m497g((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f520f = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: af.k
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C0174m.m500j((C13832i) abstractC10697l, c10684d0);
            }
        }, C13832i.class, C13222l0.class);
        f521g = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: af.l
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C0174m.m496f((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C1600e0 m495e(C13838o c13838o) {
        return C1600e0.m8483f0().m8489F(c13838o.m52402c()).m8488D((EnumC1591b0) f517c.m50495c(c13838o.m52403d())).build();
    }

    /* JADX INFO: renamed from: f */
    public static C13832i m496f(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            C1594c0 c1594c0M8420h0 = C1594c0.m8420h0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1594c0M8420h0.m8425f0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return C13832i.m52387b().m52395e(C13838o.m52401b().m52410c(c1594c0M8420h0.m8423d0().size()).m52411d(c1594c0M8420h0.m8424e0().m8486e0()).m52409b(f517c.m50494b(c1594c0M8420h0.m8424e0().m8485d0())).m52412e(f516b.m50494b(c13222l0.m50573e())).m52408a()).m52394d(C5929c.m26158a(c1594c0M8420h0.m8423d0().m13926v(), C10684d0.m42102b(c10684d0))).m52393c(c13222l0.m50571c()).m52391a();
        } catch (C2768b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    /* JADX INFO: renamed from: g */
    public static C13838o m497g(C13224m0 c13224m0) throws GeneralSecurityException {
        if (!c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
        }
        try {
            C1597d0 c1597d0M8456h0 = C1597d0.m8456h0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
            if (c1597d0M8456h0.m8461f0() == 0) {
                return C13838o.m52401b().m52410c(c1597d0M8456h0.m8459d0()).m52411d(c1597d0M8456h0.m8460e0().m8486e0()).m52409b(f517c.m50494b(c1597d0M8456h0.m8460e0().m8485d0())).m52412e(f516b.m50494b(c13224m0.m50582d().m8549e0())).m52408a();
            }
            throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + c1597d0M8456h0.m8461f0());
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing HmacParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m498h() {
        m499i(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: i */
    public static void m499i(C13206d0 c13206d0) {
        c13206d0.m50422m(f518d);
        c13206d0.m50421l(f519e);
        c13206d0.m50420k(f520f);
        c13206d0.m50419j(f521g);
    }

    /* JADX INFO: renamed from: j */
    public static C13222l0 m500j(C13832i c13832i, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.HmacKey", C1594c0.m8419g0().m8428F(m495e(c13832i.m52390e())).m8427D(AbstractC2785h.m13912e(c13832i.m52388c().m26161d(C10684d0.m42102b(c10684d0)))).build().mo13726b(), C1602f0.c.SYMMETRIC, (EnumC1622p0) f516b.m50495c(c13832i.m52390e().m52406g()), c13832i.mo19409a());
    }

    /* JADX INFO: renamed from: k */
    public static C13224m0 m501k(C13838o c13838o) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.HmacKey").m8555G(C1597d0.m8455g0().m8463F(m495e(c13838o)).m8462D(c13838o.m52404e()).build().mo13726b()).m8553D((EnumC1622p0) f516b.m50495c(c13838o.m52406g())).build());
    }
}
