package p216jb;

import android.os.IBinder;
import java.util.Iterator;
import java.util.Objects;
import sd.InterfaceC10916a;

/* JADX INFO: renamed from: jb.k */
/* JADX INFO: loaded from: classes.dex */
public final class C6824k extends AbstractRunnableC6818e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IBinder f26252b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ServiceConnectionC6826m f26253c;

    public C6824k(ServiceConnectionC6826m serviceConnectionC6826m, IBinder iBinder) {
        this.f26252b = iBinder;
        Objects.requireNonNull(serviceConnectionC6826m);
        this.f26253c = serviceConnectionC6826m;
    }

    @Override // p216jb.AbstractRunnableC6818e
    /* JADX INFO: renamed from: b */
    public final void mo28771b() {
        InterfaceC10916a interfaceC10916aM43082s2 = InterfaceC10916a.a.m43082s2(this.f26252b);
        C6828o c6828o = this.f26253c.f26255a;
        c6828o.f26269m = interfaceC10916aM43082s2;
        C6828o.m28788r(c6828o);
        c6828o.f26263g = false;
        Iterator it = c6828o.f26260d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        c6828o.f26260d.clear();
    }
}
