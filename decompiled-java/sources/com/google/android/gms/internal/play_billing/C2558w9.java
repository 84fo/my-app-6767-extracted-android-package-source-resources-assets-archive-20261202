package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2558w9 extends C2514s9 {

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C2569x9 f9581h;

    public C2558w9(C2569x9 c2569x9) {
        Objects.requireNonNull(c2569x9);
        this.f9581h = c2569x9;
    }

    @Override // com.google.android.gms.internal.play_billing.C2514s9
    /* JADX INFO: renamed from: c */
    public final String mo12108c() {
        C2525t9 c2525t9 = (C2525t9) this.f9581h.f9586a.get();
        if (c2525t9 == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + String.valueOf(c2525t9.f9561a) + "]";
    }
}
