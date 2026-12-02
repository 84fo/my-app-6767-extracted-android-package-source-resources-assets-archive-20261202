package p331ob;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ob.qb */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC9486qb extends AbstractBinderC9378k5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f35858a;

    public BinderC9486qb(C9616yc c9616yc, AtomicReference atomicReference) {
        this.f35858a = atomicReference;
        Objects.requireNonNull(c9616yc);
    }

    @Override // p331ob.InterfaceC9395l5
    /* JADX INFO: renamed from: D0 */
    public final void mo37971D0(List list) {
        AtomicReference atomicReference = this.f35858a;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }
}
