package af;

import cf.C1587a;
import cf.C1590b;
import cf.C1593c;
import cf.C1602f0;
import cf.C1606h0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import p620ze.C13824a;
import p620ze.C13829f;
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

/* JADX INFO: renamed from: af.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C0166e {

    /* JADX INFO: renamed from: a */
    public static final C5927a f505a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC13212g0<C13829f, C13224m0> f506b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13210f0<C13224m0> f507c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13225n<C13824a, C13222l0> f508d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13223m<C13222l0> f509e;

    /* JADX INFO: renamed from: af.e$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f510a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f510a = iArr;
            try {
                iArr[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f510a[EnumC1622p0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f510a[EnumC1622p0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f510a[EnumC1622p0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f505a = c5927aM50633h;
        f506b = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: af.a
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C0166e.m486k((C13829f) abstractC10709x);
            }
        }, C13829f.class, C13224m0.class);
        f507c = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: af.b
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C0166e.m482g((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f508d = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: af.c
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C0166e.m485j((C13824a) abstractC10697l, c10684d0);
            }
        }, C13824a.class, C13222l0.class);
        f509e = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: af.d
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C0166e.m481f((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C1593c m480e(C13829f c13829f) {
        return C1593c.m8411d0().m8414D(c13829f.m52377c()).build();
    }

    /* JADX INFO: renamed from: f */
    public static C13824a m481f(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
        }
        try {
            C1587a c1587aM8349g0 = C1587a.m8349g0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1587aM8349g0.m8355e0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return C13824a.m52358b().m52366e(C13829f.m52376b().m52382b(c1587aM8349g0.m8352c0().size()).m52383c(c1587aM8349g0.m8353d0().m8412c0()).m52384d(m488m(c13222l0.m50573e())).m52381a()).m52364c(C5929c.m26158a(c1587aM8349g0.m8352c0().m13926v(), C10684d0.m42102b(c10684d0))).m52365d(c13222l0.m50571c()).m52362a();
        } catch (C2768b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    /* JADX INFO: renamed from: g */
    public static C13829f m482g(C13224m0 c13224m0) throws GeneralSecurityException {
        if (c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            try {
                C1590b c1590bM8391f0 = C1590b.m8391f0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
                return C13829f.m52376b().m52382b(c1590bM8391f0.m8393c0()).m52383c(c1590bM8391f0.m8394d0().m8412c0()).m52384d(m488m(c13224m0.m50582d().m8549e0())).m52381a();
            } catch (C2768b0 e10) {
                throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e10);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
    }

    /* JADX INFO: renamed from: h */
    public static void m483h() {
        m484i(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: i */
    public static void m484i(C13206d0 c13206d0) {
        c13206d0.m50422m(f506b);
        c13206d0.m50421l(f507c);
        c13206d0.m50420k(f508d);
        c13206d0.m50419j(f509e);
    }

    /* JADX INFO: renamed from: j */
    public static C13222l0 m485j(C13824a c13824a, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.AesCmacKey", C1587a.m8348f0().m8361F(m480e(c13824a.m52361e())).m8360D(AbstractC2785h.m13912e(c13824a.m52359c().m26161d(C10684d0.m42102b(c10684d0)))).build().mo13726b(), C1602f0.c.SYMMETRIC, m487l(c13824a.m52361e().m52380f()), c13824a.mo19409a());
    }

    /* JADX INFO: renamed from: k */
    public static C13224m0 m486k(C13829f c13829f) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.AesCmacKey").m8555G(C1590b.m8390e0().m8397F(m480e(c13829f)).m8396D(c13829f.m52378d()).build().mo13726b()).m8553D(m487l(c13829f.m52380f())).build());
    }

    /* JADX INFO: renamed from: l */
    public static EnumC1622p0 m487l(C13829f.c cVar) throws GeneralSecurityException {
        if (C13829f.c.f50264b.equals(cVar)) {
            return EnumC1622p0.TINK;
        }
        if (C13829f.c.f50265c.equals(cVar)) {
            return EnumC1622p0.CRUNCHY;
        }
        if (C13829f.c.f50267e.equals(cVar)) {
            return EnumC1622p0.RAW;
        }
        if (C13829f.c.f50266d.equals(cVar)) {
            return EnumC1622p0.LEGACY;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    /* JADX INFO: renamed from: m */
    public static C13829f.c m488m(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f510a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C13829f.c.f50264b;
        }
        if (i10 == 2) {
            return C13829f.c.f50265c;
        }
        if (i10 == 3) {
            return C13829f.c.f50266d;
        }
        if (i10 == 4) {
            return C13829f.c.f50267e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }
}
