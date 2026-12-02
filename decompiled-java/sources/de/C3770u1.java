package de;

import p457tb.C11292k;

/* JADX INFO: renamed from: de.u1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3770u1 extends AbstractRunnableC3761r1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11292k f15880b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractRunnableC3761r1 f15881c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3726g f15882d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3770u1(C3726g c3726g, C11292k c11292k, C11292k c11292k2, AbstractRunnableC3761r1 abstractRunnableC3761r1) {
        super(c11292k);
        this.f15882d = c3726g;
        this.f15880b = c11292k2;
        this.f15881c = abstractRunnableC3761r1;
    }

    @Override // de.AbstractRunnableC3761r1
    /* JADX INFO: renamed from: c */
    public final void mo8321c() {
        synchronized (this.f15882d.f15835f) {
            try {
                C3726g.m19304n(this.f15882d, this.f15880b);
                if (this.f15882d.f15840k.getAndIncrement() > 0) {
                    this.f15882d.f15831b.m19369d("Already connected to the service.", new Object[0]);
                }
                C3726g.m19306p(this.f15882d, this.f15881c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
