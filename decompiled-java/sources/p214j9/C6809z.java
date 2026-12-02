package p214j9;

import android.os.Bundle;

/* JADX INFO: renamed from: j9.z */
/* JADX INFO: loaded from: classes.dex */
public final class C6809z extends AbstractC6777a0 {
    public C6809z(int i10, int i11, Bundle bundle) {
        super(i10, i11, bundle);
    }

    @Override // p214j9.AbstractC6777a0
    /* JADX INFO: renamed from: a */
    public final void mo28719a(Bundle bundle) {
        if (bundle.getBoolean("ack", false)) {
            m28722d(null);
        } else {
            m28721c(new C6779b0(4, "Invalid response to one way request", null));
        }
    }

    @Override // p214j9.AbstractC6777a0
    /* JADX INFO: renamed from: b */
    public final boolean mo28720b() {
        return true;
    }
}
