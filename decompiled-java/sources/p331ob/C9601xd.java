package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.xd */
/* JADX INFO: loaded from: classes.dex */
public final class C9601xd extends AbstractC9619z {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9617yd f36150e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9601xd(C9617yd c9617yd, InterfaceC9483q8 interfaceC9483q8) {
        super(interfaceC9483q8);
        Objects.requireNonNull(c9617yd);
        this.f36150e = c9617yd;
    }

    @Override // p331ob.AbstractC9619z
    /* JADX INFO: renamed from: a */
    public final void mo37684a() {
        C9617yd c9617yd = this.f36150e;
        c9617yd.m38544n();
        c9617yd.f35744a.mo38001a().m37629w().m38561a("Starting upload from DelayedRunnable");
        c9617yd.f36236b.m38376r();
    }
}
