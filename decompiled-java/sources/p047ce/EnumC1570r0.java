package p047ce;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ce.r0 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1570r0 implements InterfaceC1554j0 {
    INSTANCE;


    /* JADX INFO: renamed from: b */
    public static final AtomicReference f6485b = new AtomicReference(null);

    /* JADX INFO: renamed from: a */
    public final void m8320a(InterfaceC1556k0 interfaceC1556k0) {
        f6485b.set(interfaceC1556k0);
    }

    @Override // p047ce.InterfaceC1554j0
    public final InterfaceC1556k0 zza() {
        return (InterfaceC1556k0) f6485b.get();
    }
}
