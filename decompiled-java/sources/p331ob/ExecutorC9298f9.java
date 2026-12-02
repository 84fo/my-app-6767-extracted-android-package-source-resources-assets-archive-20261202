package p331ob;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ob.f9 */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC9298f9 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9566va f35328a;

    public ExecutorC9298f9(C9566va c9566va) {
        Objects.requireNonNull(c9566va);
        this.f35328a = c9566va;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f35328a.f35744a.mo38002b().m37951t(runnable);
    }
}
