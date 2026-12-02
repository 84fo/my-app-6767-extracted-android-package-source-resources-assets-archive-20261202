package p588ya;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p329o9.AbstractC9147i;
import p329o9.C9138f;
import p616z8.C13754b;
import p616z8.C13755c;

/* JADX INFO: renamed from: ya.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13181b extends AbstractC9147i {

    /* JADX INFO: renamed from: e */
    public final Bundle f48344e;

    public C13181b(Context context, Looper looper, C9138f c9138f, C13755c c13755c, InterfaceC7918e interfaceC7918e, InterfaceC7945n interfaceC7945n) {
        super(context, looper, 16, c9138f, interfaceC7918e, interfaceC7945n);
        this.f48344e = c13755c == null ? new Bundle() : c13755c.m52288a();
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return iInterfaceQueryLocalInterface instanceof C13182c ? (C13182c) iInterfaceQueryLocalInterface : new C13182c(iBinder);
    }

    @Override // p329o9.AbstractC9132d
    public final Bundle getGetServiceRequestExtraArgs() {
        return this.f48344e;
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // p329o9.AbstractC9132d
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // p329o9.AbstractC9132d
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final boolean requiresSignIn() {
        C9138f c9138fM37445d = m37445d();
        return (TextUtils.isEmpty(c9138fM37445d.m37405b()) || c9138fM37445d.m37408e(C13754b.f50162a).isEmpty()) ? false : true;
    }

    @Override // p329o9.AbstractC9132d
    public final boolean usesClientTelemetry() {
        return true;
    }
}
