package p335of;

import ag.InterfaceC0177b;

/* JADX INFO: renamed from: of.x */
/* JADX INFO: loaded from: classes2.dex */
public class C9668x<T> implements InterfaceC0177b<T> {

    /* JADX INFO: renamed from: c */
    public static final Object f36332c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile Object f36333a = f36332c;

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC0177b<T> f36334b;

    public C9668x(InterfaceC0177b<T> interfaceC0177b) {
        this.f36334b = interfaceC0177b;
    }

    @Override // ag.InterfaceC0177b
    public T get() {
        T t8;
        T t10 = (T) this.f36333a;
        Object obj = f36332c;
        if (t10 != obj) {
            return t10;
        }
        synchronized (this) {
            try {
                t8 = (T) this.f36333a;
                if (t8 == obj) {
                    t8 = this.f36334b.get();
                    this.f36333a = t8;
                    this.f36334b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t8;
    }
}
