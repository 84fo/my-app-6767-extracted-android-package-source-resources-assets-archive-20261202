package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import p146g2.C5593d;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.a */
/* JADX INFO: loaded from: classes.dex */
public class C0318a {

    /* JADX INFO: renamed from: a */
    public boolean f1737a;

    /* JADX INFO: renamed from: b */
    public String f1738b;

    /* JADX INFO: renamed from: c */
    public a f1739c;

    /* JADX INFO: renamed from: d */
    public int f1740d;

    /* JADX INFO: renamed from: e */
    public float f1741e;

    /* JADX INFO: renamed from: f */
    public String f1742f;

    /* JADX INFO: renamed from: g */
    public boolean f1743g;

    /* JADX INFO: renamed from: h */
    public int f1744h;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.a$a */
    public enum a {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public C0318a(String str, a aVar, Object obj, boolean z10) {
        this.f1738b = str;
        this.f1739c = aVar;
        this.f1737a = z10;
        m1720f(obj);
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, C0318a> m1715a(HashMap<String, C0318a> map, View view) {
        HashMap<String, C0318a> map2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C0318a c0318a = map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new C0318a(c0318a, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new C0318a(c0318a, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e10) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e10);
            } catch (NoSuchMethodException e11) {
                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e11);
            } catch (InvocationTargetException e12) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e12);
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: d */
    public static void m1716d(Context context, XmlPullParser xmlPullParser, HashMap<String, C0318a> map) {
        a aVar;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C5593d.f21950F4);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        a aVar2 = null;
        boolean z10 = false;
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == C5593d.f21958G4) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == C5593d.f22038Q4) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z10 = true;
            } else if (index == C5593d.f21966H4) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                aVar2 = a.BOOLEAN_TYPE;
            } else {
                if (index == C5593d.f21982J4) {
                    aVar = a.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == C5593d.f21974I4) {
                    aVar = a.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == C5593d.f22014N4) {
                    aVar = a.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == C5593d.f21990K4) {
                    aVar = a.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == C5593d.f21998L4) {
                    aVar = a.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == C5593d.f22006M4) {
                    aVar = a.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == C5593d.f22030P4) {
                    aVar = a.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == C5593d.f22022O4) {
                    aVar = a.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                aVar2 = aVar;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            map.put(string, new C0318a(string, aVar2, objValueOf2, z10));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: e */
    public static void m1717e(View view, HashMap<String, C0318a> map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C0318a c0318a = map.get(str);
            String str2 = c0318a.f1737a ? str : "set" + str;
            try {
                int iOrdinal = c0318a.f1739c.ordinal();
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (iOrdinal) {
                    case 0:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c0318a.f1740d));
                        break;
                    case 1:
                        cls.getMethod(str2, cls2).invoke(view, Float.valueOf(c0318a.f1741e));
                        break;
                    case 2:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c0318a.f1744h));
                        break;
                    case 3:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(c0318a.f1744h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 4:
                        cls.getMethod(str2, CharSequence.class).invoke(view, c0318a.f1742f);
                        break;
                    case 5:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(c0318a.f1743g));
                        break;
                    case 6:
                        cls.getMethod(str2, cls2).invoke(view, Float.valueOf(c0318a.f1741e));
                        break;
                    case 7:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c0318a.f1740d));
                        break;
                }
            } catch (IllegalAccessException e10) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e10);
            } catch (NoSuchMethodException e11) {
                Log.e("TransitionLayout", cls.getName() + " must have a method " + str2, e11);
            } catch (InvocationTargetException e12) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName(), e12);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m1718b() {
        return this.f1738b;
    }

    /* JADX INFO: renamed from: c */
    public a m1719c() {
        return this.f1739c;
    }

    /* JADX INFO: renamed from: f */
    public void m1720f(Object obj) {
        switch (this.f1739c) {
            case INT_TYPE:
            case REFERENCE_TYPE:
                this.f1740d = ((Integer) obj).intValue();
                break;
            case FLOAT_TYPE:
                this.f1741e = ((Float) obj).floatValue();
                break;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                this.f1744h = ((Integer) obj).intValue();
                break;
            case STRING_TYPE:
                this.f1742f = (String) obj;
                break;
            case BOOLEAN_TYPE:
                this.f1743g = ((Boolean) obj).booleanValue();
                break;
            case DIMENSION_TYPE:
                this.f1741e = ((Float) obj).floatValue();
                break;
        }
    }

    public C0318a(C0318a c0318a, Object obj) {
        this.f1737a = false;
        this.f1738b = c0318a.f1738b;
        this.f1739c = c0318a.f1739c;
        m1720f(obj);
    }
}
