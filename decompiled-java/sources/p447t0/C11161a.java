package p447t0;

import android.media.Image;
import android.media.ImageWriter;
import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: t0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C11161a {
    /* JADX INFO: renamed from: a */
    public static void m43948a(ImageWriter imageWriter) {
        C11164d.m43955c(imageWriter);
    }

    /* JADX INFO: renamed from: b */
    public static Image m43949b(ImageWriter imageWriter) {
        return C11164d.m43956d(imageWriter);
    }

    /* JADX INFO: renamed from: c */
    public static ImageWriter m43950c(Surface surface, int i10) {
        return C11164d.m43957e(surface, i10);
    }

    /* JADX INFO: renamed from: d */
    public static void m43951d(ImageWriter imageWriter, Image image) {
        C11164d.m43958f(imageWriter, image);
    }

    /* JADX INFO: renamed from: e */
    public static void m43952e(ImageWriter imageWriter, ImageWriter.OnImageReleasedListener onImageReleasedListener, Executor executor) {
        C11164d.m43959g(imageWriter, onImageReleasedListener, executor);
    }
}
