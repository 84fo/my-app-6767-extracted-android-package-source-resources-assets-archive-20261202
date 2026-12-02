package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.yb */
/* JADX INFO: loaded from: classes.dex */
public final class C9615yb extends AbstractC9619z {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9616yc f36186e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9615yb(C9616yc c9616yc, InterfaceC9483q8 interfaceC9483q8) {
        super(interfaceC9483q8);
        Objects.requireNonNull(c9616yc);
        this.f36186e = c9616yc;
    }

    @Override // p331ob.AbstractC9619z
    /* JADX INFO: renamed from: a */
    public final void mo37684a() {
        C9616yc c9616yc = this.f36186e;
        c9616yc.mo37719h();
        if (c9616yc.m38513W()) {
            c9616yc.f35744a.mo38001a().m37629w().m38561a("Inactivity, disconnecting from the service");
            c9616yc.m38492A();
        }
    }
}
