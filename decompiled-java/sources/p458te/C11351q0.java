package p458te;

import cf.C1589a1;
import cf.C1592b1;
import cf.C1602f0;
import cf.C1606h0;
import cf.C1642z0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.C2768b0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import java.util.Objects;
import re.AbstractC10697l;
import re.AbstractC10709x;
import re.C10684d0;
import se.C10950k1;
import se.C10962o1;
import ye.AbstractC13210f0;
import ye.AbstractC13212g0;
import ye.AbstractC13223m;
import ye.AbstractC13225n;
import ye.C13206d0;
import ye.C13222l0;
import ye.C13224m0;
import ye.C13236s0;
import ye.InterfaceC13230p0;

/* JADX INFO: renamed from: te.q0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11351q0 {

    /* JADX INFO: renamed from: a */
    public static final C5927a f41742a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC13212g0<C10962o1, C13224m0> f41743b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC13210f0<C13224m0> f41744c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC13225n<C10950k1, C13222l0> f41745d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC13223m<C13222l0> f41746e;

    /* JADX INFO: renamed from: te.q0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41747a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f41747a = iArr;
            try {
                iArr[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41747a[EnumC1622p0.RAW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        C5927a c5927aM50633h = C13236s0.m50633h("type.googleapis.com/google.crypto.tink.XAesGcmKey");
        f41742a = c5927aM50633h;
        f41743b = AbstractC13212g0.m50489a(new AbstractC13212g0.b() { // from class: te.m0
            @Override // ye.AbstractC13212g0.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo472a(AbstractC10709x abstractC10709x) {
                return C11351q0.m44407j((C10962o1) abstractC10709x);
            }
        }, C10962o1.class, C13224m0.class);
        f41744c = AbstractC13210f0.m50471a(new AbstractC13210f0.b() { // from class: te.n0
            @Override // ye.AbstractC13210f0.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10709x mo473a(InterfaceC13230p0 interfaceC13230p0) {
                return C11351q0.m44403f((C13224m0) interfaceC13230p0);
            }
        }, c5927aM50633h, C13224m0.class);
        f41745d = AbstractC13225n.m50583a(new AbstractC13225n.b() { // from class: te.o0
            @Override // ye.AbstractC13225n.b
            /* JADX INFO: renamed from: a */
            public final InterfaceC13230p0 mo474a(AbstractC10697l abstractC10697l, C10684d0 c10684d0) {
                return C11351q0.m44406i((C10950k1) abstractC10697l, c10684d0);
            }
        }, C10950k1.class, C13222l0.class);
        f41746e = AbstractC13223m.m50576a(new AbstractC13223m.b() { // from class: te.p0
            @Override // ye.AbstractC13223m.b
            /* JADX INFO: renamed from: a */
            public final AbstractC10697l mo475a(InterfaceC13230p0 interfaceC13230p0, C10684d0 c10684d0) {
                return C11351q0.m44402e((C13222l0) interfaceC13230p0, c10684d0);
            }
        }, c5927aM50633h, C13222l0.class);
    }

    /* JADX INFO: renamed from: e */
    public static C10950k1 m44402e(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        if (!c13222l0.m50574f().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
        }
        try {
            C1642z0 c1642z0M8985g0 = C1642z0.m8985g0(c13222l0.m50575g(), C2809p.m14392b());
            if (c1642z0M8985g0.m8989e0() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (c1642z0M8985g0.m8987c0().size() == 32) {
                return C10950k1.m43152b(C10962o1.m43188b(m44409l(c13222l0.m50573e()), c1642z0M8985g0.m8988d0().m8405c0()), C5929c.m26158a(c1642z0M8985g0.m8987c0().m13926v(), C10684d0.m42102b(c10684d0)), c13222l0.m50571c());
            }
            throw new GeneralSecurityException("Only 32 byte key size is accepted");
        } catch (C2768b0 unused) {
            throw new GeneralSecurityException("Parsing XAesGcmKey failed");
        }
    }

    /* JADX INFO: renamed from: f */
    public static C10962o1 m44403f(C13224m0 c13224m0) throws GeneralSecurityException {
        if (!c13224m0.m50582d().m8550f0().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: " + c13224m0.m50582d().m8550f0());
        }
        try {
            C1589a1 c1589a1M8382e0 = C1589a1.m8382e0(c13224m0.m50582d().m8551g0(), C2809p.m14392b());
            if (c1589a1M8382e0.m8385c0() == 0) {
                return C10962o1.m43188b(m44409l(c13224m0.m50582d().m8549e0()), c1589a1M8382e0.m8384b0().m8405c0());
            }
            throw new GeneralSecurityException("Only version 0 parameters are accepted");
        } catch (C2768b0 e10) {
            throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m44404g() {
        m44405h(C13206d0.m50412c());
    }

    /* JADX INFO: renamed from: h */
    public static void m44405h(C13206d0 c13206d0) {
        c13206d0.m50422m(f41743b);
        c13206d0.m50421l(f41744c);
        c13206d0.m50420k(f41745d);
        c13206d0.m50419j(f41746e);
    }

    /* JADX INFO: renamed from: i */
    public static C13222l0 m44406i(C10950k1 c10950k1, C10684d0 c10684d0) {
        return C13222l0.m50569b("type.googleapis.com/google.crypto.tink.XAesGcmKey", C1642z0.m8984f0().m8991D(AbstractC2785h.m13912e(c10950k1.m43154c().m26161d(C10684d0.m42102b(c10684d0)))).m8992F(C1592b1.m8404d0().m8407D(c10950k1.m43156f().m43189c()).build()).build().mo13726b(), C1602f0.c.SYMMETRIC, m44408k(c10950k1.m43156f().m43190d()), c10950k1.mo19409a());
    }

    /* JADX INFO: renamed from: j */
    public static C13224m0 m44407j(C10962o1 c10962o1) {
        return C13224m0.m50581c(C1606h0.m8544h0().m8554F("type.googleapis.com/google.crypto.tink.XAesGcmKey").m8555G(C1589a1.m8381d0().m8386D(C1592b1.m8404d0().m8407D(c10962o1.m43189c()).build()).build().mo13726b()).m8553D(m44408k(c10962o1.m43190d())).build());
    }

    /* JADX INFO: renamed from: k */
    public static EnumC1622p0 m44408k(C10962o1.a aVar) throws GeneralSecurityException {
        if (Objects.equals(aVar, C10962o1.a.f40544b)) {
            return EnumC1622p0.TINK;
        }
        if (Objects.equals(aVar, C10962o1.a.f40545c)) {
            return EnumC1622p0.RAW;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + aVar);
    }

    /* JADX INFO: renamed from: l */
    public static C10962o1.a m44409l(EnumC1622p0 enumC1622p0) throws GeneralSecurityException {
        int i10 = a.f41747a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return C10962o1.a.f40544b;
        }
        if (i10 == 2) {
            return C10962o1.a.f40545c;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + enumC1622p0.getNumber());
    }
}
