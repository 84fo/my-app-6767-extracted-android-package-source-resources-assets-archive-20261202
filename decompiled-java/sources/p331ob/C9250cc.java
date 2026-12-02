package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.cc */
/* JADX INFO: loaded from: classes.dex */
public final class C9250cc extends AbstractC9619z {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9616yc f35100e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9250cc(C9616yc c9616yc, InterfaceC9483q8 interfaceC9483q8) {
        super(interfaceC9483q8);
        Objects.requireNonNull(c9616yc);
        this.f35100e = c9616yc;
    }

    @Override // p331ob.AbstractC9619z
    /* JADX INFO: renamed from: a */
    public final void mo37684a() {
        this.f35100e.f35744a.mo38001a().m37624r().m38561a("Tasks have been queued for a long time");
    }
}
