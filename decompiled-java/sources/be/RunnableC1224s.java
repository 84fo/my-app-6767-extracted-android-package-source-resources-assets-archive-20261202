package be;

import android.util.Log;
import java.util.Set;

/* JADX INFO: renamed from: be.s */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC1224s implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Set f5057a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1206a f5058b;

    public RunnableC1224s(C1206a c1206a, Set set) {
        this.f5058b = c1206a;
        this.f5057a = set;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f5058b.m6623i(this.f5057a);
        } catch (Exception e10) {
            Log.e("SplitCompat", "Failed to remove from splitcompat storage split that is already installed", e10);
        }
    }
}
