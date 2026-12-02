package p331ob;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ob.rb */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC9503rb extends AbstractBinderC9429n5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f35889a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9616yc f35890b;

    public BinderC9503rb(C9616yc c9616yc, AtomicReference atomicReference) {
        this.f35889a = atomicReference;
        Objects.requireNonNull(c9616yc);
        this.f35890b = c9616yc;
    }

    @Override // p331ob.InterfaceC9446o5
    /* JADX INFO: renamed from: H1 */
    public final void mo38060H1(C9286ee c9286ee) {
        AtomicReference atomicReference = this.f35889a;
        synchronized (atomicReference) {
            this.f35890b.f35744a.mo38001a().m37629w().m38562b("[sgtm] Got upload batches from service. count", Integer.valueOf(c9286ee.f35309f.size()));
            atomicReference.set(c9286ee);
            atomicReference.notifyAll();
        }
    }
}
