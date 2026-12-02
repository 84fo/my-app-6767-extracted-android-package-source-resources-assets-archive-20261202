package ge;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;

/* JADX INFO: renamed from: ge.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5877b extends AbstractRunnableC5916u0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IBinder f22962b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ServiceConnectionC5883e f22963c;

    public C5877b(ServiceConnectionC5883e serviceConnectionC5883e, IBinder iBinder) {
        this.f22962b = iBinder;
        this.f22963c = serviceConnectionC5883e;
    }

    @Override // ge.AbstractRunnableC5916u0
    /* JADX INFO: renamed from: b */
    public final void mo26076b() {
        this.f22963c.f22965a.f22980n = (IInterface) this.f22963c.f22965a.f22975i.mo26075a(this.f22962b);
        C5885f.m26094r(this.f22963c.f22965a);
        this.f22963c.f22965a.f22973g = false;
        Iterator it = this.f22963c.f22965a.f22970d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f22963c.f22965a.f22970d.clear();
    }
}
