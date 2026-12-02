package p283m1;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: m1.n1 */
/* JADX INFO: loaded from: classes.dex */
public class C7833n1 implements InterfaceC7836o1 {
    @Override // p283m1.InterfaceC7836o1
    /* JADX INFO: renamed from: a */
    public long mo32239a() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }

    @Override // p283m1.InterfaceC7836o1
    /* JADX INFO: renamed from: b */
    public long mo32240b() {
        return TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
    }
}
