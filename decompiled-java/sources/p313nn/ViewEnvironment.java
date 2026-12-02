package p313nn;

import com.github.luben.zstd.BuildConfig;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.z, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ4\u0010\r\u001a\u00020\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00012\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00028\u00000\u000bH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R'\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m29992d2 = {"Lnn/z;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lnn/a0;", "map", "<init>", "(Ljava/util/Map;)V", "T", "key", "a", "(Lnn/a0;)Ljava/lang/Object;", "Lkotlin/Pair;", "pair", "c", "(Lkotlin/Pair;)Lnn/z;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class ViewEnvironment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<ViewEnvironmentKey<?>, Object> map;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewEnvironment() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final <T> T m36206a(@NotNull ViewEnvironmentKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t8 = (T) this.map.get(key);
        if (t8 == null) {
            t8 = null;
        }
        return t8 == null ? key.mo29016a() : t8;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<ViewEnvironmentKey<?>, Object> m36207b() {
        return this.map;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final <T> ViewEnvironment m36208c(@NotNull Pair<? extends ViewEnvironmentKey<T>, ? extends T> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        return new ViewEnvironment(C7211k0.m30125r(this.map, pair));
    }

    public boolean equals(@Nullable Object other) {
        ViewEnvironment viewEnvironment = other instanceof ViewEnvironment ? (ViewEnvironment) other : null;
        if (viewEnvironment == null) {
            return false;
        }
        return Intrinsics.m30301c(viewEnvironment.m36207b(), m36207b());
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    @NotNull
    public String toString() {
        return "ViewEnvironment(" + this.map + ')';
    }

    public ViewEnvironment(@NotNull Map<ViewEnvironmentKey<?>, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.map = map;
    }

    public /* synthetic */ ViewEnvironment(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? C7211k0.m30117j() : map);
    }
}
