package p277ln;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004B#\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00028\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0010\u001a\u00020\u000f*\u00180\u000eR\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00028\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lln/b;", "P", "S", "O", "Lln/r;", "Lln/o;", "worker", BuildConfig.FLAVOR, "renderKey", "output", "<init>", "(Lln/o;Ljava/lang/String;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "Lln/r$c;", BuildConfig.FLAVOR, "a", "(Lln/r$c;)V", "c", "Lln/o;", "d", "Ljava/lang/String;", "e", "Ljava/lang/Object;", "wf1-workflow-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C7618b<P, S, O> extends AbstractC7636r<P, S, O> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC7633o<?> worker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String key;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final O output;

    public C7618b(@NotNull InterfaceC7633o<?> worker, @NotNull String renderKey, O o10) {
        Intrinsics.checkNotNullParameter(worker, "worker");
        Intrinsics.checkNotNullParameter(renderKey, "renderKey");
        this.worker = worker;
        this.key = renderKey;
        this.output = o10;
    }

    @Override // p277ln.AbstractC7636r
    /* JADX INFO: renamed from: a */
    public void mo31530a(@NotNull AbstractC7636r<? super P, S, ? extends O>.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        cVar.m31588d(this.output);
    }

    @NotNull
    public String toString() {
        return ((Object) C7252d0.m30323b(C7618b.class).mo30347f()) + "(worker=" + this.worker + ", key=\"" + this.key + "\")";
    }
}
