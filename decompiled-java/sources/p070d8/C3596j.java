package p070d8;

import android.content.Context;
import p098e8.InterfaceC4097b;
import p290m8.InterfaceC7899a;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: d8.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3596j implements InterfaceC4097b<C3595i> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<Context> f15582a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13406a<InterfaceC7899a> f15583b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13406a<InterfaceC7899a> f15584c;

    public C3596j(InterfaceC13406a<Context> interfaceC13406a, InterfaceC13406a<InterfaceC7899a> interfaceC13406a2, InterfaceC13406a<InterfaceC7899a> interfaceC13406a3) {
        this.f15582a = interfaceC13406a;
        this.f15583b = interfaceC13406a2;
        this.f15584c = interfaceC13406a3;
    }

    /* JADX INFO: renamed from: a */
    public static C3596j m19092a(InterfaceC13406a<Context> interfaceC13406a, InterfaceC13406a<InterfaceC7899a> interfaceC13406a2, InterfaceC13406a<InterfaceC7899a> interfaceC13406a3) {
        return new C3596j(interfaceC13406a, interfaceC13406a2, interfaceC13406a3);
    }

    /* JADX INFO: renamed from: c */
    public static C3595i m19093c(Context context, InterfaceC7899a interfaceC7899a, InterfaceC7899a interfaceC7899a2) {
        return new C3595i(context, interfaceC7899a, interfaceC7899a2);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3595i get() {
        return m19093c(this.f15582a.get(), this.f15583b.get(), this.f15584c.get());
    }
}
