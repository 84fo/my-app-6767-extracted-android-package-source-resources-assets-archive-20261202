package es;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.p056ui.network.JsonObjectAdapter;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p313nn.InterfaceC8784b0;
import p638kotlin.Metadata;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: es.h2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m29992d2 = {"Les/h2;", BuildConfig.FLAVOR, "a", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4528h2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: es.h2$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\r\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\b0\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, m29992d2 = {"Les/h2$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Lnn/b0;", "b", "()Ljava/util/Set;", "Lcom/withpersona/sdk2/inquiry/network/core/MoshiJsonAdapter;", "a", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Set<Object> m21673a() {
            return C7221p0.m30227c(JsonObjectAdapter.f14921a);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final Set<InterfaceC8784b0<?>> m21674b() {
            return C7221p0.m30227c(C4530h4.INSTANCE);
        }

        public Companion() {
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Set<Object> m21671a() {
        return INSTANCE.m21673a();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Set<InterfaceC8784b0<?>> m21672b() {
        return INSTANCE.m21674b();
    }
}
