package za;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import p291m9.C7969v;
import p457tb.C11292k;

/* JADX INFO: renamed from: za.n */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC13786n extends AbstractBinderC13768b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11292k f50194a;

    public BinderC13786n(C13787o c13787o, C11292k c11292k) {
        this.f50194a = c11292k;
    }

    @Override // za.InterfaceC13770c0
    /* JADX INFO: renamed from: k */
    public final void mo52300k(Status status, PendingIntent pendingIntent) {
        C7969v.m32602a(status, pendingIntent, this.f50194a);
    }
}
