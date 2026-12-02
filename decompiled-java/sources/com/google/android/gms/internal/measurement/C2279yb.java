package com.google.android.gms.internal.measurement;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.yb */
/* JADX INFO: loaded from: classes.dex */
public final class C2279yb implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Map.Entry f9029a;

    /* JADX INFO: renamed from: a */
    public final C1837ac m11450a() {
        return (C1837ac) this.f9029a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f9029a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((C1837ac) this.f9029a.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof InterfaceC2172sc) {
            return ((C1837ac) this.f9029a.getValue()).m10072a((InterfaceC2172sc) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
