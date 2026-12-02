package re;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: re.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10688f0 {
    /* JADX INFO: renamed from: a */
    public static C10701p m42104a(String str) throws GeneralSecurityException {
        try {
            return C10701p.m42152u(C10696k.m42122m(str));
        } catch (IOException unused) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }
}
