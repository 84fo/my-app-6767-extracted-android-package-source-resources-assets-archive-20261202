package com.google.firebase.messaging;

import android.R;
import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.util.concurrent.atomic.AtomicInteger;
import p235k2.C6956k;
import p261l2.C7418b;

/* JADX INFO: renamed from: com.google.firebase.messaging.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C2849c {

    /* JADX INFO: renamed from: a */
    public static final AtomicInteger f11320a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX INFO: renamed from: com.google.firebase.messaging.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final C6956k.f f11321a;

        /* JADX INFO: renamed from: b */
        public final String f11322b;

        /* JADX INFO: renamed from: c */
        public final int f11323c;

        public a(C6956k.f fVar, String str, int i10) {
            this.f11321a = fVar;
            this.f11322b = str;
            this.f11323c = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static PendingIntent m14851a(Context context, C2865h0 c2865h0, String str, PackageManager packageManager) {
        Intent intentM14856f = m14856f(str, c2865h0, packageManager);
        if (intentM14856f == null) {
            return null;
        }
        intentM14856f.addFlags(67108864);
        intentM14856f.putExtras(c2865h0.m14956y());
        if (m14867q(c2865h0)) {
            intentM14856f.putExtra("gcm.n.analytics_data", c2865h0.m14955x());
        }
        return PendingIntent.getActivity(context, m14857g(), intentM14856f, m14862l(1073741824));
    }

    /* JADX INFO: renamed from: b */
    public static PendingIntent m14852b(Context context, Context context2, C2865h0 c2865h0) {
        if (m14867q(c2865h0)) {
            return m14853c(context, context2, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(c2865h0.m14955x()));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static PendingIntent m14853c(Context context, Context context2, Intent intent) {
        return PendingIntent.getBroadcast(context, m14857g(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra("wrapped_intent", intent), m14862l(1073741824));
    }

    /* JADX INFO: renamed from: d */
    public static a m14854d(Context context, Context context2, C2865h0 c2865h0, String str, Bundle bundle) {
        String packageName = context2.getPackageName();
        Resources resources = context2.getResources();
        PackageManager packageManager = context2.getPackageManager();
        C6956k.f fVar = new C6956k.f(context2, str);
        String strM14949n = c2865h0.m14949n(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strM14949n)) {
            fVar.m29209n(strM14949n);
        }
        String strM14949n2 = c2865h0.m14949n(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strM14949n2)) {
            fVar.m29208m(strM14949n2);
            fVar.m29191E(new C6956k.d().m29184h(strM14949n2));
        }
        fVar.m29189C(m14863m(packageManager, resources, packageName, c2865h0.m14951p("gcm.n.icon"), bundle));
        Uri uriM14864n = m14864n(packageName, c2865h0, resources);
        if (uriM14864n != null) {
            fVar.m29190D(uriM14864n);
        }
        fVar.m29207l(m14851a(context, c2865h0, packageName, packageManager));
        PendingIntent pendingIntentM14852b = m14852b(context, context2, c2865h0);
        if (pendingIntentM14852b != null) {
            fVar.m29211p(pendingIntentM14852b);
        }
        Integer numM14858h = m14858h(context2, c2865h0.m14951p("gcm.n.color"), bundle);
        if (numM14858h != null) {
            fVar.m29205j(numM14858h.intValue());
        }
        fVar.m29202g(!c2865h0.m14937a("gcm.n.sticky"));
        fVar.m29218w(c2865h0.m14937a("gcm.n.local_only"));
        String strM14951p = c2865h0.m14951p("gcm.n.ticker");
        if (strM14951p != null) {
            fVar.m29192F(strM14951p);
        }
        Integer numM14948m = c2865h0.m14948m();
        if (numM14948m != null) {
            fVar.m29187A(numM14948m.intValue());
        }
        Integer numM14953r = c2865h0.m14953r();
        if (numM14953r != null) {
            fVar.m29195I(numM14953r.intValue());
        }
        Integer numM14947l = c2865h0.m14947l();
        if (numM14947l != null) {
            fVar.m29219x(numM14947l.intValue());
        }
        Long lM14945j = c2865h0.m14945j("gcm.n.event_time");
        if (lM14945j != null) {
            fVar.m29188B(true);
            fVar.m29196J(lM14945j.longValue());
        }
        long[] jArrM14952q = c2865h0.m14952q();
        if (jArrM14952q != null) {
            fVar.m29194H(jArrM14952q);
        }
        int[] iArrM14940e = c2865h0.m14940e();
        if (iArrM14940e != null) {
            fVar.m29217v(iArrM14940e[0], iArrM14940e[1], iArrM14940e[2]);
        }
        fVar.m29210o(m14859i(c2865h0));
        return new a(fVar, m14865o(c2865h0), 0);
    }

    /* JADX INFO: renamed from: e */
    public static a m14855e(Context context, C2865h0 c2865h0) {
        Bundle bundleM14860j = m14860j(context.getPackageManager(), context.getPackageName());
        return m14854d(context, context, c2865h0, m14861k(context, c2865h0.m14946k(), bundleM14860j), bundleM14860j);
    }

    /* JADX INFO: renamed from: f */
    public static Intent m14856f(String str, C2865h0 c2865h0, PackageManager packageManager) {
        String strM14951p = c2865h0.m14951p("gcm.n.click_action");
        if (!TextUtils.isEmpty(strM14951p)) {
            Intent intent = new Intent(strM14951p);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        Uri uriM14941f = c2865h0.m14941f();
        if (uriM14941f != null) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setPackage(str);
            intent2.setData(uriM14941f);
            return intent2;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            Log.w("FirebaseMessaging", "No activity found to launch app");
        }
        return launchIntentForPackage;
    }

    /* JADX INFO: renamed from: g */
    public static int m14857g() {
        return f11320a.incrementAndGet();
    }

    /* JADX INFO: renamed from: h */
    public static Integer m14858h(Context context, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                Log.w("FirebaseMessaging", "Color is invalid: " + str + ". Notification will use default color.");
            }
        }
        int i10 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i10 == 0) {
            return null;
        }
        try {
            return Integer.valueOf(C7418b.m30983c(context, i10));
        } catch (Resources.NotFoundException unused2) {
            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: i */
    public static int m14859i(C2865h0 c2865h0) {
        boolean zM14937a = c2865h0.m14937a("gcm.n.default_sound");
        ?? r10 = zM14937a;
        if (c2865h0.m14937a("gcm.n.default_vibrate_timings")) {
            r10 = (zM14937a ? 1 : 0) | 2;
        }
        return c2865h0.m14937a("gcm.n.default_light_settings") ? r10 | 4 : r10;
    }

    /* JADX INFO: renamed from: j */
    public static Bundle m14860j(PackageManager packageManager, String str) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, Barcode.FORMAT_ITF);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                return bundle;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e10);
        }
        return Bundle.EMPTY;
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: k */
    public static String m14861k(Context context, String str, Bundle bundle) {
        String string;
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(str)) {
                if (notificationManager.getNotificationChannel(str) != null) {
                    return str;
                }
                Log.w("FirebaseMessaging", "Notification Channel requested (" + str + ") has not been created by the app. Manifest configuration, or default, value will be used.");
            }
            String string2 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (TextUtils.isEmpty(string2)) {
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
            } else {
                if (notificationManager.getNotificationChannel(string2) != null) {
                    return string2;
                }
                Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
            }
            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", InquiryField.StringField.TYPE, context.getPackageName());
                if (identifier == 0) {
                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                    string = "Misc";
                } else {
                    string = context.getString(identifier);
                }
                notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m14862l(int i10) {
        return i10 | 67108864;
    }

    /* JADX INFO: renamed from: m */
    public static int m14863m(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && m14866p(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && m14866p(resources, identifier2)) {
                return identifier2;
            }
            Log.w("FirebaseMessaging", "Icon resource " + str2 + " not found. Notification will use default icon.");
        }
        int i10 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i10 == 0 || !m14866p(resources, i10)) {
            try {
                i10 = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e10) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e10);
            }
        }
        return (i10 == 0 || !m14866p(resources, i10)) ? R.drawable.sym_def_app_icon : i10;
    }

    /* JADX INFO: renamed from: n */
    public static Uri m14864n(String str, C2865h0 c2865h0, Resources resources) {
        String strM14950o = c2865h0.m14950o();
        if (TextUtils.isEmpty(strM14950o)) {
            return null;
        }
        if ("default".equals(strM14950o) || resources.getIdentifier(strM14950o, "raw", str) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        return Uri.parse("android.resource://" + str + "/raw/" + strM14950o);
    }

    /* JADX INFO: renamed from: o */
    public static String m14865o(C2865h0 c2865h0) {
        String strM14951p = c2865h0.m14951p("gcm.n.tag");
        if (!TextUtils.isEmpty(strM14951p)) {
            return strM14951p;
        }
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: p */
    public static boolean m14866p(Resources resources, int i10) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(resources.getDrawable(i10, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i10);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i10 + ", treating it as an invalid icon");
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    public static boolean m14867q(@NonNull C2865h0 c2865h0) {
        return c2865h0.m14937a("google.c.a.e");
    }
}
