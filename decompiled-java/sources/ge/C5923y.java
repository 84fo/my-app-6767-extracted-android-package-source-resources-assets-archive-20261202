package ge;

/* JADX INFO: renamed from: ge.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C5923y implements InterfaceC5882d0 {

    /* JADX INFO: renamed from: c */
    public static final Object f23007c = new Object();

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC5882d0 f23008a;

    /* JADX INFO: renamed from: b */
    public volatile Object f23009b = f23007c;

    public C5923y(InterfaceC5882d0 interfaceC5882d0) {
        this.f23008a = interfaceC5882d0;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5882d0 m26150b(InterfaceC5882d0 interfaceC5882d0) {
        return interfaceC5882d0 instanceof C5923y ? interfaceC5882d0 : new C5923y(interfaceC5882d0);
    }

    @Override // ge.InterfaceC5884e0
    /* JADX INFO: renamed from: a */
    public final Object mo26074a() {
        Object objMo26074a;
        Object obj = this.f23009b;
        Object obj2 = f23007c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objMo26074a = this.f23009b;
                if (objMo26074a == obj2) {
                    objMo26074a = this.f23008a.mo26074a();
                    Object obj3 = this.f23009b;
                    if (obj3 != obj2 && obj3 != objMo26074a) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objMo26074a + ". This is likely due to a circular dependency.");
                    }
                    this.f23009b = objMo26074a;
                    this.f23008a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objMo26074a;
    }
}
