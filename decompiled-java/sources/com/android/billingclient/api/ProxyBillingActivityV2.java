package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.EnumC2512s7;
import p089e.ActivityC3984p;
import p143g.AbstractC5477d;
import p143g.C5474a;
import p143g.C5482i;
import p143g.InterfaceC5475b;
import p158h.C6071j;
import p235k2.C6948c;

/* JADX INFO: loaded from: classes.dex */
@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivityV2 extends ActivityC3984p {

    /* JADX INFO: renamed from: A */
    public AbstractC5477d f7312A;

    /* JADX INFO: renamed from: B */
    public AbstractC5477d f7313B;

    /* JADX INFO: renamed from: C */
    public AbstractC5477d f7314C;

    /* JADX INFO: renamed from: D */
    public ResultReceiver f7315D;

    /* JADX INFO: renamed from: E */
    public ResultReceiver f7316E;

    /* JADX INFO: renamed from: F */
    public ResultReceiver f7317F;

    /* JADX INFO: renamed from: G */
    public ResultReceiver f7318G;

    /* JADX INFO: renamed from: H */
    public ResultReceiver f7319H;

    /* JADX INFO: renamed from: I */
    public ResultReceiver f7320I;

    /* JADX INFO: renamed from: x */
    public AbstractC5477d f7321x;

    /* JADX INFO: renamed from: y */
    public AbstractC5477d f7322y;

    /* JADX INFO: renamed from: z */
    public AbstractC5477d f7323z;

    /* JADX INFO: renamed from: m1 */
    public static final C6948c m9173m1() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 36) {
            return C6948c.m29121a().mo29122b(3);
        }
        if (i10 >= 34) {
            return C6948c.m29121a().mo29122b(1);
        }
        return null;
    }

    /* JADX INFO: renamed from: g1 */
    public final void m9174g1(C5474a c5474a) {
        Intent data = c5474a.getData();
        int iM9330c = C2439m0.m11939h(data, "ProxyBillingActivityV2").m9330c();
        ResultReceiver resultReceiver = this.f7315D;
        if (resultReceiver != null) {
            resultReceiver.send(iM9330c, data == null ? null : data.getExtras());
        }
        if (c5474a.getResultCode() != -1 || iM9330c != 0) {
            C2439m0.m11944m("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + c5474a.getResultCode() + " and billing's responseCode: " + iM9330c);
        }
        finish();
    }

    /* JADX INFO: renamed from: h1 */
    public final void m9175h1(C5474a c5474a) {
        Intent data = c5474a.getData();
        int iM9330c = C2439m0.m11939h(data, "ProxyBillingActivityV2").m9330c();
        ResultReceiver resultReceiver = this.f7319H;
        if (resultReceiver != null) {
            resultReceiver.send(iM9330c, data == null ? null : data.getExtras());
        }
        if (c5474a.getResultCode() != -1 || iM9330c != 0) {
            C2439m0.m11944m("ProxyBillingActivityV2", "Billing program info dialog finished with resultCode " + c5474a.getResultCode() + " and billing's responseCode: " + iM9330c);
        }
        finish();
    }

    /* JADX INFO: renamed from: i1 */
    public final void m9176i1(C5474a c5474a) {
        Intent data = c5474a.getData();
        int iM9330c = C2439m0.m11939h(data, "ProxyBillingActivityV2").m9330c();
        ResultReceiver resultReceiver = this.f7316E;
        if (resultReceiver != null) {
            resultReceiver.send(iM9330c, data == null ? null : data.getExtras());
        }
        if (c5474a.getResultCode() != -1 || iM9330c != 0) {
            C2439m0.m11944m("ProxyBillingActivityV2", String.format("External offer dialog finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(c5474a.getResultCode()), Integer.valueOf(iM9330c)));
        }
        finish();
    }

    /* JADX INFO: renamed from: j1 */
    public final void m9177j1(C5474a c5474a) {
        Intent data = c5474a.getData();
        Bundle extras = data == null ? null : data.getExtras();
        if (c5474a.getResultCode() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            C2439m0.m11944m("ProxyBillingActivityV2", String.format("External offer flow finished with resultCode: %s", Integer.valueOf(c5474a.getResultCode())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", EnumC2512s7.ERROR_IN_ACTIVITY_RESULT.zza());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("External offer flow finished with error resultCode: %s", Integer.valueOf(c5474a.getResultCode())));
        }
        int iM9330c = C2439m0.m11939h(data, "ProxyBillingActivityV2").m9330c();
        ResultReceiver resultReceiver = this.f7317F;
        if (resultReceiver != null) {
            resultReceiver.send(iM9330c, extras);
        } else {
            C2439m0.m11944m("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (iM9330c != 0) {
            C2439m0.m11944m("ProxyBillingActivityV2", String.format("External offer flow finished with billing responseCode: %s", Integer.valueOf(iM9330c)));
        }
        finish();
    }

    /* JADX INFO: renamed from: k1 */
    public final void m9178k1(C5474a c5474a) {
        Intent data = c5474a.getData();
        Bundle extras = data == null ? null : data.getExtras();
        if (c5474a.getResultCode() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            C2439m0.m11944m("ProxyBillingActivityV2", String.format("Launch external link flow finished with resultCode: %s", Integer.valueOf(c5474a.getResultCode())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", EnumC2512s7.ERROR_IN_ACTIVITY_RESULT.zza());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("Launch external link flow finished with error resultCode: %s", Integer.valueOf(c5474a.getResultCode())));
        }
        int iM9330c = C2439m0.m11939h(data, "ProxyBillingActivityV2").m9330c();
        ResultReceiver resultReceiver = this.f7318G;
        if (resultReceiver != null) {
            resultReceiver.send(iM9330c, extras);
        } else {
            C2439m0.m11944m("ProxyBillingActivityV2", "Launch external link flow result receiver is null");
        }
        if (iM9330c != 0) {
            C2439m0.m11944m("ProxyBillingActivityV2", String.format("Launch external link flow finished with billing responseCode: %s", Integer.valueOf(iM9330c)));
        }
        finish();
    }

    /* JADX INFO: renamed from: l1 */
    public final void m9179l1(C5474a c5474a) {
        Intent data = c5474a.getData();
        int iM9330c = C2439m0.m11939h(data, "ProxyBillingActivityV2").m9330c();
        ResultReceiver resultReceiver = this.f7320I;
        if (resultReceiver != null) {
            resultReceiver.send(iM9330c, data == null ? null : data.getExtras());
        }
        if (c5474a.getResultCode() != -1 || iM9330c != 0) {
            C2439m0.m11944m("ProxyBillingActivityV2", String.format("Subscription management action finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(c5474a.getResultCode()), Integer.valueOf(iM9330c)));
        }
        finish();
    }

    @Override // p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7321x = mo20193h(new C6071j(), new InterfaceC5475b() { // from class: w7.r1
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                this.f45798a.m9174g1((C5474a) obj);
            }
        });
        this.f7322y = mo20193h(new C6071j(), new InterfaceC5475b() { // from class: w7.s1
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                this.f45802a.m9176i1((C5474a) obj);
            }
        });
        this.f7323z = mo20193h(new C6071j(), new InterfaceC5475b() { // from class: w7.t1
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                this.f45811a.m9177j1((C5474a) obj);
            }
        });
        this.f7312A = mo20193h(new C6071j(), new InterfaceC5475b() { // from class: w7.u1
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                this.f45815a.m9178k1((C5474a) obj);
            }
        });
        this.f7313B = mo20193h(new C6071j(), new InterfaceC5475b() { // from class: w7.v1
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                this.f45820a.m9175h1((C5474a) obj);
            }
        });
        this.f7314C = mo20193h(new C6071j(), new InterfaceC5475b() { // from class: w7.w1
            @Override // p143g.InterfaceC5475b
            /* JADX INFO: renamed from: a */
            public final void mo5368a(Object obj) {
                this.f45826a.m9179l1((C5474a) obj);
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f7315D = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f7316E = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.f7317F = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.f7318G = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
            }
            if (bundle.containsKey("billing_program_information_dialog_result_receiver")) {
                this.f7319H = (ResultReceiver) bundle.getParcelable("billing_program_information_dialog_result_receiver");
            }
            if (bundle.containsKey("subscription_management_action_result_receiver")) {
                this.f7320I = (ResultReceiver) bundle.getParcelable("subscription_management_action_result_receiver");
                return;
            }
            return;
        }
        C2439m0.m11943l("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f7315D = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            this.f7321x.mo5386c(new C5482i.a(pendingIntent).m24983a(), m9173m1());
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f7316E = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            this.f7322y.mo5386c(new C5482i.a(pendingIntent2).m24983a(), m9173m1());
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.f7317F = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            this.f7323z.mo5386c(new C5482i.a(pendingIntent3).m24983a(), m9173m1());
            return;
        }
        if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.f7318G = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            this.f7312A.mo5386c(new C5482i.a(pendingIntent4).m24983a(), m9173m1());
        } else if (getIntent().hasExtra("billing_program_information_dialog_pending_intent")) {
            PendingIntent pendingIntent5 = (PendingIntent) getIntent().getParcelableExtra("billing_program_information_dialog_pending_intent");
            this.f7319H = (ResultReceiver) getIntent().getParcelableExtra("billing_program_information_dialog_result_receiver");
            this.f7313B.mo5386c(new C5482i.a(pendingIntent5).m24983a(), m9173m1());
        } else if (getIntent().hasExtra("SUBSCRIPTION_MANAGEMENT_INTENT")) {
            PendingIntent pendingIntent6 = (PendingIntent) getIntent().getParcelableExtra("SUBSCRIPTION_MANAGEMENT_INTENT");
            this.f7320I = (ResultReceiver) getIntent().getParcelableExtra("subscription_management_action_result_receiver");
            this.f7314C.mo5386c(new C5482i.a(pendingIntent6).m24983a(), m9173m1());
        }
    }

    @Override // p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f7315D;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f7316E;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f7317F;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.f7318G;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
        ResultReceiver resultReceiver5 = this.f7319H;
        if (resultReceiver5 != null) {
            bundle.putParcelable("billing_program_information_dialog_result_receiver", resultReceiver5);
        }
        ResultReceiver resultReceiver6 = this.f7320I;
        if (resultReceiver6 != null) {
            bundle.putParcelable("subscription_management_action_result_receiver", resultReceiver6);
        }
    }
}
