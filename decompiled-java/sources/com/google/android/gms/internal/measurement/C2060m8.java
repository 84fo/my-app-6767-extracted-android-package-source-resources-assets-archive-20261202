package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2060m8 extends Exception {
    public C2060m8(String str) {
        super(str);
    }

    public C2060m8(String str, Throwable th2) {
        super("ContentProvider query failed", th2);
    }
}
