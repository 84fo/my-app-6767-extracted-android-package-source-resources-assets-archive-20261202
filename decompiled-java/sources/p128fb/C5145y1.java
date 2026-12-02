package p128fb;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: fb.y1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5145y1 {
    /* JADX INFO: renamed from: a */
    public static int m24044a(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }
}
