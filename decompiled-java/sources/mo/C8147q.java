package mo;

import android.content.Context;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mo.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C8147q implements InterfaceC12697d<C8146p> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f30432a;

    public C8147q(InterfaceC12702i<Context> interfaceC12702i) {
        this.f30432a = interfaceC12702i;
    }

    /* JADX INFO: renamed from: a */
    public static C8147q m33103a(InterfaceC12702i<Context> interfaceC12702i) {
        return new C8147q(interfaceC12702i);
    }

    /* JADX INFO: renamed from: c */
    public static C8146p m33104c(Context context) {
        return new C8146p(context);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8146p get() {
        return m33104c(this.f30432a.get());
    }
}
