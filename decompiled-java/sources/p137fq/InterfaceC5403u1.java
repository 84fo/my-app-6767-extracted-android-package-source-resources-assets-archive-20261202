package p137fq;

import com.github.luben.zstd.BuildConfig;
import com.squareup.workflow1.p052ui.backstack.BackStackContainer;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p058cq.C3437b;
import p313nn.InterfaceC8784b0;
import p638kotlin.Metadata;
import p638kotlin.collections.C7223q0;

/* JADX INFO: renamed from: fq.u1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, m29992d2 = {"Lfq/u1;", BuildConfig.FLAVOR, "a", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC5403u1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f21251a;

    /* JADX INFO: renamed from: fq.u1$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lfq/u1$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lnn/b0;", "a", "()Ljava/util/Set;", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f21251a = new Companion();

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Set<InterfaceC8784b0<?>> m24774a() {
            return C7223q0.m30234g(C3437b.INSTANCE, BackStackContainer.INSTANCE);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    static Set<InterfaceC8784b0<?>> m24773a() {
        return INSTANCE.m24774a();
    }
}
