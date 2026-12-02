package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p299n2.C8588e;

/* JADX INFO: renamed from: androidx.core.graphics.l */
/* JADX INFO: loaded from: classes.dex */
public class C0352l extends C0357q {

    /* JADX INFO: renamed from: b */
    public static Class<?> f2026b = null;

    /* JADX INFO: renamed from: c */
    public static Constructor<?> f2027c = null;

    /* JADX INFO: renamed from: d */
    public static Method f2028d = null;

    /* JADX INFO: renamed from: e */
    public static Method f2029e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f2030f = false;

    /* JADX INFO: renamed from: h */
    public static boolean m1993h(Object obj, String str, int i10, boolean z10) throws NoSuchMethodException {
        m1995j();
        try {
            return ((Boolean) f2028d.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    private static Typeface m1994i(Object obj) throws NoSuchMethodException {
        m1995j();
        try {
            Object objNewInstance = Array.newInstance(f2026b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f2029e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m1995j() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f2030f) {
            return;
        }
        f2030f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi21Impl", e10.getClass().getName(), e10);
            method = null;
            cls = null;
            method2 = null;
        }
        f2027c = constructor;
        f2026b = cls;
        f2028d = method2;
        f2029e = method;
    }

    /* JADX INFO: renamed from: k */
    private static Object m1996k() throws NoSuchMethodException {
        m1995j();
        try {
            return f2027c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // androidx.core.graphics.C0357q
    /* JADX INFO: renamed from: a */
    public Typeface mo1997a(Context context, C8588e.c cVar, Resources resources, int i10) throws NoSuchMethodException {
        Object objM1996k = m1996k();
        for (C8588e.d dVar : cVar.m35354a()) {
            File fileM2032d = C0358r.m2032d(context);
            if (fileM2032d == null) {
                return null;
            }
            try {
                if (!C0358r.m2030b(fileM2032d, resources, dVar.m35356b())) {
                    return null;
                }
                if (!m1993h(objM1996k, fileM2032d.getPath(), dVar.m35359e(), dVar.m35360f())) {
                    return null;
                }
                fileM2032d.delete();
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileM2032d.delete();
            }
        }
        return m1994i(objM1996k);
    }
}
