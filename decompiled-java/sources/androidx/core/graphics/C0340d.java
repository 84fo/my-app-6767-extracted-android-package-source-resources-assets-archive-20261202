package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import p549x2.C12774c;

/* JADX INFO: renamed from: androidx.core.graphics.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0340d {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<C12774c<Rect, Rect>> f2006a = new ThreadLocal<>();

    /* JADX INFO: renamed from: androidx.core.graphics.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m1927a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.d$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m1928a(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1925a(Paint paint, String str) {
        return a.m1927a(paint, str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1926b(Paint paint, EnumC0337a enumC0337a) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.m1928a(paint, enumC0337a != null ? C0338b.b.m1912a(enumC0337a) : null);
            return true;
        }
        if (enumC0337a == null) {
            paint.setXfermode(null);
            return true;
        }
        PorterDuff.Mode modeM1911a = C0338b.m1911a(enumC0337a);
        paint.setXfermode(modeM1911a != null ? new PorterDuffXfermode(modeM1911a) : null);
        return modeM1911a != null;
    }
}
