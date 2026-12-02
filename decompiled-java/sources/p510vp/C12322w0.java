package p510vp;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p444sq.C11084h;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: vp.w0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lvp/w0;", "Lvp/z0;", BuildConfig.FLAVOR, "name", "Lsq/h;", "fragment", "<init>", "(Ljava/lang/String;Lsq/h;)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "b", "Lsq/h;", "()Lsq/h;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12322w0 implements InterfaceC12328z0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C11084h fragment;

    public C12322w0(@NotNull String name, @NotNull C11084h fragment) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.name = name;
        this.fragment = fragment;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C11084h getFragment() {
        return this.fragment;
    }

    @Override // p510vp.InterfaceC12328z0
    @NotNull
    public String getName() {
        return this.name;
    }
}
