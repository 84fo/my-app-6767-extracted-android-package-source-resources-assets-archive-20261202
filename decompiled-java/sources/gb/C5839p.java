package gb;

import android.app.Application;
import java.util.concurrent.atomic.AtomicReference;
import ma.C7985b;
import p169ha.C6163o;
import p329o9.C9177s;
import p354p1.C9880t;

/* JADX INFO: renamed from: gb.p */
/* JADX INFO: loaded from: classes.dex */
public final class C5839p {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference f22905a = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public static InterfaceC5833n m26049a(Application application) {
        AtomicReference atomicReference = f22905a;
        InterfaceC5833n interfaceC5833n = (InterfaceC5833n) atomicReference.get();
        if (interfaceC5833n != null) {
            return interfaceC5833n;
        }
        C5827l1 c5827l1M26050a = C5844q1.m26050a();
        c5827l1M26050a.m26041a(9);
        c5827l1M26050a.m26042b(application.getPackageName());
        C5844q1 c5844q1M26043c = c5827l1M26050a.m26043c();
        C6163o c6163oM26765a = C6163o.m26765a(application);
        C9880t.m39450a(atomicReference, null, new C5790c0(application, c6163oM26765a, C7985b.m32629a(), new C5806g0(application, c6163oM26765a, new C5836o(application, c5844q1M26043c))));
        return (InterfaceC5833n) C9177s.m37507l((InterfaceC5833n) atomicReference.get());
    }
}
