package p233k0;

import com.github.luben.zstd.BuildConfig;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p144g0.AbstractC5576w2;
import p144g0.C5512g2;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p184i0.AbstractC6377b;
import p297n0.InterfaceC8520o0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k0.a, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m29992d2 = {"Lk0/a;", "Li0/b;", "Lg0/k0;", "dynamicRange", "<init>", "(Lg0/k0;)V", "Ln0/o0;", "cameraInfoInternal", "Lg0/g2;", "sessionConfig", BuildConfig.FLAVOR, "d", "(Ln0/o0;Lg0/g2;)Z", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "g", "Lg0/k0;", "f", "()Lg0/k0;", "Lk0/b;", "h", "Lk0/b;", "c", "()Lk0/b;", "featureTypeInternal", "i", "a", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class DynamicRangeFeature extends AbstractC6377b {

    /* JADX INFO: renamed from: j */
    @NotNull
    public static final C5526k0 f27365j;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final C5526k0 dynamicRange;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final EnumC6938b featureTypeInternal;

    static {
        C5526k0 SDR = C5526k0.f21669d;
        Intrinsics.checkNotNullExpressionValue(SDR, "SDR");
        f27365j = SDR;
    }

    public DynamicRangeFeature(@NotNull C5526k0 dynamicRange) {
        Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
        this.dynamicRange = dynamicRange;
        this.featureTypeInternal = EnumC6938b.DYNAMIC_RANGE;
    }

    @Override // p184i0.AbstractC6377b
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public EnumC6938b getFeatureTypeInternal() {
        return this.featureTypeInternal;
    }

    @Override // p184i0.AbstractC6377b
    /* JADX INFO: renamed from: d */
    public boolean mo27392d(@NotNull InterfaceC8520o0 cameraInfoInternal, @NotNull C5512g2 sessionConfig) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        Set<C5526k0> setMo34757c = cameraInfoInternal.mo34757c();
        Intrinsics.checkNotNullExpressionValue(setMo34757c, "getSupportedDynamicRanges(...)");
        C5555r1.m25289a("DynamicRangeFeature", "isSupportedIndividually: cameraInfoSupportedDynamicRanges = " + setMo34757c + ", this = " + this);
        if (!setMo34757c.contains(this.dynamicRange)) {
            return false;
        }
        for (AbstractC5576w2 abstractC5576w2 : sessionConfig.m25202k()) {
            Set<C5526k0> setMo6106A = abstractC5576w2.mo6106A(cameraInfoInternal);
            C5555r1.m25289a("DynamicRangeFeature", "isSupportedIndividually: useCaseSupportedDynamicRanges = " + setMo6106A + ", this = " + this + ", useCases = " + abstractC5576w2);
            if (setMo6106A != null && !setMo6106A.contains(this.dynamicRange)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final C5526k0 getDynamicRange() {
        return this.dynamicRange;
    }

    @NotNull
    public String toString() {
        return "DynamicRangeFeature(dynamicRange=" + this.dynamicRange + ')';
    }
}
