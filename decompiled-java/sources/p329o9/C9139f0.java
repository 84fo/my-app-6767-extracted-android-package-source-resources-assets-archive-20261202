package p329o9;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.util.Locale;
import p193i9.C6459b;
import p242k9.C7052i;
import p242k9.C7058l;
import p467u2.C11583f;
import p501v9.C12003i;
import p519w1.C12405j;
import p555x9.C12811c;

/* JADX INFO: renamed from: o9.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9139f0 {

    /* JADX INFO: renamed from: a */
    public static final C12405j f34845a = new C12405j();

    /* JADX INFO: renamed from: b */
    public static Locale f34846b;

    /* JADX INFO: renamed from: a */
    public static String m37422a(Context context) {
        String packageName = context.getPackageName();
        try {
            return C12811c.m49091a(context).m49087d(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static String m37423b(Context context, int i10) {
        Resources resources = context.getResources();
        if (i10 == 1) {
            return resources.getString(C6459b.f25054d);
        }
        if (i10 != 2) {
            return i10 != 3 ? resources.getString(R.string.ok) : resources.getString(C6459b.f25051a);
        }
        return resources.getString(C6459b.f25060j);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static String m37424c(Context context, int i10) {
        Resources resources = context.getResources();
        String strM37422a = m37422a(context);
        if (i10 == 1) {
            return resources.getString(C6459b.f25055e, strM37422a);
        }
        if (i10 == 2) {
            return C12003i.m46544d(context) ? resources.getString(C6459b.f25064n) : resources.getString(C6459b.f25061k, strM37422a);
        }
        if (i10 == 3) {
            return resources.getString(C6459b.f25052b, strM37422a);
        }
        if (i10 == 5) {
            return m37428g(context, "common_google_play_services_invalid_account_text", strM37422a);
        }
        if (i10 == 7) {
            return m37428g(context, "common_google_play_services_network_error_text", strM37422a);
        }
        if (i10 == 9) {
            return resources.getString(C6459b.f25059i, strM37422a);
        }
        if (i10 == 20) {
            return m37428g(context, "common_google_play_services_restricted_profile_text", strM37422a);
        }
        switch (i10) {
            case 16:
                return m37428g(context, "common_google_play_services_api_unavailable_text", strM37422a);
            case 17:
                return m37428g(context, "common_google_play_services_sign_in_failed_text", strM37422a);
            case MlKitException.UNSUPPORTED /* 18 */:
                return resources.getString(C6459b.f25063m, strM37422a);
            default:
                return resources.getString(C7058l.f27762a, strM37422a);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static String m37425d(Context context, int i10) {
        return (i10 == 6 || i10 == 19) ? m37428g(context, "common_google_play_services_resolution_required_text", m37422a(context)) : m37424c(context, i10);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public static String m37426e(Context context, int i10) {
        String strM37429h = i10 == 6 ? m37429h(context, "common_google_play_services_resolution_required_title") : m37427f(context, i10);
        return strM37429h == null ? context.getResources().getString(C6459b.f25058h) : strM37429h;
    }

    /* JADX INFO: renamed from: f */
    public static String m37427f(Context context, int i10) {
        Resources resources = context.getResources();
        switch (i10) {
            case 1:
                return resources.getString(C6459b.f25056f);
            case 2:
                return resources.getString(C6459b.f25062l);
            case 3:
                return resources.getString(C6459b.f25053c);
            case 4:
            case 6:
            case MlKitException.UNSUPPORTED /* 18 */:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m37429h(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m37429h(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i10);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m37429h(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m37429h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m37428g(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strM37429h = m37429h(context, str);
        if (strM37429h == null) {
            strM37429h = resources.getString(C7058l.f27762a);
        }
        return String.format(resources.getConfiguration().locale, strM37429h, str2);
    }

    /* JADX INFO: renamed from: h */
    public static String m37429h(Context context, String str) {
        C12405j c12405j = f34845a;
        synchronized (c12405j) {
            try {
                Locale localeM44993c = C11583f.m44982a(context.getResources().getConfiguration()).m44993c(0);
                if (!localeM44993c.equals(f34846b)) {
                    c12405j.clear();
                    f34846b = localeM44993c;
                }
                String str2 = (String) c12405j.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources resourcesM29567d = C7052i.m29567d(context);
                if (resourcesM29567d == null) {
                    return null;
                }
                int identifier = resourcesM29567d.getIdentifier(str, InquiryField.StringField.TYPE, "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                String string = resourcesM29567d.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    c12405j.put(str, string);
                    return string;
                }
                Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
