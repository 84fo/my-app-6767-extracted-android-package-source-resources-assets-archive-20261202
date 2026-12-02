package de;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: renamed from: de.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3714c extends AbstractRunnableC3761r1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IBinder f15820b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ServiceConnectionC3723f f15821c;

    public C3714c(ServiceConnectionC3723f serviceConnectionC3723f, IBinder iBinder) {
        this.f15821c = serviceConnectionC3723f;
        this.f15820b = iBinder;
    }

    @Override // de.AbstractRunnableC3761r1
    /* JADX INFO: renamed from: c */
    public final void mo8321c() {
        this.f15821c.f15825a.f15842m = AbstractBinderC3736j0.m19334s2(this.f15820b);
        C3726g.m19307q(this.f15821c.f15825a);
        this.f15821c.f15825a.f15836g = false;
        Iterator it = this.f15821c.f15825a.f15833d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f15821c.f15825a.f15833d.clear();
    }
}
