package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import bg.C1234g;
import com.appsflyer.sdk_base.referrer.Payload;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.concurrent.ExecutionException;
import p173hf.C6187e;
import p174hg.C6195a;
import p174hg.C6196b;
import p247kf.InterfaceC7162a;
import p457tb.C11296m;
import p615z7.AbstractC13746d;
import p615z7.AbstractC13748f;
import p615z7.C13745c;
import p615z7.InterfaceC13749g;
import p615z7.InterfaceC13751i;

/* JADX INFO: renamed from: com.google.firebase.messaging.f0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2859f0 {
    /* JADX INFO: renamed from: A */
    public static void m14887A(String str, Bundle bundle) {
        try {
            C6187e.m26815l();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String strM14895d = m14895d(bundle);
            if (strM14895d != null) {
                bundle2.putString("_nmid", strM14895d);
            }
            String strM14896e = m14896e(bundle);
            if (strM14896e != null) {
                bundle2.putString("_nmn", strM14896e);
            }
            String strM14900i = m14900i(bundle);
            if (!TextUtils.isEmpty(strM14900i)) {
                bundle2.putString("label", strM14900i);
            }
            String strM14898g = m14898g(bundle);
            if (!TextUtils.isEmpty(strM14898g)) {
                bundle2.putString("message_channel", strM14898g);
            }
            String strM14909r = m14909r(bundle);
            if (strM14909r != null) {
                bundle2.putString("_nt", strM14909r);
            }
            String strM14903l = m14903l(bundle);
            if (strM14903l != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(strM14903l));
                } catch (NumberFormatException e10) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e10);
                }
            }
            String strM14911t = m14911t(bundle);
            if (strM14911t != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(strM14911t));
                } catch (NumberFormatException e11) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e11);
                }
            }
            String strM14905n = m14905n(bundle);
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", strM14905n);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            InterfaceC7162a interfaceC7162a = (InterfaceC7162a) C6187e.m26815l().m26822i(InterfaceC7162a.class);
            if (interfaceC7162a != null) {
                interfaceC7162a.mo29930a("fcm", str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m14888B(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (!"1".equals(bundle.getString("google.c.a.tc"))) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
                return;
            }
            return;
        }
        InterfaceC7162a interfaceC7162a = (InterfaceC7162a) C6187e.m26815l().m26822i(InterfaceC7162a.class);
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
        }
        if (interfaceC7162a == null) {
            Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
            return;
        }
        String string = bundle.getString("google.c.a.c_id");
        interfaceC7162a.mo29931b("fcm", "_ln", string);
        Bundle bundle2 = new Bundle();
        bundle2.putString(Payload.SOURCE, "Firebase");
        bundle2.putString("medium", "notification");
        bundle2.putString("campaign", string);
        interfaceC7162a.mo29930a("fcm", "_cmp", bundle2);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m14889C(Intent intent) {
        if (intent == null || m14912u(intent)) {
            return false;
        }
        return m14892a();
    }

    /* JADX INFO: renamed from: D */
    public static boolean m14890D(Intent intent) {
        if (intent == null || m14912u(intent)) {
            return false;
        }
        return m14891E(intent.getExtras());
    }

    /* JADX INFO: renamed from: E */
    public static boolean m14891E(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14892a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            C6187e.m26815l();
            Context contextM26823j = C6187e.m26815l().m26823j();
            SharedPreferences sharedPreferences = contextM26823j.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = contextM26823j.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextM26823j.getPackageName(), Barcode.FORMAT_ITF)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C6195a m14893b(C6195a.b bVar, Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }
        C6195a.a aVarM26870j = C6195a.m26845p().m26874n(m14910s(extras)).m26865e(bVar).m26866f(m14897f(extras)).m26869i(m14906o()).m26872l(C6195a.d.ANDROID).m26868h(m14904m(extras)).m26870j(m14902k(extras));
        String strM14899h = m14899h(extras);
        if (strM14899h != null) {
            aVarM26870j.m26867g(strM14899h);
        }
        String strM14909r = m14909r(extras);
        if (strM14909r != null) {
            aVarM26870j.m26873m(strM14909r);
        }
        String strM14894c = m14894c(extras);
        if (strM14894c != null) {
            aVarM26870j.m26863c(strM14894c);
        }
        String strM14900i = m14900i(extras);
        if (strM14900i != null) {
            aVarM26870j.m26862b(strM14900i);
        }
        String strM14896e = m14896e(extras);
        if (strM14896e != null) {
            aVarM26870j.m26864d(strM14896e);
        }
        long jM14908q = m14908q(extras);
        if (jM14908q > 0) {
            aVarM26870j.m26871k(jM14908q);
        }
        return aVarM26870j.m26861a();
    }

    /* JADX INFO: renamed from: c */
    public static String m14894c(Bundle bundle) {
        return bundle.getString("collapse_key");
    }

    /* JADX INFO: renamed from: d */
    public static String m14895d(Bundle bundle) {
        return bundle.getString("google.c.a.c_id");
    }

    /* JADX INFO: renamed from: e */
    public static String m14896e(Bundle bundle) {
        return bundle.getString("google.c.a.c_l");
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public static String m14897f(Bundle bundle) {
        String string = bundle.getString("google.to");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            return (String) C11296m.m44267a(C1234g.m6679q(C6187e.m26815l()).getId());
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m14898g(Bundle bundle) {
        return bundle.getString("google.c.a.m_c");
    }

    /* JADX INFO: renamed from: h */
    public static String m14899h(Bundle bundle) {
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    /* JADX INFO: renamed from: i */
    public static String m14900i(Bundle bundle) {
        return bundle.getString("google.c.a.m_l");
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public static int m14901j(String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    /* JADX INFO: renamed from: k */
    public static int m14902k(Bundle bundle) {
        int iM14907p = m14907p(bundle);
        if (iM14907p == 2) {
            return 5;
        }
        return iM14907p == 1 ? 10 : 0;
    }

    /* JADX INFO: renamed from: l */
    public static String m14903l(Bundle bundle) {
        return bundle.getString("google.c.a.ts");
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public static C6195a.c m14904m(Bundle bundle) {
        return (bundle == null || !C2865h0.m14933t(bundle)) ? C6195a.c.DATA_MESSAGE : C6195a.c.DISPLAY_NOTIFICATION;
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public static String m14905n(Bundle bundle) {
        return (bundle == null || !C2865h0.m14933t(bundle)) ? "data" : "display";
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public static String m14906o() {
        return C6187e.m26815l().m26823j().getPackageName();
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public static int m14907p(Bundle bundle) {
        String string = bundle.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(bundle.getString("google.priority_reduced"))) {
                return 2;
            }
            string = bundle.getString("google.priority");
        }
        return m14901j(string);
    }

    /* JADX INFO: renamed from: q */
    public static long m14908q(Bundle bundle) {
        if (bundle.containsKey("google.c.sender.id")) {
            try {
                return Long.parseLong(bundle.getString("google.c.sender.id"));
            } catch (NumberFormatException e10) {
                Log.w("FirebaseMessaging", "error parsing project number", e10);
            }
        }
        C6187e c6187eM26815l = C6187e.m26815l();
        String strM26841d = c6187eM26815l.m26825n().m26841d();
        if (strM26841d != null) {
            try {
                return Long.parseLong(strM26841d);
            } catch (NumberFormatException e11) {
                Log.w("FirebaseMessaging", "error parsing sender ID", e11);
            }
        }
        String strM26840c = c6187eM26815l.m26825n().m26840c();
        if (strM26840c.startsWith("1:")) {
            String[] strArrSplit = strM26840c.split(":");
            if (strArrSplit.length < 2) {
                return 0L;
            }
            String str = strArrSplit[1];
            if (str.isEmpty()) {
                return 0L;
            }
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e12) {
                Log.w("FirebaseMessaging", "error parsing app ID", e12);
            }
        } else {
            try {
                return Long.parseLong(strM26840c);
            } catch (NumberFormatException e13) {
                Log.w("FirebaseMessaging", "error parsing app ID", e13);
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: r */
    public static String m14909r(Bundle bundle) {
        String string = bundle.getString("from");
        if (string == null || !string.startsWith("/topics/")) {
            return null;
        }
        return string;
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public static int m14910s(Bundle bundle) {
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
            return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m14911t(Bundle bundle) {
        if (bundle.containsKey("google.c.a.udt")) {
            return bundle.getString("google.c.a.udt");
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m14912u(Intent intent) {
        return "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction());
    }

    /* JADX INFO: renamed from: v */
    public static void m14913v(Intent intent) {
        m14887A("_nd", intent.getExtras());
    }

    /* JADX INFO: renamed from: w */
    public static void m14914w(Intent intent) {
        m14887A("_nf", intent.getExtras());
    }

    /* JADX INFO: renamed from: x */
    public static void m14915x(Bundle bundle) {
        m14888B(bundle);
        m14887A("_no", bundle);
    }

    /* JADX INFO: renamed from: y */
    public static void m14916y(Intent intent) {
        if (m14890D(intent)) {
            m14887A("_nr", intent.getExtras());
        }
        if (m14889C(intent)) {
            m14917z(C6195a.b.MESSAGE_DELIVERED, intent, FirebaseMessaging.m14780s());
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m14917z(C6195a.b bVar, Intent intent, InterfaceC13751i interfaceC13751i) {
        if (interfaceC13751i == null) {
            Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
            return;
        }
        C6195a c6195aM14893b = m14893b(bVar, intent);
        if (c6195aM14893b == null) {
            return;
        }
        try {
            interfaceC13751i.mo8222a("FCM_CLIENT_EVENT_LOGGING", C6196b.class, C13745c.m52282b("proto"), new InterfaceC13749g() { // from class: com.google.firebase.messaging.e0
                @Override // p615z7.InterfaceC13749g
                public final Object apply(Object obj) {
                    return ((C6196b) obj).m26880c();
                }
            }).mo8225a(AbstractC13746d.m52285f(C6196b.m26878b().m26882b(c6195aM14893b).m26881a(), AbstractC13748f.m52287b(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
        } catch (RuntimeException e10) {
            Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e10);
        }
    }
}
