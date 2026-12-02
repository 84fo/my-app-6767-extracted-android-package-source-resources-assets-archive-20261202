package p335of;

import ag.InterfaceC0177b;
import java.util.Set;

/* JADX INFO: renamed from: of.d */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC9645d {
    /* JADX INFO: renamed from: a */
    default <T> T mo38642a(Class<T> cls) {
        return (T) mo38647f(C9648e0.m38654b(cls));
    }

    /* JADX INFO: renamed from: b */
    <T> InterfaceC0177b<Set<T>> mo38643b(C9648e0<T> c9648e0);

    /* JADX INFO: renamed from: c */
    default <T> Set<T> m38644c(Class<T> cls) {
        return mo38646e(C9648e0.m38654b(cls));
    }

    /* JADX INFO: renamed from: d */
    default <T> InterfaceC0177b<T> mo38645d(Class<T> cls) {
        return mo38648g(C9648e0.m38654b(cls));
    }

    /* JADX INFO: renamed from: e */
    default <T> Set<T> mo38646e(C9648e0<T> c9648e0) {
        return mo38643b(c9648e0).get();
    }

    /* JADX INFO: renamed from: f */
    default <T> T mo38647f(C9648e0<T> c9648e0) {
        InterfaceC0177b<T> interfaceC0177bMo38648g = mo38648g(c9648e0);
        if (interfaceC0177bMo38648g == null) {
            return null;
        }
        return interfaceC0177bMo38648g.get();
    }

    /* JADX INFO: renamed from: g */
    <T> InterfaceC0177b<T> mo38648g(C9648e0<T> c9648e0);
}
