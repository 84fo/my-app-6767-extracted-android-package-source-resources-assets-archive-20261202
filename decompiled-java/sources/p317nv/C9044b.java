package p317nv;

import com.github.luben.zstd.BuildConfig;
import java.nio.charset.Charset;
import mv.C8389b0;
import mv.C8404j;
import mv.C8410m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;

/* JADX INFO: renamed from: nv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0007*\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\u000b\u001a\u00020\b*\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lmv/m;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "socketEnabledCipherSuites", "c", "(Lmv/m;[Ljava/lang/String;)[Ljava/lang/String;", "Lmv/b0;", "Lkotlin/Pair;", "Ljava/nio/charset/Charset;", "b", "(Lmv/b0;)Lkotlin/Pair;", "a", "(Lmv/b0;)Ljava/nio/charset/Charset;", "okhttp"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9044b {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Charset m36935a(@Nullable C8389b0 c8389b0) {
        Charset charsetM34182d;
        return (c8389b0 == null || (charsetM34182d = C8389b0.m34182d(c8389b0, null, 1, null)) == null) ? Charsets.UTF_8 : charsetM34182d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Pair<Charset, C8389b0> m36936b(@Nullable C8389b0 c8389b0) {
        Charset charset = Charsets.UTF_8;
        if (c8389b0 != null) {
            Charset charsetM34182d = C8389b0.m34182d(c8389b0, null, 1, null);
            if (charsetM34182d == null) {
                c8389b0 = C8389b0.INSTANCE.m34190b(c8389b0 + "; charset=utf-8");
            } else {
                charset = charsetM34182d;
            }
        }
        return C13951s.m52708a(charset, c8389b0);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final String[] m36937c(@NotNull C8410m c8410m, @NotNull String[] socketEnabledCipherSuites) {
        Intrinsics.checkNotNullParameter(c8410m, "<this>");
        Intrinsics.checkNotNullParameter(socketEnabledCipherSuites, "socketEnabledCipherSuites");
        return c8410m.getCipherSuitesAsString() != null ? C9056n.m37015w(c8410m.getCipherSuitesAsString(), socketEnabledCipherSuites, C8404j.INSTANCE.m34497c()) : socketEnabledCipherSuites;
    }
}
