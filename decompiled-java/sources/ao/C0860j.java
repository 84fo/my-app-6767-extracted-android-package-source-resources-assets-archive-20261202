package ao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: ao.j */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0860j {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ List m5191a(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        return Collections.unmodifiableList(arrayList);
    }
}
