package pe;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: pe.c0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9991c0 {
    /* JADX INFO: renamed from: a */
    public static void m40001a(Object obj, long j10) {
        LockSupport.parkNanos(obj, Math.min(j10, 2147483647999999999L));
    }
}
