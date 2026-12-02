package p265l6;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p303n6.InterfaceC8622o;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: l6.u */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\"\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0003\"\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0003\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0003\"\u0018\u0010\u0010\u001a\u00020\u0001*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000f\"\u0018\u0010\u0012\u001a\u00020\u0005*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0011\"\u0018\u0010\u0014\u001a\u00020\b*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0013\"\u0018\u0010\u0016\u001a\u00020\u000b*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0015¨\u0006\u0017"}, m29992d2 = {"Ll6/l$c;", BuildConfig.FLAVOR, "a", "Ll6/l$c;", "bitmapFactoryMaxParallelismKey", "Ln6/o;", "b", "bitmapFactoryExifOrientationStrategyKey", BuildConfig.FLAVOR, "c", "imageDecoderEnabledKey", BuildConfig.FLAVOR, "d", "memoryCacheMaxSizePercentWhileInBackgroundKey", "Ll6/w$a;", "(Ll6/w$a;)I", "bitmapFactoryMaxParallelism", "(Ll6/w$a;)Ln6/o;", "bitmapFactoryExifOrientationStrategy", "(Ll6/w$a;)Z", "imageDecoderEnabled", "(Ll6/w$a;)D", "memoryCacheMaxSizePercentWhileInBackground", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7470u {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final Extras.c<Integer> f28623a = new Extras.c<>(4);

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final Extras.c<InterfaceC8622o> f28624b = new Extras.c<>(InterfaceC8622o.f33027c);

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final Extras.c<Boolean> f28625c = new Extras.c<>(Boolean.TRUE);

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final Extras.c<Double> f28626d = new Extras.c<>(Double.valueOf(1.0d));

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8622o m31139a(@NotNull C7472w.Options options) {
        return (InterfaceC8622o) C7462m.m31121c(options.getDefaults().getExtras(), f28624b);
    }

    /* JADX INFO: renamed from: b */
    public static final int m31140b(@NotNull C7472w.Options options) {
        return ((Number) C7462m.m31121c(options.getDefaults().getExtras(), f28623a)).intValue();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m31141c(@NotNull C7472w.Options options) {
        return ((Boolean) C7462m.m31121c(options.getDefaults().getExtras(), f28625c)).booleanValue();
    }

    /* JADX INFO: renamed from: d */
    public static final double m31142d(@NotNull C7472w.Options options) {
        return ((Number) C7462m.m31121c(options.getDefaults().getExtras(), f28626d)).doubleValue();
    }
}
