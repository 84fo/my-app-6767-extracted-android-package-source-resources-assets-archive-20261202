package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tb.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11281e0 implements InterfaceC11287h0 {

    /* JADX INFO: renamed from: a */
    public final Executor f41639a;

    /* JADX INFO: renamed from: b */
    public final Object f41640b = new Object();

    /* JADX INFO: renamed from: c */
    public InterfaceC11284g f41641c;

    public C11281e0(@NonNull Executor executor, @NonNull InterfaceC11284g interfaceC11284g) {
        this.f41639a = executor;
        this.f41641c = interfaceC11284g;
    }

    @Override // p457tb.InterfaceC11287h0
    /* JADX INFO: renamed from: b */
    public final void mo44248b(@NonNull Task task) {
        if (task.isSuccessful()) {
            synchronized (this.f41640b) {
                try {
                    if (this.f41641c == null) {
                        return;
                    }
                    this.f41639a.execute(new RunnableC11279d0(this, task));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p457tb.InterfaceC11287h0
    public final void zzc() {
        synchronized (this.f41640b) {
            this.f41641c = null;
        }
    }
}
