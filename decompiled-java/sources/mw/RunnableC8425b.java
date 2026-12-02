package mw;

import android.util.Log;

/* JADX INFO: renamed from: mw.b */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC8425b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C8432i f32214a = new C8432i();

    /* JADX INFO: renamed from: b */
    public final C8426c f32215b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f32216c;

    public RunnableC8425b(C8426c c8426c) {
        this.f32215b = c8426c;
    }

    /* JADX INFO: renamed from: a */
    public void m34649a(C8437n c8437n, Object obj) {
        C8431h c8431hM34670a = C8431h.m34670a(c8437n, obj);
        synchronized (this) {
            try {
                this.f32214a.m34672a(c8431hM34670a);
                if (!this.f32216c) {
                    this.f32216c = true;
                    this.f32215b.m34655e().execute(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    C8431h c8431hM34674c = this.f32214a.m34674c(1000);
                    if (c8431hM34674c == null) {
                        synchronized (this) {
                            c8431hM34674c = this.f32214a.m34673b();
                            if (c8431hM34674c == null) {
                                this.f32216c = false;
                                this.f32216c = false;
                                return;
                            }
                        }
                    }
                    this.f32215b.m34657g(c8431hM34674c);
                } catch (InterruptedException e10) {
                    Log.w("Event", Thread.currentThread().getName() + " was interruppted", e10);
                    this.f32216c = false;
                    return;
                }
            } catch (Throwable th2) {
                this.f32216c = false;
                throw th2;
            }
        }
    }
}
