package p354p1;

import android.content.Context;
import android.view.OrientationEventListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: p1.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9848b0 {

    /* JADX INFO: renamed from: b */
    public final OrientationEventListener f37049b;

    /* JADX INFO: renamed from: a */
    public final Object f37048a = new Object();

    /* JADX INFO: renamed from: c */
    public final Map<b, c> f37050c = new HashMap();

    /* JADX INFO: renamed from: d */
    public boolean f37051d = false;

    /* JADX INFO: renamed from: p1.b0$a */
    public class a extends OrientationEventListener {

        /* JADX INFO: renamed from: a */
        public int f37052a;

        public a(Context context) {
            super(context);
            this.f37052a = -1;
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i10) {
            int iM39378b;
            ArrayList arrayList;
            if (i10 == -1 || this.f37052a == (iM39378b = C9848b0.m39378b(i10))) {
                return;
            }
            this.f37052a = iM39378b;
            synchronized (C9848b0.this.f37048a) {
                arrayList = new ArrayList(C9848b0.this.f37050c.values());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                ((c) obj).m39384c(iM39378b);
            }
        }
    }

    /* JADX INFO: renamed from: p1.b0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo39381a(int i10);
    }

    /* JADX INFO: renamed from: p1.b0$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final b f37054a;

        /* JADX INFO: renamed from: b */
        public final Executor f37055b;

        /* JADX INFO: renamed from: c */
        public final AtomicBoolean f37056c = new AtomicBoolean(true);

        public c(b bVar, Executor executor) {
            this.f37054a = bVar;
            this.f37055b = executor;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m39382a(c cVar, int i10) {
            if (cVar.f37056c.get()) {
                cVar.f37054a.mo39381a(i10);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m39383b() {
            this.f37056c.set(false);
        }

        /* JADX INFO: renamed from: c */
        public void m39384c(final int i10) {
            this.f37055b.execute(new Runnable() { // from class: p1.c0
                @Override // java.lang.Runnable
                public final void run() {
                    C9848b0.c.m39382a(this.f37058a, i10);
                }
            });
        }
    }

    public C9848b0(Context context) {
        this.f37049b = new a(context);
    }

    /* JADX INFO: renamed from: b */
    public static int m39378b(int i10) {
        if (i10 >= 315 || i10 < 45) {
            return 0;
        }
        if (i10 >= 225) {
            return 1;
        }
        return i10 >= 135 ? 2 : 3;
    }

    /* JADX INFO: renamed from: a */
    public boolean m39379a(Executor executor, b bVar) {
        synchronized (this.f37048a) {
            try {
                if (!this.f37049b.canDetectOrientation() && !this.f37051d) {
                    return false;
                }
                this.f37050c.put(bVar, new c(bVar, executor));
                this.f37049b.enable();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m39380c(b bVar) {
        synchronized (this.f37048a) {
            try {
                c cVar = this.f37050c.get(bVar);
                if (cVar != null) {
                    cVar.m39383b();
                    this.f37050c.remove(bVar);
                }
                if (this.f37050c.isEmpty()) {
                    this.f37049b.disable();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
