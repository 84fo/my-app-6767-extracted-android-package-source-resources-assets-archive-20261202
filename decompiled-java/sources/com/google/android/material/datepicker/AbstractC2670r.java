package com.google.android.material.datepicker;

import java.util.LinkedHashSet;
import p121f4.ComponentCallbacksC4919q;

/* JADX INFO: renamed from: com.google.android.material.datepicker.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2670r<S> extends ComponentCallbacksC4919q {

    /* JADX INFO: renamed from: f0 */
    public final LinkedHashSet<AbstractC2669q<S>> f10237f0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: b2 */
    public boolean mo12998b2(AbstractC2669q<S> abstractC2669q) {
        return this.f10237f0.add(abstractC2669q);
    }

    /* JADX INFO: renamed from: c2 */
    public void m13075c2() {
        this.f10237f0.clear();
    }
}
