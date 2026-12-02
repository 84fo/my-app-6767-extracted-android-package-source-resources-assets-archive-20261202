package p335of;

import ag.InterfaceC0177b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p560xf.InterfaceC12841c;

/* JADX INFO: renamed from: of.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9650f0 implements InterfaceC9645d {

    /* JADX INFO: renamed from: a */
    public final Set<C9648e0<?>> f36287a;

    /* JADX INFO: renamed from: b */
    public final Set<C9648e0<?>> f36288b;

    /* JADX INFO: renamed from: c */
    public final Set<C9648e0<?>> f36289c;

    /* JADX INFO: renamed from: d */
    public final Set<C9648e0<?>> f36290d;

    /* JADX INFO: renamed from: e */
    public final Set<C9648e0<?>> f36291e;

    /* JADX INFO: renamed from: f */
    public final Set<Class<?>> f36292f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC9645d f36293g;

    /* JADX INFO: renamed from: of.f0$a */
    public static class a implements InterfaceC12841c {

        /* JADX INFO: renamed from: a */
        public final Set<Class<?>> f36294a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC12841c f36295b;

        public a(Set<Class<?>> set, InterfaceC12841c interfaceC12841c) {
            this.f36294a = set;
            this.f36295b = interfaceC12841c;
        }
    }

    public C9650f0(C9643c<?> c9643c, InterfaceC9645d interfaceC9645d) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (C9662r c9662r : c9643c.m38619g()) {
            if (c9662r.m38703d()) {
                if (c9662r.m38705f()) {
                    hashSet4.add(c9662r.m38701b());
                } else {
                    hashSet.add(c9662r.m38701b());
                }
            } else if (c9662r.m38702c()) {
                hashSet3.add(c9662r.m38701b());
            } else if (c9662r.m38705f()) {
                hashSet5.add(c9662r.m38701b());
            } else {
                hashSet2.add(c9662r.m38701b());
            }
        }
        if (!c9643c.m38623k().isEmpty()) {
            hashSet.add(C9648e0.m38654b(InterfaceC12841c.class));
        }
        this.f36287a = Collections.unmodifiableSet(hashSet);
        this.f36288b = Collections.unmodifiableSet(hashSet2);
        this.f36289c = Collections.unmodifiableSet(hashSet3);
        this.f36290d = Collections.unmodifiableSet(hashSet4);
        this.f36291e = Collections.unmodifiableSet(hashSet5);
        this.f36292f = c9643c.m38623k();
        this.f36293g = interfaceC9645d;
    }

    @Override // p335of.InterfaceC9645d
    /* JADX INFO: renamed from: a */
    public <T> T mo38642a(Class<T> cls) {
        if (!this.f36287a.contains(C9648e0.m38654b(cls))) {
            throw new C9664t(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t8 = (T) this.f36293g.mo38642a(cls);
        return !cls.equals(InterfaceC12841c.class) ? t8 : (T) new a(this.f36292f, (InterfaceC12841c) t8);
    }

    @Override // p335of.InterfaceC9645d
    /* JADX INFO: renamed from: b */
    public <T> InterfaceC0177b<Set<T>> mo38643b(C9648e0<T> c9648e0) {
        if (this.f36291e.contains(c9648e0)) {
            return this.f36293g.mo38643b(c9648e0);
        }
        throw new C9664t(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", c9648e0));
    }

    @Override // p335of.InterfaceC9645d
    /* JADX INFO: renamed from: d */
    public <T> InterfaceC0177b<T> mo38645d(Class<T> cls) {
        return mo38648g(C9648e0.m38654b(cls));
    }

    @Override // p335of.InterfaceC9645d
    /* JADX INFO: renamed from: e */
    public <T> Set<T> mo38646e(C9648e0<T> c9648e0) {
        if (this.f36290d.contains(c9648e0)) {
            return this.f36293g.mo38646e(c9648e0);
        }
        throw new C9664t(String.format("Attempting to request an undeclared dependency Set<%s>.", c9648e0));
    }

    @Override // p335of.InterfaceC9645d
    /* JADX INFO: renamed from: f */
    public <T> T mo38647f(C9648e0<T> c9648e0) {
        if (this.f36287a.contains(c9648e0)) {
            return (T) this.f36293g.mo38647f(c9648e0);
        }
        throw new C9664t(String.format("Attempting to request an undeclared dependency %s.", c9648e0));
    }

    @Override // p335of.InterfaceC9645d
    /* JADX INFO: renamed from: g */
    public <T> InterfaceC0177b<T> mo38648g(C9648e0<T> c9648e0) {
        if (this.f36288b.contains(c9648e0)) {
            return this.f36293g.mo38648g(c9648e0);
        }
        throw new C9664t(String.format("Attempting to request an undeclared dependency Provider<%s>.", c9648e0));
    }
}
