package be;

import android.util.Log;

/* JADX INFO: renamed from: be.r */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC1223r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1206a f5056a;

    public RunnableC1223r(C1206a c1206a) {
        this.f5056a = c1206a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f5056a.f5028a.m6647k();
        } catch (Exception e10) {
            Log.e("SplitCompat", "Failed to cleanup splitcompat storage", e10);
        }
    }
}
