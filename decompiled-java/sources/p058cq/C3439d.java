package p058cq;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;
import pn.C10085c;

/* JADX INFO: renamed from: cq.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aG\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001aA\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00028\u00012\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {BuildConfig.FLAVOR, "B", "T", "Lpn/c;", "baseScreen", BuildConfig.FLAVOR, "compatibilityKey", "Lcq/c;", "b", "(Lpn/c;Ljava/lang/Object;Ljava/lang/String;)Lcq/c;", "a", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)Lcq/c;", "modal_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3439d {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <B, T> C3438c<B, T> m18289a(@NotNull T t8, @NotNull B baseScreen, @NotNull String compatibilityKey) {
        Intrinsics.checkNotNullParameter(t8, "<this>");
        Intrinsics.checkNotNullParameter(baseScreen, "baseScreen");
        Intrinsics.checkNotNullParameter(compatibilityKey, "compatibilityKey");
        return m18290b(new C10085c(t8, C7220p.m30215k()), baseScreen, compatibilityKey);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <B, T> C3438c<B, T> m18290b(@NotNull C10085c<T> c10085c, @NotNull B baseScreen, @NotNull String compatibilityKey) {
        Intrinsics.checkNotNullParameter(c10085c, "<this>");
        Intrinsics.checkNotNullParameter(baseScreen, "baseScreen");
        Intrinsics.checkNotNullParameter(compatibilityKey, "compatibilityKey");
        return new C3438c<>(baseScreen, C7218o.m30201d(c10085c), compatibilityKey);
    }
}
