package p467u2;

import android.os.CancellationSignal;

/* JADX INFO: renamed from: u2.e */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C11582e {

    /* JADX INFO: renamed from: a */
    public boolean f42396a;

    /* JADX INFO: renamed from: b */
    public a f42397b;

    /* JADX INFO: renamed from: c */
    public Object f42398c;

    /* JADX INFO: renamed from: d */
    public boolean f42399d;

    /* JADX INFO: renamed from: u2.e$a */
    public interface a {
        void onCancel();
    }

    /* JADX INFO: renamed from: a */
    public void m44979a() {
        synchronized (this) {
            try {
                if (this.f42396a) {
                    return;
                }
                this.f42396a = true;
                this.f42399d = true;
                a aVar = this.f42397b;
                Object obj = this.f42398c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th2) {
                        synchronized (this) {
                            this.f42399d = false;
                            notifyAll();
                            throw th2;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f42399d = false;
                    notifyAll();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m44980b(a aVar) {
        synchronized (this) {
            try {
                m44981c();
                if (this.f42397b == aVar) {
                    return;
                }
                this.f42397b = aVar;
                if (this.f42396a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m44981c() {
        while (this.f42399d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }
}
