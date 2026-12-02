package p169ha;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.games.PlayerEntity;
import gb.AbstractC5789c;
import gb.C5797e;
import gb.C5852t0;
import java.util.Set;
import p100ea.C4135f;
import p100ea.C4139h;
import p100ea.C4150s;
import p100ea.C4155x;
import p242k9.C7038b;
import p242k9.C7042d;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p329o9.AbstractC9132d;
import p329o9.AbstractC9147i;
import p329o9.C9138f;
import p329o9.C9177s;
import p415rb.C10641a;
import p457tb.C11292k;

/* JADX INFO: renamed from: ha.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6151c extends AbstractC9147i {

    /* JADX INFO: renamed from: e */
    public final AbstractC5789c f23498e;

    /* JADX INFO: renamed from: f */
    public final String f23499f;

    /* JADX INFO: renamed from: g */
    public PlayerEntity f23500g;

    /* JADX INFO: renamed from: h */
    public final ViewOnAttachStateChangeListenerC6157i f23501h;

    /* JADX INFO: renamed from: i */
    public boolean f23502i;

    /* JADX INFO: renamed from: o */
    public final long f23503o;

    /* JADX INFO: renamed from: p */
    public final C6158j f23504p;

    /* JADX INFO: renamed from: q */
    public final C4155x f23505q;

    public C6151c(Context context, Looper looper, C9138f c9138f, C4155x c4155x, InterfaceC7918e interfaceC7918e, InterfaceC7945n interfaceC7945n, C6158j c6158j) {
        super(context, looper, 1, c9138f, interfaceC7918e, interfaceC7945n);
        this.f23498e = new C6167s(this);
        this.f23502i = false;
        this.f23499f = c9138f.m37410g();
        this.f23504p = (C6158j) C9177s.m37507l(c6158j);
        ViewOnAttachStateChangeListenerC6157i viewOnAttachStateChangeListenerC6157iM26754b = ViewOnAttachStateChangeListenerC6157i.m26754b(this, c9138f.m37409f());
        this.f23501h = viewOnAttachStateChangeListenerC6157iM26754b;
        this.f23503o = hashCode();
        this.f23505q = c4155x;
        if (c9138f.m37412i() != null || (context instanceof Activity)) {
            viewOnAttachStateChangeListenerC6157iM26754b.m26759f(c9138f.m37412i());
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m26740k(RemoteException remoteException) {
        C5852t0.m26056e("GamesGmsClientImpl", "service died", remoteException);
    }

    @Override // p329o9.AbstractC9147i, p268l9.C7480a.f
    /* JADX INFO: renamed from: c */
    public final Set mo26741c() {
        return getScopes();
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final void connect(AbstractC9132d.c cVar) {
        this.f23500g = null;
        super.connect(cVar);
    }

    @Override // p329o9.AbstractC9132d
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.games.internal.IGamesService");
        return iInterfaceQueryLocalInterface instanceof C6156h ? (C6156h) iInterfaceQueryLocalInterface : new C6156h(iBinder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final void disconnect() {
        this.f23502i = false;
        if (isConnected()) {
            try {
                this.f23498e.m25984a();
                ((C6156h) getService()).m26748u2(this.f23503o);
            } catch (RemoteException unused) {
                C5852t0.m26055d("GamesGmsClientImpl", "Failed to notify client disconnect.");
            }
        }
        super.disconnect();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final void m26742g(C11292k c11292k, boolean z10) {
        try {
            ((C6156h) getService()).m26753z2(new BinderC6172x(c11292k), z10);
        } catch (SecurityException e10) {
            C4139h.m20516a(c11292k, e10);
        }
    }

    @Override // p329o9.AbstractC9132d
    public final C7042d[] getApiFeatures() {
        return C4150s.f17160j;
    }

    @Override // p329o9.AbstractC9132d
    public final Bundle getConnectionHint() {
        return null;
    }

    @Override // p329o9.AbstractC9132d
    public final Bundle getGetServiceRequestExtraArgs() {
        String string = getContext().getResources().getConfiguration().locale.toString();
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.games.key.isHeadless", false);
        C4155x c4155x = this.f23505q;
        boolean z10 = c4155x.f17166b;
        bundle.putBoolean("com.google.android.gms.games.key.showConnectingPopup", true);
        bundle.putInt("com.google.android.gms.games.key.connectingPopupGravity", 17);
        bundle.putBoolean("com.google.android.gms.games.key.retryingSignIn", false);
        bundle.putInt("com.google.android.gms.games.key.sdkVariant", c4155x.f17169e);
        bundle.putString("com.google.android.gms.games.key.forceResolveAccountKey", null);
        bundle.putStringArrayList("com.google.android.gms.games.key.proxyApis", c4155x.f17171g);
        bundle.putBoolean("com.google.android.gms.games.key.unauthenticated", false);
        bundle.putBoolean("com.google.android.gms.games.key.skipPgaCheck", false);
        bundle.putBoolean("com.google.android.gms.games.key.skipWelcomePopup", false);
        bundle.putString("com.google.android.gms.games.key.realClientPackageName", null);
        bundle.putInt("com.google.android.gms.games.key.API_VERSION", 9);
        bundle.putString("com.google.android.gms.games.key.gameRunToken", c4155x.f17178n);
        bundle.putBoolean("com.google.android.gms.games.key.isGmsCoreUiInitiatedRequest", false);
        bundle.putString("com.google.android.gms.games.key.gamePackageName", this.f23499f);
        bundle.putString("com.google.android.gms.games.key.desiredLocale", string);
        bundle.putParcelable("com.google.android.gms.games.key.popupWindowToken", new BinderWrapper(this.f23501h.m26757d()));
        if (!bundle.containsKey("com.google.android.gms.games.key.API_VERSION")) {
            bundle.putInt("com.google.android.gms.games.key.API_VERSION", 9);
        }
        bundle.putBundle("com.google.android.gms.games.key.signInOptions", C10641a.m42024g(m37445d()));
        return bundle;
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // p329o9.AbstractC9132d
    public final String getServiceDescriptor() {
        return "com.google.android.gms.games.internal.IGamesService";
    }

    @Override // p329o9.AbstractC9132d
    public final String getStartServiceAction() {
        return "com.google.android.gms.games.service.START";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final void m26743h(C11292k c11292k, String str) {
        BinderC6171w binderC6171w = c11292k == null ? null : new BinderC6171w(c11292k);
        try {
            C6156h c6156h = (C6156h) getService();
            ViewOnAttachStateChangeListenerC6157i viewOnAttachStateChangeListenerC6157i = this.f23501h;
            c6156h.m26752y2(binderC6171w, str, viewOnAttachStateChangeListenerC6157i.m26757d(), viewOnAttachStateChangeListenerC6157i.m26756c());
        } catch (SecurityException e10) {
            C4139h.m20516a(c11292k, e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final void m26744i(IBinder iBinder, Bundle bundle) {
        if (isConnected()) {
            if (this.f23505q.f17179o.m26782b() && this.f23504p.m26763b()) {
                return;
            }
            try {
                ((C6156h) getService()).m26750w2(iBinder, bundle);
                this.f23504p.m26764c();
            } catch (RemoteException e10) {
                m26740k(e10);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m26745j() {
        if (isConnected()) {
            try {
                ((C6156h) getService()).m26751x2();
            } catch (RemoteException e10) {
                m26740k(e10);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m26746l(C6163o c6163o) {
        c6163o.m26767c(this.f23501h);
    }

    @Override // p329o9.AbstractC9132d
    public final /* bridge */ /* synthetic */ void onConnectedLocked(@NonNull IInterface iInterface) {
        C6156h c6156h = (C6156h) iInterface;
        super.onConnectedLocked(c6156h);
        if (this.f23502i) {
            this.f23501h.m26760g();
            this.f23502i = false;
        }
        try {
            c6156h.m26747t2(new BinderC6168t(new C5797e(this.f23501h.m26758e())), this.f23503o);
        } catch (RemoteException e10) {
            m26740k(e10);
        }
    }

    @Override // p329o9.AbstractC9132d
    public final void onConnectionFailed(C7038b c7038b) {
        super.onConnectionFailed(c7038b);
        this.f23502i = false;
    }

    @Override // p329o9.AbstractC9132d
    public final void onPostInitHandler(int i10, IBinder iBinder, Bundle bundle, int i11) {
        if (i10 == 0) {
            i10 = 0;
            if (bundle != null) {
                bundle.setClassLoader(C6151c.class.getClassLoader());
                this.f23502i = bundle.getBoolean("show_welcome_popup");
                this.f23500g = (PlayerEntity) bundle.getParcelable("com.google.android.gms.games.current_player");
            }
        }
        super.onPostInitHandler(i10, iBinder, bundle, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final void onUserSignOut(@NonNull AbstractC9132d.e eVar) {
        try {
            C6169u c6169u = new C6169u(eVar);
            this.f23498e.m25984a();
            try {
                ((C6156h) getService()).m26749v2(new BinderC6170v(c6169u));
            } catch (SecurityException unused) {
                c6169u.mo9764b(C4135f.m20513b(4));
            }
        } catch (RemoteException unused2) {
            eVar.mo32495a();
        }
    }

    @Override // p329o9.AbstractC9132d
    public final boolean requiresAccount() {
        return true;
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final boolean requiresSignIn() {
        return !this.f23505q.f17179o.m26783c();
    }

    @Override // p329o9.AbstractC9132d
    public final boolean usesClientTelemetry() {
        return true;
    }
}
