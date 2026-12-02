package p279lp;

import android.content.Context;
import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p517w.C12386c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;

/* JADX INFO: renamed from: lp.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Llp/h;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Llp/a;", "c", "(Landroid/content/Context;)Llp/a;", BuildConfig.FLAVOR, "url", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "b", "(Ljava/lang/String;)Landroid/net/Uri;", BuildConfig.FLAVOR, "Ljava/util/List;", "CHROME_PACKAGES", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7655h {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C7655h f29170a = new C7655h();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> CHROME_PACKAGES = C7218o.m30201d("com.android.chrome");

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m31668a(@NotNull String url) throws UnsupportedEncodingException {
        String host;
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uriM31669b = m31669b(url);
        if (uriM31669b == null || (host = uriM31669b.getHost()) == null) {
            return "withpersona.com";
        }
        int port = uriM31669b.getPort();
        if (port == -1) {
            return host;
        }
        return host + ":" + port;
    }

    /* JADX INFO: renamed from: b */
    public final Uri m31669b(String url) throws UnsupportedEncodingException {
        String queryParameter = Uri.parse(url).getQueryParameter("redirect_uri");
        if (queryParameter == null) {
            return null;
        }
        String strDecode = URLDecoder.decode(queryParameter, Charsets.UTF_8.name());
        Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
        return Uri.parse(strDecode);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final BrowserSelection m31670c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strM47799d = C12386c.m47799d(context, CHROME_PACKAGES, true);
        if (strM47799d != null) {
            return new BrowserSelection(strM47799d, C12386c.m47800e(context, strM47799d));
        }
        String strM47798c = C12386c.m47798c(context, null);
        return new BrowserSelection(strM47798c, strM47798c != null && C12386c.m47800e(context, strM47798c));
    }
}
