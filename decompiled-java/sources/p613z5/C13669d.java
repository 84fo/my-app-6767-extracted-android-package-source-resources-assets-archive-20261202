package p613z5;

import android.os.Handler;
import android.os.Looper;
import p467u2.C11586i;
import p583y5.InterfaceC13109j0;

/* JADX INFO: renamed from: z5.d */
/* JADX INFO: loaded from: classes.dex */
public class C13669d implements InterfaceC13109j0 {

    /* JADX INFO: renamed from: a */
    public final Handler f49954a = C11586i.m44985a(Looper.getMainLooper());

    @Override // p583y5.InterfaceC13109j0
    /* JADX INFO: renamed from: a */
    public void mo50123a(Runnable runnable) {
        this.f49954a.removeCallbacks(runnable);
    }

    @Override // p583y5.InterfaceC13109j0
    /* JADX INFO: renamed from: b */
    public void mo50124b(long j10, Runnable runnable) {
        this.f49954a.postDelayed(runnable, j10);
    }
}
