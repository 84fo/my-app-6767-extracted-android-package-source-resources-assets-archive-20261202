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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p526w9.ThreadFactoryC12519b;

/* JADX INFO: renamed from: com.google.firebase.messaging.w0 */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC2897w0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final long f11411a;

    /* JADX INFO: renamed from: b */
    public final PowerManager.WakeLock f11412b;

    /* JADX INFO: renamed from: c */
    public final FirebaseMessaging f11413c;

    /* JADX INFO: renamed from: d */
    @SuppressLint({"ThreadPoolCreation"})
    public ExecutorService f11414d = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC12519b("firebase-iid-executor"));

    /* JADX INFO: renamed from: com.google.firebase.messaging.w0$a */
    public static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public RunnableC2897w0 f11415a;

        /* JADX INFO: renamed from: b */
        public Context f11416b;

        public a(RunnableC2897w0 runnableC2897w0) {
            this.f11415a = runnableC2897w0;
        }

        /* JADX INFO: renamed from: a */
        public void m15038a() {
            if (RunnableC2897w0.m15034c()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            RunnableC2897w0 runnableC2897w0 = this.f11415a;
            if (runnableC2897w0 != null) {
                Context contextM15035b = runnableC2897w0.m15035b();
                this.f11416b = contextM15035b;
                contextM15035b.registerReceiver(this, intentFilter);
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            RunnableC2897w0 runnableC2897w0 = this.f11415a;
            if (runnableC2897w0 != null && runnableC2897w0.m15036d()) {
                if (RunnableC2897w0.m15034c()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.f11415a.f11413c.m14786l(this.f11415a, 0L);
                Context context2 = this.f11416b;
                if (context2 != null) {
                    context2.unregisterReceiver(this);
                }
                this.f11415a = null;
            }
        }
    }

    @SuppressLint({"InvalidWakeLockTag"})
    public RunnableC2897w0(FirebaseMessaging firebaseMessaging, long j10) {
        this.f11413c = firebaseMessaging;
        this.f11411a = j10;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) m15035b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f11412b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m15034c() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    /* JADX INFO: renamed from: b */
    public Context m15035b() {
        return this.f11413c.m14787m();
    }

    /* JADX INFO: renamed from: d */
    public boolean m15036d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) m15035b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: e */
    public boolean m15037e() throws IOException {
        try {
            if (this.f11413c.m14785k() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e10) {
            if (!C2847b0.m14829h(e10.getMessage())) {
                if (e10.getMessage() != null) {
                    throw e10;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e10.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"WakelockTimeout"})
    public void run() {
        if (C2889s0.m15008b().m15012e(m15035b())) {
            this.f11412b.acquire();
        }
        try {
            this.f11413c.m14796y(true);
            if (!this.f11413c.m14795x()) {
                this.f11413c.m14796y(false);
            } else if (!C2889s0.m15008b().m15011d(m15035b()) || m15036d()) {
                if (m15037e()) {
                    this.f11413c.m14796y(false);
                } else {
                    this.f11413c.m14783C(this.f11411a);
                }
            } else {
                new a(this).m15038a();
            }
        } catch (IOException e10) {
            Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e10.getMessage() + ". Won't retry the operation.");
            this.f11413c.m14796y(false);
        } finally {
            if (C2889s0.m15008b().m15012e(m15035b())) {
                this.f11412b.release();
            }
        }
    }
}
