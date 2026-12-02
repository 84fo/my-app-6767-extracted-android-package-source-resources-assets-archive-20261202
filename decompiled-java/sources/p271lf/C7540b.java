package p271lf;

import android.os.Bundle;
import com.appsflyer.sdk_base.referrer.Payload;
import ke.AbstractC7148t;
import ke.AbstractC7154w;
import p331ob.C9612y8;

/* JADX INFO: renamed from: lf.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7540b {

    /* JADX INFO: renamed from: a */
    public static final AbstractC7154w f28782a = AbstractC7154w.m29904w("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* JADX INFO: renamed from: b */
    public static final AbstractC7148t f28783b = AbstractC7148t.m29847D("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* JADX INFO: renamed from: c */
    public static final AbstractC7148t f28784c = AbstractC7148t.m29846C("auto", Payload.TYPE_APP, "am");

    /* JADX INFO: renamed from: d */
    public static final AbstractC7148t f28785d = AbstractC7148t.m29845B("_r", "_dbg");

    /* JADX INFO: renamed from: e */
    public static final AbstractC7148t f28786e = new AbstractC7148t.a().m29865i(C9612y8.f36177a).m29865i(C9612y8.f36178b).m29867k();

    /* JADX INFO: renamed from: f */
    public static final AbstractC7148t f28787f = AbstractC7148t.m29845B("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* JADX INFO: renamed from: a */
    public static boolean m31271a(String str) {
        return !f28784c.contains(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static boolean m31272b(String str, Bundle bundle) {
        if (f28783b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        AbstractC7148t abstractC7148t = f28785d;
        int size = abstractC7148t.size();
        int i10 = 0;
        while (i10 < size) {
            boolean zContainsKey = bundle.containsKey((String) abstractC7148t.get(i10));
            i10++;
            if (zContainsKey) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static boolean m31273c(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (f28786e.contains(str2)) {
            return false;
        }
        AbstractC7148t abstractC7148t = f28787f;
        int size = abstractC7148t.size();
        int i10 = 0;
        while (i10 < size) {
            boolean zMatches = str2.matches((String) abstractC7148t.get(i10));
            i10++;
            if (zMatches) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static boolean m31274d(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!m31271a(str) || bundle == null) {
            return false;
        }
        AbstractC7148t abstractC7148t = f28785d;
        int size = abstractC7148t.size();
        int i10 = 0;
        while (i10 < size) {
            boolean zContainsKey = bundle.containsKey((String) abstractC7148t.get(i10));
            i10++;
            if (zContainsKey) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals("fiam")) {
                    bundle.putString("_cis", "fiam_integration");
                    return true;
                }
            } else if (str.equals("fdl")) {
                bundle.putString("_cis", "fdl_integration");
                return true;
            }
        } else if (str.equals("fcm")) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        return false;
    }
}
