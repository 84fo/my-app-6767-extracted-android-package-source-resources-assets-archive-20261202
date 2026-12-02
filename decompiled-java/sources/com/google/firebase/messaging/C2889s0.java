package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.withpersona.sdk2.inquiry.network.core.HttpStatusCode;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: renamed from: com.google.firebase.messaging.s0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2889s0 {

    /* JADX INFO: renamed from: e */
    public static C2889s0 f11387e;

    /* JADX INFO: renamed from: a */
    public String f11388a = null;

    /* JADX INFO: renamed from: b */
    public Boolean f11389b = null;

    /* JADX INFO: renamed from: c */
    public Boolean f11390c = null;

    /* JADX INFO: renamed from: d */
    public final Queue<Intent> f11391d = new ArrayDeque();

    /* JADX INFO: renamed from: b */
    public static synchronized C2889s0 m15008b() {
        try {
            if (f11387e == null) {
                f11387e = new C2889s0();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11387e;
    }

    /* JADX INFO: renamed from: a */
    public final int m15009a(Context context, Intent intent) {
        ComponentName componentNameStartService;
        String strM15013f = m15013f(context, intent);
        if (strM15013f != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Restricting intent to a specific service: " + strM15013f);
            }
            intent.setClassName(context.getPackageName(), strM15013f);
        }
        try {
            if (m15012e(context)) {
                componentNameStartService = C2854d1.m14881g(context, intent);
            } else {
                componentNameStartService = context.startService(intent);
                Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");
            }
            if (componentNameStartService != null) {
                return -1;
            }
            Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
            return HttpStatusCode.NOT_FOUND_404;
        } catch (IllegalStateException e10) {
            Log.e("FirebaseMessaging", "Failed to start service while in background: " + e10);
            return 402;
        } catch (SecurityException e11) {
            Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e11);
            return HttpStatusCode.UNAUTHORIZED_401;
        }
    }

    /* JADX INFO: renamed from: c */
    public Intent m15010c() {
        return this.f11391d.poll();
    }

    /* JADX INFO: renamed from: d */
    public boolean m15011d(Context context) {
        if (this.f11390c == null) {
            this.f11390c = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.f11389b.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f11390c.booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public boolean m15012e(Context context) {
        if (this.f11389b == null) {
            this.f11389b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.f11389b.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return this.f11389b.booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public final synchronized String m15013f(Context context, Intent intent) {
        ServiceInfo serviceInfo;
        String str;
        try {
            String str2 = this.f11388a;
            if (str2 != null) {
                return str2;
            }
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveInfoResolveService != null && (serviceInfo = resolveInfoResolveService.serviceInfo) != null) {
                if (context.getPackageName().equals(serviceInfo.packageName) && (str = serviceInfo.name) != null) {
                    if (str.startsWith(".")) {
                        this.f11388a = context.getPackageName() + serviceInfo.name;
                    } else {
                        this.f11388a = serviceInfo.name;
                    }
                    return this.f11388a;
                }
                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                return null;
            }
            Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public int m15014g(Context context, Intent intent) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Starting service");
        }
        this.f11391d.offer(intent);
        Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
        intent2.setPackage(context.getPackageName());
        return m15009a(context, intent2);
    }
}
