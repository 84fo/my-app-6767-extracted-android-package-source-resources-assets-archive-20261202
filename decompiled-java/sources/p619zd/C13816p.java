package p619zd;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: renamed from: zd.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C13816p extends AbstractRunnableC13810j {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IBinder f50228b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ServiceConnectionC13818r f50229c;

    public C13816p(ServiceConnectionC13818r serviceConnectionC13818r, IBinder iBinder) {
        this.f50228b = iBinder;
        this.f50229c = serviceConnectionC13818r;
    }

    @Override // p619zd.AbstractRunnableC13810j
    /* JADX INFO: renamed from: a */
    public final void mo50391a() {
        this.f50229c.f50231a.f50245m = AbstractBinderC13805e.m52325s2(this.f50228b);
        C13820t.m52347q(this.f50229c.f50231a);
        this.f50229c.f50231a.f50239g = false;
        Iterator it = this.f50229c.f50231a.f50236d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f50229c.f50231a.f50236d.clear();
    }
}
