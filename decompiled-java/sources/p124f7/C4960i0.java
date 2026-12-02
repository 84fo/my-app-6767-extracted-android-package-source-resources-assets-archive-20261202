package p124f7;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Looper;
import android.widget.ImageView;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p265l6.BitmapImage;
import p265l6.C7455h0;
import p265l6.C7457i0;
import p265l6.InterfaceC7463n;
import p377q5.C10233f;
import p614z6.EnumC13736f;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f7.i0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\"\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\" \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001a\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\f\u0010\u0019\"\u0018\u0010\u001f\u001a\u00020\u001c*\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0018\u0010#\u001a\u00020\u0000*\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0018\u0010&\u001a\u00020\u001c*\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\"\u0018\u0010'\u001a\u00020\u001c*\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010%\"\u0018\u0010,\u001a\u00020)*\u00020(8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, m29992d2 = {BuildConfig.FLAVOR, "i", "()Z", "Ll6/h0;", "uri", "h", "(Ll6/h0;)Z", "Ll6/n;", BuildConfig.FLAVOR, "k", "(Ll6/n;)V", "Landroid/graphics/ColorSpace;", "a", "Landroid/graphics/ColorSpace;", "c", "()Landroid/graphics/ColorSpace;", "NULL_COLOR_SPACE", BuildConfig.FLAVOR, "Landroid/graphics/Bitmap$Config;", "b", "[Landroid/graphics/Bitmap$Config;", "f", "()[Landroid/graphics/Bitmap$Config;", "VALID_TRANSFORMATION_CONFIGS", "Landroid/graphics/Bitmap$Config;", "()Landroid/graphics/Bitmap$Config;", "DEFAULT_BITMAP_CONFIG", "Landroid/content/res/Configuration;", BuildConfig.FLAVOR, "d", "(Landroid/content/res/Configuration;)I", "nightMode", "Landroid/graphics/drawable/Drawable;", "j", "(Landroid/graphics/drawable/Drawable;)Z", "isVector", "g", "(Landroid/graphics/drawable/Drawable;)I", "width", "height", "Landroid/widget/ImageView;", "Lz6/f;", "e", "(Landroid/widget/ImageView;)Lz6/f;", "scale", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4960i0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    public static final ColorSpace f20132a = null;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final Bitmap.Config[] f20133b = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final Bitmap.Config f20134c = Bitmap.Config.HARDWARE;

    /* JADX INFO: renamed from: f7.i0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20135a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f20136b;

        static {
            int[] iArr = new int[InterfaceC4972u.a.values().length];
            try {
                iArr[InterfaceC4972u.a.Verbose.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC4972u.a.Debug.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC4972u.a.Info.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InterfaceC4972u.a.Warn.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InterfaceC4972u.a.Error.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f20135a = iArr;
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            try {
                iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            f20136b = iArr2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Bitmap.Config m23757a() {
        return f20134c;
    }

    /* JADX INFO: renamed from: b */
    public static final int m23758b(@NotNull Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicHeight() : bitmap.getHeight();
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final ColorSpace m23759c() {
        return f20132a;
    }

    /* JADX INFO: renamed from: d */
    public static final int m23760d(@NotNull Configuration configuration) {
        return configuration.uiMode & 48;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final EnumC13736f m23761e(@NotNull ImageView imageView) {
        ImageView.ScaleType scaleType = imageView.getScaleType();
        int i10 = scaleType == null ? -1 : a.f20136b[scaleType.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? EnumC13736f.FIT : EnumC13736f.FILL;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final Bitmap.Config[] m23762f() {
        return f20133b;
    }

    /* JADX INFO: renamed from: g */
    public static final int m23763g(@NotNull Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicWidth() : bitmap.getWidth();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m23764h(@NotNull C7455h0 c7455h0) {
        return Intrinsics.m30301c(c7455h0.getScheme(), "file") && Intrinsics.m30301c(CollectionsKt.firstOrNull(C7457i0.m31084f(c7455h0)), "android_asset");
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m23765i() {
        return Intrinsics.m30301c(Looper.myLooper(), Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m23766j(@NotNull Drawable drawable) {
        return (drawable instanceof VectorDrawable) || (drawable instanceof C10233f);
    }

    /* JADX INFO: renamed from: k */
    public static final void m23767k(@NotNull InterfaceC7463n interfaceC7463n) {
        if (interfaceC7463n instanceof BitmapImage) {
            ((BitmapImage) interfaceC7463n).getBitmap().prepareToDraw();
        }
    }
}
