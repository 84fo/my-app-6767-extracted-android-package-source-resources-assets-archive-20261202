package p329o9;

import android.os.Bundle;
import p291m9.InterfaceC7918e;

/* JADX INFO: renamed from: o9.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9151j0 implements AbstractC9132d.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC7918e f34892a;

    public C9151j0(InterfaceC7918e interfaceC7918e) {
        this.f34892a = interfaceC7918e;
    }

    @Override // p329o9.AbstractC9132d.a
    public final void onConnected(Bundle bundle) {
        this.f34892a.onConnected(bundle);
    }

    @Override // p329o9.AbstractC9132d.a
    public final void onConnectionSuspended(int i10) {
        this.f34892a.onConnectionSuspended(i10);
    }
}
