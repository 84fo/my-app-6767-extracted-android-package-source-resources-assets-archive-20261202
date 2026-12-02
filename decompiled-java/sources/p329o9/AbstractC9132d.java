package p329o9;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p242k9.C7038b;
import p242k9.C7042d;
import p242k9.C7046f;

/* JADX INFO: renamed from: o9.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9132d<T extends IInterface> {
    private volatile String zzA;
    private C7038b zzC;
    private boolean zzD;
    private volatile C9158l1 zzE;
    C9185u1 zza;
    final Handler zzb;

    @NonNull
    protected c zzc;

    @NonNull
    protected AtomicInteger zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private volatile String zzk;
    private final Context zzl;
    private final Looper zzm;
    private final AbstractC9150j zzn;
    private final C7046f zzo;
    private final Object zzp;
    private final Object zzq;
    private InterfaceC9162n zzr;
    private IInterface zzs;
    private final ArrayList zzt;
    private ServiceConnectionC9146h1 zzu;
    private int zzv;
    private final a zzw;
    private final b zzx;
    private final int zzy;
    private final String zzz;
    private static final C7042d[] zze = new C7042d[0];

    @NonNull
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = {"service_esmobile", "service_googleme"};

    /* JADX INFO: renamed from: o9.d$a */
    public interface a {
        void onConnected(Bundle bundle);

        void onConnectionSuspended(int i10);
    }

    /* JADX INFO: renamed from: o9.d$b */
    public interface b {
        void onConnectionFailed(@NonNull C7038b c7038b);
    }

    /* JADX INFO: renamed from: o9.d$c */
    public interface c {
        /* JADX INFO: renamed from: c */
        void mo32557c(@NonNull C7038b c7038b);
    }

    /* JADX INFO: renamed from: o9.d$d */
    public class d implements c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9132d f34824a;

        public d(AbstractC9132d abstractC9132d) {
            Objects.requireNonNull(abstractC9132d);
            this.f34824a = abstractC9132d;
        }

        @Override // p329o9.AbstractC9132d.c
        /* JADX INFO: renamed from: c */
        public final void mo32557c(@NonNull C7038b c7038b) {
            if (c7038b.m29530F3()) {
                AbstractC9132d abstractC9132d = this.f34824a;
                abstractC9132d.getRemoteService(null, abstractC9132d.getScopes());
            } else {
                AbstractC9132d abstractC9132d2 = this.f34824a;
                if (abstractC9132d2.zzl() != null) {
                    abstractC9132d2.zzl().onConnectionFailed(c7038b);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o9.d$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo32495a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC9132d(@NonNull Context context, @NonNull Looper looper, int i10, a aVar, b bVar, String str) {
        AbstractC9150j abstractC9150jM37452a = AbstractC9150j.m37452a(context);
        C7046f c7046fM29562f = C7046f.m29562f();
        C9177s.m37507l(aVar);
        C9177s.m37507l(bVar);
        this(context, looper, abstractC9150jM37452a, c7046fM29562f, i10, aVar, bVar, str);
    }

    private final void zzp(int i10, IInterface iInterface) {
        C9185u1 c9185u1;
        C9177s.m37496a((i10 == 4) == (iInterface != null));
        synchronized (this.zzp) {
            try {
                this.zzv = i10;
                this.zzs = iInterface;
                Bundle bundle = null;
                if (i10 == 1) {
                    ServiceConnectionC9146h1 serviceConnectionC9146h1 = this.zzu;
                    if (serviceConnectionC9146h1 != null) {
                        AbstractC9150j abstractC9150j = this.zzn;
                        String strM37529a = this.zza.m37529a();
                        C9177s.m37507l(strM37529a);
                        abstractC9150j.m37455d(strM37529a, this.zza.m37530b(), 4225, serviceConnectionC9146h1, zza(), this.zza.m37531c());
                        this.zzu = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    ServiceConnectionC9146h1 serviceConnectionC9146h2 = this.zzu;
                    if (serviceConnectionC9146h2 != null && (c9185u1 = this.zza) != null) {
                        String strM37529a2 = c9185u1.m37529a();
                        String strM37530b = c9185u1.m37530b();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strM37529a2).length() + 70 + String.valueOf(strM37530b).length());
                        sb2.append("Calling connect() while still connected, missing disconnect() for ");
                        sb2.append(strM37529a2);
                        sb2.append(" on ");
                        sb2.append(strM37530b);
                        Log.e("GmsClient", sb2.toString());
                        AbstractC9150j abstractC9150j2 = this.zzn;
                        String strM37529a3 = this.zza.m37529a();
                        C9177s.m37507l(strM37529a3);
                        abstractC9150j2.m37455d(strM37529a3, this.zza.m37530b(), 4225, serviceConnectionC9146h2, zza(), this.zza.m37531c());
                        this.zzd.incrementAndGet();
                    }
                    ServiceConnectionC9146h1 serviceConnectionC9146h3 = new ServiceConnectionC9146h1(this, this.zzd.get());
                    this.zzu = serviceConnectionC9146h3;
                    C9185u1 c9185u2 = (this.zzv != 3 || getLocalStartServiceAction() == null) ? new C9185u1(getStartServicePackage(), getStartServiceAction(), false, 4225, getUseDynamicLookup()) : new C9185u1(getContext().getPackageName(), getLocalStartServiceAction(), true, 4225, false);
                    this.zza = c9185u2;
                    if (c9185u2.m37531c() && getMinApkVersion() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.m37529a())));
                    }
                    AbstractC9150j abstractC9150j3 = this.zzn;
                    String strM37529a4 = this.zza.m37529a();
                    C9177s.m37507l(strM37529a4);
                    C7038b c7038bMo37454c = abstractC9150j3.mo37454c(new C9170p1(strM37529a4, this.zza.m37530b(), 4225, this.zza.m37531c()), serviceConnectionC9146h3, zza(), getBindServiceExecutor());
                    if (!c7038bMo37454c.m29530F3()) {
                        String strM37529a5 = this.zza.m37529a();
                        String strM37530b2 = this.zza.m37530b();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(strM37529a5).length() + 34 + String.valueOf(strM37530b2).length());
                        sb3.append("unable to connect to service: ");
                        sb3.append(strM37529a5);
                        sb3.append(" on ");
                        sb3.append(strM37530b2);
                        Log.w("GmsClient", sb3.toString());
                        int iM29526B3 = c7038bMo37454c.m29526B3() == -1 ? 16 : c7038bMo37454c.m29526B3();
                        if (c7038bMo37454c.m29528D3() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c7038bMo37454c.m29528D3());
                        }
                        zzb(iM29526B3, bundle, this.zzd.get());
                    }
                } else if (i10 == 4) {
                    C9177s.m37507l(iInterface);
                    onConnectedLocked(iInterface);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void checkAvailabilityAndConnect() {
        int iMo29541h = this.zzo.mo29541h(this.zzl, getMinApkVersion());
        if (iMo29541h == 0) {
            connect(new d(this));
        } else {
            zzp(1, null);
            triggerNotAvailable(new d(this), iMo29541h, null);
        }
    }

    public final void checkConnected() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public void connect(@NonNull c cVar) {
        C9177s.m37508m(cVar, "Connection progress callbacks cannot be null.");
        this.zzc = cVar;
        zzp(2, null);
    }

    public abstract T createServiceInterface(@NonNull IBinder iBinder);

    public void disconnect() {
        this.zzd.incrementAndGet();
        ArrayList arrayList = this.zzt;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((AbstractC9140f1) arrayList.get(i10)).m37433d();
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.zzq) {
            this.zzr = null;
        }
        zzp(1, null);
    }

    public boolean enableLocalFallback() {
        return false;
    }

    public Account getAccount() {
        return null;
    }

    @NonNull
    public C7042d[] getApiFeatures() {
        return zze;
    }

    public final C7042d[] getAvailableFeatures() {
        C9158l1 c9158l1 = this.zzE;
        if (c9158l1 == null) {
            return null;
        }
        return c9158l1.f34900g;
    }

    public Executor getBindServiceExecutor() {
        return null;
    }

    public Bundle getConnectionHint() {
        return null;
    }

    @NonNull
    public final Context getContext() {
        return this.zzl;
    }

    @NonNull
    public String getEndpointPackageName() {
        C9185u1 c9185u1;
        if (!isConnected() || (c9185u1 = this.zza) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return c9185u1.m37530b();
    }

    public int getGCoreServiceId() {
        return this.zzy;
    }

    @NonNull
    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    public String getLocalStartServiceAction() {
        return null;
    }

    public int getMinApkVersion() {
        return C7046f.f27733a;
    }

    public void getRemoteService(InterfaceC9156l interfaceC9156l, @NonNull Set<Scope> set) {
        Bundle getServiceRequestExtraArgs = getGetServiceRequestExtraArgs();
        String str = Build.VERSION.SDK_INT < 31 ? this.zzA : this.zzA;
        int i10 = this.zzy;
        int i11 = C7046f.f27733a;
        Scope[] scopeArr = C9144h.f34861t;
        Bundle bundle = new Bundle();
        C7042d[] c7042dArr = C9144h.f34862u;
        C9144h c9144h = new C9144h(6, i10, i11, null, null, scopeArr, bundle, null, c7042dArr, c7042dArr, true, 0, false, str);
        c9144h.f34866i = this.zzl.getPackageName();
        c9144h.f34869l = getServiceRequestExtraArgs;
        if (set != null) {
            c9144h.f34868k = (Scope[]) set.toArray(new Scope[0]);
        }
        if (requiresSignIn()) {
            Account account = getAccount();
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            c9144h.f34870m = account;
            if (interfaceC9156l != null) {
                c9144h.f34867j = interfaceC9156l.asBinder();
            }
        } else if (requiresAccount()) {
            c9144h.f34870m = getAccount();
        }
        c9144h.f34871n = zze;
        c9144h.f34872o = getApiFeatures();
        if (usesClientTelemetry()) {
            c9144h.f34875r = true;
        }
        try {
            synchronized (this.zzq) {
                try {
                    InterfaceC9162n interfaceC9162n = this.zzr;
                    if (interfaceC9162n != null) {
                        interfaceC9162n.mo37471h1(new BinderC9143g1(this, this.zzd.get()), c9144h);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            triggerConnectionSuspended(3);
        } catch (RemoteException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        }
    }

    @NonNull
    public Set<Scope> getScopes() {
        return Collections.EMPTY_SET;
    }

    @NonNull
    public final T getService() {
        T t8;
        synchronized (this.zzp) {
            try {
                if (this.zzv == 5) {
                    throw new DeadObjectException();
                }
                checkConnected();
                IInterface iInterface = this.zzs;
                C9177s.m37508m(iInterface, "Client is connected but service is null");
                t8 = (T) iInterface;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return t8;
    }

    @NonNull
    public abstract String getServiceDescriptor();

    @NonNull
    public abstract String getStartServiceAction();

    @NonNull
    public String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public C9141g getTelemetryConfiguration() {
        C9158l1 c9158l1 = this.zzE;
        if (c9158l1 == null) {
            return null;
        }
        return c9158l1.f34902i;
    }

    public boolean getUseDynamicLookup() {
        return getMinApkVersion() >= 211700000;
    }

    public boolean hasConnectionInfo() {
        return this.zzE != null;
    }

    public boolean isConnected() {
        boolean z10;
        synchronized (this.zzp) {
            z10 = this.zzv == 4;
        }
        return z10;
    }

    public boolean isConnecting() {
        boolean z10;
        synchronized (this.zzp) {
            int i10 = this.zzv;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    public void onConnectedLocked(@NonNull T t8) {
        this.zzh = System.currentTimeMillis();
    }

    public void onConnectionFailed(@NonNull C7038b c7038b) {
        this.zzi = c7038b.m29526B3();
        this.zzj = System.currentTimeMillis();
    }

    public void onConnectionSuspended(int i10) {
        this.zzf = i10;
        this.zzg = System.currentTimeMillis();
    }

    public void onPostInitHandler(int i10, IBinder iBinder, Bundle bundle, int i11) {
        C9149i1 c9149i1 = new C9149i1(this, i10, iBinder, bundle);
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(1, i11, -1, c9149i1));
    }

    public void onUserSignOut(@NonNull e eVar) {
        eVar.mo32495a();
    }

    public boolean requiresAccount() {
        return false;
    }

    public boolean requiresGooglePlayServices() {
        return true;
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void setAttributionTag(@NonNull String str) {
        this.zzA = str;
    }

    public void triggerConnectionSuspended(int i10) {
        int i11 = this.zzd.get();
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(6, i11, i10));
    }

    public void triggerNotAvailable(@NonNull c cVar, int i10, PendingIntent pendingIntent) {
        C9177s.m37508m(cVar, "Connection progress callbacks cannot be null.");
        this.zzc = cVar;
        int i11 = this.zzd.get();
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(3, i11, i10, pendingIntent));
    }

    public boolean usesClientTelemetry() {
        return false;
    }

    @NonNull
    public final String zza() {
        String str = this.zzz;
        return str == null ? this.zzl.getClass().getName() : str;
    }

    public final void zzb(int i10, Bundle bundle, int i11) {
        C9152j1 c9152j1 = new C9152j1(this, i10, bundle);
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(7, i11, -1, c9152j1));
    }

    public final /* synthetic */ void zzc(C9158l1 c9158l1) {
        this.zzE = c9158l1;
        if (usesClientTelemetry()) {
            C9141g c9141g = c9158l1.f34902i;
            C9180t.m37519b().m37521c(c9141g == null ? null : c9141g.m37439F3());
        }
    }

    public final /* synthetic */ void zzd(int i10, IInterface iInterface) {
        zzp(i10, null);
    }

    public final /* synthetic */ boolean zze(int i10, int i11, IInterface iInterface) {
        synchronized (this.zzp) {
            try {
                if (this.zzv != i10) {
                    return false;
                }
                zzp(i11, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final /* synthetic */ void zzf(int i10) {
        int i11;
        int i12;
        synchronized (this.zzp) {
            i11 = this.zzv;
        }
        if (i11 == 3) {
            this.zzD = true;
            i12 = 5;
        } else {
            i12 = 4;
        }
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(i12, this.zzd.get(), 16));
    }

    public final /* synthetic */ boolean zzg() {
        if (this.zzD || TextUtils.isEmpty(getServiceDescriptor()) || TextUtils.isEmpty(getLocalStartServiceAction())) {
            return false;
        }
        try {
            Class.forName(getServiceDescriptor());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final /* synthetic */ Object zzh() {
        return this.zzq;
    }

    public final /* synthetic */ void zzi(InterfaceC9162n interfaceC9162n) {
        this.zzr = interfaceC9162n;
    }

    public final /* synthetic */ ArrayList zzj() {
        return this.zzt;
    }

    public final /* synthetic */ a zzk() {
        return this.zzw;
    }

    public final /* synthetic */ b zzl() {
        return this.zzx;
    }

    public final /* synthetic */ C7038b zzm() {
        return this.zzC;
    }

    public final /* synthetic */ void zzn(C7038b c7038b) {
        this.zzC = c7038b;
    }

    public final /* synthetic */ boolean zzo() {
        return this.zzD;
    }

    public AbstractC9132d(@NonNull Context context, @NonNull Looper looper, @NonNull AbstractC9150j abstractC9150j, @NonNull C7046f c7046f, int i10, a aVar, b bVar, String str) {
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzC = null;
        this.zzD = false;
        this.zzE = null;
        this.zzd = new AtomicInteger(0);
        C9177s.m37508m(context, "Context must not be null");
        this.zzl = context;
        C9177s.m37508m(looper, "Looper must not be null");
        this.zzm = looper;
        C9177s.m37508m(abstractC9150j, "Supervisor must not be null");
        this.zzn = abstractC9150j;
        C9177s.m37508m(c7046f, "API availability must not be null");
        this.zzo = c7046f;
        this.zzb = new HandlerC9137e1(this, looper);
        this.zzy = i10;
        this.zzw = aVar;
        this.zzx = bVar;
        this.zzz = str;
    }

    public void disconnect(@NonNull String str) {
        this.zzk = str;
        disconnect();
    }
}
