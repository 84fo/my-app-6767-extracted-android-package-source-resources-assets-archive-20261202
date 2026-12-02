package p457tb;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: tb.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC11301o0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11299n0 f41663a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Callable f41664b;

    public RunnableC11301o0(C11299n0 c11299n0, Callable callable) {
        this.f41663a = c11299n0;
        this.f41664b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f41663a.m44280q(this.f41664b.call());
        } catch (Exception e10) {
            this.f41663a.m44279p(e10);
        } catch (Throwable th2) {
            this.f41663a.m44279p(new RuntimeException(th2));
        }
    }
}
