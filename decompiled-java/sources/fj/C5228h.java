package fj;

import android.net.Uri;
import bh.C1250b1;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fj.h */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {BuildConfig.FLAVOR, "robuxOnlyUrl", "b", "(Ljava/lang/String;)Ljava/lang/String;", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5228h {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m24284a() {
        return m24286c(null, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m24285b(@NotNull String robuxOnlyUrl) {
        Intrinsics.checkNotNullParameter(robuxOnlyUrl, "robuxOnlyUrl");
        String string = Uri.parse(robuxOnlyUrl).buildUpon().appendQueryParameter("showHeader", "true").build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m24286c(String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = C1250b1.m6730F0();
            Intrinsics.checkNotNullExpressionValue(str, "robuxOnlyUrl(...)");
        }
        return m24285b(str);
    }
}
