package p571xq;

import com.github.luben.zstd.BuildConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xq.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "(J)Ljava/lang/String;", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12930h {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m49509a(long j10) {
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US).format(new Date(j10));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
