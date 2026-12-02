package com.google.android.gms.internal.play_billing;

import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2430l2 extends TimeoutException {
    public /* synthetic */ C2430l2(String str, C2441m2 c2441m2) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
