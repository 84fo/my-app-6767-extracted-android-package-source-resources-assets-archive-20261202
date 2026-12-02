package p297n0;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: n0.h3 */
/* JADX INFO: loaded from: classes.dex */
public class C8485h3 {

    /* JADX INFO: renamed from: a */
    public final boolean f32428a;

    /* JADX INFO: renamed from: b */
    public final Set<Class<? extends InterfaceC8479g3>> f32429b;

    /* JADX INFO: renamed from: c */
    public final Set<Class<? extends InterfaceC8479g3>> f32430c;

    /* JADX INFO: renamed from: n0.h3$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public boolean f32431a = true;

        /* JADX INFO: renamed from: b */
        public Set<Class<? extends InterfaceC8479g3>> f32432b;

        /* JADX INFO: renamed from: c */
        public Set<Class<? extends InterfaceC8479g3>> f32433c;

        /* JADX INFO: renamed from: a */
        public C8485h3 m34862a() {
            return new C8485h3(this.f32431a, this.f32432b, this.f32433c);
        }

        /* JADX INFO: renamed from: b */
        public b m34863b(Set<Class<? extends InterfaceC8479g3>> set) {
            this.f32433c = new HashSet(set);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m34864c(Set<Class<? extends InterfaceC8479g3>> set) {
            this.f32432b = new HashSet(set);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m34865d(boolean z10) {
            this.f32431a = z10;
            return this;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C8485h3 m34860b() {
        return new b().m34865d(true).m34862a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m34861a(Class<? extends InterfaceC8479g3> cls, boolean z10) {
        if (this.f32429b.contains(cls)) {
            return true;
        }
        return !this.f32430c.contains(cls) && this.f32428a && z10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8485h3)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C8485h3 c8485h3 = (C8485h3) obj;
        return this.f32428a == c8485h3.f32428a && Objects.equals(this.f32429b, c8485h3.f32429b) && Objects.equals(this.f32430c, c8485h3.f32430c);
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f32428a), this.f32429b, this.f32430c);
    }

    public String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f32428a + ", forceEnabledQuirks=" + this.f32429b + ", forceDisabledQuirks=" + this.f32430c + '}';
    }

    public C8485h3(boolean z10, Set<Class<? extends InterfaceC8479g3>> set, Set<Class<? extends InterfaceC8479g3>> set2) {
        this.f32428a = z10;
        this.f32429b = set == null ? Collections.EMPTY_SET : new HashSet<>(set);
        this.f32430c = set2 == null ? Collections.EMPTY_SET : new HashSet<>(set2);
    }
}
