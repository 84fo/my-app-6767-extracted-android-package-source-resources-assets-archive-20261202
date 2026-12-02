package com.google.android.gms.internal.play_billing;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2312a5 implements Map.Entry {

    /* JADX INFO: renamed from: a */
    public final Map.Entry f9071a;

    /* JADX INFO: renamed from: a */
    public final C2345d5 m11573a() {
        return (C2345d5) this.f9071a.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f9071a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C2345d5 c2345d5 = (C2345d5) this.f9071a.getValue();
        if (c2345d5 == null) {
            return null;
        }
        return c2345d5.m11744f();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof InterfaceC2565x5)) {
            throw new IllegalArgumentException("Lazy field only supports MessageLite values.");
        }
        Map.Entry entry = this.f9071a;
        InterfaceC2565x5 interfaceC2565x5 = ((C2345d5) entry.getValue()).f9120c;
        entry.setValue(new C2345d5((InterfaceC2565x5) obj));
        return interfaceC2565x5;
    }
}
