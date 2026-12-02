package p620ze;

import cf.C1624q0;
import java.security.GeneralSecurityException;
import ve.C12097a;

/* JADX INFO: renamed from: ze.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C13839p {

    /* JADX INFO: renamed from: a */
    public static final String f50303a = m52414b("type.googleapis.com/google.crypto.tink.HmacKey");

    /* JADX INFO: renamed from: b */
    @Deprecated
    public static final C1624q0 f50304b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public static final C1624q0 f50305c;

    /* JADX INFO: renamed from: d */
    @Deprecated
    public static final C1624q0 f50306d;

    static {
        C1624q0 c1624q0M8733a0 = C1624q0.m8733a0();
        f50304b = c1624q0M8733a0;
        f50305c = c1624q0M8733a0;
        f50306d = c1624q0M8733a0;
        try {
            m52413a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m52413a() throws GeneralSecurityException {
        m52415c();
    }

    /* JADX INFO: renamed from: b */
    public static String m52414b(String str) {
        return str;
    }

    /* JADX INFO: renamed from: c */
    public static void m52415c() throws GeneralSecurityException {
        C13843t.m52416d();
        C13831h.m52385d();
        C13837n.m52400e(true);
        if (C12097a.m46650a()) {
            return;
        }
        C13828e.m52374h(true);
    }
}
