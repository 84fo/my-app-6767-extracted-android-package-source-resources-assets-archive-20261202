package p128fb;

import java.io.Serializable;

/* JADX INFO: renamed from: fb.x1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5139x1 extends AbstractC5109s1 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final AbstractC5109s1 f20439a;

    public C5139x1(AbstractC5109s1 abstractC5109s1) {
        this.f20439a = abstractC5109s1;
    }

    @Override // p128fb.AbstractC5109s1
    /* JADX INFO: renamed from: a */
    public final AbstractC5109s1 mo24011a() {
        return this.f20439a;
    }

    @Override // p128fb.AbstractC5109s1, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f20439a.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5139x1) {
            return this.f20439a.equals(((C5139x1) obj).f20439a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f20439a.hashCode();
    }

    public final String toString() {
        return this.f20439a.toString().concat(".reverse()");
    }
}
