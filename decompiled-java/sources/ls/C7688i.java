package ls;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ls.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Lls/j;", BuildConfig.FLAVOR, "name", "Lls/b;", BuildConfig.FLAVOR, "a", "(Lls/j;Ljava/lang/String;)Lls/b;", "workflows_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7688i {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final NamedWorkflowWorker<Object> m31768a(@NotNull InterfaceC7689j<?> interfaceC7689j, @NotNull String name) {
        Intrinsics.checkNotNullParameter(interfaceC7689j, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        return new NamedWorkflowWorker<>(name, interfaceC7689j);
    }
}
