package za;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import p291m9.C7969v;
import p457tb.C11292k;

/* JADX INFO: renamed from: za.m */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC13785m extends AbstractBinderC13772d0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11292k f50193a;

    public BinderC13785m(C13787o c13787o, C11292k c11292k) {
        this.f50193a = c11292k;
    }

    @Override // za.InterfaceC13774e0
    /* JADX INFO: renamed from: k */
    public final void mo52302k(Status status, PendingIntent pendingIntent) {
        C7969v.m32602a(status, pendingIntent, this.f50193a);
    }
}
