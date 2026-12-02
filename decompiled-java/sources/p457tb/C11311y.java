package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tb.y */
/* JADX INFO: loaded from: classes.dex */
public final class C11311y implements InterfaceC11287h0 {

    /* JADX INFO: renamed from: a */
    public final Executor f41686a;

    /* JADX INFO: renamed from: b */
    public final Object f41687b = new Object();

    /* JADX INFO: renamed from: c */
    public InterfaceC11280e f41688c;

    public C11311y(@NonNull Executor executor, @NonNull InterfaceC11280e interfaceC11280e) {
        this.f41686a = executor;
        this.f41688c = interfaceC11280e;
    }

    @Override // p457tb.InterfaceC11287h0
    /* JADX INFO: renamed from: b */
    public final void mo44248b(@NonNull Task task) {
        if (task.mo12268l()) {
            synchronized (this.f41687b) {
                try {
                    if (this.f41688c == null) {
                        return;
                    }
                    this.f41686a.execute(new RunnableC11310x(this));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p457tb.InterfaceC11287h0
    public final void zzc() {
        synchronized (this.f41687b) {
            this.f41688c = null;
        }
    }
}
