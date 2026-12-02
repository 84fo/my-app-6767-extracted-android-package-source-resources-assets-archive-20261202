package p467u2;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p549x2.C12778g;

/* JADX INFO: renamed from: u2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C11585h {

    /* JADX INFO: renamed from: u2.h$a */
    public static class a implements Executor {

        /* JADX INFO: renamed from: a */
        public final Handler f42401a;

        public a(Handler handler) {
            this.f42401a = (Handler) C12778g.m48587g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f42401a.post((Runnable) C12778g.m48587g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f42401a + " is shutting down");
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m44984a(Handler handler) {
        return new a(handler);
    }
}
