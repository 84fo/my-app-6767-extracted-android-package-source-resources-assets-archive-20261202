package p204j;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.core.view.C0400o0;
import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p183i.C6375j;
import p319o.C9065d;
import p371q.C10156c0;
import p371q.C10158d;
import p371q.C10162e0;
import p371q.C10164f;
import p371q.C10167g;
import p371q.C10170h;
import p371q.C10180l;
import p371q.C10190q;
import p371q.C10192r;
import p371q.C10198u;
import p371q.C10200v;
import p371q.C10204x;
import p371q.C10207y0;
import p371q.C10208z;
import p519w1.C12405j;

/* JADX INFO: renamed from: j.n */
/* JADX INFO: loaded from: classes.dex */
public class C6702n {

    /* JADX INFO: renamed from: b */
    public static final Class<?>[] f25809b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c */
    public static final int[] f25810c = {R.attr.onClick};

    /* JADX INFO: renamed from: d */
    public static final int[] f25811d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e */
    public static final int[] f25812e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f */
    public static final int[] f25813f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g */
    public static final String[] f25814g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: h */
    public static final C12405j<String, Constructor<? extends View>> f25815h = new C12405j<>();

    /* JADX INFO: renamed from: a */
    public final Object[] f25816a = new Object[2];

    /* JADX INFO: renamed from: j.n$a */
    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final View f25817a;

        /* JADX INFO: renamed from: b */
        public final String f25818b;

        /* JADX INFO: renamed from: c */
        public Method f25819c;

        /* JADX INFO: renamed from: d */
        public Context f25820d;

        public a(@NonNull View view, @NonNull String str) {
            this.f25817a = view;
            this.f25818b = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m28476a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f25818b, View.class)) != null) {
                        this.f25819c = method;
                        this.f25820d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id2 = this.f25817a.getId();
            if (id2 == -1) {
                str = BuildConfig.FLAVOR;
            } else {
                str = " with id '" + this.f25817a.getContext().getResources().getResourceEntryName(id2) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f25818b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f25817a.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NonNull View view) {
            if (this.f25819c == null) {
                m28476a(this.f25817a.getContext());
            }
            try {
                this.f25819c.invoke(this.f25820d, view);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException("Could not execute method for android:onClick", e11);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static Context m28459u(Context context, AttributeSet attributeSet, boolean z10, boolean z11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6375j.f24490J3, 0, 0);
        int resourceId = z10 ? typedArrayObtainStyledAttributes.getResourceId(C6375j.f24495K3, 0) : 0;
        if (z11 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24500L3, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == 0 || ((context instanceof C9065d) && ((C9065d) context).m37057c() == resourceId)) ? context : new C9065d(context, resourceId);
    }

    /* JADX INFO: renamed from: a */
    public final void m28460a(@NonNull Context context, @NonNull View view, @NonNull AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f25811d);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            C0400o0.m2285n0(view, typedArrayObtainStyledAttributes.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f25812e);
        if (typedArrayObtainStyledAttributes2.hasValue(0)) {
            C0400o0.m2289p0(view, typedArrayObtainStyledAttributes2.getString(0));
        }
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f25813f);
        if (typedArrayObtainStyledAttributes3.hasValue(0)) {
            C0400o0.m2226C0(view, typedArrayObtainStyledAttributes3.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes3.recycle();
    }

    /* JADX INFO: renamed from: b */
    public final void m28461b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && view.hasOnClickListeners()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f25810c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C10158d mo13622c(Context context, AttributeSet attributeSet) {
        return new C10158d(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C10164f mo13623d(Context context, AttributeSet attributeSet) {
        return new C10164f(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C10167g mo13624e(Context context, AttributeSet attributeSet) {
        return new C10167g(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C10170h m28462f(Context context, AttributeSet attributeSet) {
        return new C10170h(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public C10180l m28463g(Context context, AttributeSet attributeSet) {
        return new C10180l(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public AppCompatImageButton m28464h(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C10190q m28465i(Context context, AttributeSet attributeSet) {
        return new C10190q(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public C10192r m28466j(Context context, AttributeSet attributeSet) {
        return new C10192r(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public C10198u mo13625k(Context context, AttributeSet attributeSet) {
        return new C10198u(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public C10200v m28467l(Context context, AttributeSet attributeSet) {
        return new C10200v(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public C10204x m28468m(Context context, AttributeSet attributeSet) {
        return new C10204x(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public C10208z m28469n(Context context, AttributeSet attributeSet) {
        return new C10208z(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public C10156c0 mo13626o(Context context, AttributeSet attributeSet) {
        return new C10156c0(context, attributeSet);
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public C10162e0 m28470p(Context context, AttributeSet attributeSet) {
        return new C10162e0(context, attributeSet);
    }

    /* JADX INFO: renamed from: q */
    public View m28471q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final View m28472r(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet, boolean z10, boolean z11, boolean z12, boolean z13) {
        View viewM28467l;
        Context context2 = (!z10 || view == null) ? context : view.getContext();
        if (z11 || z12) {
            context2 = m28459u(context2, attributeSet, z11, z12);
        }
        if (z13) {
            context2 = C10207y0.m40890b(context2);
        }
        str.getClass();
        switch (str) {
            case "RatingBar":
                viewM28467l = m28467l(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "CheckedTextView":
                viewM28467l = m28462f(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "MultiAutoCompleteTextView":
                viewM28467l = m28466j(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "TextView":
                viewM28467l = mo13626o(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "ImageButton":
                viewM28467l = m28464h(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "SeekBar":
                viewM28467l = m28468m(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "Spinner":
                viewM28467l = m28469n(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "RadioButton":
                viewM28467l = mo13625k(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "ToggleButton":
                viewM28467l = m28470p(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "ImageView":
                viewM28467l = m28465i(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "AutoCompleteTextView":
                viewM28467l = mo13622c(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "CheckBox":
                viewM28467l = mo13624e(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "EditText":
                viewM28467l = m28463g(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            case "Button":
                viewM28467l = mo13623d(context2, attributeSet);
                m28475v(viewM28467l, str);
                break;
            default:
                viewM28467l = m28471q(context2, str, attributeSet);
                break;
        }
        if (viewM28467l == null && context != context2) {
            viewM28467l = m28474t(context2, str, attributeSet);
        }
        if (viewM28467l != null) {
            m28461b(viewM28467l, attributeSet);
            m28460a(context2, viewM28467l, attributeSet);
        }
        return viewM28467l;
    }

    /* JADX INFO: renamed from: s */
    public final View m28473s(Context context, String str, String str2) {
        String str3;
        C12405j<String, Constructor<? extends View>> c12405j = f25815h;
        Constructor<? extends View> constructor = c12405j.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f25809b);
            c12405j.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f25816a);
    }

    /* JADX INFO: renamed from: t */
    public final View m28474t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f25816a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m28473s(context, str, null);
            }
            int i10 = 0;
            while (true) {
                String[] strArr = f25814g;
                if (i10 >= strArr.length) {
                    return null;
                }
                View viewM28473s = m28473s(context, str, strArr[i10]);
                if (viewM28473s != null) {
                    return viewM28473s;
                }
                i10++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f25816a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m28475v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}
