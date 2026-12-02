package com.appsflyer;

import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.appsflyer.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1706c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Function1 f7548a;

    public /* synthetic */ RunnableC1706c(Function1 function1) {
        this.f7548a = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AFLogger.unregisterClient(this.f7548a);
    }
}
