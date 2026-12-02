package p458te;

import cf.C1595c1;
import cf.C1598d1;
import cf.C1602f0;
import cf.C1606h0;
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
import se.C10965p1;
import se.C10977t1;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: te.w0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11363w0 {

    /* JADX INFO: renamed from: a */
    public static final C5927a f41764a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC13212g0<C10977t1, C13224m0> f41765b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13210f0<C13224m0> f41766c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13225n<C10965p1, C13222l0> f41767d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13223m<C13222l0> f41768e;

    /* JADX INFO: renamed from: te.w0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41769a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f41769a = iArr;
            try {
                iArr[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41769a[EnumC1622p0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41769a[EnumC1622p0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41769a[EnumC1622p0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        f41764a = c5927aM50633h;
        f41765b = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: te.s0
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C11363w0.m44440j((C10977t1) abstractC10709x);
            }
        }, C10977t1.class, C13224m0.class);
        f41766c = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: te.t0
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C11363w0.m44436f((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f41767d = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: te.u0
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C11363w0.m44439i((C10965p1) abstractC10697l, c10684d0);
            }
        }, C10965p1.class, C13222l0.class);
        f41768e = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: te.v0
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C11363w0.m44435e((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C10965p1 m44435e(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
        }
        try {
            C1595c1 c1595c1M8432e0 = C1595c1.m8432e0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1595c1M8432e0.m8436c0() == 0) {
                return C10965p1.m43201b(m44442l(c13222l0.m50573e()), C5929c.m26158a(c1595c1M8432e0.m8435b0().m13926v(), C10684d0.m42102b(c10684d0)), c13222l0.m50571c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
        }
    }

    /* JADX INFO: renamed from: f */
    public static C10977t1 m44436f(C13224m0 c13224m0) throws GeneralSecurityException {
        if (!c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
        }
        try {
            if (C1598d1.m8466c0(c13224m0.m50582d().m8551g0(), C2809p.m14392b()).m8467b0() == 0) {
                return C10977t1.m43242b(m44442l(c13224m0.m50582d().m8549e0()));
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m44437g() {
        m44438h(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: h */
    public static void m44438h(C13206d0 c13206d0) {
        c13206d0.m50422m(f41765b);
        c13206d0.m50421l(f41766c);
        c13206d0.m50420k(f41767d);
        c13206d0.m50419j(f41768e);
    }

    /* JADX INFO: renamed from: i */
    public static C13222l0 m44439i(C10965p1 c10965p1, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", C1595c1.m8431d0().m8437D(AbstractC2785h.m13912e(c10965p1.m43203c().m26161d(C10684d0.m42102b(c10684d0)))).build().mo13726b(), C1602f0.c.SYMMETRIC, m44441k(c10965p1.m43205f().m43243c()), c10965p1.mo19409a());
    }

    /* JADX INFO: renamed from: j */
    public static C13224m0 m44440j(C10977t1 c10977t1) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key").m8555G(C1598d1.m8465a0().mo13726b()).m8553D(m44441k(c10977t1.m43243c())).build());
    }

    /* JADX INFO: renamed from: k */
    public static EnumC1622p0 m44441k(C10977t1.a aVar) throws GeneralSecurityException {
        if (C10977t1.a.f40589b.equals(aVar)) {
            return EnumC1622p0.TINK;
        }
        if (C10977t1.a.f40590c.equals(aVar)) {
            return EnumC1622p0.CRUNCHY;
        }
        if (C10977t1.a.f40591d.equals(aVar)) {
            return EnumC1622p0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + aVar);
    }

    /* JADX INFO: renamed from: l */
    public static C10977t1.a m44442l(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f41769a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C10977t1.a.f40589b;
        }
        if (i10 == 2 || i10 == 3) {
            return C10977t1.a.f40590c;
        }
        if (i10 == 4) {
            return C10977t1.a.f40591d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }
}
