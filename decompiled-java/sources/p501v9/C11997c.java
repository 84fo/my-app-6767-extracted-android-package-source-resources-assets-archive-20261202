package p501v9;

import android.util.Base64;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: v9.c */
/* JADX INFO: loaded from: classes.dex */
public final class C11997c {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static byte[] m46530a(@NonNull String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 11);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static String m46531b(@NonNull byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 11);
    }
}
