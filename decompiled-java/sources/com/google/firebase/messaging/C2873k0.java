package com.google.firebase.messaging;

import android.annotation.TargetApi;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.concurrent.Executor;
import p093e3.ExecutorC4037n;
import p457tb.C11292k;
import p457tb.C11296m;
import p501v9.C12007m;

/* JADX INFO: renamed from: com.google.firebase.messaging.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2873k0 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14969a(Context context, boolean z10, C11292k c11292k) {
        try {
            if (!m14970b(context)) {
                Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context.getPackageName());
                return;
            }
            C2877m0.m14987e(context, true);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (z10) {
                notificationManager.setNotificationDelegate("com.google.android.gms");
            } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                notificationManager.setNotificationDelegate(null);
            }
        } finally {
            c11292k.m44266e(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14970b(Context context) {
        return Binder.getCallingUid() == context.getApplicationInfo().uid;
    }

    /* JADX INFO: renamed from: c */
    public static void m14971c(Context context) {
        if (C2877m0.m14985c(context)) {
            return;
        }
        m14973e(new ExecutorC4037n(), context, m14974f(context));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m14972d(Context context) {
        if (!C12007m.m46562i()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
            }
            return false;
        }
        if (!m14970b(context)) {
            Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
            return false;
        }
        if (!"com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
            return false;
        }
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        Log.d("FirebaseMessaging", "GMS core is set for proxying");
        return true;
    }

    @TargetApi(29)
    /* JADX INFO: renamed from: e */
    public static Task<Void> m14973e(Executor executor, final Context context, final boolean z10) {
        if (!C12007m.m46562i()) {
            return C11296m.m44272f(null);
        }
        final C11292k c11292k = new C11292k();
        executor.execute(new Runnable() { // from class: com.google.firebase.messaging.j0
            @Override // java.lang.Runnable
            public final void run() {
                C2873k0.m14969a(context, z10, c11292k);
            }
        });
        return c11292k.m44262a();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m14974f(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            Context applicationContext = context.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), Barcode.FORMAT_ITF)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }
}
