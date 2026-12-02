package p543wt;

import tt.InterfaceC11562a;

/* JADX INFO: renamed from: wt.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C12696c<T> implements InterfaceC12702i<T>, InterfaceC11562a<T> {

    /* JADX INFO: renamed from: c */
    public static final Object f46244c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC12702i<T> f46245a;

    /* JADX INFO: renamed from: b */
    public volatile Object f46246b = f46244c;

    public C12696c(InterfaceC12702i<T> interfaceC12702i) {
        this.f46245a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: b */
    public static <T> InterfaceC11562a<T> m48399b(InterfaceC12702i<T> interfaceC12702i) {
        return interfaceC12702i instanceof InterfaceC11562a ? (InterfaceC11562a) interfaceC12702i : new C12696c((InterfaceC12702i) C12701h.m48412b(interfaceC12702i));
    }

    /* JADX INFO: renamed from: c */
    public static <T> InterfaceC12702i<T> m48400c(InterfaceC12702i<T> interfaceC12702i) {
        C12701h.m48412b(interfaceC12702i);
        return interfaceC12702i instanceof C12696c ? interfaceC12702i : new C12696c(interfaceC12702i);
    }

    /* JADX INFO: renamed from: d */
    private static Object m48401d(Object obj, Object obj2) {
        if (obj == f46244c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    /* JADX INFO: renamed from: a */
    public final synchronized Object m48402a() {
        Object obj;
        obj = this.f46246b;
        if (obj == f46244c) {
            obj = this.f46245a.get();
            this.f46246b = m48401d(this.f46246b, obj);
            this.f46245a = null;
        }
        return obj;
    }

    @Override // yt.InterfaceC13406a
    public T get() {
        T t8 = (T) this.f46246b;
        return t8 == f46244c ? (T) m48402a() : t8;
    }
}
