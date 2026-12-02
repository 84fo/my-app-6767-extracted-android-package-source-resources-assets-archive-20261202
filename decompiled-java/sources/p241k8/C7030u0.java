package p241k8;

import android.content.Context;
import p098e8.InterfaceC4097b;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: k8.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7030u0 implements InterfaceC4097b<C7028t0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<Context> f27688a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13406a<String> f27689b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13406a<Integer> f27690c;

    public C7030u0(InterfaceC13406a<Context> interfaceC13406a, InterfaceC13406a<String> interfaceC13406a2, InterfaceC13406a<Integer> interfaceC13406a3) {
        this.f27688a = interfaceC13406a;
        this.f27689b = interfaceC13406a2;
        this.f27690c = interfaceC13406a3;
    }

    /* JADX INFO: renamed from: a */
    public static C7030u0 m29519a(InterfaceC13406a<Context> interfaceC13406a, InterfaceC13406a<String> interfaceC13406a2, InterfaceC13406a<Integer> interfaceC13406a3) {
        return new C7030u0(interfaceC13406a, interfaceC13406a2, interfaceC13406a3);
    }

    /* JADX INFO: renamed from: c */
    public static C7028t0 m29520c(Context context, String str, int i10) {
        return new C7028t0(context, str, i10);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C7028t0 get() {
        return m29520c(this.f27688a.get(), this.f27689b.get(), this.f27690c.get().intValue());
    }
}
