package p584y6;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.widget.ImageView;
import androidx.p637lifecycle.AbstractC0702l;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p043c7.ImageViewTarget;
import p097e7.C4092b;
import p097e7.InterfaceC4094d;
import p124f7.C4960i0;
import p265l6.C7462m;
import p265l6.Extras;
import p265l6.InterfaceC7468s;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: y6.j */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0012\u001a\u00020\t*\u00020\t2\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d\"\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d\"\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001d\"\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001d\"\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001d\"\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001d\"\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001d\"\u0015\u0010-\u001a\u00020\f*\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0015\u00100\u001a\u00020\u0014*\u00020*8F¢\u0006\u0006\u001a\u0004\b.\u0010/\"\u0015\u00100\u001a\u00020\u0014*\u0002018F¢\u0006\u0006\u001a\u0004\b2\u00103\"\u001b\u00100\u001a\b\u0012\u0004\u0012\u00020\u00140\u001c*\u0002048F¢\u0006\u0006\u001a\u0004\b5\u00106\"\u0017\u00109\u001a\u0004\u0018\u00010 *\u0002018G¢\u0006\u0006\u001a\u0004\b7\u00108\"\u0015\u0010<\u001a\u00020\u0018*\u0002018F¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u0017\u0010?\u001a\u0004\u0018\u00010#*\u00020*8F¢\u0006\u0006\u001a\u0004\b=\u0010>\"\u0015\u0010A\u001a\u00020\u0018*\u00020*8F¢\u0006\u0006\u001a\u0004\b$\u0010@\"\u0015\u0010B\u001a\u00020\u0018*\u00020*8F¢\u0006\u0006\u001a\u0004\b(\u0010@\"\u0015\u0010B\u001a\u00020\u0018*\u0002018F¢\u0006\u0006\u001a\u0004\bC\u0010;\"\u001b\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c*\u0002048F¢\u0006\u0006\u001a\u0004\b&\u00106¨\u0006D"}, m29992d2 = {"Ly6/g$a;", "Landroid/widget/ImageView;", "imageView", "q", "(Ly6/g$a;Landroid/widget/ImageView;)Ly6/g$a;", BuildConfig.FLAVOR, "durationMillis", "d", "(Ly6/g$a;I)Ly6/g$a;", "Ll6/s$a;", "c", "(Ll6/s$a;I)Ll6/s$a;", "Le7/d$a;", "p", "(I)Le7/d$a;", "factory", "s", "(Ly6/g$a;Le7/d$a;)Ly6/g$a;", "r", "(Ll6/s$a;Le7/d$a;)Ll6/s$a;", "Landroid/graphics/Bitmap$Config;", "config", "b", "(Ly6/g$a;Landroid/graphics/Bitmap$Config;)Ly6/g$a;", BuildConfig.FLAVOR, "enable", "a", "(Ly6/g$a;Z)Ly6/g$a;", "Ll6/l$c;", "Ll6/l$c;", "transitionFactoryKey", "bitmapConfigKey", "Landroid/graphics/ColorSpace;", "colorSpaceKey", "premultipliedAlphaKey", "Landroidx/lifecycle/l;", "e", "lifecycleKey", "f", "allowHardwareKey", "g", "allowRgb565Key", "Ly6/g;", "o", "(Ly6/g;)Le7/d$a;", "transitionFactory", "i", "(Ly6/g;)Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Ly6/p;", "j", "(Ly6/p;)Landroid/graphics/Bitmap$Config;", "Ll6/l$c$a;", "k", "(Ll6/l$c$a;)Ll6/l$c;", "l", "(Ly6/p;)Landroid/graphics/ColorSpace;", "colorSpace", "n", "(Ly6/p;)Z", "premultipliedAlpha", "m", "(Ly6/g;)Landroidx/lifecycle/l;", "lifecycle", "(Ly6/g;)Z", "allowHardware", "allowRgb565", "h", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13151j {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final Extras.c<InterfaceC4094d.a> f48284a = new Extras.c<>(InterfaceC4094d.a.f17097b);

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final Extras.c<Bitmap.Config> f48285b = new Extras.c<>(C4960i0.m23757a());

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final Extras.c<ColorSpace> f48286c = new Extras.c<>(C4960i0.m23759c());

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final Extras.c<Boolean> f48287d;

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final Extras.c<AbstractC0702l> f48288e;

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final Extras.c<Boolean> f48289f;

    /* JADX INFO: renamed from: g */
    @NotNull
    public static final Extras.c<Boolean> f48290g;

    static {
        Boolean bool = Boolean.TRUE;
        f48287d = new Extras.c<>(bool);
        f48288e = new Extras.c<>(null);
        f48289f = new Extras.c<>(bool);
        f48290g = new Extras.c<>(Boolean.FALSE);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final ImageRequest.a m50326a(@NotNull ImageRequest.a aVar, boolean z10) {
        aVar.m50272h().m31117b(f48289f, Boolean.valueOf(z10));
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final ImageRequest.a m50327b(@NotNull ImageRequest.a aVar, @NotNull Bitmap.Config config) {
        aVar.m50272h().m31117b(f48285b, config);
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final InterfaceC7468s.a m50328c(@NotNull InterfaceC7468s.a aVar, int i10) {
        return m50343r(aVar, m50341p(i10));
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final ImageRequest.a m50329d(@NotNull ImageRequest.a aVar, int i10) {
        return m50344s(aVar, m50341p(i10));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m50330e(@NotNull ImageRequest imageRequest) {
        return ((Boolean) C7462m.m31119a(imageRequest, f48289f)).booleanValue();
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final Extras.c<Boolean> m50331f(@NotNull Extras.c.Companion companion) {
        return f48290g;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m50332g(@NotNull ImageRequest imageRequest) {
        return ((Boolean) C7462m.m31119a(imageRequest, f48290g)).booleanValue();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m50333h(@NotNull Options options) {
        return ((Boolean) C7462m.m31120b(options, f48290g)).booleanValue();
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final Bitmap.Config m50334i(@NotNull ImageRequest imageRequest) {
        return (Bitmap.Config) C7462m.m31119a(imageRequest, f48285b);
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public static final Bitmap.Config m50335j(@NotNull Options options) {
        return (Bitmap.Config) C7462m.m31120b(options, f48285b);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public static final Extras.c<Bitmap.Config> m50336k(@NotNull Extras.c.Companion companion) {
        return f48285b;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public static final ColorSpace m50337l(@NotNull Options options) {
        return (ColorSpace) C7462m.m31120b(options, f48286c);
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public static final AbstractC0702l m50338m(@NotNull ImageRequest imageRequest) {
        return (AbstractC0702l) C7462m.m31119a(imageRequest, f48288e);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m50339n(@NotNull Options options) {
        return ((Boolean) C7462m.m31120b(options, f48287d)).booleanValue();
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public static final InterfaceC4094d.a m50340o(@NotNull ImageRequest imageRequest) {
        return (InterfaceC4094d.a) C7462m.m31119a(imageRequest, f48284a);
    }

    /* JADX INFO: renamed from: p */
    public static final InterfaceC4094d.a m50341p(int i10) {
        if (i10 <= 0) {
            return InterfaceC4094d.a.f17097b;
        }
        return new C4092b.a(i10, false, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public static final ImageRequest.a m50342q(@NotNull ImageRequest.a aVar, @NotNull ImageView imageView) {
        return aVar.m50285v(new ImageViewTarget(imageView));
    }

    @NotNull
    /* JADX INFO: renamed from: r */
    public static final InterfaceC7468s.a m50343r(@NotNull InterfaceC7468s.a aVar, @NotNull InterfaceC4094d.a aVar2) {
        aVar.getExtras().m31117b(f48284a, aVar2);
        return aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: s */
    public static final ImageRequest.a m50344s(@NotNull ImageRequest.a aVar, @NotNull InterfaceC4094d.a aVar2) {
        aVar.m50272h().m31117b(f48284a, aVar2);
        return aVar;
    }
}
