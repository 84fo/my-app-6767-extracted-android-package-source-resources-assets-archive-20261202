package de;

import android.util.Log;
import java.util.List;
import p047ce.InterfaceC1552i0;

/* JADX INFO: renamed from: de.k */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3738k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f15848a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC1552i0 f15849b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3741l f15850c;

    public RunnableC3738k(C3741l c3741l, List list, InterfaceC1552i0 interfaceC1552i0) {
        this.f15850c = c3741l;
        this.f15848a = list;
        this.f15849b = interfaceC1552i0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f15850c.f15855c.m19348b(this.f15848a)) {
                C3741l.m19341d(this.f15850c, this.f15849b);
            } else {
                C3741l.m19340c(this.f15850c, this.f15848a, this.f15849b);
            }
        } catch (Exception e10) {
            Log.e("SplitCompat", "Error checking verified files.", e10);
            this.f15849b.mo8311a(-11);
        }
    }
}
