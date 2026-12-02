package p192i8;

import java.util.concurrent.Executor;
import p070d8.InterfaceC3591e;
import p098e8.InterfaceC4097b;
import p213j8.InterfaceC6775x;
import p241k8.InterfaceC6995d;
import p267l8.InterfaceC7479b;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: i8.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6452d implements InterfaceC4097b<C6451c> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<Executor> f25040a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13406a<InterfaceC3591e> f25041b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13406a<InterfaceC6775x> f25042c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13406a<InterfaceC6995d> f25043d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC13406a<InterfaceC7479b> f25044e;

    public C6452d(InterfaceC13406a<Executor> interfaceC13406a, InterfaceC13406a<InterfaceC3591e> interfaceC13406a2, InterfaceC13406a<InterfaceC6775x> interfaceC13406a3, InterfaceC13406a<InterfaceC6995d> interfaceC13406a4, InterfaceC13406a<InterfaceC7479b> interfaceC13406a5) {
        this.f25040a = interfaceC13406a;
        this.f25041b = interfaceC13406a2;
        this.f25042c = interfaceC13406a3;
        this.f25043d = interfaceC13406a4;
        this.f25044e = interfaceC13406a5;
    }

    /* JADX INFO: renamed from: a */
    public static C6452d m27598a(InterfaceC13406a<Executor> interfaceC13406a, InterfaceC13406a<InterfaceC3591e> interfaceC13406a2, InterfaceC13406a<InterfaceC6775x> interfaceC13406a3, InterfaceC13406a<InterfaceC6995d> interfaceC13406a4, InterfaceC13406a<InterfaceC7479b> interfaceC13406a5) {
        return new C6452d(interfaceC13406a, interfaceC13406a2, interfaceC13406a3, interfaceC13406a4, interfaceC13406a5);
    }

    /* JADX INFO: renamed from: c */
    public static C6451c m27599c(Executor executor, InterfaceC3591e interfaceC3591e, InterfaceC6775x interfaceC6775x, InterfaceC6995d interfaceC6995d, InterfaceC7479b interfaceC7479b) {
        return new C6451c(executor, interfaceC3591e, interfaceC6775x, interfaceC6995d, interfaceC7479b);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6451c get() {
        return m27599c(this.f25040a.get(), this.f25041b.get(), this.f25042c.get(), this.f25043d.get(), this.f25044e.get());
    }
}
