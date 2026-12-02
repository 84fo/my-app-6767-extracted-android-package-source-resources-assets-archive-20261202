package p412r8;

import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: r8.c */
/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class C10636c extends Thread {

    /* JADX INFO: renamed from: a */
    public final WeakReference<C10634a> f39633a;

    /* JADX INFO: renamed from: b */
    public final long f39634b;

    /* JADX INFO: renamed from: c */
    public final CountDownLatch f39635c = new CountDownLatch(1);

    /* JADX INFO: renamed from: d */
    public boolean f39636d = false;

    public C10636c(C10634a c10634a, long j10) {
        this.f39633a = new WeakReference<>(c10634a);
        this.f39634b = j10;
        start();
    }

    /* JADX INFO: renamed from: a */
    public final void m42017a() {
        C10634a c10634a = this.f39633a.get();
        if (c10634a != null) {
            c10634a.m42010c();
            this.f39636d = true;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f39635c.await(this.f39634b, TimeUnit.MILLISECONDS)) {
                return;
            }
            m42017a();
        } catch (InterruptedException unused) {
            m42017a();
        }
    }
}
