package no;

import com.github.luben.zstd.BuildConfig;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p313nn.InterfaceC8784b0;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;

/* JADX INFO: renamed from: no.k */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, m29992d2 = {"Lno/k;", BuildConfig.FLAVOR, "a", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC8864k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f33753a;

    /* JADX INFO: renamed from: no.k$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lno/k$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lnn/b0;", "a", "()Ljava/util/Set;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f33753a = new Companion();

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Set<InterfaceC8784b0<?>> m36262a() {
            return C7223q0.m30234g(C8888q.INSTANCE, C8908v.INSTANCE);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    static Set<InterfaceC8784b0<?>> m36261a() {
        return INSTANCE.m36262a();
    }
}
