package p047ce;

/* JADX INFO: renamed from: ce.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC1586z0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1543e f6510a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f6511b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f6512c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1535a1 f6513d;

    public RunnableC1586z0(C1535a1 c1535a1, AbstractC1543e abstractC1543e, int i10, int i11) {
        this.f6513d = c1535a1;
        this.f6510a = abstractC1543e;
        this.f6511b = i10;
        this.f6512c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1535a1 c1535a1 = this.f6513d;
        AbstractC1543e abstractC1543e = this.f6510a;
        c1535a1.m8269j(new C1547g(abstractC1543e.mo8297h(), this.f6511b, this.f6512c, abstractC1543e.mo8291a(), abstractC1543e.mo8299j(), abstractC1543e.mo8301l(), abstractC1543e.mo8300k(), abstractC1543e.mo8296g(), abstractC1543e.mo8302m()));
    }
}
