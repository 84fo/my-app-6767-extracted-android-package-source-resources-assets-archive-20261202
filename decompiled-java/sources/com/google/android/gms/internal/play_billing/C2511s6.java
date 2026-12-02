package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s6 */
/* JADX INFO: loaded from: classes.dex */
public final class C2511s6 extends RuntimeException {
    public C2511s6(InterfaceC2565x5 interfaceC2565x5) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    /* JADX INFO: renamed from: a */
    public final C2367f5 m12102a() {
        return new C2367f5(getMessage());
    }
}
