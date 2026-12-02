package sv;

import com.github.luben.zstd.BuildConfig;
import java.net.Proxy;
import mv.C8397f0;
import mv.C8423z;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sv.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lsv/i;", BuildConfig.FLAVOR, "<init>", "()V", "Lmv/f0;", "request", "Ljava/net/Proxy$Type;", "proxyType", BuildConfig.FLAVOR, "a", "(Lmv/f0;Ljava/net/Proxy$Type;)Ljava/lang/String;", "Lmv/z;", "url", "c", "(Lmv/z;)Ljava/lang/String;", BuildConfig.FLAVOR, "b", "(Lmv/f0;Ljava/net/Proxy$Type;)Z", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11128i {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11128i f41201a = new C11128i();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m43802a(@NotNull C8397f0 request, @NotNull Proxy.Type proxyType) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(proxyType, "proxyType");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.getMethod());
        sb2.append(' ');
        C11128i c11128i = f41201a;
        if (c11128i.m43803b(request, proxyType)) {
            sb2.append(request.getUrl());
        } else {
            sb2.append(c11128i.m43804c(request.getUrl()));
        }
        sb2.append(" HTTP/1.1");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m43803b(C8397f0 request, Proxy.Type proxyType) {
        return !request.m34377h() && proxyType == Proxy.Type.HTTP;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m43804c(@NotNull C8423z url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strM34593c = url.m34593c();
        String strM34595e = url.m34595e();
        if (strM34595e == null) {
            return strM34593c;
        }
        return strM34593c + '?' + strM34595e;
    }
}
