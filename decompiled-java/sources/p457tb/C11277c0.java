package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tb.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11277c0 implements InterfaceC11287h0 {

    /* JADX INFO: renamed from: a */
    public final Executor f41634a;

    /* JADX INFO: renamed from: b */
    public final Object f41635b = new Object();

    /* JADX INFO: renamed from: c */
    public InterfaceC11282f f41636c;

    public C11277c0(@NonNull Executor executor, @NonNull InterfaceC11282f interfaceC11282f) {
        this.f41634a = executor;
        this.f41636c = interfaceC11282f;
    }

    @Override // p457tb.InterfaceC11287h0
    /* JADX INFO: renamed from: b */
    public final void mo44248b(@NonNull Task task) {
        if (task.isSuccessful() || task.mo12268l()) {
            return;
        }
        synchronized (this.f41635b) {
            try {
                if (this.f41636c == null) {
                    return;
                }
                this.f41634a.execute(new RunnableC11275b0(this, task));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p457tb.InterfaceC11287h0
    public final void zzc() {
        synchronized (this.f41635b) {
            this.f41636c = null;
        }
    }
}
