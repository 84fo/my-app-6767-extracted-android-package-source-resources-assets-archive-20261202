package ge;

import java.util.Set;

/* JADX INFO: renamed from: ge.t */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5913t extends AbstractC5905p implements Set {

    /* JADX INFO: renamed from: b */
    public transient AbstractC5911s f22992b;

    /* JADX INFO: renamed from: g */
    public static AbstractC5913t m26139g() {
        return C5917v.f22998f;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC5911s m26140e() {
        AbstractC5911s abstractC5911s = this.f22992b;
        if (abstractC5911s != null) {
            return abstractC5911s;
        }
        AbstractC5911s abstractC5911sMo26141f = mo26141f();
        this.f22992b = abstractC5911sMo26141f;
        return abstractC5911sMo26141f;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5913t) {
            ((AbstractC5913t) obj).mo26142h();
            if (obj.hashCode() != 0) {
                return false;
            }
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract AbstractC5911s mo26141f();

    /* JADX INFO: renamed from: h */
    public abstract boolean mo26142h();
}
