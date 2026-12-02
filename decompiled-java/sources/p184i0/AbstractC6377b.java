package p184i0;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p144g0.C5512g2;
import p144g0.C5526k0;
import p233k0.DynamicRangeFeature;
import p233k0.EnumC6938b;
import p233k0.FpsRangeFeature;
import p233k0.ImageFormatFeature;
import p233k0.VideoStabilizationFeature;
import p297n0.InterfaceC8520o0;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i0.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u000fB\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0013\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u000b8aX \u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m29992d2 = {"Li0/b;", BuildConfig.FLAVOR, "<init>", "()V", "Ln0/o0;", "cameraInfoInternal", "Lg0/g2;", "sessionConfig", BuildConfig.FLAVOR, "d", "(Ln0/o0;Lg0/g2;)Z", "Lk0/b;", BuildConfig.FLAVOR, "e", "(Lk0/b;)I", "a", "Lzt/h;", "getFeatureType", "()I", "featureType", "c", "()Lk0/b;", "featureTypeInternal", "b", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public abstract class AbstractC6377b {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final AbstractC6377b f24697c;

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final AbstractC6377b f24698d;

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final AbstractC6377b f24699e;

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final AbstractC6377b f24700f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h featureType = C13941i.m52686a(new Function0() { // from class: i0.a
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(AbstractC6377b.m27390b(this.f24695a));
        }
    });

    /* JADX INFO: renamed from: i0.b$b */
    @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24702a;

        static {
            int[] iArr = new int[EnumC6938b.values().length];
            try {
                iArr[EnumC6938b.DYNAMIC_RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6938b.FPS_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6938b.VIDEO_STABILIZATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6938b.IMAGE_FORMAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f24702a = iArr;
        }
    }

    static {
        C5526k0 HLG_10_BIT = C5526k0.f21671f;
        Intrinsics.checkNotNullExpressionValue(HLG_10_BIT, "HLG_10_BIT");
        f24697c = new DynamicRangeFeature(HLG_10_BIT);
        f24698d = new FpsRangeFeature(60, 60);
        f24699e = new VideoStabilizationFeature(VideoStabilizationFeature.b.PREVIEW);
        f24700f = new ImageFormatFeature(1);
    }

    /* JADX INFO: renamed from: b */
    public static final int m27390b(AbstractC6377b abstractC6377b) {
        return abstractC6377b.m27393e(abstractC6377b.getFeatureTypeInternal());
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public abstract EnumC6938b getFeatureTypeInternal();

    /* JADX INFO: renamed from: d */
    public boolean mo27392d(@NotNull InterfaceC8520o0 cameraInfoInternal, @NotNull C5512g2 sessionConfig) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final int m27393e(EnumC6938b enumC6938b) {
        int i10 = b.f24702a[enumC6938b.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        throw new C13944l();
    }
}
