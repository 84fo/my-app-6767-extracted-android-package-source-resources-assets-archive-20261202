package ge;

/* JADX INFO: renamed from: ge.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5875a0 implements InterfaceC5925z {

    /* JADX INFO: renamed from: a */
    public final Object f22961a;

    public C5875a0(Object obj) {
        this.f22961a = obj;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5925z m26073b(Object obj) {
        if (obj != null) {
            return new C5875a0(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // ge.InterfaceC5884e0
    /* JADX INFO: renamed from: a */
    public final Object mo26074a() {
        return this.f22961a;
    }
}
