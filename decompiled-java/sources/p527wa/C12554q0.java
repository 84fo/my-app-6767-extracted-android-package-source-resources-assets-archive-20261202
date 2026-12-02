package p527wa;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import nf.AbstractBinderC8672d;
import p268l9.C7480a;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p329o9.AbstractC9147i;
import p329o9.C9138f;

/* JADX INFO: renamed from: wa.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12554q0 extends AbstractC9147i {

    /* JADX INFO: renamed from: e */
    public static final C7480a.g f45901e;

    /* JADX INFO: renamed from: f */
    public static final C7480a.a f45902f;

    /* JADX INFO: renamed from: g */
    public static final C7480a f45903g;

    static {
        C7480a.g gVar = new C7480a.g();
        f45901e = gVar;
        C12552p0 c12552p0 = new C12552p0();
        f45902f = c12552p0;
        f45903g = new C7480a("AppIndexing.API", c12552p0, gVar);
    }

    public C12554q0(Context context, Looper looper, C9138f c9138f, InterfaceC7918e interfaceC7918e, InterfaceC7945n interfaceC7945n) {
        super(context, looper, 113, c9138f, interfaceC7918e, interfaceC7945n);
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        return AbstractBinderC8672d.m35609s2(iBinder);
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 12600000;
    }

    @Override // p329o9.AbstractC9132d
    public final String getServiceDescriptor() {
        return "com.google.firebase.appindexing.internal.IAppIndexingService";
    }

    @Override // p329o9.AbstractC9132d
    public final String getStartServiceAction() {
        return "com.google.android.gms.icing.APP_INDEXING_SERVICE";
    }

    @Override // p329o9.AbstractC9132d
    public final boolean usesClientTelemetry() {
        return true;
    }
}
