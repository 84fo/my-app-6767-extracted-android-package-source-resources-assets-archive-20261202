package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2033l0 extends AbstractC2249x {
    @Override // com.google.android.gms.internal.measurement.AbstractC2249x
    /* JADX INFO: renamed from: a */
    public final InterfaceC2123q mo9951a(String str, C2272y4 c2272y4, List list) {
        if (str == null || str.isEmpty() || !c2272y4.m11443d(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        InterfaceC2123q interfaceC2123qM11447h = c2272y4.m11447h(str);
        if (interfaceC2123qM11447h instanceof AbstractC2013k) {
            return ((AbstractC2013k) interfaceC2123qM11447h).mo10119h(c2272y4, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
