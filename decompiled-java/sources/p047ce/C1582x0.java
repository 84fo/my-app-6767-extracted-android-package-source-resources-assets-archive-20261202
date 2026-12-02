package p047ce;

import android.content.Context;
import de.C3748n0;

/* JADX INFO: renamed from: ce.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1582x0 {

    /* JADX INFO: renamed from: a */
    public static InterfaceC1572s0 f6503a;

    /* JADX INFO: renamed from: a */
    public static synchronized InterfaceC1572s0 m8334a(Context context) {
        try {
            if (f6503a == null) {
                C1546f0 c1546f0 = new C1546f0(null);
                c1546f0.m8306a(new C1553j(C3748n0.m19351a(context)));
                f6503a = c1546f0.m8307b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f6503a;
    }
}
