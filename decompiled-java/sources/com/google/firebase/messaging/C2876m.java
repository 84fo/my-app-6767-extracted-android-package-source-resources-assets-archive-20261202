package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p093e3.ExecutorC4037n;
import p457tb.C11296m;
import p457tb.InterfaceC11276c;
import p501v9.C12007m;

/* JADX INFO: renamed from: com.google.firebase.messaging.m */
/* JADX INFO: loaded from: classes2.dex */
public class C2876m {

    /* JADX INFO: renamed from: c */
    public static final Object f11372c = new Object();

    /* JADX INFO: renamed from: d */
    public static ServiceConnectionC2869i1 f11373d;

    /* JADX INFO: renamed from: a */
    public final Context f11374a;

    /* JADX INFO: renamed from: b */
    public final Executor f11375b = new ExecutorC4037n();

    public C2876m(Context context) {
        this.f11374a = context;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Task m14975a(Context context, Intent intent, boolean z10, Task task) {
        return (C12007m.m46560g() && ((Integer) task.getResult()).intValue() == 402) ? m14979e(context, intent, z10).mo12264h(new ExecutorC4037n(), new InterfaceC11276c() { // from class: com.google.firebase.messaging.k
            @Override // p457tb.InterfaceC11276c
            public final Object then(Task task2) {
                return C2876m.m14978d(task2);
            }
        }) : task;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Integer m14977c(Task task) {
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Integer m14978d(Task task) {
        return 403;
    }

    /* JADX INFO: renamed from: e */
    public static Task<Integer> m14979e(Context context, Intent intent, boolean z10) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        ServiceConnectionC2869i1 serviceConnectionC2869i1M14980f = m14980f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z10) {
            return serviceConnectionC2869i1M14980f.m14962d(intent).mo12264h(new ExecutorC4037n(), new InterfaceC11276c() { // from class: com.google.firebase.messaging.l
                @Override // p457tb.InterfaceC11276c
                public final Object then(Task task) {
                    return C2876m.m14977c(task);
                }
            });
        }
        if (C2889s0.m15008b().m15012e(context)) {
            C2854d1.m14879e(context, serviceConnectionC2869i1M14980f, intent);
        } else {
            serviceConnectionC2869i1M14980f.m14962d(intent);
        }
        return C11296m.m44272f(-1);
    }

    /* JADX INFO: renamed from: f */
    public static ServiceConnectionC2869i1 m14980f(Context context, String str) {
        ServiceConnectionC2869i1 serviceConnectionC2869i1;
        synchronized (f11372c) {
            try {
                if (f11373d == null) {
                    f11373d = new ServiceConnectionC2869i1(context, str);
                }
                serviceConnectionC2869i1 = f11373d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return serviceConnectionC2869i1;
    }

    /* JADX INFO: renamed from: g */
    public Task<Integer> m14981g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return m14982h(this.f11374a, intent);
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: h */
    public Task<Integer> m14982h(final Context context, final Intent intent) {
        boolean z10 = C12007m.m46560g() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z11 = (intent.getFlags() & 268435456) != 0;
        return (!z10 || z11) ? C11296m.m44269c(this.f11375b, new Callable() { // from class: com.google.firebase.messaging.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(C2889s0.m15008b().m15014g(context, intent));
            }
        }).mo12265i(this.f11375b, new InterfaceC11276c() { // from class: com.google.firebase.messaging.j
            @Override // p457tb.InterfaceC11276c
            public final Object then(Task task) {
                return C2876m.m14975a(context, intent, z11, task);
            }
        }) : m14979e(context, intent, z11);
    }
}
