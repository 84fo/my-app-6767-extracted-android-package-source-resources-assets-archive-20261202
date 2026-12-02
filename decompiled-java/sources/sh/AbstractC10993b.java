package sh;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: renamed from: sh.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10993b {

    /* JADX INFO: renamed from: c */
    public Handler f40653c;

    /* JADX INFO: renamed from: b */
    public c f40652b = c.IDLE;

    /* JADX INFO: renamed from: d */
    public InterfaceC10992a f40654d = new a();

    /* JADX INFO: renamed from: e */
    public Runnable f40655e = new b();

    /* JADX INFO: renamed from: a */
    public Queue<InterfaceC10994c> f40651a = new ArrayBlockingQueue(20);

    /* JADX INFO: renamed from: sh.b$a */
    public class a implements InterfaceC10992a {
        public a() {
        }

        @Override // sh.InterfaceC10992a
        /* JADX INFO: renamed from: a */
        public void mo43305a() {
            AbstractC10993b.this.f40652b = c.IDLE;
            AbstractC10993b.this.m43308c();
        }
    }

    /* JADX INFO: renamed from: sh.b$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC10993b.this.m43308c();
        }
    }

    /* JADX INFO: renamed from: sh.b$c */
    public enum c {
        IDLE,
        PROCESSING
    }

    public AbstractC10993b() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
        }
        this.f40653c = new Handler();
    }

    /* JADX INFO: renamed from: b */
    public void m43307b(InterfaceC10994c interfaceC10994c) {
        try {
            this.f40651a.add(interfaceC10994c);
        } catch (IllegalStateException unused) {
            Log.e("RbxBlockingQueue", "Queue full! Cannot add more reports.");
        }
        m43308c();
    }

    /* JADX INFO: renamed from: c */
    public void m43308c() {
        c cVar = this.f40652b;
        c cVar2 = c.IDLE;
        if (cVar == cVar2) {
            this.f40652b = c.PROCESSING;
            InterfaceC10994c interfaceC10994cPeek = this.f40651a.peek();
            if (interfaceC10994cPeek == null || !interfaceC10994cPeek.mo43311b()) {
                this.f40652b = cVar2;
                this.f40653c.removeCallbacks(this.f40655e);
                if (this.f40651a.size() > 0) {
                    this.f40653c.postDelayed(this.f40655e, 10000L);
                    return;
                }
                return;
            }
            InterfaceC10994c interfaceC10994cPoll = this.f40651a.poll();
            if (interfaceC10994cPoll != null) {
                interfaceC10994cPoll.mo43310a(this.f40654d);
            } else {
                this.f40652b = cVar2;
            }
        }
    }
}
