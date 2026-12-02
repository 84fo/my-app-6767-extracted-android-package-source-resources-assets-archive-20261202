package p340ok;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import com.roblox.client.startup.ActivitySplash;
import com.roblox.client.startup.StartedForEnum;
import java.util.List;

/* JADX INFO: renamed from: ok.w */
/* JADX INFO: loaded from: classes2.dex */
public class C9727w {
    /* JADX INFO: renamed from: a */
    public static String m38985a(Context context) {
        return m38986b(context) ? "foreground" : "background";
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38986b(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return false;
        }
        boolean z10 = false;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100) {
                for (String str : runningAppProcessInfo.pkgList) {
                    if (str.equals(context.getPackageName())) {
                        z10 = true;
                        break;
                    }
                }
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public static void m38987c(Context context) {
        C9721q.m38948h("ProcessUtils", "restartSelf, context = " + context);
        Intent intentM15910o2 = ActivitySplash.m15910o2(context, StartedForEnum.APP_RESTART);
        intentM15910o2.setFlags(268468224);
        context.startActivity(intentM15910o2);
        Runtime.getRuntime().exit(0);
    }
}
