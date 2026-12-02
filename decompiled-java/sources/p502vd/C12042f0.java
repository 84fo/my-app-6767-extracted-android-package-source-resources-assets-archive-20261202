package p502vd;

import android.content.Context;
import ge.AbstractRunnableC5916u0;
import ge.C5893j;
import p457tb.C11292k;

/* JADX INFO: renamed from: vd.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12042f0 extends AbstractRunnableC5916u0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f44049b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C12066n0 f44050c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12042f0(C12066n0 c12066n0, C11292k c11292k, Context context) {
        super(c11292k);
        this.f44049b = context;
        this.f44050c = c12066n0;
    }

    @Override // ge.AbstractRunnableC5916u0
    /* JADX INFO: renamed from: b */
    public final void mo26076b() {
        this.f44050c.f44095c.m44266e(Integer.valueOf(C5893j.m26113a(this.f44049b)));
    }
}
