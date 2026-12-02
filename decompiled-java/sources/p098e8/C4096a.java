package p098e8;

import yt.InterfaceC13406a;

/* JADX INFO: renamed from: e8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4096a<T> implements InterfaceC13406a<T> {

    /* JADX INFO: renamed from: c */
    public static final Object f17099c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC13406a<T> f17100a;

    /* JADX INFO: renamed from: b */
    public volatile Object f17101b = f17099c;

    public C4096a(InterfaceC13406a<T> interfaceC13406a) {
        this.f17100a = interfaceC13406a;
    }

    /* JADX INFO: renamed from: a */
    public static <P extends InterfaceC13406a<T>, T> InterfaceC13406a<T> m20460a(P p8) {
        C4099d.m20464b(p8);
        return p8 instanceof C4096a ? p8 : new C4096a(p8);
    }

    /* JADX INFO: renamed from: b */
    public static Object m20461b(Object obj, Object obj2) {
        if (obj == f17099c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // yt.InterfaceC13406a
    public T get() {
        T t8;
        T t10 = (T) this.f17101b;
        Object obj = f17099c;
        if (t10 != obj) {
            return t10;
        }
        synchronized (this) {
            try {
                t8 = (T) this.f17101b;
                if (t8 == obj) {
                    t8 = this.f17100a.get();
                    this.f17101b = m20461b(this.f17101b, t8);
                    this.f17100a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t8;
    }
}
