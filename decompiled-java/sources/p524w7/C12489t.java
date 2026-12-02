package p524w7;

import android.content.Context;
import android.content.IntentFilter;
import com.google.android.gms.internal.play_billing.AbstractC2505s0;

/* JADX INFO: renamed from: w7.t */
/* JADX INFO: loaded from: classes.dex */
public final class C12489t {

    /* JADX INFO: renamed from: a */
    public final Context f45803a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12468m f45804b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12458i1 f45805c;

    /* JADX INFO: renamed from: f */
    public boolean f45808f;

    /* JADX INFO: renamed from: g */
    public AbstractC2505s0 f45809g = AbstractC2505s0.m12086j();

    /* JADX INFO: renamed from: d */
    public final C12486s f45806d = new C12486s(this, true);

    /* JADX INFO: renamed from: e */
    public final C12486s f45807e = new C12486s(this, false);

    public C12489t(Context context, InterfaceC12468m interfaceC12468m, InterfaceC12479p1 interfaceC12479p1, InterfaceC12433c0 interfaceC12433c0, InterfaceC12480q interfaceC12480q, InterfaceC12452h interfaceC12452h, InterfaceC12458i1 interfaceC12458i1) {
        this.f45803a = context;
        this.f45804b = interfaceC12468m;
        this.f45805c = interfaceC12458i1;
    }

    /* JADX INFO: renamed from: a */
    public static /* bridge */ /* synthetic */ InterfaceC12433c0 m48065a(C12489t c12489t) {
        c12489t.getClass();
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* bridge */ /* synthetic */ InterfaceC12452h m48067c(C12489t c12489t) {
        c12489t.getClass();
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static /* bridge */ /* synthetic */ InterfaceC12480q m48069f(C12489t c12489t) {
        c12489t.getClass();
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC12468m m48071e() {
        return this.f45804b;
    }

    /* JADX INFO: renamed from: h */
    public final void m48072h(boolean z10) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f45808f = z10;
        C12486s c12486s = this.f45807e;
        Context context = this.f45803a;
        c12486s.m48062a(context, intentFilter2);
        if (this.f45808f) {
            this.f45806d.m48063b(context, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            this.f45806d.m48062a(context, intentFilter);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m48073i(AbstractC2505s0 abstractC2505s0) {
        this.f45809g = abstractC2505s0;
    }
}
