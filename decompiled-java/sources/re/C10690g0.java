package re;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: re.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10690g0 {
    /* JADX INFO: renamed from: a */
    public static C10701p m42105a(byte[] bArr, C10684d0 c10684d0) throws GeneralSecurityException {
        if (c10684d0 == null) {
            throw new NullPointerException("SecretKeyAccess cannot be null");
        }
        try {
            return C10683d.m42099a(C10679b.m42088b(bArr));
        } catch (IOException unused) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m42106b(C10701p c10701p, C10684d0 c10684d0) throws GeneralSecurityException {
        if (c10684d0 == null) {
            throw new NullPointerException("SecretKeyAccess cannot be null");
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C10683d.m42100b(c10701p, C10681c.m42095c(byteArrayOutputStream));
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new GeneralSecurityException("Serialize keyset failed");
        }
    }
}
