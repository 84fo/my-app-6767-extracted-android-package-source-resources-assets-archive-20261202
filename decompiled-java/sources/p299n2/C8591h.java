package p299n2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.core.graphics.C0351k;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p549x2.C12773b;
import p549x2.C12778g;

/* JADX INFO: renamed from: n2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C8591h {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<TypedValue> f32843a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap<e, SparseArray<d>> f32844b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c */
    public static final Object f32845c = new Object();

    /* JADX INFO: renamed from: n2.h$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Drawable m35387a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }

        /* JADX INFO: renamed from: b */
        public static Drawable m35388b(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }
    }

    /* JADX INFO: renamed from: n2.h$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static ColorStateList m35389a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    /* JADX INFO: renamed from: n2.h$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static float m35390a(Resources resources, int i10) {
            return resources.getFloat(i10);
        }
    }

    /* JADX INFO: renamed from: n2.h$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final ColorStateList f32846a;

        /* JADX INFO: renamed from: b */
        public final Configuration f32847b;

        /* JADX INFO: renamed from: c */
        public final int f32848c;

        public d(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f32846a = colorStateList;
            this.f32847b = configuration;
            this.f32848c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: renamed from: n2.h$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final Resources f32849a;

        /* JADX INFO: renamed from: b */
        public final Resources.Theme f32850b;

        public e(Resources resources, Resources.Theme theme) {
            this.f32849a = resources;
            this.f32850b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f32849a.equals(eVar.f32849a) && C12773b.m48572a(this.f32850b, eVar.f32850b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return C12773b.m48573b(this.f32849a, this.f32850b);
        }
    }

    /* JADX INFO: renamed from: n2.h$f */
    public static abstract class f {
        /* JADX INFO: renamed from: e */
        public static Handler m35393e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* JADX INFO: renamed from: c */
        public final void m35394c(final int i10, Handler handler) {
            m35393e(handler).post(new Runnable() { // from class: n2.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f32856a.mo24079f(i10);
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public final void m35395d(final Typeface typeface, Handler handler) {
            m35393e(handler).post(new Runnable() { // from class: n2.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f32854a.mo24080g(typeface);
                }
            });
        }

        /* JADX INFO: renamed from: f */
        public abstract void mo24079f(int i10);

        /* JADX INFO: renamed from: g */
        public abstract void mo24080g(Typeface typeface);
    }

    /* JADX INFO: renamed from: n2.h$g */
    public static final class g {

        /* JADX INFO: renamed from: n2.h$g$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public static final Object f32851a = new Object();

            /* JADX INFO: renamed from: b */
            public static Method f32852b;

            /* JADX INFO: renamed from: c */
            public static boolean f32853c;

            /* JADX WARN: Code duplicated, block: B:31:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @SuppressLint({"BanUncheckedReflection"})
            /* JADX INFO: renamed from: a */
            public static void m35397a(Resources.Theme theme) {
                Method method;
                synchronized (f32851a) {
                    if (f32853c) {
                        method = f32852b;
                        if (method != null) {
                            method.invoke(theme, null);
                        }
                    } else {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            f32852b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e10) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e10);
                        }
                        f32853c = true;
                        method = f32852b;
                        if (method != null) {
                            try {
                                method.invoke(theme, null);
                            } catch (IllegalAccessException | InvocationTargetException e11) {
                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e11);
                                f32852b = null;
                            }
                        }
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: n2.h$g$b */
        public static class b {
            /* JADX INFO: renamed from: a */
            public static void m35398a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m35396a(Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                b.m35398a(theme);
            } else {
                a.m35397a(theme);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m35372a(e eVar, int i10, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f32845c) {
            try {
                WeakHashMap<e, SparseArray<d>> weakHashMap = f32844b;
                SparseArray<d> sparseArray = weakHashMap.get(eVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(eVar, sparseArray);
                }
                sparseArray.append(i10, new d(colorStateList, eVar.f32849a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f32848c == r5.hashCode()) goto L22;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList m35373b(e eVar, int i10) {
        d dVar;
        synchronized (f32845c) {
            try {
                SparseArray<d> sparseArray = f32844b.get(eVar);
                if (sparseArray != null && sparseArray.size() > 0 && (dVar = sparseArray.get(i10)) != null) {
                    if (dVar.f32847b.equals(eVar.f32849a.getConfiguration())) {
                        Resources.Theme theme = eVar.f32850b;
                        if (theme != null || dVar.f32848c != 0) {
                            if (theme != null) {
                            }
                        }
                        return dVar.f32846a;
                    }
                    sparseArray.remove(i10);
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m35374c(Context context, int i10) {
        if (context.isRestricted()) {
            return null;
        }
        return m35385n(context, i10, new TypedValue(), 0, null, null, false, true);
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m35375d(Resources resources, int i10, Resources.Theme theme) {
        e eVar = new e(resources, theme);
        ColorStateList colorStateListM35373b = m35373b(eVar, i10);
        if (colorStateListM35373b != null) {
            return colorStateListM35373b;
        }
        ColorStateList colorStateListM35383l = m35383l(resources, i10, theme);
        if (colorStateListM35383l == null) {
            return b.m35389a(resources, i10, theme);
        }
        m35372a(eVar, i10, colorStateListM35383l, theme);
        return colorStateListM35383l;
    }

    /* JADX INFO: renamed from: e */
    public static Drawable m35376e(Resources resources, int i10, Resources.Theme theme) {
        return a.m35387a(resources, i10, theme);
    }

    /* JADX INFO: renamed from: f */
    public static Drawable m35377f(Resources resources, int i10, int i11, Resources.Theme theme) {
        return a.m35388b(resources, i10, i11, theme);
    }

    /* JADX INFO: renamed from: g */
    public static float m35378g(Resources resources, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return c.m35390a(resources, i10);
        }
        TypedValue typedValueM35382k = m35382k();
        resources.getValue(i10, typedValueM35382k, true);
        if (typedValueM35382k.type == 4) {
            return typedValueM35382k.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i10) + " type #0x" + Integer.toHexString(typedValueM35382k.type) + " is not valid");
    }

    /* JADX INFO: renamed from: h */
    public static Typeface m35379h(Context context, int i10) {
        if (context.isRestricted()) {
            return null;
        }
        return m35385n(context, i10, new TypedValue(), 0, null, null, false, false);
    }

    /* JADX INFO: renamed from: i */
    public static Typeface m35380i(Context context, int i10, TypedValue typedValue, int i11, f fVar) {
        if (context.isRestricted()) {
            return null;
        }
        return m35385n(context, i10, typedValue, i11, fVar, null, true, false);
    }

    /* JADX INFO: renamed from: j */
    public static void m35381j(Context context, int i10, f fVar, Handler handler) {
        C12778g.m48587g(fVar);
        if (context.isRestricted()) {
            fVar.m35394c(-4, handler);
        } else {
            m35385n(context, i10, new TypedValue(), 0, fVar, handler, false, false);
        }
    }

    /* JADX INFO: renamed from: k */
    public static TypedValue m35382k() {
        ThreadLocal<TypedValue> threadLocal = f32843a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: l */
    public static ColorStateList m35383l(Resources resources, int i10, Resources.Theme theme) {
        if (m35384m(resources, i10)) {
            return null;
        }
        try {
            return C8586c.m35324a(resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m35384m(Resources resources, int i10) {
        TypedValue typedValueM35382k = m35382k();
        resources.getValue(i10, typedValueM35382k, true);
        int i11 = typedValueM35382k.type;
        return i11 >= 28 && i11 <= 31;
    }

    /* JADX INFO: renamed from: n */
    public static Typeface m35385n(Context context, int i10, TypedValue typedValue, int i11, f fVar, Handler handler, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        Typeface typefaceM35386o = m35386o(context, resources, typedValue, i10, i11, fVar, handler, z10, z11);
        if (typefaceM35386o != null || fVar != null || z11) {
            return typefaceM35386o;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX INFO: renamed from: o */
    public static Typeface m35386o(Context context, Resources resources, TypedValue typedValue, int i10, int i11, f fVar, Handler handler, boolean z10, boolean z11) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (fVar != null) {
                fVar.m35394c(-3, handler);
            }
            return null;
        }
        Typeface typefaceM1987g = C0351k.m1987g(resources, i10, string, typedValue.assetCookie, i11);
        if (typefaceM1987g != null) {
            if (fVar != null) {
                fVar.m35395d(typefaceM1987g, handler);
            }
            return typefaceM1987g;
        }
        if (z11) {
            return null;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceM1985e = C0351k.m1985e(context, resources, i10, string, typedValue.assetCookie, i11);
                if (fVar != null) {
                    if (typefaceM1985e != null) {
                        fVar.m35395d(typefaceM1985e, handler);
                        return typefaceM1985e;
                    }
                    fVar.m35394c(-3, handler);
                }
                return typefaceM1985e;
            }
            C8588e.b bVarM35345b = C8588e.m35345b(resources.getXml(i10), resources);
            if (bVarM35345b == null) {
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                if (fVar != null) {
                    fVar.m35394c(-3, handler);
                }
                return null;
            }
            try {
                return C0351k.m1984d(context, bVarM35345b, resources, i10, string, typedValue.assetCookie, i11, fVar, handler, z10);
            } catch (IOException e10) {
                e = e10;
                string = string;
                Log.e("ResourcesCompat", "Failed to read xml resource " + string, e);
                if (fVar != null) {
                    fVar.m35394c(-3, handler);
                }
                return null;
            } catch (XmlPullParserException e11) {
                e = e11;
                string = string;
                Log.e("ResourcesCompat", "Failed to parse xml resource " + string, e);
                if (fVar != null) {
                    fVar.m35394c(-3, handler);
                }
                return null;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (XmlPullParserException e13) {
            e = e13;
        }
    }
}
