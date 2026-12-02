package p213j8;

import android.content.Context;
import java.util.concurrent.Executor;
import p070d8.InterfaceC3591e;
import p098e8.InterfaceC4097b;
import p241k8.InterfaceC6993c;
import p241k8.InterfaceC6995d;
import p267l8.InterfaceC7479b;
import p290m8.InterfaceC7899a;
import yt.InterfaceC13406a;

/* JADX INFO: renamed from: j8.s */
/* JADX INFO: loaded from: classes.dex */
public final class C6770s implements InterfaceC4097b<C6769r> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13406a<Context> f26158a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13406a<InterfaceC3591e> f26159b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13406a<InterfaceC6995d> f26160c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13406a<InterfaceC6775x> f26161d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC13406a<Executor> f26162e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC13406a<InterfaceC7479b> f26163f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC13406a<InterfaceC7899a> f26164g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC13406a<InterfaceC7899a> f26165h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC13406a<InterfaceC6993c> f26166i;

    public C6770s(InterfaceC13406a<Context> interfaceC13406a, InterfaceC13406a<InterfaceC3591e> interfaceC13406a2, InterfaceC13406a<InterfaceC6995d> interfaceC13406a3, InterfaceC13406a<InterfaceC6775x> interfaceC13406a4, InterfaceC13406a<Executor> interfaceC13406a5, InterfaceC13406a<InterfaceC7479b> interfaceC13406a6, InterfaceC13406a<InterfaceC7899a> interfaceC13406a7, InterfaceC13406a<InterfaceC7899a> interfaceC13406a8, InterfaceC13406a<InterfaceC6993c> interfaceC13406a9) {
        this.f26158a = interfaceC13406a;
        this.f26159b = interfaceC13406a2;
        this.f26160c = interfaceC13406a3;
        this.f26161d = interfaceC13406a4;
        this.f26162e = interfaceC13406a5;
        this.f26163f = interfaceC13406a6;
        this.f26164g = interfaceC13406a7;
        this.f26165h = interfaceC13406a8;
        this.f26166i = interfaceC13406a9;
    }

    /* JADX INFO: renamed from: a */
    public static C6770s m28707a(InterfaceC13406a<Context> interfaceC13406a, InterfaceC13406a<InterfaceC3591e> interfaceC13406a2, InterfaceC13406a<InterfaceC6995d> interfaceC13406a3, InterfaceC13406a<InterfaceC6775x> interfaceC13406a4, InterfaceC13406a<Executor> interfaceC13406a5, InterfaceC13406a<InterfaceC7479b> interfaceC13406a6, InterfaceC13406a<InterfaceC7899a> interfaceC13406a7, InterfaceC13406a<InterfaceC7899a> interfaceC13406a8, InterfaceC13406a<InterfaceC6993c> interfaceC13406a9) {
        return new C6770s(interfaceC13406a, interfaceC13406a2, interfaceC13406a3, interfaceC13406a4, interfaceC13406a5, interfaceC13406a6, interfaceC13406a7, interfaceC13406a8, interfaceC13406a9);
    }

    /* JADX INFO: renamed from: c */
    public static C6769r m28708c(Context context, InterfaceC3591e interfaceC3591e, InterfaceC6995d interfaceC6995d, InterfaceC6775x interfaceC6775x, Executor executor, InterfaceC7479b interfaceC7479b, InterfaceC7899a interfaceC7899a, InterfaceC7899a interfaceC7899a2, InterfaceC6993c interfaceC6993c) {
        return new C6769r(context, interfaceC3591e, interfaceC6995d, interfaceC6775x, executor, interfaceC7479b, interfaceC7899a, interfaceC7899a2, interfaceC6993c);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6769r get() {
        return m28708c(this.f26158a.get(), this.f26159b.get(), this.f26160c.get(), this.f26161d.get(), this.f26162e.get(), this.f26163f.get(), this.f26164g.get(), this.f26165h.get(), this.f26166i.get());
    }
}
