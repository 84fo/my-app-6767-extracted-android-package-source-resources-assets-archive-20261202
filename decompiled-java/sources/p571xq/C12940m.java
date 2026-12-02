package p571xq;

import com.github.luben.zstd.BuildConfig;
import java.security.MessageDigest;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;

/* JADX INFO: renamed from: xq.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m29992d2 = {BuildConfig.FLAVOR, "b", "(Ljava/lang/String;)Ljava/lang/String;", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12940m {
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m49525b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return C7214m.m30180Z(bArrDigest, BuildConfig.FLAVOR, null, null, 0, null, new Function1() { // from class: xq.l
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12940m.m49526c(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    /* JADX INFO: renamed from: c */
    public static final CharSequence m49526c(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
