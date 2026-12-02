package mw;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: renamed from: mw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class HandlerC8429f extends Handler {

    /* JADX INFO: renamed from: a */
    public final C8432i f32256a;

    /* JADX INFO: renamed from: b */
    public final int f32257b;

    /* JADX INFO: renamed from: c */
    public final C8426c f32258c;

    /* JADX INFO: renamed from: d */
    public boolean f32259d;

    public HandlerC8429f(C8426c c8426c, Looper looper, int i10) {
        super(looper);
        this.f32258c = c8426c;
        this.f32257b = i10;
        this.f32256a = new C8432i();
    }

    /* JADX INFO: renamed from: a */
    public void m34669a(C8437n c8437n, Object obj) {
        C8431h c8431hM34670a = C8431h.m34670a(c8437n, obj);
        synchronized (this) {
            try {
                this.f32256a.m34672a(c8431hM34670a);
                if (!this.f32259d) {
                    this.f32259d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new C8428e("Could not send handler message");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                C8431h c8431hM34673b = this.f32256a.m34673b();
                if (c8431hM34673b == null) {
                    synchronized (this) {
                        c8431hM34673b = this.f32256a.m34673b();
                        if (c8431hM34673b == null) {
                            this.f32259d = false;
                            return;
                        }
                    }
                }
                this.f32258c.m34657g(c8431hM34673b);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f32257b);
            if (!sendMessage(obtainMessage())) {
                throw new C8428e("Could not send handler message");
            }
            this.f32259d = true;
        } catch (Throwable th2) {
            this.f32259d = false;
            throw th2;
        }
    }
}
