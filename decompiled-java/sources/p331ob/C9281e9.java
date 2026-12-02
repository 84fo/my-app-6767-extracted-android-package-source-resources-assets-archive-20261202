package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.e9 */
/* JADX INFO: loaded from: classes.dex */
public final class C9281e9 extends AbstractC9619z {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9566va f35292e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9281e9(C9566va c9566va, InterfaceC9483q8 interfaceC9483q8) {
        super(interfaceC9483q8);
        Objects.requireNonNull(c9566va);
        this.f35292e = c9566va;
    }

    @Override // p331ob.AbstractC9619z
    /* JADX INFO: renamed from: a */
    public final void mo37684a() {
        final C9566va c9566vaM37987B = this.f35292e.f35744a.m37987B();
        Objects.requireNonNull(c9566vaM37987B);
        new Thread(new Runnable() { // from class: ob.d9
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                c9566vaM37987B.m38291u0();
            }
        }).start();
    }
}
