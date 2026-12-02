package p124f7;

import com.github.luben.zstd.BuildConfig;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: f7.x */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, m29992d2 = {"Lf7/x;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "url", "b", "(Ljava/lang/String;)Ljava/lang/String;", "extension", "a", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4975x {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4975x f20162a = new C4975x();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m23802a(@NotNull String extension) {
        if (StringsKt.m30512p0(extension)) {
            return null;
        }
        String lowerCase = extension.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = (String) C4976y.f20163a.get(lowerCase);
        return str == null ? C4977z.m23805a(lowerCase) : str;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m23803b(@NotNull String url) {
        if (StringsKt.m30512p0(url)) {
            return null;
        }
        return m23802a(StringsKt.m30483a1(StringsKt.m30487c1(StringsKt.m30503k1(StringsKt.m30503k1(url, '#', null, 2, null), '?', null, 2, null), '/', null, 2, null), '.', BuildConfig.FLAVOR));
    }
}
