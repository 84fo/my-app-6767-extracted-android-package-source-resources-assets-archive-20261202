package p417rd;

import android.os.Bundle;
import java.util.Objects;
import p216jb.C6817d;
import p216jb.C6828o;
import p457tb.C11292k;
import sd.InterfaceC10917b;

/* JADX INFO: renamed from: rd.k */
/* JADX INFO: loaded from: classes2.dex */
public final class BinderC10672k extends InterfaceC10917b.a {

    /* JADX INFO: renamed from: a */
    public final C6817d f39679a;

    /* JADX INFO: renamed from: b */
    public final C11292k f39680b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10673l f39681c;

    public BinderC10672k(C10673l c10673l, C11292k c11292k) {
        Objects.requireNonNull(c10673l);
        this.f39681c = c10673l;
        this.f39679a = new C6817d("OnCheckAgeSignalsCallback");
        this.f39680b = c11292k;
    }

    @Override // sd.InterfaceC10917b
    /* JADX INFO: renamed from: L0 */
    public final void mo42082L0(Bundle bundle) {
        C6828o c6828o = this.f39681c.f39684b;
        C11292k c11292k = this.f39680b;
        c6828o.m28793u(c11292k);
        int i10 = bundle.getInt("error.code");
        this.f39679a.m28766a("onError(%d)", Integer.valueOf(i10));
        c11292k.m44265d(new C10662a(i10));
    }

    @Override // sd.InterfaceC10917b
    /* JADX INFO: renamed from: P */
    public final void mo42083P(Bundle bundle) {
        C6828o c6828o = this.f39681c.f39684b;
        C11292k c11292k = this.f39680b;
        c6828o.m28793u(c11292k);
        this.f39679a.m28768c("onCompleteCheckAgeSignals", new Object[0]);
        c11292k.m44266e(AbstractC10666e.m42069g(bundle));
    }
}
