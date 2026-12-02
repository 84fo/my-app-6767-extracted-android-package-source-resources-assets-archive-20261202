package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tb.u */
/* JADX INFO: loaded from: classes.dex */
public final class C11307u implements InterfaceC11287h0 {

    /* JADX INFO: renamed from: a */
    public final Executor f41677a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC11276c f41678b;

    /* JADX INFO: renamed from: c */
    public final C11299n0 f41679c;

    public C11307u(@NonNull Executor executor, @NonNull InterfaceC11276c interfaceC11276c, @NonNull C11299n0 c11299n0) {
        this.f41677a = executor;
        this.f41678b = interfaceC11276c;
        this.f41679c = c11299n0;
    }

    @Override // p457tb.InterfaceC11287h0
    /* JADX INFO: renamed from: b */
    public final void mo44248b(@NonNull Task task) {
        this.f41677a.execute(new RunnableC11306t(this, task));
    }

    @Override // p457tb.InterfaceC11287h0
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
