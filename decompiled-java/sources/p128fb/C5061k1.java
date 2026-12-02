package p128fb;

import java.util.Iterator;

/* JADX INFO: renamed from: fb.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5061k1 extends AbstractC5037g1 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5067l1 f20279c;

    public C5061k1(C5067l1 c5067l1) {
        this.f20279c = c5067l1;
    }

    @Override // p128fb.AbstractC5043h1, p128fb.AbstractC5149z0
    /* JADX INFO: renamed from: d */
    public final AbstractC5014c2 mo23894d() {
        return mo23930i().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return mo23930i().listIterator(0);
    }

    @Override // p128fb.AbstractC5043h1
    /* JADX INFO: renamed from: j */
    public final AbstractC5025e1 mo23931j() {
        return new C5055j1(this);
    }

    @Override // p128fb.AbstractC5037g1
    /* JADX INFO: renamed from: q */
    public final AbstractC5031f1 mo23916q() {
        return this.f20279c;
    }
}
