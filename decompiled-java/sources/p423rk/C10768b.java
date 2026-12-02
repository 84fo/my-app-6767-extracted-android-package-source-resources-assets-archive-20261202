package p423rk;

import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p069d7.AbstractC3585c;
import p614z6.Size;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rk.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0001\fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\f\u0010\u0010¨\u0006\u0013"}, m29992d2 = {"Lrk/b;", "Ld7/c;", BuildConfig.FLAVOR, "aspectRatio", "<init>", "(F)V", "Landroid/graphics/Bitmap;", "input", "Lz6/g;", "size", "b", "(Landroid/graphics/Bitmap;Lz6/g;Leu/b;)Ljava/lang/Object;", "a", "F", BuildConfig.FLAVOR, "Ljava/lang/String;", "()Ljava/lang/String;", "cacheKey", "c", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public class C10768b extends AbstractC3585c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final float aspectRatio;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String cacheKey;

    public C10768b(float f10) {
        this.aspectRatio = f10;
        this.cacheKey = "RectangleCropTransformation";
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m42365c(C10768b c10768b, Bitmap bitmap, Size size, InterfaceC4681b<? super Bitmap> interfaceC4681b) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return bitmap;
        }
        float f10 = width;
        float f11 = height;
        float f12 = f10 / f11;
        float f13 = c10768b.aspectRatio;
        if (f12 > f13) {
            int i10 = (int) (f11 * f13);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (width - i10) / 2, 0, i10, height);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "let(...)");
            return bitmapCreateBitmap;
        }
        int i11 = (int) (f10 / f13);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap, 0, (height - i11) / 2, width, i11);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "let(...)");
        return bitmapCreateBitmap2;
    }

    @Override // p069d7.AbstractC3585c
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getCacheKey() {
        return this.cacheKey;
    }

    @Override // p069d7.AbstractC3585c
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo19070b(@NotNull Bitmap bitmap, @NotNull Size size, @NotNull InterfaceC4681b<? super Bitmap> interfaceC4681b) {
        return m42365c(this, bitmap, size, interfaceC4681b);
    }

    public /* synthetic */ C10768b(float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.7777778f : f10);
    }
}
