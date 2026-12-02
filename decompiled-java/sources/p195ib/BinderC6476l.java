package p195ib;

import android.location.Location;
import p291m9.C7936k;
import p292mb.AbstractBinderC8007q;
import p292mb.InterfaceC7995e;

/* JADX INFO: renamed from: ib.l */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC6476l extends AbstractBinderC8007q {

    /* JADX INFO: renamed from: a */
    public final C7936k<InterfaceC7995e> f25076a;

    @Override // p292mb.InterfaceC8008r
    /* JADX INFO: renamed from: t */
    public final synchronized void mo27618t(Location location) {
        this.f25076a.m32542c(new C6475k(this, location));
    }
}
