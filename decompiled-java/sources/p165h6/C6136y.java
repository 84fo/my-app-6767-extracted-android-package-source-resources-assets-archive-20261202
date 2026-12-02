package p165h6;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p190i6.InterfaceExecutorC6425a;

/* JADX INFO: renamed from: h6.y */
/* JADX INFO: loaded from: classes.dex */
public class C6136y implements InterfaceExecutorC6425a {

    /* JADX INFO: renamed from: b */
    public final Executor f23479b;

    /* JADX INFO: renamed from: c */
    public Runnable f23480c;

    /* JADX INFO: renamed from: a */
    public final ArrayDeque<a> f23478a = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    public final Object f23481d = new Object();

    /* JADX INFO: renamed from: h6.y$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C6136y f23482a;

        /* JADX INFO: renamed from: b */
        public final Runnable f23483b;

        public a(C6136y c6136y, Runnable runnable) {
            this.f23482a = c6136y;
            this.f23483b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f23483b.run();
                synchronized (this.f23482a.f23481d) {
                    this.f23482a.m26708b();
                }
            } catch (Throwable th2) {
                synchronized (this.f23482a.f23481d) {
                    this.f23482a.m26708b();
                    throw th2;
                }
            }
        }
    }

    public C6136y(Executor executor) {
        this.f23479b = executor;
    }

    /* JADX INFO: renamed from: b */
    public void m26708b() {
        a aVarPoll = this.f23478a.poll();
        this.f23480c = aVarPoll;
        if (aVarPoll != null) {
            this.f23479b.execute(aVarPoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f23481d) {
            try {
                this.f23478a.add(new a(this, runnable));
                if (this.f23480c == null) {
                    m26708b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
