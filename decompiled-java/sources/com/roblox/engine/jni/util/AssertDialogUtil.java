package com.roblox.engine.jni.util;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Debug;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import com.appsflyer.sdk_base.referrer.Payload;
import com.roblox.engine.jni.NativeSettingsInterface;
import java.lang.ref.WeakReference;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class AssertDialogUtil {

    /* JADX INFO: renamed from: a */
    public static WeakReference<Activity> f12694a;

    /* JADX INFO: renamed from: com.roblox.engine.jni.util.AssertDialogUtil$a */
    public class RunnableC3128a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f12695a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f12696b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AtomicInteger f12697c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Semaphore f12698d;

        /* JADX INFO: renamed from: com.roblox.engine.jni.util.AssertDialogUtil$a$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                if (i10 == -3) {
                    RunnableC3128a.this.f12697c.set(1);
                } else if (i10 == -2) {
                    RunnableC3128a.this.f12697c.set(0);
                } else if (i10 != -1) {
                    RunnableC3128a.this.f12697c.set(-1);
                } else {
                    RunnableC3128a.this.f12697c.set(2);
                }
                RunnableC3128a.this.f12698d.release();
            }
        }

        public RunnableC3128a(Activity activity, String str, AtomicInteger atomicInteger, Semaphore semaphore) {
            this.f12695a = activity;
            this.f12696b = str;
            this.f12697c = atomicInteger;
            this.f12698d = semaphore;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.f12695a, 2);
            builder.setTitle("Assertion Failure");
            builder.setMessage(this.f12696b);
            a aVar = new a();
            builder.setNegativeButton("Break", aVar);
            builder.setNeutralButton("Ignore Once", aVar);
            builder.setPositiveButton("Ignore for One Week", aVar);
            builder.setCancelable(false);
            builder.create().show();
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m16312a(String str) {
        Activity activity = f12694a.get();
        if ((activity.getApplicationInfo().flags & 2) == 0 && Debug.isDebuggerConnected()) {
            return 0;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, 2);
        builder.setTitle("Assertion On UI Thread");
        builder.setMessage("Warning: A C++ assertion failure was ignored because it failed on the UI thread.\n\n" + str);
        builder.setPositiveButton(Payload.RESPONSE_OK, (DialogInterface.OnClickListener) null);
        builder.create().show();
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m16313b() {
        return NativeSettingsInterface.getInteractiveAssertsEnabled();
    }

    /* JADX INFO: renamed from: c */
    public static void m16314c(Activity activity) {
        f12694a = new WeakReference<>(activity);
    }

    /* JADX INFO: renamed from: d */
    public static int m16315d(String str) {
        Activity activity = f12694a.get();
        Semaphore semaphore = new Semaphore(0, true);
        AtomicInteger atomicInteger = new AtomicInteger(-1);
        activity.runOnUiThread(new RunnableC3128a(activity, str, atomicInteger, semaphore));
        try {
            semaphore.acquire();
        } catch (InterruptedException unused) {
        }
        return atomicInteger.get();
    }

    @Keep
    public static int showAssertionPopup(String str) {
        WeakReference<Activity> weakReference = f12694a;
        if ((weakReference == null ? null : weakReference.get()) != null) {
            return Looper.myLooper() == Looper.getMainLooper() ? m16312a(str) : m16315d(str);
        }
        Log.e("Assert", "Assertion failed without activity being set. Will break immediately. Assertion:\n\n" + str);
        return 0;
    }
}
