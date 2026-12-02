package p169ha;

import com.google.android.gms.common.data.DataHolder;
import p100ea.C4127b;
import p100ea.C4139h;
import p127fa.C4996b;
import p457tb.C11292k;

/* JADX INFO: renamed from: ha.x */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC6172x extends BinderC6149a {

    /* JADX INFO: renamed from: a */
    public final C11292k f23533a;

    public BinderC6172x(C11292k c11292k) {
        this.f23533a = c11292k;
    }

    @Override // p169ha.BinderC6149a, p169ha.InterfaceC6153e
    /* JADX INFO: renamed from: G0 */
    public final void mo26722G0(DataHolder dataHolder) {
        int iM9773D3 = dataHolder.m9773D3();
        if (iM9773D3 == 0 || iM9773D3 == 3) {
            this.f23533a.m44264c(new C4127b(new C4996b(dataHolder), iM9773D3 == 3));
        } else {
            C4139h.m20517b(this.f23533a, iM9773D3);
            dataHolder.close();
        }
    }
}
