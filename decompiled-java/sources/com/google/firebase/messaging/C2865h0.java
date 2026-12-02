package com.google.firebase.messaging;

import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.util.Arrays;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.google.firebase.messaging.h0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2865h0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final Bundle f11351a;

    public C2865h0(@NonNull Bundle bundle) {
        if (bundle == null) {
            throw new NullPointerException("data");
        }
        this.f11351a = new Bundle(bundle);
    }

    /* JADX INFO: renamed from: d */
    public static int m14931d(String str) {
        int color = Color.parseColor(str);
        if (color != -16777216) {
            return color;
        }
        throw new IllegalArgumentException("Transparent color is invalid");
    }

    /* JADX INFO: renamed from: s */
    public static boolean m14932s(String str) {
        return str.startsWith("google.c.a.") || str.equals("from");
    }

    /* JADX INFO: renamed from: t */
    public static boolean m14933t(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString(m14935v("gcm.n.e")));
    }

    /* JADX INFO: renamed from: u */
    public static boolean m14934u(String str) {
        return str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.");
    }

    /* JADX INFO: renamed from: v */
    public static String m14935v(String str) {
        return !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
    }

    /* JADX INFO: renamed from: z */
    public static String m14936z(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m14937a(String str) {
        String strM14951p = m14951p(str);
        return "1".equals(strM14951p) || Boolean.parseBoolean(strM14951p);
    }

    /* JADX INFO: renamed from: b */
    public Integer m14938b(String str) {
        String strM14951p = m14951p(str);
        if (TextUtils.isEmpty(strM14951p)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strM14951p));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m14936z(str) + "(" + strM14951p + ") into an int");
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public JSONArray m14939c(String str) {
        String strM14951p = m14951p(str);
        if (TextUtils.isEmpty(strM14951p)) {
            return null;
        }
        try {
            return new JSONArray(strM14951p);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + m14936z(str) + ": " + strM14951p + ", falling back to default");
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public int[] m14940e() {
        JSONArray jSONArrayM14939c = m14939c("gcm.n.light_settings");
        if (jSONArrayM14939c == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayM14939c.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            iArr[0] = m14931d(jSONArrayM14939c.optString(0));
            iArr[1] = jSONArrayM14939c.optInt(1);
            iArr[2] = jSONArrayM14939c.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e10) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM14939c + ". " + e10.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayM14939c + ". Skipping setting LightSettings");
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public Uri m14941f() {
        String strM14951p = m14951p("gcm.n.link_android");
        if (TextUtils.isEmpty(strM14951p)) {
            strM14951p = m14951p("gcm.n.link");
        }
        if (TextUtils.isEmpty(strM14951p)) {
            return null;
        }
        return Uri.parse(strM14951p);
    }

    /* JADX INFO: renamed from: g */
    public Object[] m14942g(String str) {
        JSONArray jSONArrayM14939c = m14939c(str + "_loc_args");
        if (jSONArrayM14939c == null) {
            return null;
        }
        int length = jSONArrayM14939c.length();
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = jSONArrayM14939c.optString(i10);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: h */
    public String m14943h(String str) {
        return m14951p(str + "_loc_key");
    }

    /* JADX INFO: renamed from: i */
    public String m14944i(Resources resources, String str, String str2) {
        String strM14943h = m14943h(str2);
        if (TextUtils.isEmpty(strM14943h)) {
            return null;
        }
        int identifier = resources.getIdentifier(strM14943h, InquiryField.StringField.TYPE, str);
        if (identifier == 0) {
            Log.w("NotificationParams", m14936z(str2 + "_loc_key") + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        Object[] objArrM14942g = m14942g(str2);
        if (objArrM14942g == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrM14942g);
        } catch (MissingFormatArgumentException e10) {
            Log.w("NotificationParams", "Missing format argument for " + m14936z(str2) + ": " + Arrays.toString(objArrM14942g) + " Default value will be used.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public Long m14945j(String str) {
        String strM14951p = m14951p(str);
        if (TextUtils.isEmpty(strM14951p)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strM14951p));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + m14936z(str) + "(" + strM14951p + ") into a long");
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public String m14946k() {
        return m14951p("gcm.n.android_channel_id");
    }

    /* JADX INFO: renamed from: l */
    public Integer m14947l() {
        Integer numM14938b = m14938b("gcm.n.notification_count");
        if (numM14938b == null) {
            return null;
        }
        if (numM14938b.intValue() >= 0) {
            return numM14938b;
        }
        Log.w("FirebaseMessaging", "notificationCount is invalid: " + numM14938b + ". Skipping setting notificationCount.");
        return null;
    }

    /* JADX INFO: renamed from: m */
    public Integer m14948m() {
        Integer numM14938b = m14938b("gcm.n.notification_priority");
        if (numM14938b == null) {
            return null;
        }
        if (numM14938b.intValue() >= -2 && numM14938b.intValue() <= 2) {
            return numM14938b;
        }
        Log.w("FirebaseMessaging", "notificationPriority is invalid " + numM14938b + ". Skipping setting notificationPriority.");
        return null;
    }

    /* JADX INFO: renamed from: n */
    public String m14949n(Resources resources, String str, String str2) {
        String strM14951p = m14951p(str2);
        return !TextUtils.isEmpty(strM14951p) ? strM14951p : m14944i(resources, str, str2);
    }

    /* JADX INFO: renamed from: o */
    public String m14950o() {
        String strM14951p = m14951p("gcm.n.sound2");
        return TextUtils.isEmpty(strM14951p) ? m14951p("gcm.n.sound") : strM14951p;
    }

    /* JADX INFO: renamed from: p */
    public String m14951p(String str) {
        return this.f11351a.getString(m14954w(str));
    }

    /* JADX INFO: renamed from: q */
    public long[] m14952q() {
        JSONArray jSONArrayM14939c = m14939c("gcm.n.vibrate_timings");
        if (jSONArrayM14939c == null) {
            return null;
        }
        try {
            if (jSONArrayM14939c.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayM14939c.length();
            long[] jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                jArr[i10] = jSONArrayM14939c.optLong(i10);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayM14939c + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    public Integer m14953r() {
        Integer numM14938b = m14938b("gcm.n.visibility");
        if (numM14938b == null) {
            return null;
        }
        if (numM14938b.intValue() >= -1 && numM14938b.intValue() <= 1) {
            return numM14938b;
        }
        Log.w("NotificationParams", "visibility is invalid: " + numM14938b + ". Skipping setting visibility.");
        return null;
    }

    /* JADX INFO: renamed from: w */
    public final String m14954w(String str) {
        if (!this.f11351a.containsKey(str) && str.startsWith("gcm.n.")) {
            String strM14935v = m14935v(str);
            if (this.f11351a.containsKey(strM14935v)) {
                return strM14935v;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: x */
    public Bundle m14955x() {
        Bundle bundle = new Bundle(this.f11351a);
        for (String str : this.f11351a.keySet()) {
            if (!m14932s(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: y */
    public Bundle m14956y() {
        Bundle bundle = new Bundle(this.f11351a);
        for (String str : this.f11351a.keySet()) {
            if (m14934u(str)) {
                bundle.remove(str);
            }
        }
        return bundle;
    }
}
