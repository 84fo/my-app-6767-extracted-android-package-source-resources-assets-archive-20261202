package p277ln;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lln/g;", "RenderingT", BuildConfig.FLAVOR, "rendering", "Lln/m;", "snapshot", "<init>", "(Ljava/lang/Object;Lln/m;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", "Lln/m;", "()Lln/m;", "wf1-workflow-runtime"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C7625g<RenderingT> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RenderingT rendering;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C7631m snapshot;

    public C7625g(RenderingT renderingt, @NotNull C7631m snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.rendering = renderingt;
        this.snapshot = snapshot;
    }

    /* JADX INFO: renamed from: a */
    public final RenderingT m31553a() {
        return this.rendering;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C7631m getSnapshot() {
        return this.snapshot;
    }
}
