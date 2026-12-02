package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.va */
/* JADX INFO: loaded from: classes.dex */
public final class C2224va {

    /* JADX INFO: renamed from: b */
    public static volatile C2224va f8944b;

    /* JADX INFO: renamed from: c */
    public static final C2224va f8945c = new C2224va(true);

    /* JADX INFO: renamed from: a */
    public final Map f8946a;

    public C2224va() {
        this.f8946a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C2224va m11296a() {
        C2224va c2224va = f8944b;
        if (c2224va != null) {
            return c2224va;
        }
        synchronized (C2224va.class) {
            try {
                C2224va c2224va2 = f8944b;
                if (c2224va2 != null) {
                    return c2224va2;
                }
                C1838ad c1838ad = C1838ad.f8266c;
                C2224va c2224vaM10305b = AbstractC1893db.m10305b(C2224va.class);
                f8944b = c2224vaM10305b;
                return c2224vaM10305b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C2006jb m11297b(InterfaceC2172sc interfaceC2172sc, int i10) {
        return (C2006jb) this.f8946a.get(new C2206ua(interfaceC2172sc, i10));
    }

    public C2224va(boolean z10) {
        this.f8946a = Collections.EMPTY_MAP;
    }
}
