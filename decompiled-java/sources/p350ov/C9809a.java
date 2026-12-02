package p350ov;

import com.appsflyer.sdk_base.referrer.Payload;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import mv.C8386a;
import mv.C8397f0;
import mv.C8401h0;
import mv.C8402i;
import mv.C8405j0;
import mv.C8413p;
import mv.C8423z;
import mv.InterfaceC8388b;
import mv.InterfaceC8415r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: ov.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u00020\u0011*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lov/a;", "Lmv/b;", "Lmv/r;", "defaultDns", "<init>", "(Lmv/r;)V", "Lmv/j0;", "route", "Lmv/h0;", Payload.RESPONSE, "Lmv/f0;", "a", "(Lmv/j0;Lmv/h0;)Lmv/f0;", "Ljava/net/Proxy;", "Lmv/z;", "url", "dns", "Ljava/net/InetAddress;", "b", "(Ljava/net/Proxy;Lmv/z;Lmv/r;)Ljava/net/InetAddress;", "d", "Lmv/r;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9809a implements InterfaceC8388b {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8415r defaultDns;

    /* JADX INFO: renamed from: ov.a$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36923a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f36923a = iArr;
        }
    }

    public C9809a(@NotNull InterfaceC8415r defaultDns) {
        Intrinsics.checkNotNullParameter(defaultDns, "defaultDns");
        this.defaultDns = defaultDns;
    }

    @Override // mv.InterfaceC8388b
    @Nullable
    /* JADX INFO: renamed from: a */
    public C8397f0 mo34179a(@Nullable C8405j0 route, @NotNull C8401h0 response) {
        Proxy proxy;
        InterfaceC8415r dns;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        C8386a address;
        Intrinsics.checkNotNullParameter(response, "response");
        List<C8402i> listM34442e = response.m34442e();
        C8397f0 request = response.getRequest();
        C8423z url = request.getUrl();
        boolean z10 = response.getCode() == 407;
        if (route == null || (proxy = route.getProxy()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (C8402i c8402i : listM34442e) {
            if (C7318x.m30622E("Basic", c8402i.getScheme(), true)) {
                if (route == null || (address = route.getAddress()) == null || (dns = address.getDns()) == null) {
                    dns = this.defaultDns;
                }
                if (z10) {
                    SocketAddress socketAddressAddress = proxy.address();
                    Intrinsics.m30302d(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    Intrinsics.checkNotNull(proxy);
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, m39209b(proxy, url, dns), inetSocketAddress.getPort(), url.getScheme(), c8402i.m34477b(), c8402i.getScheme(), url.m34611v(), Authenticator.RequestorType.PROXY);
                } else {
                    String host = url.getHost();
                    Intrinsics.checkNotNull(proxy);
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(host, m39209b(proxy, url, dns), url.getPort(), url.getScheme(), c8402i.m34477b(), c8402i.getScheme(), url.m34611v(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z10 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    Intrinsics.checkNotNullExpressionValue(userName, "getUserName(...)");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    Intrinsics.checkNotNullExpressionValue(password, "getPassword(...)");
                    return request.m34379j().m34395m(str, C8413p.m34541a(userName, new String(password), c8402i.m34476a())).m34384b();
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final InetAddress m39209b(Proxy proxy, C8423z c8423z, InterfaceC8415r interfaceC8415r) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : a.f36923a[type.ordinal()]) == 1) {
            return (InetAddress) CollectionsKt.m30033d0(interfaceC8415r.mo32896a(c8423z.getHost()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        Intrinsics.m30302d(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        return address;
    }

    public /* synthetic */ C9809a(InterfaceC8415r interfaceC8415r, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? InterfaceC8415r.f32172b : interfaceC8415r);
    }
}
