package ge;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ge.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5888g0 {
    /* JADX INFO: renamed from: a */
    public static final List m26106a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC5892i0 abstractC5892i0 = (AbstractC5892i0) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", abstractC5892i0.mo26109a());
            bundle.putLong("event_timestamp", abstractC5892i0.mo26110b());
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final void m26107b(int i10, List list) {
        list.add(AbstractC5892i0.m26112c(i10, System.currentTimeMillis()));
    }
}
