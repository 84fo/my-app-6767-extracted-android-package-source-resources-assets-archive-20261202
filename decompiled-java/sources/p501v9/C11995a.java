package p501v9;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p555x9.C12811c;

/* JADX INFO: renamed from: v9.a */
/* JADX INFO: loaded from: classes.dex */
public class C11995a {

    /* JADX INFO: renamed from: a */
    public static final Object f44008a = new Object();

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static byte[] m46526a(@NonNull Context context, @NonNull String str) {
        MessageDigest messageDigestM46527b;
        PackageInfo packageInfoM49088e = C12811c.m49091a(context).m49088e(str, 64);
        Signature[] signatureArr = packageInfoM49088e.signatures;
        if (signatureArr == null || signatureArr.length != 1 || (messageDigestM46527b = m46527b("SHA1")) == null) {
            return null;
        }
        return messageDigestM46527b.digest(packageInfoM49088e.signatures[0].toByteArray());
    }

    /* JADX INFO: renamed from: b */
    public static MessageDigest m46527b(@NonNull String str) {
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                if (messageDigest != null) {
                    return messageDigest;
                }
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }
}
