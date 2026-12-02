package p457tb;

/* JADX INFO: renamed from: tb.x */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC11310x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11311y f41685a;

    public RunnableC11310x(C11311y c11311y) {
        this.f41685a = c11311y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f41685a.f41687b) {
            try {
                C11311y c11311y = this.f41685a;
                if (c11311y.f41688c != null) {
                    c11311y.f41688c.mo44254a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
