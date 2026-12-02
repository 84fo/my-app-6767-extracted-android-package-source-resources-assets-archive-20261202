package p124f7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import org.jetbrains.annotations.NotNull;
import p303n6.C8615h;
import p614z6.EnumC13736f;
import p614z6.Size;
import p638kotlin.Metadata;
import su.C11119b;

/* JADX INFO: renamed from: f7.i */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lf7/i;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/graphics/Bitmap$Config;", "config", "Lz6/g;", "size", "Lz6/f;", "scale", BuildConfig.FLAVOR, "allowInexactSize", "Landroid/graphics/Bitmap;", "a", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap$Config;Lz6/g;Lz6/f;Z)Landroid/graphics/Bitmap;", "bitmap", "b", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$Config;)Z", "c", "(ZLandroid/graphics/Bitmap;Lz6/g;Lz6/f;)Z", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4959i {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4959i f20131a = new C4959i();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Bitmap m23754a(@NotNull Drawable drawable, @NotNull Bitmap.Config config, @NotNull Size size, @NotNull EnumC13736f scale, boolean allowInexactSize) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (m23755b(bitmap, config) && m23756c(allowInexactSize, bitmap, size, scale)) {
                return bitmap;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        int iM23763g = C4960i0.m23763g(drawableMutate);
        int i10 = Barcode.FORMAT_UPC_A;
        if (iM23763g <= 0) {
            iM23763g = 512;
        }
        int iM23758b = C4960i0.m23758b(drawableMutate);
        if (iM23758b > 0) {
            i10 = iM23758b;
        }
        long jM35522b = C8615h.m35522b(iM23763g, i10, size, scale, Size.f50129d);
        double dM35524d = C8615h.m35524d(iM23763g, i10, C4969r.m23782c(jM35522b), C4969r.m23783d(jM35522b), scale);
        int iM43760c = C11119b.m43760c(((double) iM23763g) * dM35524d);
        int iM43760c2 = C11119b.m43760c(dM35524d * ((double) i10));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM43760c, iM43760c2, C4945b.m23715e(config));
        Rect bounds = drawableMutate.getBounds();
        int i11 = bounds.left;
        int i12 = bounds.top;
        int i13 = bounds.right;
        int i14 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iM43760c, iM43760c2);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i11, i12, i13, i14);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m23755b(Bitmap bitmap, Bitmap.Config config) {
        return bitmap.getConfig() == C4945b.m23715e(config);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m23756c(boolean allowInexactSize, Bitmap bitmap, Size size, EnumC13736f scale) {
        if (allowInexactSize) {
            return true;
        }
        long jM35522b = C8615h.m35522b(bitmap.getWidth(), bitmap.getHeight(), size, scale, Size.f50129d);
        return C8615h.m35524d(bitmap.getWidth(), bitmap.getHeight(), C4969r.m23782c(jM35522b), C4969r.m23783d(jM35522b), scale) == 1.0d;
    }
}
