package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2249x {

    /* JADX INFO: renamed from: a */
    public final List f8990a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC2123q mo9951a(String str, C2272y4 c2272y4, List list);

    /* JADX INFO: renamed from: b */
    public final InterfaceC2123q m11423b(String str) {
        if (this.f8990a.contains(C2291z5.m11501e(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
