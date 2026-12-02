package p128fb;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: renamed from: fb.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5138x0 extends AbstractC5109s1 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Comparator f20438a;

    public C5138x0(Comparator comparator) {
        comparator.getClass();
        this.f20438a = comparator;
    }

    @Override // p128fb.AbstractC5109s1, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f20438a.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5138x0) {
            return this.f20438a.equals(((C5138x0) obj).f20438a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20438a.hashCode();
    }

    public final String toString() {
        return this.f20438a.toString();
    }
}
