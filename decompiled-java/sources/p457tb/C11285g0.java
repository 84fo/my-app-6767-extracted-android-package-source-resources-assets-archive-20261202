package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tb.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11285g0<TResult, TContinuationResult> implements InterfaceC11284g<TContinuationResult>, InterfaceC11282f, InterfaceC11280e, InterfaceC11287h0 {

    /* JADX INFO: renamed from: a */
    public final Executor f41644a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC11290j f41645b;

    /* JADX INFO: renamed from: c */
    public final C11299n0 f41646c;

    public C11285g0(@NonNull Executor executor, @NonNull InterfaceC11290j interfaceC11290j, @NonNull C11299n0 c11299n0) {
        this.f41644a = executor;
        this.f41645b = interfaceC11290j;
        this.f41646c = c11299n0;
    }

    @Override // p457tb.InterfaceC11280e
    /* JADX INFO: renamed from: a */
    public final void mo44254a() {
        this.f41646c.m44281r();
    }

    @Override // p457tb.InterfaceC11287h0
    /* JADX INFO: renamed from: b */
    public final void mo44248b(@NonNull Task task) {
        this.f41644a.execute(new RunnableC11283f0(this, task));
    }

    @Override // p457tb.InterfaceC11282f
    public final void onFailure(@NonNull Exception exc) {
        this.f41646c.m44279p(exc);
    }

    @Override // p457tb.InterfaceC11284g
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f41646c.m44280q(tcontinuationresult);
    }

    @Override // p457tb.InterfaceC11287h0
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
