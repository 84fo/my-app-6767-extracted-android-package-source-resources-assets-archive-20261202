package p630zp;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7297c0;

/* JADX INFO: renamed from: zp.t */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lzp/t;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "password", "b", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)Z", "jp-my-number_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13905t {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13905t f50476a = new C13905t();

    /* JADX INFO: renamed from: a */
    public final boolean m52588a(@Nullable String password) {
        return password != null && Intrinsics.m30301c(m52589b(password), "9010");
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m52589b(@NotNull String password) throws IOException {
        Intrinsics.checkNotNullParameter(password, "password");
        StringBuilder sb2 = new StringBuilder();
        int length = password.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = password.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        if (string.length() < 4) {
            return null;
        }
        return C7297c0.m30536A1(string, 4);
    }
}
