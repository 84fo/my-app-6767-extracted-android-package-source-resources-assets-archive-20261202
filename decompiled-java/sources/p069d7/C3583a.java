package p069d7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p124f7.C4945b;
import p614z6.Size;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;

/* JADX INFO: renamed from: d7.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m29992d2 = {"Ld7/a;", "Ld7/c;", "<init>", "()V", "Landroid/graphics/Bitmap;", "input", "Lz6/g;", "size", "b", "(Landroid/graphics/Bitmap;Lz6/g;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "a", "Ljava/lang/String;", "()Ljava/lang/String;", "cacheKey", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3583a extends AbstractC3585c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String cacheKey = String.valueOf(C7252d0.m30323b(C3583a.class).mo30347f());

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
        int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, C4945b.m23713c(bitmap));
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paintM19072a = C3586d.m19072a(bitmap, iMin, iMin);
        float f10 = iMin / 2.0f;
        canvas.drawCircle(f10, f10, f10, paintM19072a);
        return bitmapCreateBitmap;
    }
}
