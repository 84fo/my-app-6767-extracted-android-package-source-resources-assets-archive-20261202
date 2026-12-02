package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.firebase.messaging.b1 */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC2848b1 implements Runnable {

    /* JADX INFO: renamed from: f */
    public static final Object f11310f = new Object();

    /* JADX INFO: renamed from: g */
    public static Boolean f11311g;

    /* JADX INFO: renamed from: h */
    public static Boolean f11312h;

    /* JADX INFO: renamed from: a */
    public final Context f11313a;

    /* JADX INFO: renamed from: b */
    public final C2862g0 f11314b;

    /* JADX INFO: renamed from: c */
    public final PowerManager.WakeLock f11315c;

    /* JADX INFO: renamed from: d */
    public final C2845a1 f11316d;

    /* JADX INFO: renamed from: e */
    public final long f11317e;

    /* JADX INFO: renamed from: com.google.firebase.messaging.b1$a */
    public class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public RunnableC2848b1 f11318a;

        public a(RunnableC2848b1 runnableC2848b1) {
            this.f11318a = runnableC2848b1;
        }

        /* JADX INFO: renamed from: a */
        public void m14850a() {
            if (RunnableC2848b1.m14848j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            RunnableC2848b1.this.f11313a.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            try {
                RunnableC2848b1 runnableC2848b1 = this.f11318a;
                if (runnableC2848b1 == null) {
                    return;
                }
                if (runnableC2848b1.m14849i()) {
                    if (RunnableC2848b1.m14848j()) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.f11318a.f11316d.m14816k(this.f11318a, 0L);
                    context.unregisterReceiver(this);
                    this.f11318a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public RunnableC2848b1(C2845a1 c2845a1, Context context, C2862g0 c2862g0, long j10) {
        this.f11316d = c2845a1;
        this.f11313a = context;
        this.f11317e = j10;
        this.f11314b = c2862g0;
        this.f11315c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    /* JADX INFO: renamed from: e */
    public static String m14844e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    /* JADX INFO: renamed from: f */
    public static boolean m14845f(Context context) {
        boolean zBooleanValue;
        synchronized (f11310f) {
            try {
                Boolean bool = f11312h;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m14846g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f11312h = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m14846g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z10 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z10 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", m14844e(str));
        }
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m14847h(Context context) {
        boolean zBooleanValue;
        synchronized (f11310f) {
            try {
                Boolean bool = f11311g;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? m14846g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f11311g = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m14848j() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    /* JADX INFO: renamed from: i */
    public final synchronized boolean m14849i() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f11313a.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th2) {
            throw th2;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public void run() {
        if (m14847h(this.f11313a)) {
            this.f11315c.acquire(C2852d.f11327a);
        }
        try {
            try {
                try {
                    this.f11316d.m14817l(true);
                    if (!this.f11314b.m14927g()) {
                        this.f11316d.m14817l(false);
                        if (m14847h(this.f11313a)) {
                            try {
                                this.f11315c.release();
                                return;
                            } catch (RuntimeException unused) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (!m14845f(this.f11313a) || m14849i()) {
                        if (this.f11316d.m14820o()) {
                            this.f11316d.m14817l(false);
                        } else {
                            this.f11316d.m14821p(this.f11317e);
                        }
                        if (m14847h(this.f11313a)) {
                            this.f11315c.release();
                            return;
                        }
                        return;
                    }
                    new a(this).m14850a();
                    if (m14847h(this.f11313a)) {
                        try {
                            this.f11315c.release();
                        } catch (RuntimeException unused2) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                } catch (Throwable th2) {
                    if (m14847h(this.f11313a)) {
                        try {
                            this.f11315c.release();
                        } catch (RuntimeException unused3) {
                            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                        }
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e10.getMessage());
                this.f11316d.m14817l(false);
                if (m14847h(this.f11313a)) {
                    this.f11315c.release();
                }
            }
        } catch (RuntimeException unused4) {
            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        }
    }
}
