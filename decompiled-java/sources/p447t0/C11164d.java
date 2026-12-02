package p447t0;

import android.media.Image;
import android.media.ImageWriter;
import android.view.Surface;
import java.util.concurrent.Executor;
import p353p0.C9833o;

/* JADX INFO: renamed from: t0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C11164d {
    /* JADX INFO: renamed from: c */
    public static void m43955c(ImageWriter imageWriter) {
        imageWriter.close();
    }

    /* JADX INFO: renamed from: d */
    public static Image m43956d(ImageWriter imageWriter) {
        return imageWriter.dequeueInputImage();
    }

    /* JADX INFO: renamed from: e */
    public static ImageWriter m43957e(Surface surface, int i10) {
        return ImageWriter.newInstance(surface, i10);
    }

    /* JADX INFO: renamed from: f */
    public static void m43958f(ImageWriter imageWriter, Image image) {
        imageWriter.queueInputImage(image);
    }

    /* JADX INFO: renamed from: g */
    public static void m43959g(ImageWriter imageWriter, final ImageWriter.OnImageReleasedListener onImageReleasedListener, final Executor executor) {
        imageWriter.setOnImageReleasedListener(new ImageWriter.OnImageReleasedListener() { // from class: t0.b
            @Override // android.media.ImageWriter.OnImageReleasedListener
            public final void onImageReleased(ImageWriter imageWriter2) {
                executor.execute(new Runnable() { // from class: t0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        onImageReleasedListener.onImageReleased(imageWriter2);
                    }
                });
            }
        }, C9833o.m39355a());
    }
}
