package p619zd;

import p457tb.C11292k;

/* JADX INFO: renamed from: zd.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C13813m extends AbstractRunnableC13810j {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11292k f50224b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractRunnableC13810j f50225c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C13820t f50226d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13813m(C13820t c13820t, C11292k c11292k, C11292k c11292k2, AbstractRunnableC13810j abstractRunnableC13810j) {
        super(c11292k);
        this.f50224b = c11292k2;
        this.f50225c = abstractRunnableC13810j;
        this.f50226d = c13820t;
    }

    @Override // p619zd.AbstractRunnableC13810j
    /* JADX INFO: renamed from: a */
    public final void mo50391a() {
        synchronized (this.f50226d.f50238f) {
            try {
                C13820t.m52344n(this.f50226d, this.f50224b);
                if (this.f50226d.f50243k.getAndIncrement() > 0) {
                    this.f50226d.f50234b.m52329c("Already connected to the service.", new Object[0]);
                }
                C13820t.m52346p(this.f50226d, this.f50225c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
