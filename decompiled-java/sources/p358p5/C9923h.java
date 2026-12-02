package p358p5;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.h */
/* JADX INFO: loaded from: classes.dex */
public class C9923h {

    /* JADX INFO: renamed from: a */
    public static boolean f37328a = true;

    /* JADX INFO: renamed from: p5.h$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m39638a(ImageView imageView, Matrix matrix) {
            imageView.animateTransform(matrix);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39636a(@NonNull ImageView imageView, Matrix matrix) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.m39638a(imageView, matrix);
            return;
        }
        if (matrix != null) {
            m39637b(imageView, matrix);
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setBounds(0, 0, (imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight(), (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom());
            imageView.invalidate();
        }
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: b */
    public static void m39637b(@NonNull ImageView imageView, Matrix matrix) {
        if (f37328a) {
            try {
                a.m39638a(imageView, matrix);
            } catch (NoSuchMethodError unused) {
                f37328a = false;
            }
        }
    }
}
