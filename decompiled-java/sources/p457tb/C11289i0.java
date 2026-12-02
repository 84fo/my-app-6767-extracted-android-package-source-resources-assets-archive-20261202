package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: renamed from: tb.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11289i0 {

    /* JADX INFO: renamed from: a */
    public final Object f41647a = new Object();

    /* JADX INFO: renamed from: b */
    public Queue f41648b;

    /* JADX INFO: renamed from: c */
    public boolean f41649c;

    /* JADX INFO: renamed from: a */
    public final void m44259a(@NonNull InterfaceC11287h0 interfaceC11287h0) {
        synchronized (this.f41647a) {
            try {
                if (this.f41648b == null) {
                    this.f41648b = new ArrayDeque();
                }
                this.f41648b.add(interfaceC11287h0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m44260b(@NonNull Task task) {
        InterfaceC11287h0 interfaceC11287h0;
        synchronized (this.f41647a) {
            if (this.f41648b != null && !this.f41649c) {
                this.f41649c = true;
                while (true) {
                    synchronized (this.f41647a) {
                        try {
                            interfaceC11287h0 = (InterfaceC11287h0) this.f41648b.poll();
                            if (interfaceC11287h0 == null) {
                                this.f41649c = false;
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    interfaceC11287h0.mo44248b(task);
                }
            }
        }
    }
}
