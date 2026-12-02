package p583y5;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y5.n */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m29992d2 = {"Ly5/n;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "className", "Ly5/m;", "a", "(Ljava/lang/String;)Ly5/m;", "b", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public abstract class AbstractC13116n {
    @Nullable
    /* JADX INFO: renamed from: a */
    public abstract AbstractC13114m mo50129a(@NotNull String className);

    @Nullable
    /* JADX INFO: renamed from: b */
    public final AbstractC13114m m50130b(@NotNull String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        AbstractC13114m abstractC13114mMo50129a = mo50129a(className);
        return abstractC13114mMo50129a == null ? C13118o.m50131a(className) : abstractC13114mMo50129a;
    }
}
