package p277ln;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p575xu.InterfaceC12979m;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.x */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0083\u0001\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003*\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2$\u0010\r\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\f0\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"T", "PropsT", "StateT", "OutputT", "Lln/a;", "Lln/o;", "worker", "Lxu/m;", "workerType", BuildConfig.FLAVOR, "key", "Lkotlin/Function1;", "Lln/r;", "handler", BuildConfig.FLAVOR, "a", "(Lln/a;Lln/o;Lxu/m;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "wf1-workflow-core"}, m29993k = 5, m29994mv = {1, 6, 0}, m29996xi = 48, m29997xs = "com/squareup/workflow1/Workflows")
public final /* synthetic */ class C7642x {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <T, PropsT, StateT, OutputT> void m31626a(@NotNull InterfaceC7616a<? extends PropsT, StateT, ? super OutputT> interfaceC7616a, @NotNull InterfaceC7633o<? extends T> worker, @NotNull InterfaceC12979m workerType, @NotNull String key, @NotNull Function1<? super T, ? extends AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> handler) {
        Intrinsics.checkNotNullParameter(interfaceC7616a, "<this>");
        Intrinsics.checkNotNullParameter(worker, "worker");
        Intrinsics.checkNotNullParameter(workerType, "workerType");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handler, "handler");
        interfaceC7616a.mo31522c(new C7634p(workerType, key), worker, key, handler);
    }
}
