package p638kotlin.jvm.internal;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: kotlin.jvm.internal.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010(\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"T", BuildConfig.FLAVOR, "array", BuildConfig.FLAVOR, "a", "([Ljava/lang/Object;)Ljava/util/Iterator;", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7249c {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> Iterator<T> m30320a(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new C7247b(array);
    }
}
