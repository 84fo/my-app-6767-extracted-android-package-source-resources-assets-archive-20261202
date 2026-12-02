package p501v9;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import p242k9.C7056k;
import p555x9.C12811c;

/* JADX INFO: renamed from: v9.p */
/* JADX INFO: loaded from: classes.dex */
public final class C12010p {
    /* JADX INFO: renamed from: a */
    public static boolean m46568a(@NonNull Context context, int i10) {
        if (!m46569b(context, i10, "com.google.android.gms")) {
            return false;
        }
        try {
            return C7056k.m29579a(context).m29582b(context.getPackageManager().getPackageInfo("com.google.android.gms", 64));
        } catch (PackageManager.NameNotFoundException unused) {
            if (!Log.isLoggable("UidVerifier", 3)) {
                return false;
            }
            Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m46569b(@NonNull Context context, int i10, @NonNull String str) {
        return C12811c.m49091a(context).m49090g(i10, str);
    }
}
