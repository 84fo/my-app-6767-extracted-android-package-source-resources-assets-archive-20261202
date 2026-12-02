package p340ok;

import android.net.Uri;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: ok.e0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\u0004¨\u0006\t"}, m29992d2 = {"Landroid/net/Uri;", BuildConfig.FLAVOR, "paramName", "c", "(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "a", "(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/Boolean;", "b", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9709e0 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Boolean m38916a(@NotNull Uri uri, @NotNull String paramName) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        String strM38917b = m38917b(uri, paramName);
        if (strM38917b == null) {
            return null;
        }
        return StringsKt.m30507m1(strM38917b);
    }

    /* JADX INFO: renamed from: b */
    public static final String m38917b(Uri uri, String str) {
        try {
            return uri.getQueryParameter(str);
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final String m38918c(@NotNull Uri uri, @NotNull String paramName) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        String strM38917b = m38917b(uri, paramName);
        if (strM38917b == null || strM38917b.length() <= 0) {
            return null;
        }
        return strM38917b;
    }
}
