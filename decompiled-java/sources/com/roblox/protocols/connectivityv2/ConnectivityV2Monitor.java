package com.roblox.protocols.connectivityv2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import androidx.annotation.Keep;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.connectivityv2.ConnectivityV2Monitor;
import com.roblox.protocols.connectivityv2platforminterface.generated.IConnectivityV2CoreListener;
import com.roblox.protocols.connectivityv2platforminterface.generated.IPlatformConnectivityV2;
import com.roblox.protocols.connectivityv2platforminterface.generated.NetworkChangeReport;
import com.roblox.protocols.connectivityv2platforminterface.generated.NetworkChangeReportV2;
import com.roblox.protocols.connectivityv2platforminterface.generated.NetworkInterfaceType;
import com.roblox.protocols.connectivityv2platforminterface.generated.NetworkValidationState;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0992j;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p261l2.C7418b;
import p340ok.C9721q;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m29991d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002JKB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J3\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u0016*\u00020\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020\u0016*\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\u0004\u0018\u00010$*\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u0004\u0018\u00010$*\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b'\u0010&J\u0013\u0010)\u001a\u00020\u0016*\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010\u0003J#\u00100\u001a\u00020-2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0001¢\u0006\u0004\b.\u0010/J-\u00104\u001a\u0002012\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b2\u00103R\u0014\u00106\u001a\u0002058\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010=\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010H\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006L"}, m29992d2 = {"Lcom/roblox/protocols/connectivityv2/ConnectivityV2Monitor;", "Lcom/roblox/protocols/connectivityv2platforminterface/generated/IPlatformConnectivityV2;", "<init>", "()V", "T", "Lkotlin/Function0;", "action", "withMonitorLock", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "setup", "(Landroid/content/Context;)V", "registerDataSaverReceiver", "unregisterDataSaverReceiver", "reportCurrentNetwork", "reportNoNetwork", "Landroid/net/NetworkCapabilities;", "capabilities", "Landroid/net/LinkProperties;", "linkProperties", BuildConfig.FLAVOR, "dataSaverEnabled", "meteringEnabled", "reportNetwork", "(Landroid/net/NetworkCapabilities;Landroid/net/LinkProperties;ZZ)V", "Lcom/roblox/protocols/connectivityv2platforminterface/generated/NetworkInterfaceType;", "interfaceType", "(Landroid/net/NetworkCapabilities;)Lcom/roblox/protocols/connectivityv2platforminterface/generated/NetworkInterfaceType;", "isMetered", "(Landroid/net/NetworkCapabilities;)Z", "Landroid/net/ConnectivityManager;", "isDataSaverEnabled", "(Landroid/net/ConnectivityManager;)Z", BuildConfig.FLAVOR, "Landroid/net/LinkAddress;", "firstUsableIpv4", "(Ljava/util/List;)Landroid/net/LinkAddress;", "firstUsableIpv6", "Ljava/net/InetAddress;", "isUsableAddress", "(Ljava/net/InetAddress;)Z", "startMonitoring", "stopMonitoring", "Lcom/roblox/protocols/connectivityv2platforminterface/generated/NetworkChangeReport;", "buildReportLegacy$universalapp_googleProdRelease", "(Landroid/net/NetworkCapabilities;Landroid/net/LinkProperties;)Lcom/roblox/protocols/connectivityv2platforminterface/generated/NetworkChangeReport;", "buildReportLegacy", "Lcom/roblox/protocols/connectivityv2platforminterface/generated/NetworkChangeReportV2;", "buildReportV2$universalapp_googleProdRelease", "(Landroid/net/NetworkCapabilities;Landroid/net/LinkProperties;Z)Lcom/roblox/protocols/connectivityv2platforminterface/generated/NetworkChangeReportV2;", "buildReportV2", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "Lkv/a;", "monitorMutex", "Lkv/a;", "applicationContext", "Landroid/content/Context;", "connectivityManager", "Landroid/net/ConnectivityManager;", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/content/BroadcastReceiver;", "dataSaverReceiver", "Landroid/content/BroadcastReceiver;", "Lcom/roblox/protocols/connectivityv2platforminterface/generated/IConnectivityV2CoreListener;", "coreListener", "Lcom/roblox/protocols/connectivityv2platforminterface/generated/IConnectivityV2CoreListener;", "setupInProgress", "Z", "b", "a", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class ConnectivityV2Monitor extends IPlatformConnectivityV2 {

    @NotNull
    private static final String TAG = "ConnectivityV2Monitor";

    @Nullable
    private static Context applicationContext;

    @Nullable
    private static ConnectivityManager connectivityManager;

    @Nullable
    private static IConnectivityV2CoreListener coreListener;

    @Nullable
    private static BroadcastReceiver dataSaverReceiver;

    @Nullable
    private static ConnectivityManager.NetworkCallback networkCallback;
    private static boolean setupInProgress;

    @NotNull
    public static final ConnectivityV2Monitor INSTANCE = new ConnectivityV2Monitor();

    @NotNull
    private static final InterfaceC7383a monitorMutex = C7389g.m30891b(false, 1, null);

    /* JADX INFO: renamed from: com.roblox.protocols.connectivityv2.ConnectivityV2Monitor$a */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lcom/roblox/protocols/connectivityv2/ConnectivityV2Monitor$a;", "Landroid/content/BroadcastReceiver;", "Lcom/roblox/protocols/connectivityv2/ConnectivityV2Monitor;", "monitor", "<init>", "(Lcom/roblox/protocols/connectivityv2/ConnectivityV2Monitor;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", BuildConfig.FLAVOR, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "Lcom/roblox/protocols/connectivityv2/ConnectivityV2Monitor;", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C3140a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ConnectivityV2Monitor monitor;

        public C3140a(@NotNull ConnectivityV2Monitor monitor) {
            Intrinsics.checkNotNullParameter(monitor, "monitor");
            this.monitor = monitor;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            this.monitor.reportCurrentNetwork();
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.connectivityv2.ConnectivityV2Monitor$b */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lcom/roblox/protocols/connectivityv2/ConnectivityV2Monitor$b;", "Landroid/net/ConnectivityManager$NetworkCallback;", "Lcom/roblox/protocols/connectivityv2/ConnectivityV2Monitor;", "monitor", "<init>", "(Lcom/roblox/protocols/connectivityv2/ConnectivityV2Monitor;)V", "Landroid/net/Network;", "network", BuildConfig.FLAVOR, "onAvailable", "(Landroid/net/Network;)V", "onLost", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "Landroid/net/LinkProperties;", "linkProperties", "onLinkPropertiesChanged", "(Landroid/net/Network;Landroid/net/LinkProperties;)V", "a", "Lcom/roblox/protocols/connectivityv2/ConnectivityV2Monitor;", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C3141b extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ConnectivityV2Monitor monitor;

        public C3141b(@NotNull ConnectivityV2Monitor monitor) {
            Intrinsics.checkNotNullParameter(monitor, "monitor");
            this.monitor = monitor;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            this.monitor.reportCurrentNetwork();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities networkCapabilities) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
            this.monitor.reportCurrentNetwork();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(@NotNull Network network, @NotNull LinkProperties linkProperties) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(linkProperties, "linkProperties");
            this.monitor.reportCurrentNetwork();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            this.monitor.reportNoNetwork();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.roblox.protocols.connectivityv2.ConnectivityV2Monitor$c */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"T", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.connectivityv2.ConnectivityV2Monitor$withMonitorLock$1", m26366f = "ConnectivityV2Monitor.kt", m26367l = {343}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3142c<T> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f12754t;

        /* JADX INFO: renamed from: u */
        public Object f12755u;

        /* JADX INFO: renamed from: v */
        public int f12756v;

        /* JADX INFO: renamed from: w */
        public int f12757w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Function0<T> f12758x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3142c(Function0<? extends T> function0, InterfaceC4681b<? super C3142c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12758x = function0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3142c(this.f12758x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super T> interfaceC4681b) {
            return ((C3142c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC7383a interfaceC7383a;
            Function0<T> function0;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12757w;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                interfaceC7383a = ConnectivityV2Monitor.monitorMutex;
                Function0<T> function1 = this.f12758x;
                this.f12754t = interfaceC7383a;
                this.f12755u = function1;
                this.f12756v = 0;
                this.f12757w = 1;
                if (interfaceC7383a.mo221d(null, this) == objM24843e) {
                    return objM24843e;
                }
                function0 = function1;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = (Function0) this.f12755u;
                interfaceC7383a = (InterfaceC7383a) this.f12754t;
                C13947o.m52701b(obj);
            }
            try {
                return function0.invoke();
            } finally {
                interfaceC7383a.mo223f(null);
            }
        }
    }

    private ConnectivityV2Monitor() {
    }

    public static /* synthetic */ NetworkChangeReportV2 buildReportV2$universalapp_googleProdRelease$default(ConnectivityV2Monitor connectivityV2Monitor, NetworkCapabilities networkCapabilities, LinkProperties linkProperties, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return connectivityV2Monitor.buildReportV2$universalapp_googleProdRelease(networkCapabilities, linkProperties, z10);
    }

    private final LinkAddress firstUsableIpv4(List<? extends LinkAddress> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            InetAddress address = ((LinkAddress) next).getAddress();
            if ((address instanceof Inet4Address) && INSTANCE.isUsableAddress(address)) {
                return (LinkAddress) next;
            }
        }
        next = null;
        return (LinkAddress) next;
    }

    private final LinkAddress firstUsableIpv6(List<? extends LinkAddress> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            InetAddress address = ((LinkAddress) next).getAddress();
            if ((address instanceof Inet6Address) && INSTANCE.isUsableAddress(address)) {
                return (LinkAddress) next;
            }
        }
        next = null;
        return (LinkAddress) next;
    }

    private final NetworkInterfaceType interfaceType(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities.hasTransport(1)) {
            return NetworkInterfaceType.WIFI;
        }
        if (networkCapabilities.hasTransport(0)) {
            return NetworkInterfaceType.CELLULAR;
        }
        return networkCapabilities.hasTransport(3) ? NetworkInterfaceType.WIRED : NetworkInterfaceType.UNKNOWN;
    }

    private final boolean isDataSaverEnabled(ConnectivityManager connectivityManager2) {
        return connectivityManager2.getRestrictBackgroundStatus() == 3;
    }

    private final boolean isMetered(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities.hasCapability(11)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 30 || !networkCapabilities.hasCapability(25);
    }

    private final boolean isUsableAddress(InetAddress inetAddress) {
        return (inetAddress.isAnyLocalAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isLoopbackAddress()) ? false : true;
    }

    private final void registerDataSaverReceiver() {
        Pair pair = (Pair) withMonitorLock(new Function0() { // from class: vl.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConnectivityV2Monitor.registerDataSaverReceiver$lambda$0();
            }
        });
        if (pair == null) {
            return;
        }
        Context context = (Context) pair.m29998a();
        final C3140a c3140a = (C3140a) pair.m29999b();
        try {
            C7418b.m30993m(context, c3140a, new IntentFilter("android.net.conn.RESTRICT_BACKGROUND_CHANGED"), 4);
        } catch (RuntimeException e10) {
            withMonitorLock(new Function0() { // from class: vl.f
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ConnectivityV2Monitor.registerDataSaverReceiver$lambda$1(c3140a);
                }
            });
            C9721q.m38946f(TAG, "Unable to register Data Saver receiver", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair registerDataSaverReceiver$lambda$0() {
        Context context = applicationContext;
        if (context == null || dataSaverReceiver != null) {
            return null;
        }
        C3140a c3140a = new C3140a(INSTANCE);
        dataSaverReceiver = c3140a;
        return C13951s.m52708a(context, c3140a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerDataSaverReceiver$lambda$1(C3140a c3140a) {
        if (dataSaverReceiver == c3140a) {
            dataSaverReceiver = null;
        }
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportCurrentNetwork() {
        ConnectivityManager connectivityManager2 = (ConnectivityManager) withMonitorLock(new Function0() { // from class: vl.d
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConnectivityV2Monitor.connectivityManager;
            }
        });
        if (connectivityManager2 == null) {
            return;
        }
        Network activeNetwork = connectivityManager2.getActiveNetwork();
        NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
        LinkProperties linkProperties = activeNetwork != null ? connectivityManager2.getLinkProperties(activeNetwork) : null;
        boolean zMo7427z = C1336h.m7066a().mo7427z();
        reportNetwork(networkCapabilities, linkProperties, zMo7427z && isDataSaverEnabled(connectivityManager2), zMo7427z);
    }

    private final void reportNetwork(NetworkCapabilities capabilities, LinkProperties linkProperties, boolean dataSaverEnabled, boolean meteringEnabled) {
        if (meteringEnabled) {
            IConnectivityV2CoreListener iConnectivityV2CoreListener = coreListener;
            if (iConnectivityV2CoreListener != null) {
                iConnectivityV2CoreListener.reportNetworkChangedV2(buildReportV2$universalapp_googleProdRelease(capabilities, linkProperties, dataSaverEnabled));
                return;
            }
            return;
        }
        IConnectivityV2CoreListener iConnectivityV2CoreListener2 = coreListener;
        if (iConnectivityV2CoreListener2 != null) {
            iConnectivityV2CoreListener2.reportNetworkChanged(buildReportLegacy$universalapp_googleProdRelease(capabilities, linkProperties));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportNoNetwork() {
        reportNetwork(null, null, false, C1336h.m7066a().mo7427z());
    }

    public static final void setup(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConnectivityV2Monitor connectivityV2Monitor = INSTANCE;
        if (((Boolean) connectivityV2Monitor.withMonitorLock(new Function0() { // from class: vl.a
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ConnectivityV2Monitor.setup$lambda$0(context));
            }
        })).booleanValue()) {
            try {
                final IConnectivityV2CoreListener platformImpl = IConnectivityV2CoreListener.setPlatformImpl(connectivityV2Monitor);
                connectivityV2Monitor.withMonitorLock(new Function0() { // from class: vl.c
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ConnectivityV2Monitor.setup$lambda$2(platformImpl);
                    }
                });
                connectivityV2Monitor.startMonitoring();
            } catch (RuntimeException e10) {
                INSTANCE.withMonitorLock(new Function0() { // from class: vl.b
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ConnectivityV2Monitor.setup$lambda$1();
                    }
                });
                throw e10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setup$lambda$0(Context context) {
        if (coreListener != null || setupInProgress) {
            return false;
        }
        setupInProgress = true;
        applicationContext = context.getApplicationContext();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$1() {
        setupInProgress = false;
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$2(IConnectivityV2CoreListener iConnectivityV2CoreListener) {
        setupInProgress = false;
        coreListener = iConnectivityV2CoreListener;
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair startMonitoring$lambda$0() {
        if (networkCallback != null) {
            return null;
        }
        Context context = applicationContext;
        ConnectivityManager connectivityManager2 = context != null ? (ConnectivityManager) context.getSystemService(ConnectivityManager.class) : null;
        if (connectivityManager2 == null) {
            C9721q.m38951k(TAG, "ConnectivityManager unavailable");
            return null;
        }
        C3141b c3141b = new C3141b(INSTANCE);
        connectivityManager = connectivityManager2;
        networkCallback = c3141b;
        return C13951s.m52708a(connectivityManager2, c3141b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startMonitoring$lambda$1(C3141b c3141b) {
        if (networkCallback == c3141b) {
            networkCallback = null;
            connectivityManager = null;
        }
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair stopMonitoring$lambda$0() {
        ConnectivityManager connectivityManager2 = connectivityManager;
        ConnectivityManager.NetworkCallback networkCallback2 = networkCallback;
        if (connectivityManager2 == null || networkCallback2 == null) {
            return null;
        }
        connectivityManager = null;
        networkCallback = null;
        return C13951s.m52708a(connectivityManager2, networkCallback2);
    }

    private final void unregisterDataSaverReceiver() {
        Pair pair = (Pair) withMonitorLock(new Function0() { // from class: vl.g
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConnectivityV2Monitor.unregisterDataSaverReceiver$lambda$0();
            }
        });
        if (pair == null) {
            return;
        }
        try {
            ((Context) pair.m29998a()).unregisterReceiver((BroadcastReceiver) pair.m29999b());
        } catch (IllegalArgumentException unused) {
            C9721q.m38951k(TAG, "Data Saver receiver was already unregistered");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair unregisterDataSaverReceiver$lambda$0() {
        Context context = applicationContext;
        BroadcastReceiver broadcastReceiver = dataSaverReceiver;
        if (context == null || broadcastReceiver == null) {
            return null;
        }
        dataSaverReceiver = null;
        return C13951s.m52708a(context, broadcastReceiver);
    }

    private final <T> T withMonitorLock(Function0<? extends T> action) {
        return (T) C0992j.m5717b(null, new C3142c(action, null), 1, null);
    }

    @NotNull
    public final NetworkChangeReport buildReportLegacy$universalapp_googleProdRelease(@Nullable NetworkCapabilities capabilities, @Nullable LinkProperties linkProperties) {
        byte[] address;
        byte[] address2;
        InetAddress address3;
        InetAddress address4;
        List<LinkAddress> linkAddresses;
        List<LinkAddress> linkAddresses2;
        if (capabilities == null || !capabilities.hasCapability(12)) {
            return new NetworkChangeReport(NetworkInterfaceType.NONE, new byte[0], new byte[0], 0, false, NetworkValidationState.UNKNOWN);
        }
        LinkAddress linkAddressFirstUsableIpv6 = null;
        LinkAddress linkAddressFirstUsableIpv4 = (linkProperties == null || (linkAddresses2 = linkProperties.getLinkAddresses()) == null) ? null : firstUsableIpv4(linkAddresses2);
        if (linkProperties != null && (linkAddresses = linkProperties.getLinkAddresses()) != null) {
            linkAddressFirstUsableIpv6 = firstUsableIpv6(linkAddresses);
        }
        NetworkInterfaceType networkInterfaceTypeInterfaceType = interfaceType(capabilities);
        if (linkAddressFirstUsableIpv4 == null || (address4 = linkAddressFirstUsableIpv4.getAddress()) == null || (address = address4.getAddress()) == null) {
            address = new byte[0];
        }
        byte[] bArr = address;
        if (linkAddressFirstUsableIpv6 == null || (address3 = linkAddressFirstUsableIpv6.getAddress()) == null || (address2 = address3.getAddress()) == null) {
            address2 = new byte[0];
        }
        return new NetworkChangeReport(networkInterfaceTypeInterfaceType, bArr, address2, linkAddressFirstUsableIpv6 != null ? linkAddressFirstUsableIpv6.getPrefixLength() : 0, true, capabilities.hasCapability(16) ? NetworkValidationState.VALIDATED : NetworkValidationState.NOTVALIDATED);
    }

    @NotNull
    public final NetworkChangeReportV2 buildReportV2$universalapp_googleProdRelease(@Nullable NetworkCapabilities capabilities, @Nullable LinkProperties linkProperties, boolean dataSaverEnabled) {
        NetworkChangeReport networkChangeReportBuildReportLegacy$universalapp_googleProdRelease = buildReportLegacy$universalapp_googleProdRelease(capabilities, linkProperties);
        NetworkInterfaceType interfaceType = networkChangeReportBuildReportLegacy$universalapp_googleProdRelease.getInterfaceType();
        byte[] ipv4 = networkChangeReportBuildReportLegacy$universalapp_googleProdRelease.getIpv4();
        byte[] ipv6 = networkChangeReportBuildReportLegacy$universalapp_googleProdRelease.getIpv6();
        int ipv6PrefixLength = networkChangeReportBuildReportLegacy$universalapp_googleProdRelease.getIpv6PrefixLength();
        boolean pathSatisfied = networkChangeReportBuildReportLegacy$universalapp_googleProdRelease.getPathSatisfied();
        NetworkValidationState validation = networkChangeReportBuildReportLegacy$universalapp_googleProdRelease.getValidation();
        boolean z10 = false;
        boolean z11 = networkChangeReportBuildReportLegacy$universalapp_googleProdRelease.getPathSatisfied() && capabilities != null && isMetered(capabilities);
        if (networkChangeReportBuildReportLegacy$universalapp_googleProdRelease.getPathSatisfied() && dataSaverEnabled) {
            z10 = true;
        }
        return new NetworkChangeReportV2(interfaceType, ipv4, ipv6, ipv6PrefixLength, pathSatisfied, validation, z11, z10);
    }

    @Override // com.roblox.protocols.connectivityv2platforminterface.generated.IPlatformConnectivityV2
    public void startMonitoring() {
        Pair pair = (Pair) withMonitorLock(new Function0() { // from class: vl.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConnectivityV2Monitor.startMonitoring$lambda$0();
            }
        });
        if (pair == null) {
            return;
        }
        ConnectivityManager connectivityManager2 = (ConnectivityManager) pair.m29998a();
        final C3141b c3141b = (C3141b) pair.m29999b();
        try {
            connectivityManager2.registerDefaultNetworkCallback(c3141b);
            if (C1336h.m7066a().mo7427z()) {
                registerDataSaverReceiver();
            }
            reportCurrentNetwork();
        } catch (SecurityException e10) {
            withMonitorLock(new Function0() { // from class: vl.i
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ConnectivityV2Monitor.startMonitoring$lambda$1(c3141b);
                }
            });
            C9721q.m38946f(TAG, "Unable to register default network callback", e10);
        }
    }

    @Override // com.roblox.protocols.connectivityv2platforminterface.generated.IPlatformConnectivityV2
    public void stopMonitoring() {
        if (C1336h.m7066a().mo7427z()) {
            unregisterDataSaverReceiver();
        }
        Pair pair = (Pair) withMonitorLock(new Function0() { // from class: vl.j
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConnectivityV2Monitor.stopMonitoring$lambda$0();
            }
        });
        if (pair == null) {
            return;
        }
        try {
            ((ConnectivityManager) pair.m29998a()).unregisterNetworkCallback((ConnectivityManager.NetworkCallback) pair.m29999b());
        } catch (IllegalArgumentException unused) {
            C9721q.m38951k(TAG, "Default network callback was already unregistered");
        }
    }
}
