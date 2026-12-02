package p524w7;

import android.text.TextUtils;
import com.android.billingclient.api.C1690b;
import com.android.billingclient.api.C1692d;
import com.android.billingclient.api.C1696h;
import com.google.android.gms.internal.play_billing.AbstractC2450n0;
import com.google.android.gms.internal.play_billing.C2439m0;
import com.google.android.gms.internal.play_billing.EnumC2512s7;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: w7.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC12460j0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC12465l f45752a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f45753b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f45754c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1690b f45755d;

    public CallableC12460j0(C1690b c1690b, InterfaceC12465l interfaceC12465l, String str, boolean z10) {
        this.f45752a = interfaceC12465l;
        this.f45753b = str;
        this.f45754c = z10;
        Objects.requireNonNull(c1690b);
        this.f45755d = c1690b;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        C1690b c1690b = this.f45755d;
        if (!c1690b.m9262j0(C12467l1.m48027b())) {
            EnumC2512s7 enumC2512s7 = EnumC2512s7.SERVICE_CONNECTION_NOT_READY;
            C1692d c1692d = C1696h.f7487j;
            c1690b.m9268q0(enumC2512s7, 9, c1692d);
            this.f45752a.mo35879a(c1692d, AbstractC2450n0.m11978j());
            return null;
        }
        String str = this.f45753b;
        if (TextUtils.isEmpty(str)) {
            C2439m0.m11944m("BillingClient", "Please provide a valid product type.");
            EnumC2512s7 enumC2512s8 = EnumC2512s7.EMPTY_PRODUCT_TYPE;
            C1692d c1692d2 = C1696h.f7482e;
            c1690b.m9268q0(enumC2512s8, 9, c1692d2);
            this.f45752a.mo35879a(c1692d2, AbstractC2450n0.m11978j());
            return null;
        }
        C12503x1 c12503x1M9266o0 = c1690b.m9266o0(str, this.f45754c, 9);
        if (c12503x1M9266o0.m48075b() != null) {
            this.f45752a.mo35879a(c12503x1M9266o0.m48074a(), c12503x1M9266o0.m48075b());
            return null;
        }
        this.f45752a.mo35879a(c12503x1M9266o0.m48074a(), AbstractC2450n0.m11978j());
        return null;
    }
}
