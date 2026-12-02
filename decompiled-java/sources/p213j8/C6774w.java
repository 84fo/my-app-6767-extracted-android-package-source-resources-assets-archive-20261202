package p213j8;

import java.util.concurrent.Executor;
import p098e8.InterfaceC4097b;
import p241k8.InterfaceC6995d;
import p267l8.InterfaceC7479b;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: j8.w */
/* JADX INFO: loaded from: classes.dex */
public final class C6774w implements InterfaceC4097b<C6773v> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<Executor> f26173a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13406a<InterfaceC6995d> f26174b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13406a<InterfaceC6775x> f26175c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13406a<InterfaceC7479b> f26176d;

    public C6774w(InterfaceC13406a<Executor> interfaceC13406a, InterfaceC13406a<InterfaceC6995d> interfaceC13406a2, InterfaceC13406a<InterfaceC6775x> interfaceC13406a3, InterfaceC13406a<InterfaceC7479b> interfaceC13406a4) {
        this.f26173a = interfaceC13406a;
        this.f26174b = interfaceC13406a2;
        this.f26175c = interfaceC13406a3;
        this.f26176d = interfaceC13406a4;
    }

    /* JADX INFO: renamed from: a */
    public static C6774w m28713a(InterfaceC13406a<Executor> interfaceC13406a, InterfaceC13406a<InterfaceC6995d> interfaceC13406a2, InterfaceC13406a<InterfaceC6775x> interfaceC13406a3, InterfaceC13406a<InterfaceC7479b> interfaceC13406a4) {
        return new C6774w(interfaceC13406a, interfaceC13406a2, interfaceC13406a3, interfaceC13406a4);
    }

    /* JADX INFO: renamed from: c */
    public static C6773v m28714c(Executor executor, InterfaceC6995d interfaceC6995d, InterfaceC6775x interfaceC6775x, InterfaceC7479b interfaceC7479b) {
        return new C6773v(executor, interfaceC6995d, interfaceC6775x, interfaceC7479b);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6773v get() {
        return m28714c(this.f26173a.get(), this.f26174b.get(), this.f26175c.get(), this.f26176d.get());
    }
}
