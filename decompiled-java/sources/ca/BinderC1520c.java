package ca;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import p128fb.AbstractBinderC5124u4;
import p291m9.C7969v;
import p457tb.C11292k;

/* JADX INFO: renamed from: ca.c */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1520c extends AbstractBinderC5124u4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11292k f6410a;

    public BinderC1520c(C1518a c1518a, C11292k c11292k) {
        this.f6410a = c11292k;
    }

    @Override // p128fb.InterfaceC5130v4
    /* JADX INFO: renamed from: E0 */
    public final void mo8238E0(Status status, PendingIntent pendingIntent) {
        C7969v.m32602a(status, pendingIntent, this.f6410a);
    }
}
