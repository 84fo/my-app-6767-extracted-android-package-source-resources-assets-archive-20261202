package re;

import cf.C1588a0;
import cf.C1602f0;
import cf.C1610j0;
import cf.C1612k0;
import cf.EnumC1604g0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import p131ff.C5192d;
import p272lg.AbstractC7554l;
import p272lg.C7551i;
import p272lg.C7557o;
import p272lg.C7558p;
import ye.C13219k;

/* JADX INFO: renamed from: re.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C10696k implements InterfaceC10703r {

    /* JADX INFO: renamed from: c */
    public static final Charset f39704c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final InputStream f39705a;

    /* JADX INFO: renamed from: b */
    public boolean f39706b = false;

    public C10696k(InputStream inputStream) {
        this.f39705a = inputStream;
    }

    /* JADX INFO: renamed from: c */
    public static int m42115c(AbstractC7554l abstractC7554l) throws IOException {
        if (!abstractC7554l.m31353t()) {
            throw new IOException("invalid key id: not a JSON primitive");
        }
        if (!abstractC7554l.m31349h().m31373C()) {
            throw new IOException("invalid key id: not a JSON number");
        }
        try {
            long jM50554a = C13219k.m50554a(abstractC7554l.m31349h().mo31341j());
            if (jM50554a > 4294967295L || jM50554a < -2147483648L) {
                throw new IOException("invalid key id");
            }
            return (int) jM50554a;
        } catch (NumberFormatException e10) {
            throw new IOException(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static C1602f0.c m42116d(String str) {
        str.getClass();
        switch (str) {
            case "REMOTE":
                return C1602f0.c.REMOTE;
            case "SYMMETRIC":
                return C1602f0.c.SYMMETRIC;
            case "ASYMMETRIC_PRIVATE":
                return C1602f0.c.ASYMMETRIC_PRIVATE;
            case "ASYMMETRIC_PUBLIC":
                return C1602f0.c.ASYMMETRIC_PUBLIC;
            default:
                throw new C7558p("unknown key material type: " + str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static EnumC1622p0 m42117e(String str) {
        str.getClass();
        switch (str) {
            case "LEGACY":
                return EnumC1622p0.LEGACY;
            case "RAW":
                return EnumC1622p0.RAW;
            case "TINK":
                return EnumC1622p0.TINK;
            case "CRUNCHY":
                return EnumC1622p0.CRUNCHY;
            default:
                throw new C7558p("unknown output prefix type: " + str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static EnumC1604g0 m42118f(String str) {
        str.getClass();
        switch (str) {
            case "ENABLED":
                return EnumC1604g0.ENABLED;
            case "DESTROYED":
                return EnumC1604g0.DESTROYED;
            case "DISABLED":
                return EnumC1604g0.DISABLED;
            default:
                throw new C7558p("unknown status: " + str);
        }
    }

    /* JADX INFO: renamed from: i */
    public static C1612k0.c m42119i(C7557o c7557o) {
        return C1612k0.c.m8637e0().m8644G(m42118f(c7557o.m31359E("status").mo31342l())).m8642D(m42115c(c7557o.m31359E("keyId"))).m8643F(m42117e(c7557o.m31359E("outputPrefixType").mo31342l())).m8645H(c7557o.m31359E("typeUrl").mo31342l()).build();
    }

    /* JADX INFO: renamed from: k */
    public static C1612k0 m42120k(C7557o c7557o) {
        C1612k0.b bVarM8626e0 = C1612k0.m8626e0();
        if (c7557o.m31362H("primaryKeyId")) {
            bVarM8626e0.m8631F(m42115c(c7557o.m31359E("primaryKeyId")));
        }
        if (c7557o.m31362H("keyInfo")) {
            C7551i c7551iM31360F = c7557o.m31360F("keyInfo");
            for (int i10 = 0; i10 < c7551iM31360F.size(); i10++) {
                bVarM8626e0.m8630D(m42119i(c7551iM31360F.m31333A(i10).m31348g()));
            }
        }
        return bVarM8626e0.build();
    }

    /* JADX INFO: renamed from: l */
    public static void m42121l(C7557o c7557o) {
        if (!c7557o.m31362H("encryptedKeyset")) {
            throw new C7558p("invalid encrypted keyset");
        }
    }

    /* JADX INFO: renamed from: m */
    public static C10696k m42122m(String str) {
        return new C10696k(new ByteArrayInputStream(str.getBytes(f39704c)));
    }

    @Override // re.InterfaceC10703r
    /* JADX INFO: renamed from: a */
    public C1588a0 mo42089a() throws IOException {
        try {
            try {
                C1588a0 c1588a0M42123b = m42123b(C13219k.m50556c(new String(C10694i0.m42111c(this.f39705a), f39704c)).m31348g());
                InputStream inputStream = this.f39705a;
                if (inputStream != null) {
                    inputStream.close();
                }
                return c1588a0M42123b;
            } catch (Throwable th2) {
                InputStream inputStream2 = this.f39705a;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th2;
            }
        } catch (IllegalStateException | C7558p e10) {
            throw new IOException(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C1588a0 m42123b(C7557o c7557o) {
        m42121l(c7557o);
        byte[] bArrM24145e = this.f39706b ? C5192d.m24145e(c7557o.m31359E("encryptedKeyset").mo31342l()) : C5192d.m24141a(c7557o.m31359E("encryptedKeyset").mo31342l());
        return c7557o.m31362H("keysetInfo") ? C1588a0.m8370f0().m8377F(AbstractC2785h.m13912e(bArrM24145e)).m8378G(m42120k(c7557o.m31361G("keysetInfo"))).build() : C1588a0.m8370f0().m8377F(AbstractC2785h.m13912e(bArrM24145e)).build();
    }

    /* JADX INFO: renamed from: g */
    public final C1602f0 m42124g(C7557o c7557o) {
        if (c7557o.m31362H("typeUrl") && c7557o.m31362H("value") && c7557o.m31362H("keyMaterialType")) {
            return C1602f0.m8507h0().m8515F(c7557o.m31359E("typeUrl").mo31342l()).m8516G(AbstractC2785h.m13912e(this.f39706b ? C5192d.m24145e(c7557o.m31359E("value").mo31342l()) : C5192d.m24141a(c7557o.m31359E("value").mo31342l()))).m8514D(m42116d(c7557o.m31359E("keyMaterialType").mo31342l())).build();
        }
        throw new C7558p("invalid keyData");
    }

    /* JADX INFO: renamed from: h */
    public final C1610j0.c m42125h(C7557o c7557o) {
        if (!c7557o.m31362H("keyData") || !c7557o.m31362H("status") || !c7557o.m31362H("keyId") || !c7557o.m31362H("outputPrefixType")) {
            throw new C7558p("invalid key");
        }
        AbstractC7554l abstractC7554lM31359E = c7557o.m31359E("keyData");
        if (abstractC7554lM31359E.m31352q()) {
            return C1610j0.c.m8601j0().m8615J(m42118f(c7557o.m31359E("status").mo31342l())).m8613G(m42115c(c7557o.m31359E("keyId"))).m8614H(m42117e(c7557o.m31359E("outputPrefixType").mo31342l())).m8612F(m42124g(abstractC7554lM31359E.m31348g())).build();
        }
        throw new C7558p("invalid key: keyData must be an object");
    }

    /* JADX INFO: renamed from: j */
    public final C1610j0 m42126j(C7557o c7557o) {
        if (!c7557o.m31362H("key")) {
            throw new C7558p("invalid keyset: no key");
        }
        AbstractC7554l abstractC7554lM31359E = c7557o.m31359E("key");
        if (!abstractC7554lM31359E.m31350m()) {
            throw new C7558p("invalid keyset: key must be an array");
        }
        C7551i c7551iM31347f = abstractC7554lM31359E.m31347f();
        if (c7551iM31347f.size() == 0) {
            throw new C7558p("invalid keyset: key is empty");
        }
        C1610j0.b bVarM8584i0 = C1610j0.m8584i0();
        if (c7557o.m31362H("primaryKeyId")) {
            bVarM8584i0.m8595F(m42115c(c7557o.m31359E("primaryKeyId")));
        }
        for (int i10 = 0; i10 < c7551iM31347f.size(); i10++) {
            bVarM8584i0.m8594D(m42125h(c7551iM31347f.m31333A(i10).m31348g()));
        }
        return bVarM8584i0.build();
    }

    @Override // re.InterfaceC10703r
    public C1610j0 read() throws IOException {
        try {
            try {
                C1610j0 c1610j0M42126j = m42126j(C13219k.m50556c(new String(C10694i0.m42111c(this.f39705a), f39704c)).m31348g());
                InputStream inputStream = this.f39705a;
                if (inputStream != null) {
                    inputStream.close();
                }
                return c1610j0M42126j;
            } catch (Throwable th2) {
                InputStream inputStream2 = this.f39705a;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th2;
            }
        } catch (IllegalStateException | C7558p e10) {
            throw new IOException(e10);
        }
    }
}
