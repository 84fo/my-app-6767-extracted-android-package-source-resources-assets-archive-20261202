package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e4 */
/* JADX INFO: loaded from: classes.dex */
public final class C2355e4 {

    /* JADX INFO: renamed from: a */
    public final Object f9127a;

    /* JADX INFO: renamed from: b */
    public final int f9128b;

    public C2355e4(Object obj, int i10) {
        this.f9127a = obj;
        this.f9128b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2355e4)) {
            return false;
        }
        C2355e4 c2355e4 = (C2355e4) obj;
        return this.f9127a == c2355e4.f9127a && this.f9128b == c2355e4.f9128b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f9127a) * 65535) + this.f9128b;
    }
}
