package p555x9;

import android.content.Context;
import androidx.annotation.NonNull;
import p501v9.C12007m;

/* JADX INFO: renamed from: x9.a */
/* JADX INFO: loaded from: classes.dex */
public class C12809a {

    /* JADX INFO: renamed from: a */
    public static Context f47041a;

    /* JADX INFO: renamed from: b */
    public static Boolean f47042b;

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m49083a(@NonNull Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f47041a;
        if (context2 != null && (bool = f47042b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f47042b = null;
        if (C12007m.m46560g()) {
            f47042b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f47042b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f47042b = Boolean.FALSE;
            }
        }
        f47041a = applicationContext;
        return f47042b.booleanValue();
    }
}
