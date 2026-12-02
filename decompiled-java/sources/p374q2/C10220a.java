package p374q2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: q2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10220a {

    /* JADX INFO: renamed from: q2.a$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m40956a(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        /* JADX INFO: renamed from: b */
        public static boolean m40957b(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        /* JADX INFO: renamed from: c */
        public static ColorFilter m40958c(Drawable drawable) {
            return drawable.getColorFilter();
        }

        /* JADX INFO: renamed from: d */
        public static void m40959d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        /* JADX INFO: renamed from: e */
        public static void m40960e(Drawable drawable, float f10, float f11) {
            drawable.setHotspot(f10, f11);
        }

        /* JADX INFO: renamed from: f */
        public static void m40961f(Drawable drawable, int i10, int i11, int i12, int i13) {
            drawable.setHotspotBounds(i10, i11, i12, i13);
        }

        /* JADX INFO: renamed from: g */
        public static void m40962g(Drawable drawable, int i10) {
            drawable.setTint(i10);
        }

        /* JADX INFO: renamed from: h */
        public static void m40963h(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        /* JADX INFO: renamed from: i */
        public static void m40964i(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: q2.a$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static int m40965a(Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m40966b(Drawable drawable, int i10) {
            return drawable.setLayoutDirection(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m40938a(Drawable drawable, Resources.Theme theme) {
        a.m40956a(drawable, theme);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m40939b(Drawable drawable) {
        return a.m40957b(drawable);
    }

    /* JADX INFO: renamed from: c */
    public static void m40940c(Drawable drawable) {
        drawable.clearColorFilter();
    }

    @Deprecated
    /* JADX INFO: renamed from: d */
    public static int m40941d(Drawable drawable) {
        return drawable.getAlpha();
    }

    /* JADX INFO: renamed from: e */
    public static ColorFilter m40942e(Drawable drawable) {
        return a.m40958c(drawable);
    }

    /* JADX INFO: renamed from: f */
    public static int m40943f(Drawable drawable) {
        return b.m40965a(drawable);
    }

    /* JADX INFO: renamed from: g */
    public static void m40944g(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        a.m40959d(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public static boolean m40945h(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public static void m40946i(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public static void m40947j(Drawable drawable, boolean z10) {
        drawable.setAutoMirrored(z10);
    }

    /* JADX INFO: renamed from: k */
    public static void m40948k(Drawable drawable, float f10, float f11) {
        a.m40960e(drawable, f10, f11);
    }

    /* JADX INFO: renamed from: l */
    public static void m40949l(Drawable drawable, int i10, int i11, int i12, int i13) {
        a.m40961f(drawable, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m40950m(Drawable drawable, int i10) {
        return b.m40966b(drawable, i10);
    }

    /* JADX INFO: renamed from: n */
    public static void m40951n(Drawable drawable, int i10) {
        a.m40962g(drawable, i10);
    }

    /* JADX INFO: renamed from: o */
    public static void m40952o(Drawable drawable, ColorStateList colorStateList) {
        a.m40963h(drawable, colorStateList);
    }

    /* JADX INFO: renamed from: p */
    public static void m40953p(Drawable drawable, PorterDuff.Mode mode) {
        a.m40964i(drawable, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public static <T extends Drawable> T m40954q(Drawable drawable) {
        return drawable instanceof InterfaceC10221b ? (T) ((InterfaceC10221b) drawable).m40967a() : drawable;
    }

    /* JADX INFO: renamed from: r */
    public static Drawable m40955r(Drawable drawable) {
        return drawable;
    }
}
