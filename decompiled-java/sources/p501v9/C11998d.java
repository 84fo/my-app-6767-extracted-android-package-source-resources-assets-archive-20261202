package p501v9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.mlkit.vision.barcode.common.Barcode;
import p555x9.C12811c;

/* JADX INFO: renamed from: v9.d */
/* JADX INFO: loaded from: classes.dex */
public class C11998d {
    /* JADX INFO: renamed from: a */
    public static int m46532a(@NonNull Context context, @NonNull String str) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        PackageInfo packageInfoM46533b = m46533b(context, str);
        if (packageInfoM46533b == null || (applicationInfo = packageInfoM46533b.applicationInfo) == null || (bundle = applicationInfo.metaData) == null) {
            return -1;
        }
        return bundle.getInt("com.google.android.gms.version", -1);
    }

    /* JADX INFO: renamed from: b */
    public static PackageInfo m46533b(@NonNull Context context, @NonNull String str) {
        try {
            return C12811c.m49091a(context).m49088e(str, Barcode.FORMAT_ITF);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
