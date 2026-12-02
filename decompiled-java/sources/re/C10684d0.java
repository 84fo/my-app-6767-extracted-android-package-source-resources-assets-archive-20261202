package re;

import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: re.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10684d0 {

    /* JADX INFO: renamed from: a */
    public static final C10684d0 f39700a = new C10684d0();

    /* JADX INFO: renamed from: a */
    public static C10684d0 m42101a() {
        return f39700a;
    }

    /* JADX INFO: renamed from: b */
    public static C10684d0 m42102b(C10684d0 c10684d0) throws GeneralSecurityException {
        if (c10684d0 != null) {
            return c10684d0;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
