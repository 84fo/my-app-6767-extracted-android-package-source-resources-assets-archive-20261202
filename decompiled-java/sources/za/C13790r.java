package za;

import android.util.Base64;
import java.security.SecureRandom;

/* JADX INFO: renamed from: za.r */
/* JADX INFO: loaded from: classes.dex */
public final class C13790r {

    /* JADX INFO: renamed from: a */
    public static final SecureRandom f50209a = new SecureRandom();

    /* JADX INFO: renamed from: a */
    public static String m52310a() {
        byte[] bArr = new byte[16];
        f50209a.nextBytes(bArr);
        return Base64.encodeToString(bArr, 11);
    }
}
