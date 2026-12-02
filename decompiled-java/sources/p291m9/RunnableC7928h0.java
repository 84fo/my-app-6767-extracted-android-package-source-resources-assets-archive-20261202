package p291m9;

/* JADX INFO: renamed from: m9.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7928h0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7931i0 f29939a;

    public RunnableC7928h0(C7931i0 c7931i0) {
        this.f29939a = c7931i0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7934j0 c7934j0 = this.f29939a.f29941a;
        c7934j0.f29944b.disconnect(c7934j0.f29944b.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
