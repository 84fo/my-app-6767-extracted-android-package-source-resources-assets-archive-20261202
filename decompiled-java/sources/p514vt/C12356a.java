package p514vt;

import android.util.Log;
import p121f4.ActivityC4929v;
import p121f4.ComponentCallbacksC4919q;
import p488ut.InterfaceC11910a;
import p488ut.InterfaceC11913d;
import p543wt.C12701h;

/* JADX INFO: renamed from: vt.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C12356a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static InterfaceC11913d m47789a(ComponentCallbacksC4919q componentCallbacksC4919q) {
        ComponentCallbacksC4919q componentCallbacksC4919qM23452J = componentCallbacksC4919q;
        do {
            componentCallbacksC4919qM23452J = componentCallbacksC4919qM23452J.m23452J();
            if (componentCallbacksC4919qM23452J == 0) {
                ActivityC4929v activityC4929vM23516p = componentCallbacksC4919q.m23516p();
                if (activityC4929vM23516p instanceof InterfaceC11913d) {
                    return (InterfaceC11913d) activityC4929vM23516p;
                }
                if (activityC4929vM23516p.getApplication() instanceof InterfaceC11913d) {
                    return (InterfaceC11913d) activityC4929vM23516p.getApplication();
                }
                throw new IllegalArgumentException(String.format("No injector was found for %s", componentCallbacksC4919q.getClass().getCanonicalName()));
            }
        } while (!(componentCallbacksC4919qM23452J instanceof InterfaceC11913d));
        return (InterfaceC11913d) componentCallbacksC4919qM23452J;
    }

    /* JADX INFO: renamed from: b */
    public static void m47790b(ComponentCallbacksC4919q componentCallbacksC4919q) {
        C12701h.m48413c(componentCallbacksC4919q, "fragment");
        InterfaceC11913d interfaceC11913dM47789a = m47789a(componentCallbacksC4919q);
        if (Log.isLoggable("dagger.android.support", 3)) {
            Log.d("dagger.android.support", String.format("An injector for %s was found in %s", componentCallbacksC4919q.getClass().getCanonicalName(), interfaceC11913dM47789a.getClass().getCanonicalName()));
        }
        m47791c(componentCallbacksC4919q, interfaceC11913dM47789a);
    }

    /* JADX INFO: renamed from: c */
    public static void m47791c(Object obj, InterfaceC11913d interfaceC11913d) {
        InterfaceC11910a<Object> interfaceC11910aMo18296c = interfaceC11913d.mo18296c();
        C12701h.m48414d(interfaceC11910aMo18296c, "%s.androidInjector() returned null", interfaceC11913d.getClass());
        interfaceC11910aMo18296c.mo16866a(obj);
    }
}
