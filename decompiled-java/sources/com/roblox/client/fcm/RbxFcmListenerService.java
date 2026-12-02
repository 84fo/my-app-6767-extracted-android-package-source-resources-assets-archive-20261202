package com.roblox.client.fcm;

import com.google.firebase.messaging.C2879n0;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.roblox.client.pushnotification.PushHandlerWorker;
import dj.C3856b;
import p340ok.C9721q;
import p422rj.C10758r;
import p480uj.EnumC11724h0;
import p567xm.C12880a;

/* JADX INFO: loaded from: classes2.dex */
public class RbxFcmListenerService extends FirebaseMessagingService {
    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C12880a.m49322c(this);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(C2879n0 c2879n0) {
        super.onMessageReceived(c2879n0);
        C3856b.m19640f().m19649k(getApplicationContext());
        C9721q.m38942b("rbx.push", "RGLS.onMessageReceived() Scheduling PushHandlerWorker");
        PushHandlerWorker.m15765b(getApplicationContext(), c2879n0);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        super.onNewToken(str);
        C9721q.m38948h("rbx.push", "Token refresh triggered.");
        if (C10758r.m42311k().m42326o(this) == EnumC11724h0.FIREBASE_CLOUD_MESSAGING) {
            FCMRegistrationWorker.INSTANCE.m15461a(this);
        }
    }
}
