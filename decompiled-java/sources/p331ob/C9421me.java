package p331ob;

import android.content.Intent;
import java.util.Objects;

/* JADX INFO: renamed from: ob.me */
/* JADX INFO: loaded from: classes.dex */
public final class C9421me extends AbstractC9619z {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9570ve f35685e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9421me(C9570ve c9570ve, InterfaceC9483q8 interfaceC9483q8) {
        super(interfaceC9483q8);
        Objects.requireNonNull(c9570ve);
        this.f35685e = c9570ve;
    }

    @Override // p331ob.AbstractC9619z
    /* JADX INFO: renamed from: a */
    public final void mo37684a() {
        C9570ve c9570ve = this.f35685e;
        c9570ve.mo38002b().mo37719h();
        String str = (String) c9570ve.m38390y0().pollFirst();
        if (str != null) {
            c9570ve.m38392z0(c9570ve.mo38005e().mo46535b());
            c9570ve.mo38001a().m37629w().m38562b("Sending trigger URI notification to app", str);
            Intent intent = new Intent();
            intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intent.setPackage(str);
            C9570ve.m38304W(c9570ve.mo38004d(), intent);
        }
        c9570ve.m38385v0();
    }
}
