package p509vo;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.governmentid.network.AutoClassifyResponse;
import gp.C5979e;
import gp.C5984j;
import gp.C5985k;
import gp.C5990p;
import hn.AbstractC6234h;
import java.util.Set;
import kr.C7364p;
import org.jetbrains.annotations.NotNull;
import p179hp.C6277q;
import p313nn.InterfaceC8784b0;
import p426rn.C10778c;
import p539wo.C12642c0;
import p569xo.C12911z;
import p638kotlin.Metadata;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: vo.a0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m29992d2 = {"Lvo/a0;", BuildConfig.FLAVOR, "a", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12144a0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: vo.a0$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\r\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b0\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lvo/a0$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lxo/z;", "governmentIdCameraScreenViewFactory", BuildConfig.FLAVOR, "Lnn/b0;", "b", "(Lxo/z;)Ljava/util/Set;", "Lhn/h$e;", "Lcom/withpersona/sdk2/inquiry/network/core/MoshiJsonAdapter;", "a", "()Ljava/util/Set;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Set<AbstractC6234h.e> m46838a() {
            return C7221p0.m30227c(AutoClassifyResponse.INSTANCE.m16761a());
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final Set<InterfaceC8784b0<?>> m46839b(@NotNull C12911z governmentIdCameraScreenViewFactory) {
            Intrinsics.checkNotNullParameter(governmentIdCameraScreenViewFactory, "governmentIdCameraScreenViewFactory");
            return C7223q0.m30234g(C12253w.INSTANCE, governmentIdCameraScreenViewFactory, C6277q.INSTANCE, C12214o0.INSTANCE, C10778c.INSTANCE, C7364p.INSTANCE, C12642c0.INSTANCE, C5979e.INSTANCE, C5984j.INSTANCE, C5990p.INSTANCE, C5985k.INSTANCE);
        }

        public Companion() {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Set<AbstractC6234h.e> m46836a() {
        return INSTANCE.m46838a();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Set<InterfaceC8784b0<?>> m46837b(@NotNull C12911z c12911z) {
        return INSTANCE.m46839b(c12911z);
    }
}
