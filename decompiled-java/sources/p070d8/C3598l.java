package p070d8;

import android.content.Context;
import p098e8.InterfaceC4097b;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: d8.l */
/* JADX INFO: loaded from: classes.dex */
public final class C3598l implements InterfaceC4097b<C3597k> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<Context> f15590a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13406a<C3595i> f15591b;

    public C3598l(InterfaceC13406a<Context> interfaceC13406a, InterfaceC13406a<C3595i> interfaceC13406a2) {
        this.f15590a = interfaceC13406a;
        this.f15591b = interfaceC13406a2;
    }

    /* JADX INFO: renamed from: a */
    public static C3598l m19099a(InterfaceC13406a<Context> interfaceC13406a, InterfaceC13406a<C3595i> interfaceC13406a2) {
        return new C3598l(interfaceC13406a, interfaceC13406a2);
    }

    /* JADX INFO: renamed from: c */
    public static C3597k m19100c(Context context, Object obj) {
        return new C3597k(context, (C3595i) obj);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3597k get() {
        return m19100c(this.f15590a.get(), this.f15591b.get());
    }
}
