package p634zt;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zt.o */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {BuildConfig.FLAVOR, "exception", BuildConfig.FLAVOR, "a", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "Lzt/n;", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;)V", "kotlin-stdlib"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13947o {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Object m52700a(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new C13946n.Failure(exception);
    }

    /* JADX INFO: renamed from: b */
    public static final void m52701b(@NotNull Object obj) {
        if (obj instanceof C13946n.Failure) {
            throw ((C13946n.Failure) obj).exception;
        }
    }
}
