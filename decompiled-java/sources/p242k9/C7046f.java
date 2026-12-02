package p242k9;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import p235k2.C6962q;
import p501v9.C12003i;
import p555x9.C12811c;

/* JADX INFO: renamed from: k9.f */
/* JADX INFO: loaded from: classes.dex */
public class C7046f {

    /* JADX INFO: renamed from: a */
    public static final int f27733a = C7054j.f27750a;

    /* JADX INFO: renamed from: b */
    public static final C7046f f27734b = new C7046f();

    @NonNull
    /* JADX INFO: renamed from: f */
    public static C7046f m29562f() {
        return f27734b;
    }

    /* JADX INFO: renamed from: a */
    public int m29563a(@NonNull Context context) {
        return C7054j.m29569b(context);
    }

    /* JADX INFO: renamed from: b */
    public Intent mo29537b(Context context, int i10, String str) {
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && C12003i.m46544d(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("gcore_");
        sb2.append(f27733a);
        sb2.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        sb2.append("-");
        if (context != null) {
            sb2.append(context.getPackageName());
        }
        sb2.append("-");
        if (context != null) {
            try {
                sb2.append(C12811c.m49091a(context).m49088e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb2.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    /* JADX INFO: renamed from: c */
    public PendingIntent mo29538c(@NonNull Context context, int i10, int i11) {
        return m29564d(context, i10, i11, null);
    }

    /* JADX INFO: renamed from: d */
    public PendingIntent m29564d(@NonNull Context context, int i10, int i11, String str) {
        Intent intentMo29537b = mo29537b(context, i10, str);
        if (intentMo29537b == null) {
            return null;
        }
        return C6962q.m29339b(context, i11, intentMo29537b, 134217728, false);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public String mo29539e(int i10) {
        return C7054j.m29570c(i10);
    }

    /* JADX INFO: renamed from: g */
    public int mo29540g(@NonNull Context context) {
        return mo29541h(context, f27733a);
    }

    /* JADX INFO: renamed from: h */
    public int mo29541h(@NonNull Context context, int i10) {
        int iM29573f = C7054j.m29573f(context, i10);
        if (C7054j.m29574g(context, iM29573f)) {
            return 18;
        }
        return iM29573f;
    }

    /* JADX INFO: renamed from: i */
    public boolean m29565i(@NonNull Context context, @NonNull String str) {
        return C7054j.m29578k(context, str);
    }

    /* JADX INFO: renamed from: j */
    public boolean mo29542j(int i10) {
        return C7054j.m29576i(i10);
    }

    /* JADX INFO: renamed from: k */
    public void m29566k(@NonNull Context context, int i10) throws C7048g, C7050h {
        C7054j.m29568a(context, i10);
    }
}
