package p329o9;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.mlkit.vision.barcode.common.Barcode;
import p555x9.C12811c;

/* JADX INFO: renamed from: o9.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9125a1 {

    /* JADX INFO: renamed from: a */
    public static final Object f34819a = new Object();

    /* JADX INFO: renamed from: b */
    public static boolean f34820b;

    /* JADX INFO: renamed from: c */
    public static String f34821c;

    /* JADX INFO: renamed from: d */
    public static int f34822d;

    /* JADX INFO: renamed from: a */
    public static int m37396a(Context context) {
        m37397b(context);
        return f34822d;
    }

    /* JADX INFO: renamed from: b */
    public static void m37397b(Context context) {
        synchronized (f34819a) {
            try {
                if (f34820b) {
                    return;
                }
                f34820b = true;
                try {
                    Bundle bundle = C12811c.m49091a(context).m49086c(context.getPackageName(), Barcode.FORMAT_ITF).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f34821c = bundle.getString("com.google.app.id");
                    f34822d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
