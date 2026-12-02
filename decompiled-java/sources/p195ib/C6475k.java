package p195ib;

import android.location.Location;
import p291m9.C7936k;
import p292mb.InterfaceC7995e;

/* JADX INFO: renamed from: ib.k */
/* JADX INFO: loaded from: classes.dex */
public final class C6475k implements C7936k.b<InterfaceC7995e> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Location f25075a;

    public C6475k(BinderC6476l binderC6476l, Location location) {
        this.f25075a = location;
    }

    @Override // p291m9.C7936k.b
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo27614a(InterfaceC7995e interfaceC7995e) {
        interfaceC7995e.onLocationChanged(this.f25075a);
    }

    @Override // p291m9.C7936k.b
    /* JADX INFO: renamed from: b */
    public final void mo27615b() {
    }
}
