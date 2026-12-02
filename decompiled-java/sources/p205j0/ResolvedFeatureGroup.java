package p205j0;

import com.github.luben.zstd.BuildConfig;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p144g0.C5512g2;
import p144g0.C5555r1;
import p184i0.AbstractC6377b;
import p259l0.C7398a;
import p259l0.InterfaceC7399b;
import p259l0.InterfaceC7400c;
import p297n0.InterfaceC8520o0;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j0.b, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\nB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m29992d2 = {"Lj0/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Li0/b;", "features", "<init>", "(Ljava/util/Set;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "b", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class ResolvedFeatureGroup {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<AbstractC6377b> features;

    /* JADX INFO: renamed from: j0.b$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lj0/b$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lg0/g2;", "Ln0/o0;", "cameraInfoInternal", "Ll0/c;", "resolver", "Lj0/b;", "b", "(Lg0/g2;Ln0/o0;Ll0/c;)Lj0/b;", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ ResolvedFeatureGroup m28531c(Companion companion, C5512g2 c5512g2, InterfaceC8520o0 interfaceC8520o0, InterfaceC7400c interfaceC7400c, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                interfaceC7400c = new C7398a(interfaceC8520o0);
            }
            return companion.m28533b(c5512g2, interfaceC8520o0, interfaceC7400c);
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final ResolvedFeatureGroup m28532a(@NotNull C5512g2 c5512g2, @NotNull InterfaceC8520o0 cameraInfoInternal) {
            Intrinsics.checkNotNullParameter(c5512g2, "<this>");
            Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
            return m28531c(this, c5512g2, cameraInfoInternal, null, 2, null);
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final ResolvedFeatureGroup m28533b(@NotNull C5512g2 c5512g2, @NotNull InterfaceC8520o0 cameraInfoInternal, @NotNull InterfaceC7400c resolver) {
            Intrinsics.checkNotNullParameter(c5512g2, "<this>");
            Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            C5555r1.m25289a("ResolvedFeatureGroup", "resolveFeatureGroup: sessionConfig = " + c5512g2 + ", lensFacing = " + cameraInfoInternal.mo25311i());
            if (c5512g2.m25199h().isEmpty() && c5512g2.m25198g().isEmpty()) {
                return null;
            }
            InterfaceC7399b interfaceC7399bMo30931a = resolver.mo30931a(c5512g2);
            if (interfaceC7399bMo30931a instanceof InterfaceC7399b.Supported) {
                ResolvedFeatureGroup resolvedFeatureGroupM30934a = ((InterfaceC7399b.Supported) interfaceC7399bMo30931a).getResolvedFeatureGroup();
                C5555r1.m25289a("ResolvedFeatureGroup", "resolvedFeatureGroup = " + resolvedFeatureGroupM30934a);
                return resolvedFeatureGroupM30934a;
            }
            if (interfaceC7399bMo30931a instanceof InterfaceC7399b.b) {
                throw new IllegalArgumentException("Feature group is not supported");
            }
            if (interfaceC7399bMo30931a instanceof InterfaceC7399b.UnsupportedUseCase) {
                throw new IllegalArgumentException(((InterfaceC7399b.UnsupportedUseCase) interfaceC7399bMo30931a).getUnsupportedUseCase() + " is not supported");
            }
            if (!(interfaceC7399bMo30931a instanceof InterfaceC7399b.UseCaseMissing)) {
                throw new C13944l();
            }
            StringBuilder sb2 = new StringBuilder();
            InterfaceC7399b.UseCaseMissing dVar = (InterfaceC7399b.UseCaseMissing) interfaceC7399bMo30931a;
            sb2.append(dVar.getRequiredUseCases());
            sb2.append(" must be added for ");
            sb2.append(dVar.getFeatureRequiring());
            throw new IllegalArgumentException(sb2.toString());
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResolvedFeatureGroup(@NotNull Set<? extends AbstractC6377b> features) {
        Intrinsics.checkNotNullParameter(features, "features");
        this.features = features;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final ResolvedFeatureGroup m28529b(@NotNull C5512g2 c5512g2, @NotNull InterfaceC8520o0 interfaceC8520o0) {
        return INSTANCE.m28532a(c5512g2, interfaceC8520o0);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Set<AbstractC6377b> m28530a() {
        return this.features;
    }

    @NotNull
    public String toString() {
        return "ResolvedFeatureGroup(features=" + this.features + ')';
    }
}
