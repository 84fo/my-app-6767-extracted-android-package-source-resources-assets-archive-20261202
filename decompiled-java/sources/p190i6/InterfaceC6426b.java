package p190i6;

import java.util.concurrent.Executor;
import p019av.AbstractC1003l0;
import p019av.C1046v1;

/* JADX INFO: renamed from: i6.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6426b {
    /* JADX INFO: renamed from: a */
    Executor mo27541a();

    /* JADX INFO: renamed from: b */
    default AbstractC1003l0 mo27542b() {
        return C1046v1.m5951b(mo27543c());
    }

    /* JADX INFO: renamed from: c */
    InterfaceExecutorC6425a mo27543c();

    /* JADX INFO: renamed from: d */
    default void m27544d(Runnable runnable) {
        mo27543c().execute(runnable);
    }
}
