package p415rb;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import p099e9.C4102c;
import p242k9.C7038b;
import p268l9.AbstractC7487h;
import p329o9.AbstractC9132d;
import p329o9.AbstractC9147i;
import p329o9.C9138f;
import p329o9.C9175r0;
import p329o9.C9177s;
import p381qb.InterfaceC10264f;

/* JADX INFO: renamed from: rb.a */
/* JADX INFO: loaded from: classes.dex */
public class C10641a extends AbstractC9147i<C10647g> implements InterfaceC10264f {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f39641i = 0;

    /* JADX INFO: renamed from: e */
    public final boolean f39642e;

    /* JADX INFO: renamed from: f */
    public final C9138f f39643f;

    /* JADX INFO: renamed from: g */
    public final Bundle f39644g;

    /* JADX INFO: renamed from: h */
    public final Integer f39645h;

    public C10641a(@NonNull Context context, @NonNull Looper looper, boolean z10, @NonNull C9138f c9138f, @NonNull Bundle bundle, @NonNull AbstractC7487h.a aVar, @NonNull AbstractC7487h.b bVar) {
        super(context, looper, 44, c9138f, aVar, bVar);
        this.f39642e = true;
        this.f39643f = c9138f;
        this.f39644g = bundle;
        this.f39645h = c9138f.m37414k();
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public static Bundle m42024g(@NonNull C9138f c9138f) {
        c9138f.m37413j();
        Integer numM37414k = c9138f.m37414k();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c9138f.m37404a());
        if (numM37414k != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numM37414k.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p381qb.InterfaceC10264f
    /* JADX INFO: renamed from: a */
    public final void mo41076a(InterfaceC10646f interfaceC10646f) {
        C9177s.m37508m(interfaceC10646f, "Expecting a valid ISignInCallbacks");
        try {
            Account accountM37406c = this.f39643f.m37406c();
            ((C10647g) getService()).m42025u2(new C10650j(1, new C9175r0(accountM37406c, ((Integer) C9177s.m37507l(this.f39645h)).intValue(), "<<default account>>".equals(accountM37406c.name) ? C4102c.m20469b(getContext()).m20472c() : null)), interfaceC10646f);
        } catch (RemoteException e10) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                interfaceC10646f.mo32478o0(new C10652l(1, new C7038b(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e10);
            }
        }
    }

    @Override // p381qb.InterfaceC10264f
    /* JADX INFO: renamed from: b */
    public final void mo41077b() {
        connect(new AbstractC9132d.d(this));
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final /* synthetic */ IInterface createServiceInterface(@NonNull IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C10647g ? (C10647g) iInterfaceQueryLocalInterface : new C10647g(iBinder);
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final Bundle getGetServiceRequestExtraArgs() {
        if (!getContext().getPackageName().equals(this.f39643f.m37410g())) {
            this.f39644g.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f39643f.m37410g());
        }
        return this.f39644g;
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // p329o9.AbstractC9132d
    @NonNull
    public final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final boolean requiresSignIn() {
        return this.f39642e;
    }
}
