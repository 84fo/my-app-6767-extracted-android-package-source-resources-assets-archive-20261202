package com.google.android.gms.internal.play_billing;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2580y9 {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static InterfaceFutureC2397i2 m12227a(@NonNull InterfaceC2547v9 interfaceC2547v9) {
        C2525t9 c2525t9 = new C2525t9();
        C2569x9 c2569x9 = new C2569x9(c2525t9);
        c2525t9.f9562b = c2569x9;
        c2525t9.f9561a = interfaceC2547v9.getClass();
        try {
            c2525t9.f9561a = interfaceC2547v9.mo12190a(c2525t9);
            return c2569x9;
        } catch (Exception e10) {
            c2569x9.m12224d(e10);
            return c2569x9;
        }
    }
}
