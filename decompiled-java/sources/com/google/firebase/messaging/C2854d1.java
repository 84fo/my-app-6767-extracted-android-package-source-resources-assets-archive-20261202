package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;
import sb.C10908a;

/* JADX INFO: renamed from: com.google.firebase.messaging.d1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2854d1 {

    /* JADX INFO: renamed from: a */
    public static final long f11331a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b */
    public static final Object f11332b = new Object();

    /* JADX INFO: renamed from: c */
    public static C10908a f11333c;

    /* JADX INFO: renamed from: b */
    public static void m14876b(Context context) {
        if (f11333c == null) {
            C10908a c10908a = new C10908a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f11333c = c10908a;
            c10908a.m43073d(true);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m14877c(@NonNull Intent intent) {
        synchronized (f11332b) {
            try {
                if (f11333c != null && m14878d(intent)) {
                    m14880f(intent, false);
                    f11333c.m43072c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m14878d(@NonNull Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    @SuppressLint({"TaskMainThread"})
    /* JADX INFO: renamed from: e */
    public static void m14879e(Context context, ServiceConnectionC2869i1 serviceConnectionC2869i1, final Intent intent) {
        synchronized (f11332b) {
            try {
                m14876b(context);
                boolean zM14878d = m14878d(intent);
                m14880f(intent, true);
                if (!zM14878d) {
                    f11333c.m43070a(f11331a);
                }
                serviceConnectionC2869i1.m14962d(intent).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.firebase.messaging.c1
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        C2854d1.m14877c(intent);
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m14880f(@NonNull Intent intent, boolean z10) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z10);
    }

    /* JADX INFO: renamed from: g */
    public static ComponentName m14881g(@NonNull Context context, @NonNull Intent intent) {
        synchronized (f11332b) {
            try {
                m14876b(context);
                boolean zM14878d = m14878d(intent);
                m14880f(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zM14878d) {
                    f11333c.m43070a(f11331a);
                }
                return componentNameStartService;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
