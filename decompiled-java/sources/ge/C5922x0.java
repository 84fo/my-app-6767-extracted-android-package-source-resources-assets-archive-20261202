package ge;

import p457tb.C11292k;

/* JADX INFO: renamed from: ge.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5922x0 extends AbstractRunnableC5916u0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11292k f23004b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractRunnableC5916u0 f23005c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5885f f23006d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5922x0(C5885f c5885f, C11292k c11292k, C11292k c11292k2, AbstractRunnableC5916u0 abstractRunnableC5916u0) {
        super(c11292k);
        this.f23004b = c11292k2;
        this.f23005c = abstractRunnableC5916u0;
        this.f23006d = c5885f;
    }

    @Override // ge.AbstractRunnableC5916u0
    /* JADX INFO: renamed from: b */
    public final void mo26076b() {
        synchronized (this.f23006d.f22972f) {
            try {
                C5885f.m26091o(this.f23006d, this.f23004b);
                if (this.f23006d.f22978l.getAndIncrement() > 0) {
                    this.f23006d.f22968b.m26146c("Already connected to the service.", new Object[0]);
                }
                C5885f.m26093q(this.f23006d, this.f23005c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
