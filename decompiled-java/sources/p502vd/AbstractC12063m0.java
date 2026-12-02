package p502vd;

import ge.AbstractRunnableC5916u0;
import ge.C5887g;
import p457tb.C11292k;

/* JADX INFO: renamed from: vd.m0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12063m0 extends AbstractRunnableC5916u0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12066n0 f44091b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC12063m0(C12066n0 c12066n0, C11292k c11292k) {
        super(c11292k);
        this.f44091b = c12066n0;
    }

    @Override // ge.AbstractRunnableC5916u0
    /* JADX INFO: renamed from: a */
    public final void mo26148a(Exception exc) {
        if (!(exc instanceof C5887g)) {
            super.mo26148a(exc);
        } else if (C12066n0.m46636j(this.f44091b)) {
            super.mo26148a(new C12029b(-2, exc));
        } else {
            super.mo26148a(new C12029b(-9, exc));
        }
    }
}
