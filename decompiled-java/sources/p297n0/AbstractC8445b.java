package p297n0;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import p144g0.C5557s;
import p549x2.C12778g;

/* JADX INFO: renamed from: n0.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8445b implements InterfaceC8443a3<List<C5557s>> {

    /* JADX INFO: renamed from: c */
    public List<C5557s> f32314c;

    /* JADX INFO: renamed from: a */
    public final Object f32312a = new Object();

    /* JADX INFO: renamed from: b */
    public final List<a> f32313b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d */
    public Throwable f32315d = null;

    /* JADX INFO: renamed from: e */
    public boolean f32316e = false;

    /* JADX INFO: renamed from: n0.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Executor f32317a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC8443a3.a<? super List<C5557s>> f32318b;

        public a(Executor executor, InterfaceC8443a3.a<? super List<C5557s>> aVar) {
            this.f32317a = executor;
            this.f32318b = aVar;
        }
    }

    public AbstractC8445b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C5557s.m25302a(it.next()));
        }
        this.f32314c = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m34714a(Throwable th2, a aVar, List list) {
        if (th2 != null) {
            aVar.f32318b.onError(th2);
        } else {
            aVar.f32318b.mo1613a(list);
        }
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: c */
    public void mo32254c(Executor executor, InterfaceC8443a3.a<? super List<C5557s>> aVar) {
        List<C5557s> listUnmodifiableList;
        Throwable th2;
        C12778g.m48587g(executor);
        C12778g.m48587g(aVar);
        this.f32313b.add(new a(executor, aVar));
        synchronized (this.f32312a) {
            try {
                if (!this.f32316e && !this.f32313b.isEmpty()) {
                    Log.i("CameraPresenceSrc", "First observer added. Starting monitoring.");
                    this.f32316e = true;
                    mo34716g();
                }
                listUnmodifiableList = Collections.unmodifiableList(this.f32314c);
                th2 = this.f32315d;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        m34715f(new a(executor, aVar), listUnmodifiableList, th2);
    }

    @Override // p297n0.InterfaceC8443a3
    /* JADX INFO: renamed from: d */
    public void mo32255d(InterfaceC8443a3.a<? super List<C5557s>> aVar) {
        a next;
        C12778g.m48587g(aVar);
        Iterator<a> it = this.f32313b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!next.f32318b.equals(aVar));
        if (next != null) {
            this.f32313b.remove(next);
        }
        synchronized (this.f32312a) {
            try {
                if (this.f32316e && this.f32313b.isEmpty()) {
                    Log.i("CameraPresenceSrc", "Last observer removed. Stopping monitoring.");
                    this.f32316e = false;
                    mo34717h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m34715f(final a aVar, final List<C5557s> list, final Throwable th2) {
        aVar.f32317a.execute(new Runnable() { // from class: n0.a
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC8445b.m34714a(th2, aVar, list);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo34716g();

    /* JADX INFO: renamed from: h */
    public abstract void mo34717h();

    /* JADX INFO: renamed from: i */
    public void m34718i(List<C5557s> list) {
        m34720k(list, null);
    }

    /* JADX INFO: renamed from: j */
    public void m34719j(Throwable th2) {
        m34720k(null, th2);
    }

    /* JADX INFO: renamed from: k */
    public final void m34720k(List<C5557s> list, Throwable th2) {
        boolean z10;
        List<C5557s> listUnmodifiableList;
        Throwable th3;
        synchronized (this.f32312a) {
            try {
                if (th2 != null) {
                    z10 = this.f32315d == null || !this.f32314c.isEmpty();
                    this.f32315d = th2;
                    this.f32314c = Collections.EMPTY_LIST;
                } else {
                    C12778g.m48587g(list);
                    boolean z11 = (this.f32315d == null && this.f32314c.equals(list)) ? false : true;
                    this.f32315d = null;
                    this.f32314c = list;
                    z10 = z11;
                }
                listUnmodifiableList = Collections.unmodifiableList(this.f32314c);
                th3 = this.f32315d;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        if (z10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Data changed. Notifying ");
            sb2.append(this.f32313b.size());
            sb2.append(" observers. Error: ");
            sb2.append(th3 != null);
            Log.d("CameraPresenceSrc", sb2.toString());
            Iterator<a> it = this.f32313b.iterator();
            while (it.hasNext()) {
                m34715f(it.next(), listUnmodifiableList, th3);
            }
        }
    }
}
