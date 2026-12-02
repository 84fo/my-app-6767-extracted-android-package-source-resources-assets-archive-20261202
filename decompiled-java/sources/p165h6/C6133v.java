package p165h6;

import android.content.ComponentName;
import android.content.Context;
import p583y5.AbstractC13134w;

/* JADX INFO: renamed from: h6.v */
/* JADX INFO: loaded from: classes.dex */
public class C6133v {

    /* JADX INFO: renamed from: a */
    public static final String f23475a = AbstractC13134w.m50185i("PackageManagerHelper");

    /* JADX INFO: renamed from: a */
    public static int m26698a(Context context, String str) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, str));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m26699b(int i10, boolean z10) {
        if (i10 == 0) {
            return z10;
        }
        return i10 == 1;
    }

    /* JADX INFO: renamed from: c */
    public static void m26700c(Context context, Class<?> cls, boolean z10) {
        try {
            if (z10 == m26699b(m26698a(context, cls.getName()), false)) {
                AbstractC13134w.m50183e().mo50186a(f23475a, "Skipping component enablement for " + cls.getName());
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z10 ? 1 : 2, 1);
            AbstractC13134w abstractC13134wM50183e = AbstractC13134w.m50183e();
            String str = f23475a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(" ");
            sb2.append(z10 ? "enabled" : "disabled");
            abstractC13134wM50183e.mo50186a(str, sb2.toString());
        } catch (Exception e10) {
            AbstractC13134w abstractC13134wM50183e2 = AbstractC13134w.m50183e();
            String str2 = f23475a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            sb3.append(z10 ? "enabled" : "disabled");
            abstractC13134wM50183e2.mo50187b(str2, sb3.toString(), e10);
        }
    }
}
