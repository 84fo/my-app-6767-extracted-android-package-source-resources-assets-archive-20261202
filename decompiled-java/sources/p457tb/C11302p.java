package p457tb;

import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: tb.p */
/* JADX INFO: loaded from: classes.dex */
public final class C11302p<T> implements InterfaceC11303q<T> {

    /* JADX INFO: renamed from: a */
    public final CountDownLatch f41665a = new CountDownLatch(1);

    public /* synthetic */ C11302p(C11300o c11300o) {
    }

    @Override // p457tb.InterfaceC11280e
    /* JADX INFO: renamed from: a */
    public final void mo44254a() {
        this.f41665a.countDown();
    }

    /* JADX INFO: renamed from: b */
    public final void m44288b() throws InterruptedException {
        this.f41665a.await();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m44289c(long j10, TimeUnit timeUnit) {
        return this.f41665a.await(j10, timeUnit);
    }

    @Override // p457tb.InterfaceC11282f
    public final void onFailure(@NonNull Exception exc) {
        this.f41665a.countDown();
    }

    @Override // p457tb.InterfaceC11284g
    public final void onSuccess(T t8) {
        this.f41665a.countDown();
    }
}
