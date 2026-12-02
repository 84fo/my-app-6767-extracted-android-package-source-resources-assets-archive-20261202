package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b8 */
/* JADX INFO: loaded from: classes.dex */
public final class C1852b8 {

    /* JADX INFO: renamed from: a */
    public final Map f8299a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final void m10063a(String str, Callable callable) {
        this.f8299a.put(str, callable);
    }
}
