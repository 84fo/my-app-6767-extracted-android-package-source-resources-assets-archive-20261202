package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tb.w */
/* JADX INFO: loaded from: classes.dex */
public final class C11309w<TResult, TContinuationResult> implements InterfaceC11284g<TContinuationResult>, InterfaceC11282f, InterfaceC11280e, InterfaceC11287h0 {

    /* JADX INFO: renamed from: a */
    public final Executor f41682a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC11276c f41683b;

    /* JADX INFO: renamed from: c */
    public final C11299n0 f41684c;

    public C11309w(@NonNull Executor executor, @NonNull InterfaceC11276c interfaceC11276c, @NonNull C11299n0 c11299n0) {
        this.f41682a = executor;
        this.f41683b = interfaceC11276c;
        this.f41684c = c11299n0;
    }

    @Override // p457tb.InterfaceC11280e
    /* JADX INFO: renamed from: a */
    public final void mo44254a() {
        this.f41684c.m44281r();
    }

    @Override // p457tb.InterfaceC11287h0
    /* JADX INFO: renamed from: b */
    public final void mo44248b(@NonNull Task task) {
        this.f41682a.execute(new RunnableC11308v(this, task));
    }

    @Override // p457tb.InterfaceC11282f
    public final void onFailure(@NonNull Exception exc) {
        this.f41684c.m44279p(exc);
    }

    @Override // p457tb.InterfaceC11284g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f41684c.m44280q(tcontinuationresult);
    }

    @Override // p457tb.InterfaceC11287h0
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
