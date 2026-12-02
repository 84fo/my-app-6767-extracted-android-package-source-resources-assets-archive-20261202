package cl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: cl.e */
/* JADX INFO: loaded from: classes2.dex */
public class C1670e implements InterfaceC1668c {

    /* JADX INFO: renamed from: a */
    public final Executor f7211a;

    /* JADX INFO: renamed from: b */
    public final Executor f7212b;

    /* JADX INFO: renamed from: cl.e$a */
    public static class a implements Executor {

        /* JADX INFO: renamed from: a */
        public Handler f7213a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f7213a.post(runnable);
        }
    }

    public C1670e(Executor executor, Executor executor2) {
        this.f7211a = executor;
        this.f7212b = executor2;
    }

    @Override // cl.InterfaceC1668c
    /* JADX INFO: renamed from: a */
    public Executor mo9072a() {
        return this.f7212b;
    }

    @Override // cl.InterfaceC1668c
    /* JADX INFO: renamed from: b */
    public Executor mo9073b() {
        return this.f7211a;
    }
}
