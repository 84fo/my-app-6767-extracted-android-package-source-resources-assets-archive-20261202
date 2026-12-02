package la;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.util.Pair;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import gb.AbstractC5838o1;
import gb.AbstractC5850s1;
import gb.C5823k1;
import java.util.List;
import p555x9.C12811c;

/* JADX INFO: renamed from: la.s */
/* JADX INFO: loaded from: classes.dex */
public final class C7524s {
    /* JADX WARN: Code duplicated, block: B:55:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0057 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static C7522q m31249a(Context context, Class cls) {
        Bundle bundle;
        Long lValueOf;
        ActivityInfo activityInfo;
        Bundle bundle2;
        try {
            ApplicationInfo applicationInfoM49086c = C12811c.m49091a(context).m49086c(context.getPackageName(), Barcode.FORMAT_ITF);
            bundle = applicationInfoM49086c == null ? null : applicationInfoM49086c.metaData;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        String string = BuildConfig.FLAVOR;
        if (bundle == null) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(Long.parseLong(bundle.getString("com.google.android.gms.games.APP_ID", BuildConfig.FLAVOR)));
            } catch (NumberFormatException unused2) {
                lValueOf = null;
            }
        }
        if (lValueOf == null) {
            return null;
        }
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(context.getPackageName()), 795136);
        AbstractC5850s1 abstractC5850s1 = AbstractC5838o1.f22904b;
        C5823k1 c5823k1 = new C5823k1();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            ActivityInfo activityInfo2 = resolveInfo.activityInfo;
            if (activityInfo2 != null) {
                int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(activityInfo2.packageName, activityInfo2.name));
                if (componentEnabledSetting == 0) {
                    if (activityInfo2.enabled) {
                        if (resolveInfo.activityInfo.exported) {
                            c5823k1.m26032d(resolveInfo);
                        }
                    }
                } else if (componentEnabledSetting == 1) {
                    if (resolveInfo.activityInfo.exported) {
                        c5823k1.m26032d(resolveInfo);
                    }
                }
            }
        }
        AbstractC5838o1 abstractC5838o1M26033e = c5823k1.m26033e();
        int size = abstractC5838o1M26033e.size();
        int iMin = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            ActivityInfo activityInfo3 = ((ResolveInfo) abstractC5838o1M26033e.get(i10)).activityInfo;
            if (activityInfo3 != null) {
                try {
                    activityInfo = context.getPackageManager().getActivityInfo(new ComponentName(activityInfo3.packageName, activityInfo3.name), 795264);
                } catch (PackageManager.NameNotFoundException unused3) {
                    activityInfo = null;
                }
                if (activityInfo != null && (bundle2 = activityInfo.metaData) != null) {
                    iMin = Integer.min(iMin, bundle2.getInt("com.google.android.gms.games.APP_SHORTCUTS_MAX_NUMBER", Integer.MAX_VALUE));
                    string = bundle2.getString("com.google.android.gms.games.APP_SHORTCUTS_TARGET_ACTIVITY", string);
                }
            }
        }
        Pair pair = new Pair(Integer.valueOf(iMin), string);
        return new C7522q(lValueOf.longValue(), context.getPackageName(), ((Integer) pair.first).intValue(), new ComponentName(context, (Class<?>) cls), ((String) pair.second).trim());
    }
}
