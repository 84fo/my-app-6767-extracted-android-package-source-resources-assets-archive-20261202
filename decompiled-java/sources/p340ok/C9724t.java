package p340ok;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;
import sk.C10998a;

/* JADX INFO: renamed from: ok.t */
/* JADX INFO: loaded from: classes2.dex */
public class C9724t {
    /* JADX INFO: renamed from: a */
    public static boolean m38970a(Context context, Intent intent) {
        List<ResolveInfo> listM38974e = m38974e(context, intent);
        return listM38974e != null && listM38974e.size() > 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38971b(Context context) {
        return C10998a.m43315a(context);
    }

    /* JADX INFO: renamed from: c */
    public static String m38972c(Context context, Intent intent) {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
        if (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) {
            return null;
        }
        return activityInfo.packageName;
    }

    /* JADX INFO: renamed from: d */
    public static long m38973d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            return -1L;
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<ResolveInfo> m38974e(Context context, Intent intent) {
        return context.getPackageManager().queryIntentActivities(intent, 65536);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m38975f() {
        return m38977h() || m38979j();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m38976g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m38977h() {
        return true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m38978i() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m38979j() {
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m38980k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m38981l() {
        return false;
    }
}
