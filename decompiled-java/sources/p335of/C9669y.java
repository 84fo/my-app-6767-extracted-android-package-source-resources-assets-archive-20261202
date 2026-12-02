package p335of;

import ag.InterfaceC0177b;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: of.y */
/* JADX INFO: loaded from: classes2.dex */
public class C9669y<T> implements InterfaceC0177b<Set<T>> {

    /* JADX INFO: renamed from: b */
    public volatile Set<T> f36336b = null;

    /* JADX INFO: renamed from: a */
    public volatile Set<InterfaceC0177b<T>> f36335a = Collections.newSetFromMap(new ConcurrentHashMap());

    public C9669y(Collection<InterfaceC0177b<T>> collection) {
        this.f36335a.addAll(collection);
    }

    /* JADX INFO: renamed from: b */
    public static C9669y<?> m38712b(Collection<InterfaceC0177b<?>> collection) {
        return new C9669y<>((Set) collection);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m38713a(InterfaceC0177b<T> interfaceC0177b) {
        try {
            if (this.f36336b == null) {
                this.f36335a.add(interfaceC0177b);
            } else {
                this.f36336b.add(interfaceC0177b.get());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // ag.InterfaceC0177b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.f36336b == null) {
            synchronized (this) {
                try {
                    if (this.f36336b == null) {
                        this.f36336b = Collections.newSetFromMap(new ConcurrentHashMap());
                        m38715d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return Collections.unmodifiableSet(this.f36336b);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m38715d() {
        try {
            Iterator<InterfaceC0177b<T>> it = this.f36335a.iterator();
            while (it.hasNext()) {
                this.f36336b.add(it.next().get());
            }
            this.f36335a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
