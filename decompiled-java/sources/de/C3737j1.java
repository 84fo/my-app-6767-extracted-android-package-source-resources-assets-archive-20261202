package de;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: de.j1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3737j1 {

    /* JADX INFO: renamed from: a */
    public final List f15847a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final List m19335a() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC3743l1 abstractC3743l1 : this.f15847a) {
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", abstractC3743l1.mo19337a());
            bundle.putLong("event_timestamp", abstractC3743l1.mo19338b());
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m19336b(int i10) {
        this.f15847a.add(AbstractC3743l1.m19343c(i10, System.currentTimeMillis()));
    }
}
