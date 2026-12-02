package p075df;

import cf.C1624q0;
import java.security.GeneralSecurityException;
import ve.C12097a;

/* JADX INFO: renamed from: df.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3836z0 {

    /* JADX INFO: renamed from: a */
    public static final String f16070a = m19551b("type.googleapis.com/google.crypto.tink.EcdsaPublicKey");

    /* JADX INFO: renamed from: b */
    public static final String f16071b = m19551b("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");

    /* JADX INFO: renamed from: c */
    public static final String f16072c = m19551b("type.googleapis.com/google.crypto.tink.Ed25519PublicKey");

    /* JADX INFO: renamed from: d */
    public static final String f16073d = m19551b("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");

    /* JADX INFO: renamed from: e */
    public static final String f16074e = m19551b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");

    /* JADX INFO: renamed from: f */
    public static final String f16075f = m19551b("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");

    /* JADX INFO: renamed from: g */
    public static final String f16076g = m19551b("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");

    /* JADX INFO: renamed from: h */
    public static final String f16077h = m19551b("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");

    /* JADX INFO: renamed from: i */
    @Deprecated
    public static final C1624q0 f16078i = C1624q0.m8733a0();

    /* JADX INFO: renamed from: j */
    @Deprecated
    public static final C1624q0 f16079j = C1624q0.m8733a0();

    /* JADX INFO: renamed from: k */
    @Deprecated
    public static final C1624q0 f16080k = C1624q0.m8733a0();

    static {
        try {
            m19550a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m19550a() throws GeneralSecurityException {
        m19552c();
    }

    /* JADX INFO: renamed from: b */
    public static String m19551b(String str) {
        return str;
    }

    /* JADX INFO: renamed from: c */
    public static void m19552c() throws GeneralSecurityException {
        C3798g0.m19441d();
        C3802i0.m19450d();
        C3797g.m19440e(true);
        C3816p0.m19504e(true);
        C3832x0.m19548e(true);
        if (C12097a.m46650a()) {
            return;
        }
        C3811n.m19494d(true);
    }
}
