package p524w7;

import android.os.Bundle;
import com.android.billingclient.api.C1690b;
import com.android.billingclient.api.C1692d;
import com.android.billingclient.api.C1696h;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.play_billing.AbstractBinderC2317b;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.C2494r0;
import com.google.android.gms.internal.play_billing.EnumC2512s7;
import java.util.Objects;

/* JADX INFO: renamed from: w7.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC12481q0 extends AbstractBinderC2317b {

    /* JADX INFO: renamed from: a */
    public final ServiceConnectionC12478p0 f45790a;

    /* JADX INFO: renamed from: b */
    public final Boolean f45791b;

    /* JADX INFO: renamed from: c */
    public final int f45792c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1690b f45793d;

    public /* synthetic */ BinderC12481q0(C1690b c1690b, ServiceConnectionC12478p0 serviceConnectionC12478p0, Boolean bool, int i10, C12487s0 c12487s0) {
        Objects.requireNonNull(c1690b);
        this.f45793d = c1690b;
        this.f45790a = serviceConnectionC12478p0;
        this.f45791b = bool;
        this.f45792c = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2328c
    /* JADX INFO: renamed from: W1 */
    public final void mo11702W1(Bundle bundle) {
        if (bundle == null) {
            C2439m0.m11944m("BillingClient", "Response bundle is null.");
            m48057u2(this.f45790a, C1696h.f7485h, EnumC2512s7.NULL_BUNDLE_RETURNED_BY_PHONESKY, this.f45791b.booleanValue(), null, this.f45792c);
            return;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            C2439m0.m11944m("BillingClient", "Response bundle doesn't contain a response code");
            m48057u2(this.f45790a, C1696h.f7485h, EnumC2512s7.RESPONSE_CODE_NOT_SET_IN_BUNDLE, this.f45791b.booleanValue(), null, this.f45792c);
            return;
        }
        if (bundle.getInt("RESPONSE_CODE") != 0) {
            m48057u2(this.f45790a, C1696h.m9395a(bundle.getInt("RESPONSE_CODE"), bundle.getString("DEBUG_MESSAGE", BuildConfig.FLAVOR)), EnumC2512s7.NON_OK_CODE_RETURNED_BY_PHONESKY, this.f45791b.booleanValue(), "Response code from Phonesky: " + bundle.getInt("RESPONSE_CODE"), this.f45792c);
            return;
        }
        if (!bundle.containsKey("BILLING_API_VERSION_KEY")) {
            C2439m0.m11944m("BillingClient", "Billing API version not found in response bundle.");
            m48057u2(this.f45790a, C1696h.f7485h, EnumC2512s7.BILLING_API_VERSION_NOT_SET_IN_BUNDLE, this.f45791b.booleanValue(), null, this.f45792c);
            return;
        }
        int i10 = bundle.getInt("BILLING_API_VERSION_KEY");
        C1690b c1690b = this.f45793d;
        C1690b.m9212N(c1690b, i10);
        c1690b.f7358l = i10 >= 5;
        c1690b.f7357k = i10 >= 3;
        Bundle bundle2 = bundle.getBundle("EXPERIMENT_VALUES_KEY");
        if (bundle2 != null) {
            try {
                C12467l1.m48032g(bundle2.getBoolean("DELEGATION_API_ENABLED_KEY"));
            } catch (Throwable th2) {
                C2439m0.m11945n("BillingClient", "Error reading EnableDelegationApi experiment flag: ".concat(bundle2.toString()), th2);
            }
            try {
                C12467l1.m48031f(bundle2.getLong("AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY"));
            } catch (Throwable th3) {
                C2439m0.m11945n("BillingClient", "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: ".concat(bundle2.toString()), th3);
            }
            try {
                C12467l1.m48029d(bundle2.getLong("AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY"));
            } catch (Throwable th4) {
                C2439m0.m11945n("BillingClient", "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: ".concat(bundle2.toString()), th4);
            }
            try {
                C12467l1.m48030e(bundle2.getInt("AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY"));
            } catch (Throwable th5) {
                C2439m0.m11945n("BillingClient", "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: ".concat(bundle2.toString()), th5);
            }
        }
        Bundle bundle3 = bundle.getBundle("ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY");
        if (bundle3 != null) {
            C2494r0 c2494r0 = new C2494r0();
            for (EnumC12455h2 enumC12455h2 : EnumC12455h2.values()) {
                if (bundle3.getBoolean(enumC12455h2.name(), false)) {
                    c2494r0.m12074b(enumC12455h2);
                }
            }
            C1690b c1690b2 = this.f45793d;
            c1690b2.f7342I = c2494r0.m12075c();
            if (c1690b2.f7352f != null) {
                c1690b2.f7352f.m48073i(c1690b2.f7342I);
            }
        }
        C1690b c1690b3 = this.f45793d;
        if (c1690b3.f7359m < 3) {
            C2439m0.m11944m("BillingClient", "In-app billing API version 3 is not supported on this device.");
            m48057u2(this.f45790a, C1696h.f7479b, EnumC2512s7.ONE_TIME_PRODUCT_NOT_SUPPORTED, this.f45791b.booleanValue(), null, this.f45792c);
            return;
        }
        ServiceConnectionC12478p0 serviceConnectionC12478p0 = this.f45790a;
        Boolean bool = this.f45791b;
        int i11 = this.f45792c;
        boolean zBooleanValue = bool.booleanValue();
        C1690b.m9216P(c1690b3, 0);
        synchronized (c1690b3.f7347a) {
            try {
                if (c1690b3.f7348b == 3) {
                    return;
                }
                serviceConnectionC12478p0.m48053j(zBooleanValue, i11);
                serviceConnectionC12478p0.m48054k(C1696h.f7486i);
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: u2 */
    public final void m48057u2(ServiceConnectionC12478p0 serviceConnectionC12478p0, C1692d c1692d, EnumC2512s7 enumC2512s7, boolean z10, String str, int i10) {
        this.f45793d.m9257f0(0);
        serviceConnectionC12478p0.m48052i(c1692d, enumC2512s7, str, z10, i10);
        serviceConnectionC12478p0.m48054k(c1692d);
    }
}
