package p069d7;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p303n6.C8615h;
import p614z6.EnumC13736f;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: d7.d */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Landroid/graphics/Bitmap;", "input", BuildConfig.FLAVOR, "outputWidth", "outputHeight", "Landroid/graphics/Paint;", "a", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Paint;", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3586d {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Paint m19072a(@NotNull Bitmap bitmap, int i10, int i11) {
        Matrix matrix = new Matrix();
        float fM35524d = (float) C8615h.m35524d(bitmap.getWidth(), bitmap.getHeight(), i10, i11, EnumC13736f.FILL);
        float f10 = 2;
        matrix.setTranslate((i10 - (bitmap.getWidth() * fM35524d)) / f10, (i11 - (bitmap.getHeight() * fM35524d)) / f10);
        matrix.preScale(fM35524d, fM35524d);
        Paint paint = new Paint(3);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        return paint;
    }
}
