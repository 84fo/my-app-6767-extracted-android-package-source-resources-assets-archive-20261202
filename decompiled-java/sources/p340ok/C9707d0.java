package p340ok;

import android.os.SystemClock;

/* JADX INFO: renamed from: ok.d0 */
/* JADX INFO: loaded from: classes2.dex */
public class C9707d0 implements InterfaceC9705c0 {
    @Override // p340ok.InterfaceC9705c0
    /* JADX INFO: renamed from: a */
    public long mo38907a() {
        return System.currentTimeMillis();
    }

    @Override // p340ok.InterfaceC9705c0
    /* JADX INFO: renamed from: b */
    public long mo38908b() {
        return SystemClock.elapsedRealtime();
    }
}
