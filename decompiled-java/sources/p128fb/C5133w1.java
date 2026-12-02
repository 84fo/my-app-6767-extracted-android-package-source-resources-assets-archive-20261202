package p128fb;

import java.io.Serializable;

/* JADX INFO: renamed from: fb.w1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5133w1 extends AbstractC5109s1 implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final C5133w1 f20436a = new C5133w1();

    @Override // p128fb.AbstractC5109s1
    /* JADX INFO: renamed from: a */
    public final AbstractC5109s1 mo24011a() {
        return C5097q1.f20368a;
    }

    @Override // p128fb.AbstractC5109s1, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
