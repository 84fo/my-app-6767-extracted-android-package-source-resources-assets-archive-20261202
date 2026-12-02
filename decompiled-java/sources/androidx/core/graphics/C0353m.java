package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import p299n2.C8588e;
import p495v2.C11971g;

/* JADX INFO: renamed from: androidx.core.graphics.m */
/* JADX INFO: loaded from: classes.dex */
public class C0353m extends C0352l {

    /* JADX INFO: renamed from: g */
    public final Class<?> f2031g;

    /* JADX INFO: renamed from: h */
    public final Constructor<?> f2032h;

    /* JADX INFO: renamed from: i */
    public final Method f2033i;

    /* JADX INFO: renamed from: j */
    public final Method f2034j;

    /* JADX INFO: renamed from: k */
    public final Method f2035k;

    /* JADX INFO: renamed from: l */
    public final Method f2036l;

    /* JADX INFO: renamed from: m */
    public final Method f2037m;

    public C0353m() {
        Class<?> clsM2012u;
        Constructor<?> constructorM2013v;
        Method methodM2009r;
        Method methodM2010s;
        Method methodM2014w;
        Method methodM2008q;
        Method methodMo2011t;
        try {
            clsM2012u = m2012u();
            constructorM2013v = m2013v(clsM2012u);
            methodM2009r = m2009r(clsM2012u);
            methodM2010s = m2010s(clsM2012u);
            methodM2014w = m2014w(clsM2012u);
            methodM2008q = m2008q(clsM2012u);
            methodMo2011t = mo2011t(clsM2012u);
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e10.getClass().getName(), e10);
            clsM2012u = null;
            constructorM2013v = null;
            methodM2009r = null;
            methodM2010s = null;
            methodM2014w = null;
            methodM2008q = null;
            methodMo2011t = null;
        }
        this.f2031g = clsM2012u;
        this.f2032h = constructorM2013v;
        this.f2033i = methodM2009r;
        this.f2034j = methodM2010s;
        this.f2035k = methodM2014w;
        this.f2036l = methodM2008q;
        this.f2037m = methodMo2011t;
    }

    @Override // androidx.core.graphics.C0352l, androidx.core.graphics.C0357q
    /* JADX INFO: renamed from: a */
    public Typeface mo1997a(Context context, C8588e.c cVar, Resources resources, int i10) {
        if (!m2007p()) {
            return super.mo1997a(context, cVar, resources, i10);
        }
        Object objM2002k = m2002k();
        if (objM2002k == null) {
            return null;
        }
        C8588e.d[] dVarArrM35354a = cVar.m35354a();
        int length = dVarArrM35354a.length;
        int i11 = 0;
        while (i11 < length) {
            C8588e.d dVar = dVarArrM35354a[i11];
            Context context2 = context;
            if (!m2004m(context2, objM2002k, dVar.m35355a(), dVar.m35357c(), dVar.m35359e(), dVar.m35360f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(dVar.m35358d()))) {
                m2003l(objM2002k);
                return null;
            }
            i11++;
            context = context2;
        }
        if (m2006o(objM2002k)) {
            return mo2001i(objM2002k);
        }
        return null;
    }

    @Override // androidx.core.graphics.C0357q
    /* JADX INFO: renamed from: b */
    public Typeface mo1998b(Context context, CancellationSignal cancellationSignal, C11971g.b[] bVarArr, int i10) {
        Typeface typefaceMo2001i;
        Object obj;
        if (bVarArr.length < 1) {
            return null;
        }
        if (!m2007p()) {
            C11971g.b bVarMo2016g = mo2016g(bVarArr, i10);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(bVarMo2016g.m46437e(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(bVarMo2016g.m46439g()).setItalic(bVarMo2016g.m46440h()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th2) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> mapM2034f = C0358r.m2034f(context, bVarArr, cancellationSignal);
        Object objM2002k = m2002k();
        if (objM2002k == null) {
            return null;
        }
        int length = bVarArr.length;
        int i11 = 0;
        boolean z10 = false;
        while (i11 < length) {
            C11971g.b bVar = bVarArr[i11];
            ByteBuffer byteBuffer = mapM2034f.get(bVar.m46437e());
            if (byteBuffer == null) {
                obj = objM2002k;
            } else {
                boolean zM2005n = m2005n(objM2002k, byteBuffer, bVar.m46436d(), bVar.m46439g(), bVar.m46440h() ? 1 : 0);
                obj = objM2002k;
                if (!zM2005n) {
                    m2003l(obj);
                    return null;
                }
                z10 = true;
            }
            i11++;
            objM2002k = obj;
            z10 = z10;
        }
        Object obj2 = objM2002k;
        if (!z10) {
            m2003l(obj2);
            return null;
        }
        if (m2006o(obj2) && (typefaceMo2001i = mo2001i(obj2)) != null) {
            return Typeface.create(typefaceMo2001i, i10);
        }
        return null;
    }

    @Override // androidx.core.graphics.C0357q
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ Typeface mo1999c(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        return super.mo1999c(context, cancellationSignal, list, i10);
    }

    @Override // androidx.core.graphics.C0357q
    /* JADX INFO: renamed from: d */
    public Typeface mo2000d(Context context, Resources resources, int i10, String str, int i11) {
        if (!m2007p()) {
            return super.mo2000d(context, resources, i10, str, i11);
        }
        Object objM2002k = m2002k();
        if (objM2002k == null) {
            return null;
        }
        if (!m2004m(context, objM2002k, str, 0, -1, -1, null)) {
            m2003l(objM2002k);
            return null;
        }
        if (m2006o(objM2002k)) {
            return mo2001i(objM2002k);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public Typeface mo2001i(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f2031g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f2037m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final Object m2002k() {
        try {
            return this.f2032h.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2003l(Object obj) {
        try {
            this.f2036l.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m2004m(Context context, Object obj, String str, int i10, int i11, int i12, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f2033i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m2005n(Object obj, ByteBuffer byteBuffer, int i10, int i11, int i12) {
        try {
            return ((Boolean) this.f2034j.invoke(obj, byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Integer.valueOf(i12))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public final boolean m2006o(Object obj) {
        try {
            return ((Boolean) this.f2035k.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m2007p() {
        if (this.f2033i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f2033i != null;
    }

    /* JADX INFO: renamed from: q */
    public Method m2008q(Class<?> cls) {
        return cls.getMethod("abortCreation", null);
    }

    /* JADX INFO: renamed from: r */
    public Method m2009r(Class<?> cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: s */
    public Method m2010s(Class<?> cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* JADX INFO: renamed from: t */
    public Method mo2011t(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance(cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: u */
    public Class<?> m2012u() {
        return Class.forName("android.graphics.FontFamily");
    }

    /* JADX INFO: renamed from: v */
    public Constructor<?> m2013v(Class<?> cls) {
        return cls.getConstructor(null);
    }

    /* JADX INFO: renamed from: w */
    public Method m2014w(Class<?> cls) {
        return cls.getMethod("freeze", null);
    }
}
