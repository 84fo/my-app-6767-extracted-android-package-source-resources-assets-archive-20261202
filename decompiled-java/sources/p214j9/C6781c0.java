package p214j9;

import android.os.Bundle;

/* JADX INFO: renamed from: j9.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6781c0 extends AbstractC6777a0 {
    public C6781c0(int i10, int i11, Bundle bundle) {
        super(i10, i11, bundle);
    }

    @Override // p214j9.AbstractC6777a0
    /* JADX INFO: renamed from: a */
    public final void mo28719a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("data");
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        m28722d(bundle2);
    }

    @Override // p214j9.AbstractC6777a0
    /* JADX INFO: renamed from: b */
    public final boolean mo28720b() {
        return false;
    }
}
