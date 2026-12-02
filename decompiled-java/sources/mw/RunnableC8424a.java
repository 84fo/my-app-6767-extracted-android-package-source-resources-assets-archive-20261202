package mw;

/* JADX INFO: renamed from: mw.a */
/* JADX INFO: loaded from: classes2.dex */
public class RunnableC8424a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C8432i f32212a = new C8432i();

    /* JADX INFO: renamed from: b */
    public final C8426c f32213b;

    public RunnableC8424a(C8426c c8426c) {
        this.f32213b = c8426c;
    }

    /* JADX INFO: renamed from: a */
    public void m34648a(C8437n c8437n, Object obj) {
        this.f32212a.m34672a(C8431h.m34670a(c8437n, obj));
        this.f32213b.m34655e().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        C8431h c8431hM34673b = this.f32212a.m34673b();
        if (c8431hM34673b == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f32213b.m34657g(c8431hM34673b);
    }
}
