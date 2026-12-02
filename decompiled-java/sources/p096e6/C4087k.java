package p096e6;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p042c6.NetworkState;
import p165h6.C6127p;
import p190i6.InterfaceC6426b;
import p583y5.AbstractC13134w;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e6.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u001b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001c¨\u0006\u001e"}, m29992d2 = {"Le6/k;", "Le6/h;", "Lc6/h;", "Landroid/content/Context;", "context", "Li6/b;", "taskExecutor", "<init>", "(Landroid/content/Context;Li6/b;)V", "o", "()Lc6/h;", BuildConfig.FLAVOR, "i", "()V", "j", "Landroid/net/ConnectivityManager;", "f", "Landroid/net/ConnectivityManager;", "connectivityManager", BuildConfig.FLAVOR, "g", "Ljava/lang/Object;", "lock", BuildConfig.FLAVOR, "h", "Z", "isBlocked", "e6/k$a", "Le6/k$a;", "networkCallback", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4087k extends AbstractC4084h<NetworkState> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public volatile boolean isBlocked;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final a networkCallback;

    /* JADX INFO: renamed from: e6.k$a */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"e6/k$a", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "capabilities", BuildConfig.FLAVOR, "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onLost", "(Landroid/net/Network;)V", BuildConfig.FLAVOR, "blocked", "onBlockedStatusChanged", "(Landroid/net/Network;Z)V", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onBlockedStatusChanged(Network network, boolean blocked) {
            Intrinsics.checkNotNullParameter(network, "network");
            if (Intrinsics.m30301c(network, C4087k.this.connectivityManager.getActiveNetwork())) {
                AbstractC13134w.m50183e().mo50186a(C4086j.f17063a, "Network blocked status changed: " + blocked);
                NetworkState networkStateM20435e = C4087k.this.m20435e();
                Object obj = C4087k.this.lock;
                C4087k c4087k = C4087k.this;
                synchronized (obj) {
                    if (c4087k.isBlocked == blocked) {
                        return;
                    }
                    c4087k.isBlocked = blocked;
                    Unit unit = Unit.f28062a;
                    C4087k.this.m20437h(NetworkState.m8128b(networkStateM20435e, false, false, false, false, blocked, 15, null));
                }
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(capabilities, "capabilities");
            AbstractC13134w.m50183e().mo50186a(C4086j.f17063a, "Network capabilities changed: " + capabilities);
            C4087k c4087k = C4087k.this;
            c4087k.m20437h(C4086j.m20441c(c4087k.connectivityManager, C4087k.this.isBlocked));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            AbstractC13134w.m50183e().mo50186a(C4086j.f17063a, "Network connection lost");
            C4087k.this.m20437h(new NetworkState(false, false, false, false, false));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4087k(@NotNull Context context, @NotNull InterfaceC6426b taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Object systemService = getAppContext().getSystemService("connectivity");
        Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        this.lock = new Object();
        this.networkCallback = new a();
    }

    @Override // p096e6.AbstractC4084h
    /* JADX INFO: renamed from: i */
    public void mo20428i() {
        try {
            AbstractC13134w.m50183e().mo50186a(C4086j.f17063a, "Registering network callback");
            C6127p.m26684a(this.connectivityManager, this.networkCallback);
        } catch (IllegalArgumentException e10) {
            AbstractC13134w.m50183e().mo50189d(C4086j.f17063a, "Received exception while registering network callback", e10);
        } catch (SecurityException e11) {
            AbstractC13134w.m50183e().mo50189d(C4086j.f17063a, "Received exception while registering network callback", e11);
        }
    }

    @Override // p096e6.AbstractC4084h
    /* JADX INFO: renamed from: j */
    public void mo20429j() {
        try {
            AbstractC13134w.m50183e().mo50186a(C4086j.f17063a, "Unregistering network callback");
            this.connectivityManager.unregisterNetworkCallback(this.networkCallback);
        } catch (IllegalArgumentException e10) {
            AbstractC13134w.m50183e().mo50189d(C4086j.f17063a, "Received exception while unregistering network callback", e10);
        } catch (SecurityException e11) {
            AbstractC13134w.m50183e().mo50189d(C4086j.f17063a, "Received exception while unregistering network callback", e11);
        }
    }

    @Override // p096e6.AbstractC4084h
    @NotNull
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public NetworkState mo20420f() {
        return C4086j.m20441c(this.connectivityManager, this.isBlocked);
    }
}
