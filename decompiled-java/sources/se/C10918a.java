package se;

import cf.C1624q0;
import java.security.GeneralSecurityException;
import p620ze.C13839p;
import ve.C12097a;

/* JADX INFO: renamed from: se.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10918a {

    /* JADX INFO: renamed from: a */
    public static final String f40431a = m43084b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");

    /* JADX INFO: renamed from: b */
    public static final String f40432b = m43084b("type.googleapis.com/google.crypto.tink.AesGcmKey");

    /* JADX INFO: renamed from: c */
    public static final String f40433c = m43084b("type.googleapis.com/google.crypto.tink.AesGcmSivKey");

    /* JADX INFO: renamed from: d */
    public static final String f40434d = m43084b("type.googleapis.com/google.crypto.tink.AesEaxKey");

    /* JADX INFO: renamed from: e */
    public static final String f40435e = m43084b("type.googleapis.com/google.crypto.tink.KmsAeadKey");

    /* JADX INFO: renamed from: f */
    public static final String f40436f = m43084b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");

    /* JADX INFO: renamed from: g */
    public static final String f40437g = m43084b("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");

    /* JADX INFO: renamed from: h */
    public static final String f40438h = m43084b("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");

    /* JADX INFO: renamed from: i */
    @Deprecated
    public static final C1624q0 f40439i;

    /* JADX INFO: renamed from: j */
    @Deprecated
    public static final C1624q0 f40440j;

    /* JADX INFO: renamed from: k */
    @Deprecated
    public static final C1624q0 f40441k;

    static {
        C1624q0 c1624q0M8733a0 = C1624q0.m8733a0();
        f40439i = c1624q0M8733a0;
        f40440j = c1624q0M8733a0;
        f40441k = c1624q0M8733a0;
        try {
            m43083a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m43083a() throws GeneralSecurityException {
        m43085c();
    }

    /* JADX INFO: renamed from: b */
    public static String m43084b(String str) {
        return str;
    }

    /* JADX INFO: renamed from: c */
    public static void m43085c() throws GeneralSecurityException {
        C10930e.m43097d();
        C13839p.m52415c();
        C10945j.m43126d(true);
        C10975t.m43237e(true);
        if (C12097a.m46650a()) {
            return;
        }
        C10960o.m43186e(true);
        C10986y.m43277e(true);
        C10928d0.m43096f(true);
        C10940h0.m43117f(true);
        C10952l0.m43171f(true);
        C10974s1.m43232f(true);
        C10959n1.m43181d(true);
    }
}
