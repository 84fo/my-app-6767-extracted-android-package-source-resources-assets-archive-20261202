package p524w7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.android.billingclient.api.C1692d;
import com.android.billingclient.api.C1696h;
import com.google.android.gms.internal.play_billing.AbstractC2450n0;
import com.google.android.gms.internal.play_billing.C2435l7;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.EnumC2512s7;
import com.google.android.gms.internal.play_billing.EnumC2589z7;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: w7.s */
/* JADX INFO: loaded from: classes.dex */
public final class C12486s extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public boolean f45799a;

    /* JADX INFO: renamed from: b */
    public final boolean f45800b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12489t f45801c;

    public C12486s(C12489t c12489t, boolean z10) {
        Objects.requireNonNull(c12489t);
        this.f45801c = c12489t;
        this.f45800b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m48062a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f45799a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f45800b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f45799a = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m48063b(Context context, IntentFilter intentFilter, String str) {
        C12486s c12486s;
        try {
            try {
                if (this.f45799a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    c12486s = this;
                    context.registerReceiver(c12486s, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.f45800b ? 4 : 2);
                } else {
                    c12486s = this;
                    context.registerReceiver(this, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                c12486s.f45799a = true;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m48064c(Bundle bundle, C1692d c1692d, int i10, EnumC2589z7 enumC2589z7, long j10, boolean z10) {
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                this.f45801c.f45805c.mo48013l(C2435l7.m11926G(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j10, z10);
            } else {
                this.f45801c.f45805c.mo48013l(C12454h1.m47994b(EnumC2512s7.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i10, c1692d, null, enumC2589z7), j10, z10);
            }
        } catch (Throwable unused) {
            C2439m0.m11944m("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        EnumC2589z7 enumC2589z7;
        int i10;
        int i11;
        C1692d c1692dM11939h;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    enumC2589z7 = EnumC2589z7.ALTERNATIVE_BILLING_ACTION;
                } else {
                    enumC2589z7 = EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                enumC2589z7 = EnumC2589z7.LOCAL_PURCHASES_UPDATED_ACTION;
            } else {
                enumC2589z7 = EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            enumC2589z7 = EnumC2589z7.PURCHASES_UPDATED_ACTION;
        } else {
            enumC2589z7 = EnumC2589z7.BROADCAST_ACTION_UNSPECIFIED;
        }
        EnumC2589z7 enumC2589z8 = enumC2589z7;
        EnumC2589z7 enumC2589z9 = EnumC2589z7.LOCAL_PURCHASES_UPDATED_ACTION;
        if (enumC2589z8.equals(enumC2589z9) || enumC2589z8.equals(EnumC2589z7.ALTERNATIVE_BILLING_ACTION)) {
            i10 = 2;
            i11 = 2;
        } else {
            i11 = enumC2589z8.equals(EnumC2589z7.PURCHASES_UPDATED_ACTION) ? 32 : 1;
            i10 = 2;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            C2439m0.m11944m("BillingBroadcastManager", "Bundle is null.");
            C12489t c12489t = this.f45801c;
            InterfaceC12458i1 interfaceC12458i1 = c12489t.f45805c;
            EnumC2512s7 enumC2512s7 = EnumC2512s7.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            C1692d c1692d = C1696h.f7485h;
            interfaceC12458i1.mo48011j(C12454h1.m47994b(enumC2512s7, i11, c1692d, null, enumC2589z8));
            if (c12489t.f45804b != null) {
                c12489t.f45804b.mo35831a(c1692d, null);
            }
        } else {
            if (i11 == i10) {
                int i12 = C2439m0.f9322a;
                C1692d.a aVarM9324d = C1692d.m9324d();
                aVarM9324d.m9334d(C2439m0.m11933b(intent.getExtras(), "BillingBroadcastManager"));
                Bundle extras2 = intent.getExtras();
                if (extras2 == null) {
                    C2439m0.m11944m("BillingBroadcastManager", "Unexpected null bundle received!");
                } else {
                    Object obj = extras2.get("SUB_RESPONSE_CODE");
                    if (obj == null) {
                        C2439m0.m11943l("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                    } else {
                        if (obj instanceof Integer) {
                            iIntValue = ((Integer) obj).intValue();
                        } else {
                            C2439m0.m11944m("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                        }
                        aVarM9324d.m9333c(iIntValue);
                        aVarM9324d.m9332b(C2439m0.m11940i(intent.getExtras(), "BillingBroadcastManager"));
                        c1692dM11939h = aVarM9324d.m9331a();
                    }
                }
                iIntValue = 0;
                aVarM9324d.m9333c(iIntValue);
                aVarM9324d.m9332b(C2439m0.m11940i(intent.getExtras(), "BillingBroadcastManager"));
                c1692dM11939h = aVarM9324d.m9331a();
            } else {
                c1692dM11939h = C2439m0.m11939h(intent, "BillingBroadcastManager");
            }
            long j10 = extras.getLong("billingClientTransactionId", 0L);
            boolean z10 = extras.getBoolean("wasServiceAutoReconnected", false);
            if (enumC2589z8.equals(EnumC2589z7.PURCHASES_UPDATED_ACTION) || enumC2589z8.equals(enumC2589z9)) {
                C1692d c1692d2 = c1692dM11939h;
                C12489t c12489t2 = this.f45801c;
                List<C12462k> listM11942k = C2439m0.m11942k(extras, c12489t2.f45809g);
                if (c1692d2.m9330c() == 0) {
                    c12489t2.f45805c.mo48008g(C12454h1.m47995c(i11, enumC2589z8), j10, z10);
                } else {
                    m48064c(extras, c1692d2, i11, enumC2589z8, j10, z10);
                }
                c12489t2.f45804b.mo35831a(c1692d2, listM11942k);
                return;
            }
            if (enumC2589z8.equals(EnumC2589z7.ALTERNATIVE_BILLING_ACTION)) {
                if (c1692dM11939h.m9330c() != 0) {
                    C1692d c1692d3 = c1692dM11939h;
                    m48064c(extras, c1692d3, i11, enumC2589z8, j10, z10);
                    this.f45801c.f45804b.mo35831a(c1692d3, AbstractC2450n0.m11978j());
                    return;
                }
                C12489t c12489t3 = this.f45801c;
                C12489t.m48065a(c12489t3);
                C12489t.m48069f(c12489t3);
                C12489t.m48067c(c12489t3);
                C2439m0.m11944m("BillingBroadcastManager", "No valid alternative billing listener is registered.");
                InterfaceC12458i1 interfaceC12458i2 = c12489t3.f45805c;
                EnumC2512s7 enumC2512s8 = EnumC2512s7.NULL_DEVELOPER_MANAGED_BILLING_LISTENER;
                C1692d c1692d4 = C1696h.f7485h;
                interfaceC12458i2.mo48013l(C12454h1.m47994b(enumC2512s8, i11, c1692d4, null, enumC2589z8), j10, z10);
                c12489t3.f45804b.mo35831a(c1692d4, AbstractC2450n0.m11978j());
            }
        }
    }
}
