package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: tb.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11273a0 implements InterfaceC11287h0 {

    /* JADX INFO: renamed from: a */
    public final Executor f41628a;

    /* JADX INFO: renamed from: b */
    public final Object f41629b = new Object();

    /* JADX INFO: renamed from: c */
    public OnCompleteListener f41630c;

    public C11273a0(@NonNull Executor executor, @NonNull OnCompleteListener onCompleteListener) {
        this.f41628a = executor;
        this.f41630c = onCompleteListener;
    }

    @Override // p457tb.InterfaceC11287h0
    /* JADX INFO: renamed from: b */
    public final void mo44248b(@NonNull Task task) {
        synchronized (this.f41629b) {
            try {
                if (this.f41630c == null) {
                    return;
                }
                this.f41628a.execute(new RunnableC11312z(this, task));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p457tb.InterfaceC11287h0
    public final void zzc() {
        synchronized (this.f41629b) {
            this.f41630c = null;
        }
    }
}
