package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2461o0 {

    /* JADX INFO: renamed from: a */
    public final Object f9341a;

    /* JADX INFO: renamed from: b */
    public final Object f9342b;

    /* JADX INFO: renamed from: c */
    public final Object f9343c;

    public C2461o0(Object obj, Object obj2, Object obj3) {
        this.f9341a = obj;
        this.f9342b = obj2;
        this.f9343c = obj3;
    }

    /* JADX INFO: renamed from: a */
    public final IllegalArgumentException m12010a() {
        Object obj = this.f9343c;
        Object obj2 = this.f9342b;
        Object obj3 = this.f9341a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + "=" + String.valueOf(obj2) + " and " + String.valueOf(obj3) + "=" + String.valueOf(obj));
    }
}
