package p099e9;

import android.content.Context;
import android.util.Log;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p268l9.AbstractC7487h;
import p291m9.InterfaceC7957r;
import p324o4.AbstractC9087a;

/* JADX INFO: renamed from: e9.g */
/* JADX INFO: loaded from: classes.dex */
public final class C4106g extends AbstractC9087a implements InterfaceC7957r {

    /* JADX INFO: renamed from: o */
    public final Semaphore f17115o;

    /* JADX INFO: renamed from: p */
    public final Set f17116p;

    public C4106g(Context context, Set set) {
        super(context);
        this.f17115o = new Semaphore(0);
        this.f17116p = set;
    }

    @Override // p324o4.AbstractC9087a
    /* JADX INFO: renamed from: C */
    public final /* bridge */ /* synthetic */ Object mo20482C() {
        Iterator it = this.f17116p.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((AbstractC7487h) it.next()).m31228d(this)) {
                i10++;
            }
        }
        try {
            this.f17115o.tryAcquire(i10, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException e10) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e10);
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // p324o4.C9088b
    /* JADX INFO: renamed from: p */
    public final void mo20483p() {
        this.f17115o.drainPermits();
        m37167h();
    }
}
