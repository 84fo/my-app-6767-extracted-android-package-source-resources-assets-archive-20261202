package p583y5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y5.o */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m29992d2 = {BuildConfig.FLAVOR, "className", "Ly5/m;", "a", "(Ljava/lang/String;)Ly5/m;", "Ljava/lang/String;", "TAG", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C13118o {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final String f48101a;

    static {
        String strM50185i = AbstractC13134w.m50185i("InputMerger");
        Intrinsics.checkNotNullExpressionValue(strM50185i, "tagWithPrefix(...)");
        f48101a = strM50185i;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final AbstractC13114m m50131a(@NotNull String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            Intrinsics.m30302d(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (AbstractC13114m) objNewInstance;
        } catch (Exception e10) {
            AbstractC13134w.m50183e().mo50189d(f48101a, "Trouble instantiating " + className, e10);
            return null;
        }
    }
}
