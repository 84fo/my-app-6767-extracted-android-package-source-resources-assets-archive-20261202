package mw;

/* JADX INFO: renamed from: mw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C8432i {

    /* JADX INFO: renamed from: a */
    public C8431h f32266a;

    /* JADX INFO: renamed from: b */
    public C8431h f32267b;

    /* JADX INFO: renamed from: a */
    public synchronized void m34672a(C8431h c8431h) {
        try {
            if (c8431h == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            C8431h c8431h2 = this.f32267b;
            if (c8431h2 != null) {
                c8431h2.f32265c = c8431h;
                this.f32267b = c8431h;
            } else {
                if (this.f32266a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f32267b = c8431h;
                this.f32266a = c8431h;
            }
            notifyAll();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized C8431h m34673b() {
        C8431h c8431h;
        c8431h = this.f32266a;
        if (c8431h != null) {
            C8431h c8431h2 = c8431h.f32265c;
            this.f32266a = c8431h2;
            if (c8431h2 == null) {
                this.f32267b = null;
            }
        }
        return c8431h;
    }

    /* JADX INFO: renamed from: c */
    public synchronized C8431h m34674c(int i10) {
        try {
            if (this.f32266a == null) {
                wait(i10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return m34673b();
    }
}
