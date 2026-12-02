package p422rj;

import android.net.Uri;
import bi.C1336h;
import bn.C1364r;
import bn.InterfaceC1362p;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.datastructures.NameValuePair;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p104eh.C4258o;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rj.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m29992d2 = {"Lrj/m;", "Lbn/p;", "<init>", "()V", BuildConfig.FLAVOR, "g", BuildConfig.FLAVOR, "requestId", "statusBefore", BuildConfig.FLAVOR, "shouldRequestAuthorization", "b", "(Ljava/lang/String;Ljava/lang/String;Z)V", "granted", "d", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "service", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "error", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "eventName", BuildConfig.FLAVOR, "Lcom/roblox/client/datastructures/NameValuePair;", "params", "e", "(Ljava/lang/String;Ljava/util/List;)V", "f", "(Ljava/lang/String;)Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10753m implements InterfaceC1362p {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C10753m f39806a = new C10753m();

    /* JADX INFO: renamed from: g */
    public static final void m42300g() {
        C1364r.m7548i(f39806a);
    }

    @Override // bn.InterfaceC1362p
    /* JADX INFO: renamed from: a */
    public void mo7532a(@NotNull String requestId, @NotNull String service, @NotNull String error) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(error, "error");
        m42301e("pushTokenRegistrationFailed", C7220p.m30218n(new NameValuePair("uuid", requestId), new NameValuePair("service", service), new NameValuePair("error", m42302f(error))));
    }

    @Override // bn.InterfaceC1362p
    /* JADX INFO: renamed from: b */
    public void mo7533b(@NotNull String requestId, @NotNull String statusBefore, boolean shouldRequestAuthorization) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(statusBefore, "statusBefore");
        m42301e("pushAuthorizationRequest", C7220p.m30218n(new NameValuePair("uuid", requestId), new NameValuePair("statusBefore", statusBefore), new NameValuePair("shouldRequestAuthorization", String.valueOf(shouldRequestAuthorization))));
    }

    @Override // bn.InterfaceC1362p
    /* JADX INFO: renamed from: c */
    public void mo7534c(@NotNull String requestId, @NotNull String service) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(service, "service");
        m42301e("pushTokenRegistrationSucceeded", C7220p.m30218n(new NameValuePair("uuid", requestId), new NameValuePair("service", service)));
    }

    @Override // bn.InterfaceC1362p
    /* JADX INFO: renamed from: d */
    public void mo7535d(@NotNull String requestId, @NotNull String statusBefore, boolean shouldRequestAuthorization, boolean granted) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(statusBefore, "statusBefore");
        m42301e("pushAuthorizationResponse", C7220p.m30218n(new NameValuePair("uuid", requestId), new NameValuePair("statusBefore", statusBefore), new NameValuePair("shouldRequestAuthorization", String.valueOf(shouldRequestAuthorization)), new NameValuePair("granted", String.valueOf(granted))));
    }

    /* JADX INFO: renamed from: e */
    public final void m42301e(String eventName, List<? extends NameValuePair> params) {
        C4258o.m20920c(eventName, "pushAuthorization", params, false);
    }

    /* JADX INFO: renamed from: f */
    public final String m42302f(String error) {
        if (C1336h.m7066a().mo7119H2()) {
            return error;
        }
        String strEncode = Uri.encode(error);
        return strEncode == null ? BuildConfig.FLAVOR : strEncode;
    }
}
