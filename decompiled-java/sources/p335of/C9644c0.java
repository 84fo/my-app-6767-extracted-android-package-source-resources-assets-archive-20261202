package p335of;

import ag.InterfaceC0176a;
import ag.InterfaceC0177b;

/* JADX INFO: renamed from: of.c0 */
/* JADX INFO: loaded from: classes2.dex */
public class C9644c0<T> implements InterfaceC0177b<T> {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC0176a<Object> f36277c = new InterfaceC0176a() { // from class: of.a0
        @Override // ag.InterfaceC0176a
        /* JADX INFO: renamed from: a */
        public final void mo505a(InterfaceC0177b interfaceC0177b) {
            C9644c0.m38639b(interfaceC0177b);
        }
    };

    /* JADX INFO: renamed from: d */
    public static final InterfaceC0177b<Object> f36278d = new InterfaceC0177b() { // from class: of.b0
        @Override // ag.InterfaceC0177b
        public final Object get() {
            return C9644c0.m38638a();
        }
    };

    /* JADX INFO: renamed from: a */
    public InterfaceC0176a<T> f36279a;

    /* JADX INFO: renamed from: b */
    public volatile InterfaceC0177b<T> f36280b;

    public C9644c0(InterfaceC0176a<T> interfaceC0176a, InterfaceC0177b<T> interfaceC0177b) {
        this.f36279a = interfaceC0176a;
        this.f36280b = interfaceC0177b;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m38638a() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m38639b(InterfaceC0177b interfaceC0177b) {
    }

    /* JADX INFO: renamed from: c */
    public static <T> C9644c0<T> m38640c() {
        return new C9644c0<>(f36277c, f36278d);
    }

    /* JADX INFO: renamed from: d */
    public void m38641d(InterfaceC0177b<T> interfaceC0177b) {
        InterfaceC0176a<T> interfaceC0176a;
        if (this.f36280b != f36278d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            interfaceC0176a = this.f36279a;
            this.f36279a = null;
            this.f36280b = interfaceC0177b;
        }
        interfaceC0176a.mo505a(interfaceC0177b);
    }

    @Override // ag.InterfaceC0177b
    public T get() {
        return this.f36280b.get();
    }
}
