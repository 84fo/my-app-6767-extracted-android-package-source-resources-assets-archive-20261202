package p265l6;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: l6.v */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\n\u001a\u00020\u0000*\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u000e\u001a\u00020\u0000*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0006*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0015\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016*\n\u0010\u0017\"\u00020\u00002\u00020\u0000*\n\u0010\u0019\"\u00020\u00182\u00020\u0018¨\u0006\u001a"}, m29992d2 = {"Landroid/graphics/Bitmap;", BuildConfig.FLAVOR, "shareable", "Ll6/a;", "b", "(Landroid/graphics/Bitmap;Z)Ll6/a;", "Ll6/n;", BuildConfig.FLAVOR, "width", "height", "e", "(Ll6/n;II)Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap$Config;", "config", "f", "(Ll6/n;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "Landroid/graphics/drawable/Drawable;", "c", "(Landroid/graphics/drawable/Drawable;)Ll6/n;", "Landroid/content/res/Resources;", "resources", "a", "(Ll6/n;Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;", "Bitmap", "Landroid/graphics/Canvas;", "Canvas", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7471v {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Drawable m31143a(@NotNull InterfaceC7463n interfaceC7463n, @NotNull Resources resources) {
        if (interfaceC7463n instanceof DrawableImage) {
            return ((DrawableImage) interfaceC7463n).getDrawable();
        }
        return interfaceC7463n instanceof BitmapImage ? new BitmapDrawable(resources, ((BitmapImage) interfaceC7463n).getBitmap()) : new C7464o(interfaceC7463n);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final BitmapImage m31144b(@NotNull Bitmap bitmap, boolean z10) {
        return new BitmapImage(bitmap, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final InterfaceC7463n m31145c(@NotNull Drawable drawable) {
        return drawable instanceof BitmapDrawable ? m31146d(((BitmapDrawable) drawable).getBitmap(), false, 1, null) : new DrawableImage(drawable, false);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ BitmapImage m31146d(Bitmap bitmap, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return m31144b(bitmap, z10);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final Bitmap m31147e(@NotNull InterfaceC7463n interfaceC7463n, int i10, int i11) {
        Bitmap.Config config = interfaceC7463n instanceof BitmapImage ? ((BitmapImage) interfaceC7463n).getBitmap().getConfig() : null;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return m31148f(interfaceC7463n, i10, i11, config);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final Bitmap m31148f(@NotNull InterfaceC7463n interfaceC7463n, int i10, int i11, @NotNull Bitmap.Config config) {
        if (interfaceC7463n instanceof BitmapImage) {
            BitmapImage bitmapImage = (BitmapImage) interfaceC7463n;
            if (bitmapImage.getBitmap().getWidth() == i10 && bitmapImage.getBitmap().getHeight() == i11 && bitmapImage.getBitmap().getConfig() == config) {
                return bitmapImage.getBitmap();
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, config);
        interfaceC7463n.mo310b(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Bitmap m31149g(InterfaceC7463n interfaceC7463n, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = interfaceC7463n.getWidth();
        }
        if ((i12 & 2) != 0) {
            i11 = interfaceC7463n.getHeight();
        }
        return m31147e(interfaceC7463n, i10, i11);
    }
}
