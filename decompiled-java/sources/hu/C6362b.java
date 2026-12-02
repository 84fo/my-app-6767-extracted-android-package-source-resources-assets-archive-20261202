package hu;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hu.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {BuildConfig.FLAVOR, "E", BuildConfig.FLAVOR, "entries", "Lhu/a;", "a", "([Ljava/lang/Enum;)Lhu/a;", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6362b {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <E extends Enum<E>> InterfaceC6361a<E> m27375a(@NotNull E[] entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new C6363c(entries);
    }
}
