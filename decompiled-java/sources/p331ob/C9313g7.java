package p331ob;

import android.os.Process;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.g7 */
/* JADX INFO: loaded from: classes.dex */
public final class C9313g7 extends Thread {

    /* JADX INFO: renamed from: a */
    public final Object f35358a;

    /* JADX INFO: renamed from: b */
    public final BlockingQueue f35359b;

    /* JADX INFO: renamed from: c */
    public boolean f35360c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9330h7 f35361d;

    public C9313g7(C9330h7 c9330h7, String str, BlockingQueue blockingQueue) {
        Objects.requireNonNull(c9330h7);
        this.f35361d = c9330h7;
        this.f35360c = false;
        C9177s.m37507l(str);
        C9177s.m37507l(blockingQueue);
        this.f35358a = new Object();
        this.f35359b = blockingQueue;
        setName(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m37826a() {
        Object obj = this.f35358a;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m37827b() {
        C9330h7 c9330h7 = this.f35361d;
        synchronized (c9330h7.m37941B()) {
            try {
                if (!this.f35360c) {
                    c9330h7.m37942C().release();
                    c9330h7.m37941B().notifyAll();
                    if (this == c9330h7.m37955x()) {
                        c9330h7.m37956y(null);
                    } else if (this == c9330h7.m37957z()) {
                        c9330h7.m37940A(null);
                    } else {
                        c9330h7.f35744a.mo38001a().m37621o().m38561a("Current scheduler thread is neither worker nor network");
                    }
                    this.f35360c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m37828c(InterruptedException interruptedException) {
        this.f35361d.f35744a.mo38001a().m37624r().m38562b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z10 = false;
        while (!z10) {
            try {
                this.f35361d.m37942C().acquire();
                z10 = true;
            } catch (InterruptedException e10) {
                m37828c(e10);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f35359b;
                C9296f7 c9296f7 = (C9296f7) blockingQueue.poll();
                if (c9296f7 != null) {
                    Process.setThreadPriority(true != c9296f7.f35322b ? 10 : threadPriority);
                    c9296f7.run();
                } else {
                    Object obj = this.f35358a;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.f35361d.m37943D();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e11) {
                                m37828c(e11);
                            }
                        }
                    }
                    synchronized (this.f35361d.m37941B()) {
                        if (this.f35359b.peek() == null) {
                            m37827b();
                            m37827b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            m37827b();
            throw th2;
        }
    }
}
