package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p093e3.ExecutorC4037n;

/* JADX INFO: renamed from: com.google.firebase.messaging.f1 */
/* JADX INFO: loaded from: classes2.dex */
public class BinderC2860f1 extends Binder {

    /* JADX INFO: renamed from: a */
    public final a f11340a;

    /* JADX INFO: renamed from: com.google.firebase.messaging.f1$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        Task<Void> mo14920a(Intent intent);
    }

    public BinderC2860f1(a aVar) {
        this.f11340a = aVar;
    }

    /* JADX INFO: renamed from: b */
    public void m14919b(final ServiceConnectionC2869i1.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f11340a.mo14920a(aVar.f11362a).mo12259c(new ExecutorC4037n(), new OnCompleteListener() { // from class: com.google.firebase.messaging.e1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                aVar.m14967d();
            }
        });
    }
}
