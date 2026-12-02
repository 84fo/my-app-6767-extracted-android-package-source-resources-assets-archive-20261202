package sn;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.common.InputImage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: sn.l0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014¨\u0006\u001aÀ\u0006\u0003"}, m29992d2 = {"Lsn/l0;", BuildConfig.FLAVOR, "Landroid/graphics/Rect;", "cropRect", "Landroid/graphics/Bitmap;", "b", "(Landroid/graphics/Rect;)Landroid/graphics/Bitmap;", "Landroid/media/Image;", "q", "()Landroid/media/Image;", "image", "Lcom/google/mlkit/vision/common/InputImage;", "c", "()Lcom/google/mlkit/vision/common/InputImage;", "inputImage", "a", "()Landroid/graphics/Bitmap;", "bitmap", BuildConfig.FLAVOR, "getWidth", "()I", "width", "getHeight", "height", "d", "rotationDegrees", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC11041l0 {
    @Nullable
    /* JADX INFO: renamed from: a */
    Bitmap mo43486a();

    @Nullable
    /* JADX INFO: renamed from: b */
    Bitmap mo43487b(@NotNull Rect cropRect);

    @NotNull
    /* JADX INFO: renamed from: c */
    InputImage mo43488c();

    /* JADX INFO: renamed from: d */
    int mo43489d();

    int getHeight();

    int getWidth();

    @NotNull
    /* JADX INFO: renamed from: q */
    Image mo43490q();
}
