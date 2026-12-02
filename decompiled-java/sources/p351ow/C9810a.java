package p351ow;

import android.content.Context;

/* JADX INFO: renamed from: ow.a */
/* JADX INFO: loaded from: classes2.dex */
public class C9810a {

    /* JADX INFO: renamed from: a */
    public static Context f36924a;

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static Context m39210a() {
        return f36924a;
    }

    /* JADX INFO: renamed from: b */
    public static void m39211b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Application context cannot be null for ContextUtils.initialize.");
        }
        f36924a = context;
    }
}
