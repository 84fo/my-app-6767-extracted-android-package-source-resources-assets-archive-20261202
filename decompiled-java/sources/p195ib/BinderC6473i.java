package p195ib;

import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import p291m9.C7936k;
import p292mb.AbstractBinderC8004n;
import p292mb.AbstractC7993d;

/* JADX INFO: renamed from: ib.i */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC6473i extends AbstractBinderC8004n {

    /* JADX INFO: renamed from: a */
    public final C7936k<AbstractC7993d> f25074a;

    @Override // p292mb.InterfaceC8005o
    /* JADX INFO: renamed from: N */
    public final void mo27616N(LocationAvailability locationAvailability) {
        this.f25074a.m32542c(new C6472h(this, locationAvailability));
    }

    @Override // p292mb.InterfaceC8005o
    /* JADX INFO: renamed from: W0 */
    public final void mo27617W0(LocationResult locationResult) {
        this.f25074a.m32542c(new C6471g(this, locationResult));
    }
}
