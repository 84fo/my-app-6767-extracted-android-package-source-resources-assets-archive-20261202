package com.roblox.client.fcm;

import android.content.Context;
import android.os.Build;
import p235k2.C6959n;
import p340ok.C9721q;
import p340ok.C9724t;
import p422rj.InterfaceC10759s;
import p480uj.EnumC11724h0;

/* JADX INFO: renamed from: com.roblox.client.fcm.a */
/* JADX INFO: loaded from: classes2.dex */
public class C2960a implements InterfaceC10759s {
    @Override // p422rj.InterfaceC10759s
    /* JADX INFO: renamed from: a */
    public EnumC11724h0 mo15463a() {
        return EnumC11724h0.FIREBASE_CLOUD_MESSAGING;
    }

    @Override // p422rj.InterfaceC10759s
    /* JADX INFO: renamed from: b */
    public String mo15464b() {
        return "GcmPlatform";
    }

    @Override // p422rj.InterfaceC10759s
    /* JADX INFO: renamed from: c */
    public String mo15465c() {
        return "GcmToken";
    }

    @Override // p422rj.InterfaceC10759s
    /* JADX INFO: renamed from: d */
    public void mo15466d(Context context, boolean z10) {
        m15468f(context, z10, m15467e(context));
    }

    /* JADX INFO: renamed from: e */
    public boolean m15467e(Context context) {
        return C9724t.m38971b(context);
    }

    /* JADX INFO: renamed from: f */
    public void m15468f(Context context, boolean z10, boolean z11) {
        if (!z11 || Build.VERSION.SDK_INT < 33 || C6959n.m29302g(context).m29305a()) {
            FCMRegistrationWorker.INSTANCE.m15462b(context, z10);
        } else {
            C9721q.m38948h("rbx.push", "New token but notifications disabled. Not registering.");
        }
    }
}
