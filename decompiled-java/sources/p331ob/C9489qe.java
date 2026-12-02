package p331ob;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: renamed from: ob.qe */
/* JADX INFO: loaded from: classes.dex */
public final class C9489qe implements InterfaceC9287ef {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9570ve f35865a;

    public C9489qe(C9570ve c9570ve) {
        Objects.requireNonNull(c9570ve);
        this.f35865a = c9570ve;
    }

    @Override // p331ob.InterfaceC9287ef
    /* JADX INFO: renamed from: a */
    public final void mo37716a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.f35865a.mo38002b().m37951t(new RunnableC9472pe(this, str, str2, bundle));
            return;
        }
        C9570ve c9570ve = this.f35865a;
        if (c9570ve.m38388x0() != null) {
            c9570ve.m38388x0().mo38001a().m37621o().m38562b("AppId not known when logging event", str2);
        }
    }
}
