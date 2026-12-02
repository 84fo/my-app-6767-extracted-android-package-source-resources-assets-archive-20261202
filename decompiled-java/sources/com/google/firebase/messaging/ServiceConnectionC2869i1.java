package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p457tb.C11292k;
import p473u9.C11675a;
import p526w9.ThreadFactoryC12519b;

/* JADX INFO: renamed from: com.google.firebase.messaging.i1 */
/* JADX INFO: loaded from: classes2.dex */
public class ServiceConnectionC2869i1 implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final Context f11356a;

    /* JADX INFO: renamed from: b */
    public final Intent f11357b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f11358c;

    /* JADX INFO: renamed from: d */
    public final Queue<a> f11359d;

    /* JADX INFO: renamed from: e */
    public BinderC2860f1 f11360e;

    /* JADX INFO: renamed from: f */
    public boolean f11361f;

    /* JADX INFO: renamed from: com.google.firebase.messaging.i1$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Intent f11362a;

        /* JADX INFO: renamed from: b */
        public final C11292k<Void> f11363b = new C11292k<>();

        public a(Intent intent) {
            this.f11362a = intent;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m14965b(a aVar) {
            aVar.getClass();
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + aVar.f11362a.getAction() + " finishing.");
            aVar.m14967d();
        }

        /* JADX INFO: renamed from: c */
        public void m14966c(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.g1
                @Override // java.lang.Runnable
                public final void run() {
                    ServiceConnectionC2869i1.a.m14965b(this.f11349a);
                }
            }, 20L, TimeUnit.SECONDS);
            m14968e().mo12259c(scheduledExecutorService, new OnCompleteListener() { // from class: com.google.firebase.messaging.h1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public void m14967d() {
            this.f11363b.m44266e(null);
        }

        /* JADX INFO: renamed from: e */
        public Task<Void> m14968e() {
            return this.f11363b.m44262a();
        }
    }

    public ServiceConnectionC2869i1(Context context, String str) {
        this(context, str, m14959a());
    }

    @SuppressLint({"ThreadPoolCreation"})
    /* JADX INFO: renamed from: a */
    public static ScheduledThreadPoolExecutor m14959a() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC12519b("Firebase-FirebaseInstanceIdServiceConnection"));
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    public final void m14960b() {
        while (!this.f11359d.isEmpty()) {
            this.f11359d.poll().m14967d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m14961c() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f11359d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                BinderC2860f1 binderC2860f1 = this.f11360e;
                if (binderC2860f1 == null || !binderC2860f1.isBinderAlive()) {
                    m14963e();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f11360e.m14919b(this.f11359d.poll());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized Task<Void> m14962d(Intent intent) {
        a aVar;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            aVar = new a(intent);
            aVar.m14966c(this.f11358c);
            this.f11359d.add(aVar);
            m14961c();
        } catch (Throwable th2) {
            throw th2;
        }
        return aVar.m14968e();
    }

    /* JADX INFO: renamed from: e */
    public final void m14963e() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("binder is dead. start connection? ");
            sb2.append(!this.f11361f);
            Log.d("FirebaseMessaging", sb2.toString());
        }
        if (this.f11361f) {
            return;
        }
        this.f11361f = true;
        try {
            if (C11675a.m45254b().m45258a(this.f11356a, this.f11357b, this, 65)) {
                return;
            } else {
                Log.e("FirebaseMessaging", "binding to the service failed");
            }
        } catch (SecurityException e10) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e10);
        }
        this.f11361f = false;
        m14960b();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f11361f = false;
            if (iBinder instanceof BinderC2860f1) {
                this.f11360e = (BinderC2860f1) iBinder;
                m14961c();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            m14960b();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        m14961c();
    }

    public ServiceConnectionC2869i1(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f11359d = new ArrayDeque();
        this.f11361f = false;
        Context applicationContext = context.getApplicationContext();
        this.f11356a = applicationContext;
        this.f11357b = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f11358c = scheduledExecutorService;
    }
}
