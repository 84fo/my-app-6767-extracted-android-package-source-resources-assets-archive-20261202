package p353p0;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: renamed from: p0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C9824f {

    /* JADX INFO: renamed from: p0.f$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Context m39278a(Context context, String str) {
            return context.createAttributionContext(str);
        }

        /* JADX INFO: renamed from: b */
        public static String m39279b(Context context) {
            return context.getAttributionTag();
        }
    }

    /* JADX INFO: renamed from: p0.f$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Context m39280a(Context context, int i10) {
            return context.createDeviceContext(i10);
        }

        /* JADX INFO: renamed from: b */
        public static int m39281b(Context context) {
            return context.getDeviceId();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Context m39276a(Context context) {
        int iM39281b;
        Context applicationContext = context.getApplicationContext();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34 && (iM39281b = b.m39281b(context)) != b.m39281b(applicationContext)) {
            applicationContext = b.m39280a(applicationContext, iM39281b);
        }
        if (i10 >= 30) {
            String strM39279b = a.m39279b(context);
            if (!Objects.equals(strM39279b, a.m39279b(applicationContext))) {
                return a.m39278a(applicationContext, strM39279b);
            }
        }
        return applicationContext;
    }

    /* JADX INFO: renamed from: b */
    public static Application m39277b(Context context) {
        for (Context contextM39276a = m39276a(context); contextM39276a instanceof ContextWrapper; contextM39276a = ((ContextWrapper) contextM39276a).getBaseContext()) {
            if (contextM39276a instanceof Application) {
                return (Application) contextM39276a;
            }
        }
        return null;
    }
}
