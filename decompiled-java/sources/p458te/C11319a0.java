package p458te;

import cf.C1602f0;
import cf.C1606h0;
import cf.C1621p;
import cf.C1623q;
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
import se.C10919a0;
import se.C10931e0;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: te.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11319a0 {

    /* JADX INFO: renamed from: a */
    public static final C5927a f41702a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC13212g0<C10931e0, C13224m0> f41703b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13210f0<C13224m0> f41704c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13225n<C10919a0, C13222l0> f41705d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13223m<C13222l0> f41706e;

    /* JADX INFO: renamed from: te.a0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41707a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f41707a = iArr;
            try {
                iArr[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41707a[EnumC1622p0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41707a[EnumC1622p0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41707a[EnumC1622p0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        f41702a = c5927aM50633h;
        f41703b = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: te.w
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C11319a0.m44318j((C10931e0) abstractC10709x);
            }
        }, C10931e0.class, C13224m0.class);
        f41704c = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: te.x
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C11319a0.m44314f((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f41705d = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: te.y
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C11319a0.m44317i((C10919a0) abstractC10697l, c10684d0);
            }
        }, C10919a0.class, C13222l0.class);
        f41706e = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: te.z
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C11319a0.m44313e((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C10919a0 m44313e(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
        }
        try {
            C1621p c1621pM8721e0 = C1621p.m8721e0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1621pM8721e0.m8725c0() == 0) {
                return C10919a0.m43086b(m44320l(c13222l0.m50573e()), C5929c.m26158a(c1621pM8721e0.m8724b0().m13926v(), C10684d0.m42102b(c10684d0)), c13222l0.m50571c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
        }
    }

    /* JADX INFO: renamed from: f */
    public static C10931e0 m44314f(C13224m0 c13224m0) throws GeneralSecurityException {
        if (c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            try {
                C1623q.m8731b0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
                return C10931e0.m43099b(m44320l(c13224m0.m50582d().m8549e0()));
            } catch (C2768b0 e10) {
                throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e10);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
    }

    /* JADX INFO: renamed from: g */
    public static void m44315g() {
        m44316h(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: h */
    public static void m44316h(C13206d0 c13206d0) {
        c13206d0.m50422m(f41703b);
        c13206d0.m50421l(f41704c);
        c13206d0.m50420k(f41705d);
        c13206d0.m50419j(f41706e);
    }

    /* JADX INFO: renamed from: i */
    public static C13222l0 m44317i(C10919a0 c10919a0, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", C1621p.m8720d0().m8726D(AbstractC2785h.m13912e(c10919a0.m43088c().m26161d(C10684d0.m42102b(c10684d0)))).build().mo13726b(), C1602f0.c.SYMMETRIC, m44319k(c10919a0.m43090f().m43100c()), c10919a0.mo19409a());
    }

    /* JADX INFO: renamed from: j */
    public static C13224m0 m44318j(C10931e0 c10931e0) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key").m8555G(C1623q.m8730a0().mo13726b()).m8553D(m44319k(c10931e0.m43100c())).build());
    }

    /* JADX INFO: renamed from: k */
    public static EnumC1622p0 m44319k(C10931e0.a aVar) throws GeneralSecurityException {
        if (C10931e0.a.f40455b.equals(aVar)) {
            return EnumC1622p0.TINK;
        }
        if (C10931e0.a.f40456c.equals(aVar)) {
            return EnumC1622p0.CRUNCHY;
        }
        if (C10931e0.a.f40457d.equals(aVar)) {
            return EnumC1622p0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + aVar);
    }

    /* JADX INFO: renamed from: l */
    public static C10931e0.a m44320l(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f41707a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C10931e0.a.f40455b;
        }
        if (i10 == 2 || i10 == 3) {
            return C10931e0.a.f40456c;
        }
        if (i10 == 4) {
            return C10931e0.a.f40457d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }
}
