package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.play_billing.C2307a0;
import com.google.android.gms.internal.play_billing.C2439m0;
import java.util.Objects;
import p524w7.InterfaceC12458i1;

/* JADX INFO: renamed from: com.android.billingclient.api.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1698j extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public C1692d f7504a;

    /* JADX INFO: renamed from: b */
    public boolean f7505b = false;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12458i1 f7506c;

    public C1698j(InterfaceC12458i1 interfaceC12458i1) {
        this.f7506c = interfaceC12458i1;
    }

    /* JADX INFO: renamed from: a */
    public final C1692d m9396a() {
        return this.f7504a;
    }

    /* JADX INFO: renamed from: b */
    public final void m9397b() {
        this.f7504a = null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9398c() {
        return this.f7505b;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            C2439m0.m11944m("ProxyBillingReceiver", "Null intent!");
            return;
        }
        C2439m0.m11943l("ProxyBillingReceiver", "Received intent action: ".concat(String.valueOf(intent.getAction())));
        if (!Objects.equals(intent.getAction(), "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION")) {
            if (!Objects.equals(intent.getAction(), "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION")) {
                C2439m0.m11944m("ProxyBillingReceiver", "Unexpected broadcast action: ".concat(String.valueOf(intent.getAction())));
                return;
            }
            this.f7505b = true;
            InterfaceC12458i1 interfaceC12458i1 = this.f7506c;
            if (interfaceC12458i1 != null) {
                interfaceC12458i1.mo48009h(intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        if (!intent.hasExtra("RESPONSE_CODE")) {
            C2439m0.m11944m("ProxyBillingReceiver", "Missing RESPONSE_CODE in intent.");
            InterfaceC12458i1 interfaceC12458i2 = this.f7506c;
            if (interfaceC12458i2 != null) {
                interfaceC12458i2.mo48007f(null, intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        C1692d.a aVarM9324d = C1692d.m9324d();
        aVarM9324d.m9334d(intent.getIntExtra("RESPONSE_CODE", 0));
        aVarM9324d.m9332b(C2307a0.m11546c(intent.getStringExtra("DEBUG_MESSAGE")));
        C1692d c1692dM9331a = aVarM9324d.m9331a();
        this.f7504a = c1692dM9331a;
        InterfaceC12458i1 interfaceC12458i3 = this.f7506c;
        if (interfaceC12458i3 != null) {
            interfaceC12458i3.mo48007f(c1692dM9331a, intent.getLongExtra("billingClientTransactionId", 0L));
        }
    }
}
