package p047ce;

import java.util.concurrent.atomic.AtomicReference;
import p354p1.C9880t;

/* JADX INFO: renamed from: ce.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1576u0 {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference f6498a = new AtomicReference(null);

    /* JADX INFO: renamed from: a */
    public static InterfaceC1574t0 m8322a() {
        return (InterfaceC1574t0) f6498a.get();
    }

    /* JADX INFO: renamed from: b */
    public static void m8323b(InterfaceC1574t0 interfaceC1574t0) {
        AtomicReference atomicReference = f6498a;
        while (!C9880t.m39450a(atomicReference, null, interfaceC1574t0) && atomicReference.get() == null) {
        }
    }
}
