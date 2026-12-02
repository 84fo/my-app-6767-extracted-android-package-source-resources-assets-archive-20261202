package mn;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p277ln.C7623e;
import p277ln.InterfaceC7638t;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mn.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {BuildConfig.FLAVOR, "Lln/t;", "a", "(Ljava/util/List;)Lln/t;", "wf1-workflow-runtime"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8116c {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7638t m32974a(@NotNull List<? extends InterfaceC7638t> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return C7623e.f29067a;
        }
        return list.size() == 1 ? (InterfaceC7638t) CollectionsKt.m30002A0(list) : new C8115b(list);
    }
}
