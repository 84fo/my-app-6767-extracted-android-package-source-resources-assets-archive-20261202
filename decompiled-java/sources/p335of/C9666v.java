package p335of;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p560xf.C12839a;
import p560xf.InterfaceC12840b;
import p560xf.InterfaceC12841c;
import p560xf.InterfaceC12842d;

/* JADX INFO: renamed from: of.v */
/* JADX INFO: loaded from: classes2.dex */
public class C9666v implements InterfaceC12842d, InterfaceC12841c {

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, ConcurrentHashMap<InterfaceC12840b<Object>, Executor>> f36329a = new HashMap();

    /* JADX INFO: renamed from: b */
    public Queue<C12839a<?>> f36330b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public final Executor f36331c;

    public C9666v(Executor executor) {
        this.f36331c = executor;
    }

    @Override // p560xf.InterfaceC12842d
    /* JADX INFO: renamed from: a */
    public <T> void mo38707a(Class<T> cls, InterfaceC12840b<? super T> interfaceC12840b) {
        mo38708b(cls, this.f36331c, interfaceC12840b);
    }

    @Override // p560xf.InterfaceC12842d
    /* JADX INFO: renamed from: b */
    public synchronized <T> void mo38708b(Class<T> cls, Executor executor, InterfaceC12840b<? super T> interfaceC12840b) {
        try {
            C9646d0.m38650b(cls);
            C9646d0.m38650b(interfaceC12840b);
            C9646d0.m38650b(executor);
            if (!this.f36329a.containsKey(cls)) {
                this.f36329a.put(cls, new ConcurrentHashMap<>());
            }
            this.f36329a.get(cls).put(interfaceC12840b, executor);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m38709d() {
        Queue<C12839a<?>> queue;
        synchronized (this) {
            try {
                queue = this.f36330b;
                if (queue != null) {
                    this.f36330b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (queue != null) {
            Iterator<C12839a<?>> it = queue.iterator();
            while (it.hasNext()) {
                m38711f(it.next());
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized Set<Map.Entry<InterfaceC12840b<Object>, Executor>> m38710e(C12839a<?> c12839a) {
        ConcurrentHashMap<InterfaceC12840b<Object>, Executor> concurrentHashMap;
        try {
            concurrentHashMap = this.f36329a.get(c12839a.m49159b());
        } catch (Throwable th2) {
            throw th2;
        }
        return concurrentHashMap == null ? Collections.EMPTY_SET : concurrentHashMap.entrySet();
    }

    /* JADX INFO: renamed from: f */
    public void m38711f(final C12839a<?> c12839a) {
        C9646d0.m38650b(c12839a);
        synchronized (this) {
            try {
                Queue<C12839a<?>> queue = this.f36330b;
                if (queue != null) {
                    queue.add(c12839a);
                    return;
                }
                for (final Map.Entry<InterfaceC12840b<Object>, Executor> entry : m38710e(c12839a)) {
                    entry.getValue().execute(new Runnable() { // from class: of.u
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((InterfaceC12840b) entry.getKey()).mo15044a(c12839a);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
