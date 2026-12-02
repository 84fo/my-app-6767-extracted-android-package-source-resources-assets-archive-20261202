package p590yd;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Map;
import p457tb.C11292k;
import p619zd.AbstractRunnableC13810j;
import p619zd.InterfaceC13806f;

/* JADX INFO: renamed from: yd.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C13194j extends AbstractRunnableC13810j {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11292k f48356b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C13197m f48357c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13194j(C13197m c13197m, C11292k c11292k, C11292k c11292k2) {
        super(c11292k);
        this.f48356b = c11292k2;
        this.f48357c = c13197m;
    }

    @Override // p619zd.AbstractRunnableC13810j
    /* JADX INFO: renamed from: a */
    public final void mo50391a() {
        try {
            InterfaceC13806f interfaceC13806f = (InterfaceC13806f) this.f48357c.f48362a.m52350e();
            String str = this.f48357c.f48363b;
            Bundle bundle = new Bundle();
            Map mapM50396a = C13198n.m50396a();
            bundle.putInt("playcore_version_code", ((Integer) mapM50396a.get("java")).intValue());
            if (mapM50396a.containsKey("native")) {
                bundle.putInt("playcore_native_version", ((Integer) mapM50396a.get("native")).intValue());
            }
            if (mapM50396a.containsKey("unity")) {
                bundle.putInt("playcore_unity_version", ((Integer) mapM50396a.get("unity")).intValue());
            }
            C13197m c13197m = this.f48357c;
            interfaceC13806f.mo52324x0(str, bundle, new BinderC13196l(c13197m, this.f48356b, c13197m.f48363b));
        } catch (RemoteException e10) {
            C13197m.f48361c.m52328b(e10, "error requesting in-app review for %s", this.f48357c.f48363b);
            this.f48356b.m44265d(new RuntimeException(e10));
        }
    }
}
