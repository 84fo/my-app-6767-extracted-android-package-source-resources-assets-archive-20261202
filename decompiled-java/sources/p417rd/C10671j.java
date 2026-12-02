package p417rd;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;
import p216jb.AbstractRunnableC6818e;
import p216jb.C6829p;
import p457tb.C11292k;
import sd.InterfaceC10916a;

/* JADX INFO: renamed from: rd.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C10671j extends AbstractRunnableC6818e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11292k f39676b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10665d f39677c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C10673l f39678d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10671j(C10673l c10673l, C11292k c11292k, C11292k c11292k2, C10665d c10665d) {
        super(c11292k);
        this.f39676b = c11292k2;
        this.f39677c = c10665d;
        Objects.requireNonNull(c10673l);
        this.f39678d = c10673l;
    }

    @Override // p216jb.AbstractRunnableC6818e
    /* JADX INFO: renamed from: a */
    public final void mo28770a(Exception exc) {
        if (exc instanceof C6829p) {
            super.mo28770a(new C10662a(-5));
        } else {
            super.mo28770a(exc);
        }
    }

    @Override // p216jb.AbstractRunnableC6818e
    /* JADX INFO: renamed from: b */
    public final void mo28771b() {
        try {
            C10673l c10673l = this.f39678d;
            InterfaceC10916a interfaceC10916a = (InterfaceC10916a) c10673l.f39684b.m28791e();
            String packageName = c10673l.f39683a.getPackageName();
            Bundle bundle = new Bundle();
            bundle.putInt("playcore.version.code", 3);
            interfaceC10916a.mo43081R1(packageName, bundle, new BinderC10672k(c10673l, this.f39676b));
        } catch (RemoteException e10) {
            C10673l.f39682c.m28767b(e10, "checkAgeSignals(%s)", this.f39677c);
            this.f39676b.m44265d(new C10662a(-100));
        }
    }
}
