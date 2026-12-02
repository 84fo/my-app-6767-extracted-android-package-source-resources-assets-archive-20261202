package p065d3;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;

/* JADX INFO: renamed from: d3.f */
/* JADX INFO: loaded from: classes.dex */
public class C3549f {

    /* JADX INFO: renamed from: d3.f$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static ColorStateList m18822a(ImageView imageView) {
            return imageView.getImageTintList();
        }

        /* JADX INFO: renamed from: b */
        public static PorterDuff.Mode m18823b(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        /* JADX INFO: renamed from: c */
        public static void m18824c(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        /* JADX INFO: renamed from: d */
        public static void m18825d(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ColorStateList m18818a(ImageView imageView) {
        return a.m18822a(imageView);
    }

    /* JADX INFO: renamed from: b */
    public static PorterDuff.Mode m18819b(ImageView imageView) {
        return a.m18823b(imageView);
    }

    /* JADX INFO: renamed from: c */
    public static void m18820c(ImageView imageView, ColorStateList colorStateList) {
        a.m18824c(imageView, colorStateList);
    }

    /* JADX INFO: renamed from: d */
    public static void m18821d(ImageView imageView, PorterDuff.Mode mode) {
        a.m18825d(imageView, mode);
    }
}
