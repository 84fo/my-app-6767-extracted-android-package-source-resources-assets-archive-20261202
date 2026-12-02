package p128fb;

/* JADX INFO: renamed from: fb.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5108s0 implements InterfaceC5096q0 {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC5096q0 f20400b = new InterfaceC5096q0() { // from class: fb.r0
        @Override // p128fb.InterfaceC5096q0
        public final Object zza() {
            throw null;
        }
    };

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC5096q0 f20401a;

    public C5108s0(InterfaceC5096q0 interfaceC5096q0) {
        this.f20401a = interfaceC5096q0;
    }

    public final String toString() {
        Object obj = this.f20401a;
        if (obj == f20400b) {
            obj = "<supplier that returned null>";
        }
        return "Suppliers.memoize(" + String.valueOf(obj) + ")";
    }

    @Override // p128fb.InterfaceC5096q0
    public final Object zza() {
        throw null;
    }
}
