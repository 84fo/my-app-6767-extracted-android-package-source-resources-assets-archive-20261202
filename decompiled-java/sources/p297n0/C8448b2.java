package p297n0;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: n0.b2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8448b2 {

    /* JADX INFO: renamed from: a */
    public static final Object f32331a = new Object();

    /* JADX INFO: renamed from: b */
    public static final Map<Object, InterfaceC8494j0> f32332b = new HashMap();

    /* JADX INFO: renamed from: a */
    public static InterfaceC8494j0 m34722a(Object obj) {
        InterfaceC8494j0 interfaceC8494j0;
        synchronized (f32331a) {
            interfaceC8494j0 = f32332b.get(obj);
        }
        return interfaceC8494j0 == null ? InterfaceC8494j0.f32477a : interfaceC8494j0;
    }
}
