package p331ob;

import android.content.Context;
import android.content.res.Resources;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import p242k9.C7058l;

/* JADX INFO: renamed from: ob.d7 */
/* JADX INFO: loaded from: classes.dex */
public final class C9262d7 {
    /* JADX INFO: renamed from: a */
    public static String m37701a(Context context) {
        try {
            return context.getResources().getResourcePackageName(C7058l.f27762a);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m37702b(String str, Resources resources, String str2) {
        int identifier = resources.getIdentifier("google_app_id", InquiryField.StringField.TYPE, str2);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Boolean m37703c(String str, Resources resources, String str2) {
        int identifier = resources.getIdentifier("google_analytics_force_disable_updates", "bool", str2);
        if (identifier == 0) {
            return null;
        }
        try {
            return Boolean.valueOf(resources.getBoolean(identifier));
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }
}
