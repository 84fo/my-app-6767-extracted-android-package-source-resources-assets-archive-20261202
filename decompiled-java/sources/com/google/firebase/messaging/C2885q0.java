package com.google.firebase.messaging;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;
import p457tb.InterfaceC11276c;
import p519w1.C12396a;

/* JADX INFO: renamed from: com.google.firebase.messaging.q0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2885q0 {

    /* JADX INFO: renamed from: a */
    public final Executor f11382a;

    /* JADX INFO: renamed from: b */
    public final Map<String, Task<String>> f11383b = new C12396a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.q0$a */
    public interface a {
        Task<String> start();
    }

    public C2885q0(Executor executor) {
        this.f11382a = executor;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Task m15005a(C2885q0 c2885q0, String str, Task task) {
        synchronized (c2885q0) {
            c2885q0.f11383b.remove(str);
        }
        return task;
    }

    /* JADX INFO: renamed from: b */
    public synchronized Task<String> m15006b(final String str, a aVar) {
        Task<String> task = this.f11383b.get(str);
        if (task != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return task;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        Task taskMo12265i = aVar.start().mo12265i(this.f11382a, new InterfaceC11276c() { // from class: com.google.firebase.messaging.p0
            @Override // p457tb.InterfaceC11276c
            public final Object then(Task task2) {
                return C2885q0.m15005a(this.f11379a, str, task2);
            }
        });
        this.f11383b.put(str, (Task<String>) taskMo12265i);
        return taskMo12265i;
    }
}
