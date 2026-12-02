package gb;

import android.app.Activity;
import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Objects;
import p555x9.C12811c;

/* JADX INFO: renamed from: gb.l */
/* JADX INFO: loaded from: classes.dex */
public final class C5825l {

    /* JADX INFO: renamed from: c */
    public static final C5825l f22889c = new C5825l();

    /* JADX INFO: renamed from: a */
    public boolean f22890a;

    /* JADX INFO: renamed from: b */
    public boolean f22891b;

    /* JADX INFO: renamed from: a */
    public final boolean m26035a(Activity activity) {
        Bundle bundle;
        Bundle bundle2;
        if (this.f22891b) {
            return this.f22890a;
        }
        ActivityInfo activityInfo = null;
        try {
            ApplicationInfo applicationInfoM49086c = C12811c.m49091a(activity).m49086c(activity.getPackageName(), Barcode.FORMAT_ITF);
            bundle = applicationInfoM49086c == null ? null : applicationInfoM49086c.metaData;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        boolean zEquals = false;
        if (bundle != null && bundle.getString("com.epicgames.unreal.GameActivity.EngineVersion", BuildConfig.FLAVOR).startsWith("5.")) {
            try {
                activityInfo = activity.getPackageManager().getActivityInfo(new ComponentName(activity, "com.epicgames.unreal.GameActivity"), Barcode.FORMAT_ITF);
            } catch (PackageManager.NameNotFoundException unused2) {
            }
            if (activityInfo != null && (bundle2 = activityInfo.metaData) != null) {
                zEquals = Objects.equals(bundle2.getString("android.app.lib_name", BuildConfig.FLAVOR), "Unreal");
            }
        }
        this.f22890a = zEquals;
        this.f22891b = true;
        return zEquals;
    }
}
