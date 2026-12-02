package p371q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import java.lang.ref.WeakReference;
import p004a3.C0062a;
import p065d3.C3552i;
import p183i.C6375j;
import p299n2.C8591h;
import p549x2.C12780i;

/* JADX INFO: renamed from: q.b0 */
/* JADX INFO: loaded from: classes.dex */
public class C10153b0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final TextView f38143a;

    /* JADX INFO: renamed from: b */
    public C10209z0 f38144b;

    /* JADX INFO: renamed from: c */
    public C10209z0 f38145c;

    /* JADX INFO: renamed from: d */
    public C10209z0 f38146d;

    /* JADX INFO: renamed from: e */
    public C10209z0 f38147e;

    /* JADX INFO: renamed from: f */
    public C10209z0 f38148f;

    /* JADX INFO: renamed from: g */
    public C10209z0 f38149g;

    /* JADX INFO: renamed from: h */
    public C10209z0 f38150h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final C10159d0 f38151i;

    /* JADX INFO: renamed from: j */
    public int f38152j = 0;

    /* JADX INFO: renamed from: k */
    public int f38153k = -1;

    /* JADX INFO: renamed from: l */
    public Typeface f38154l;

    /* JADX INFO: renamed from: m */
    public boolean f38155m;

    /* JADX INFO: renamed from: q.b0$a */
    public class a extends C8591h.f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f38156a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f38157b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ WeakReference f38158c;

        public a(int i10, int i11, WeakReference weakReference) {
            this.f38156a = i10;
            this.f38157b = i11;
            this.f38158c = weakReference;
        }

        @Override // p299n2.C8591h.f
        /* JADX INFO: renamed from: f */
        public void mo24079f(int i10) {
        }

        @Override // p299n2.C8591h.f
        /* JADX INFO: renamed from: g */
        public void mo24080g(@NonNull Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f38156a) != -1) {
                typeface = e.m40542a(typeface, i10, (this.f38157b & 2) != 0);
            }
            C10153b0.this.m40523n(this.f38158c, typeface);
        }
    }

    /* JADX INFO: renamed from: q.b0$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextView f38160a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Typeface f38161b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f38162c;

        public b(TextView textView, Typeface typeface, int i10) {
            this.f38160a = textView;
            this.f38161b = typeface;
            this.f38162c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f38160a.setTypeface(this.f38161b, this.f38162c);
        }
    }

    /* JADX INFO: renamed from: q.b0$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static LocaleList m40536a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        /* JADX INFO: renamed from: b */
        public static void m40537b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: q.b0$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static int m40538a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        /* JADX INFO: renamed from: b */
        public static void m40539b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        /* JADX INFO: renamed from: c */
        public static void m40540c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        /* JADX INFO: renamed from: d */
        public static boolean m40541d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: renamed from: q.b0$e */
    public static class e {
        /* JADX INFO: renamed from: a */
        public static Typeface m40542a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    public C10153b0(@NonNull TextView textView) {
        this.f38143a = textView;
        this.f38151i = new C10159d0(textView);
    }

    /* JADX INFO: renamed from: d */
    public static C10209z0 m40507d(Context context, C10178k c10178k, int i10) {
        ColorStateList colorStateListM40683f = c10178k.m40683f(context, i10);
        if (colorStateListM40683f == null) {
            return null;
        }
        C10209z0 c10209z0 = new C10209z0();
        c10209z0.f38476d = true;
        c10209z0.f38473a = colorStateListM40683f;
        return c10209z0;
    }

    /* JADX INFO: renamed from: A */
    public void m40508A(int i10, float f10) {
        if (C10172h1.f38243c || m40521l()) {
            return;
        }
        m40509B(i10, f10);
    }

    /* JADX INFO: renamed from: B */
    public final void m40509B(int i10, float f10) {
        this.f38151i.m40629t(i10, f10);
    }

    /* JADX INFO: renamed from: C */
    public final void m40510C(Context context, C10154b1 c10154b1) {
        String strM40560o;
        this.f38152j = c10154b1.m40556k(C6375j.f24556X2, this.f38152j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iM40556k = c10154b1.m40556k(C6375j.f24569a3, -1);
            this.f38153k = iM40556k;
            if (iM40556k != -1) {
                this.f38152j &= 2;
            }
        }
        if (!c10154b1.m40564s(C6375j.f24564Z2) && !c10154b1.m40564s(C6375j.f24574b3)) {
            if (c10154b1.m40564s(C6375j.f24552W2)) {
                this.f38155m = false;
                int iM40556k2 = c10154b1.m40556k(C6375j.f24552W2, 1);
                if (iM40556k2 == 1) {
                    this.f38154l = Typeface.SANS_SERIF;
                    return;
                } else if (iM40556k2 == 2) {
                    this.f38154l = Typeface.SERIF;
                    return;
                } else {
                    if (iM40556k2 != 3) {
                        return;
                    }
                    this.f38154l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f38154l = null;
        int i11 = c10154b1.m40564s(C6375j.f24574b3) ? C6375j.f24574b3 : C6375j.f24564Z2;
        int i12 = this.f38153k;
        int i13 = this.f38152j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM40555j = c10154b1.m40555j(i11, this.f38152j, new a(i12, i13, new WeakReference(this.f38143a)));
                if (typefaceM40555j != null) {
                    if (i10 < 28 || this.f38153k == -1) {
                        this.f38154l = typefaceM40555j;
                    } else {
                        this.f38154l = e.m40542a(Typeface.create(typefaceM40555j, 0), this.f38153k, (this.f38152j & 2) != 0);
                    }
                }
                this.f38155m = this.f38154l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f38154l != null || (strM40560o = c10154b1.m40560o(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f38153k == -1) {
            this.f38154l = Typeface.create(strM40560o, this.f38152j);
        } else {
            this.f38154l = e.m40542a(Typeface.create(strM40560o, 0), this.f38153k, (this.f38152j & 2) != 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m40511a(Drawable drawable, C10209z0 c10209z0) {
        if (drawable == null || c10209z0 == null) {
            return;
        }
        C10178k.m40680i(drawable, c10209z0, this.f38143a.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public void m40512b() {
        if (this.f38144b != null || this.f38145c != null || this.f38146d != null || this.f38147e != null) {
            Drawable[] compoundDrawables = this.f38143a.getCompoundDrawables();
            m40511a(compoundDrawables[0], this.f38144b);
            m40511a(compoundDrawables[1], this.f38145c);
            m40511a(compoundDrawables[2], this.f38146d);
            m40511a(compoundDrawables[3], this.f38147e);
        }
        if (this.f38148f == null && this.f38149g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f38143a.getCompoundDrawablesRelative();
        m40511a(compoundDrawablesRelative[0], this.f38148f);
        m40511a(compoundDrawablesRelative[2], this.f38149g);
    }

    /* JADX INFO: renamed from: c */
    public void m40513c() {
        this.f38151i.m40612a();
    }

    /* JADX INFO: renamed from: e */
    public int m40514e() {
        return this.f38151i.m40617f();
    }

    /* JADX INFO: renamed from: f */
    public int m40515f() {
        return this.f38151i.m40618g();
    }

    /* JADX INFO: renamed from: g */
    public int m40516g() {
        return this.f38151i.m40619h();
    }

    /* JADX INFO: renamed from: h */
    public int[] m40517h() {
        return this.f38151i.m40620i();
    }

    /* JADX INFO: renamed from: i */
    public int m40518i() {
        return this.f38151i.m40621j();
    }

    /* JADX INFO: renamed from: j */
    public ColorStateList m40519j() {
        C10209z0 c10209z0 = this.f38150h;
        if (c10209z0 != null) {
            return c10209z0.f38473a;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public PorterDuff.Mode m40520k() {
        C10209z0 c10209z0 = this.f38150h;
        if (c10209z0 != null) {
            return c10209z0.f38474b;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m40521l() {
        return this.f38151i.m40623n();
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: m */
    public void m40522m(AttributeSet attributeSet, int i10) {
        boolean zM40546a;
        boolean z10;
        String strM40560o;
        String strM40560o2;
        int iM48593b;
        float fM40551f;
        Context context = this.f38143a.getContext();
        C10178k c10178kM40677b = C10178k.m40677b();
        C10154b1 c10154b1M40545v = C10154b1.m40545v(context, attributeSet, C6375j.f24566a0, i10, 0);
        TextView textView = this.f38143a;
        C0400o0.m2279k0(textView, textView.getContext(), C6375j.f24566a0, attributeSet, c10154b1M40545v.m40563r(), i10, 0);
        int iM40559n = c10154b1M40545v.m40559n(C6375j.f24571b0, -1);
        if (c10154b1M40545v.m40564s(C6375j.f24586e0)) {
            this.f38144b = m40507d(context, c10178kM40677b, c10154b1M40545v.m40559n(C6375j.f24586e0, 0));
        }
        if (c10154b1M40545v.m40564s(C6375j.f24576c0)) {
            this.f38145c = m40507d(context, c10178kM40677b, c10154b1M40545v.m40559n(C6375j.f24576c0, 0));
        }
        if (c10154b1M40545v.m40564s(C6375j.f24591f0)) {
            this.f38146d = m40507d(context, c10178kM40677b, c10154b1M40545v.m40559n(C6375j.f24591f0, 0));
        }
        if (c10154b1M40545v.m40564s(C6375j.f24581d0)) {
            this.f38147e = m40507d(context, c10178kM40677b, c10154b1M40545v.m40559n(C6375j.f24581d0, 0));
        }
        if (c10154b1M40545v.m40564s(C6375j.f24596g0)) {
            this.f38148f = m40507d(context, c10178kM40677b, c10154b1M40545v.m40559n(C6375j.f24596g0, 0));
        }
        if (c10154b1M40545v.m40564s(C6375j.f24601h0)) {
            this.f38149g = m40507d(context, c10178kM40677b, c10154b1M40545v.m40559n(C6375j.f24601h0, 0));
        }
        c10154b1M40545v.m40566x();
        boolean z11 = this.f38143a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z12 = true;
        if (iM40559n != -1) {
            C10154b1 c10154b1M40543t = C10154b1.m40543t(context, iM40559n, C6375j.f24544U2);
            if (z11 || !c10154b1M40543t.m40564s(C6375j.f24584d3)) {
                zM40546a = false;
                z10 = false;
            } else {
                zM40546a = c10154b1M40543t.m40546a(C6375j.f24584d3, false);
                z10 = true;
            }
            m40510C(context, c10154b1M40543t);
            strM40560o = c10154b1M40543t.m40564s(C6375j.f24589e3) ? c10154b1M40543t.m40560o(C6375j.f24589e3) : null;
            strM40560o2 = c10154b1M40543t.m40564s(C6375j.f24579c3) ? c10154b1M40543t.m40560o(C6375j.f24579c3) : null;
            c10154b1M40543t.m40566x();
        } else {
            zM40546a = false;
            z10 = false;
            strM40560o = null;
            strM40560o2 = null;
        }
        C10154b1 c10154b1M40545v2 = C10154b1.m40545v(context, attributeSet, C6375j.f24544U2, i10, 0);
        if (z11 || !c10154b1M40545v2.m40564s(C6375j.f24584d3)) {
            z12 = z10;
        } else {
            zM40546a = c10154b1M40545v2.m40546a(C6375j.f24584d3, false);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (c10154b1M40545v2.m40564s(C6375j.f24589e3)) {
            strM40560o = c10154b1M40545v2.m40560o(C6375j.f24589e3);
        }
        if (c10154b1M40545v2.m40564s(C6375j.f24579c3)) {
            strM40560o2 = c10154b1M40545v2.m40560o(C6375j.f24579c3);
        }
        if (i11 >= 28 && c10154b1M40545v2.m40564s(C6375j.f24548V2) && c10154b1M40545v2.m40551f(C6375j.f24548V2, -1) == 0) {
            this.f38143a.setTextSize(0, 0.0f);
        }
        m40510C(context, c10154b1M40545v2);
        c10154b1M40545v2.m40566x();
        if (!z11 && z12) {
            m40528s(zM40546a);
        }
        Typeface typeface = this.f38154l;
        if (typeface != null) {
            if (this.f38153k == -1) {
                this.f38143a.setTypeface(typeface, this.f38152j);
            } else {
                this.f38143a.setTypeface(typeface);
            }
        }
        if (strM40560o2 != null) {
            d.m40541d(this.f38143a, strM40560o2);
        }
        if (strM40560o != null) {
            c.m40537b(this.f38143a, c.m40536a(strM40560o));
        }
        this.f38151i.m40624o(attributeSet, i10);
        if (C10172h1.f38243c && this.f38151i.m40621j() != 0) {
            int[] iArrM40620i = this.f38151i.m40620i();
            if (iArrM40620i.length > 0) {
                if (d.m40538a(this.f38143a) != -1.0f) {
                    d.m40539b(this.f38143a, this.f38151i.m40618g(), this.f38151i.m40617f(), this.f38151i.m40619h(), 0);
                } else {
                    d.m40540c(this.f38143a, iArrM40620i, 0);
                }
            }
        }
        C10154b1 c10154b1M40544u = C10154b1.m40544u(context, attributeSet, C6375j.f24606i0);
        int iM40559n2 = c10154b1M40544u.m40559n(C6375j.f24646q0, -1);
        Drawable drawableM40681c = iM40559n2 != -1 ? c10178kM40677b.m40681c(context, iM40559n2) : null;
        int iM40559n3 = c10154b1M40544u.m40559n(C6375j.f24671v0, -1);
        Drawable drawableM40681c2 = iM40559n3 != -1 ? c10178kM40677b.m40681c(context, iM40559n3) : null;
        int iM40559n4 = c10154b1M40544u.m40559n(C6375j.f24651r0, -1);
        Drawable drawableM40681c3 = iM40559n4 != -1 ? c10178kM40677b.m40681c(context, iM40559n4) : null;
        int iM40559n5 = c10154b1M40544u.m40559n(C6375j.f24636o0, -1);
        Drawable drawableM40681c4 = iM40559n5 != -1 ? c10178kM40677b.m40681c(context, iM40559n5) : null;
        int iM40559n6 = c10154b1M40544u.m40559n(C6375j.f24656s0, -1);
        Drawable drawableM40681c5 = iM40559n6 != -1 ? c10178kM40677b.m40681c(context, iM40559n6) : null;
        int iM40559n7 = c10154b1M40544u.m40559n(C6375j.f24641p0, -1);
        m40534y(drawableM40681c, drawableM40681c2, drawableM40681c3, drawableM40681c4, drawableM40681c5, iM40559n7 != -1 ? c10178kM40677b.m40681c(context, iM40559n7) : null);
        if (c10154b1M40544u.m40564s(C6375j.f24661t0)) {
            C3552i.m18841k(this.f38143a, c10154b1M40544u.m40548c(C6375j.f24661t0));
        }
        if (c10154b1M40544u.m40564s(C6375j.f24666u0)) {
            C3552i.m18842l(this.f38143a, C10181l0.m40708e(c10154b1M40544u.m40556k(C6375j.f24666u0, -1), null));
        }
        int iM40551f = c10154b1M40544u.m40551f(C6375j.f24681x0, -1);
        int iM40551f2 = c10154b1M40544u.m40551f(C6375j.f24686y0, -1);
        if (c10154b1M40544u.m40564s(C6375j.f24691z0)) {
            TypedValue typedValueM40565w = c10154b1M40544u.m40565w(C6375j.f24691z0);
            if (typedValueM40565w == null || typedValueM40565w.type != 5) {
                fM40551f = c10154b1M40544u.m40551f(C6375j.f24691z0, -1);
                iM48593b = -1;
            } else {
                iM48593b = C12780i.m48593b(typedValueM40565w.data);
                fM40551f = TypedValue.complexToFloat(typedValueM40565w.data);
            }
        } else {
            iM48593b = -1;
            fM40551f = -1.0f;
        }
        c10154b1M40544u.m40566x();
        if (iM40551f != -1) {
            C3552i.m18844n(this.f38143a, iM40551f);
        }
        if (iM40551f2 != -1) {
            C3552i.m18845o(this.f38143a, iM40551f2);
        }
        if (fM40551f != -1.0f) {
            if (iM48593b == -1) {
                C3552i.m18846p(this.f38143a, (int) fM40551f);
            } else {
                C3552i.m18847q(this.f38143a, iM48593b, fM40551f);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m40523n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f38155m) {
            this.f38154l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f38152j));
                } else {
                    textView.setTypeface(typeface, this.f38152j);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m40524o(boolean z10, int i10, int i11, int i12, int i13) {
        if (C10172h1.f38243c) {
            return;
        }
        m40513c();
    }

    /* JADX INFO: renamed from: p */
    public void m40525p() {
        m40512b();
    }

    /* JADX INFO: renamed from: q */
    public void m40526q(Context context, int i10) {
        String strM40560o;
        C10154b1 c10154b1M40543t = C10154b1.m40543t(context, i10, C6375j.f24544U2);
        if (c10154b1M40543t.m40564s(C6375j.f24584d3)) {
            m40528s(c10154b1M40543t.m40546a(C6375j.f24584d3, false));
        }
        if (c10154b1M40543t.m40564s(C6375j.f24548V2) && c10154b1M40543t.m40551f(C6375j.f24548V2, -1) == 0) {
            this.f38143a.setTextSize(0, 0.0f);
        }
        m40510C(context, c10154b1M40543t);
        if (c10154b1M40543t.m40564s(C6375j.f24579c3) && (strM40560o = c10154b1M40543t.m40560o(C6375j.f24579c3)) != null) {
            d.m40541d(this.f38143a, strM40560o);
        }
        c10154b1M40543t.m40566x();
        Typeface typeface = this.f38154l;
        if (typeface != null) {
            this.f38143a.setTypeface(typeface, this.f38152j);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m40527r(@NonNull TextView textView, InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        C0062a.m132e(editorInfo, textView.getText());
    }

    /* JADX INFO: renamed from: s */
    public void m40528s(boolean z10) {
        this.f38143a.setAllCaps(z10);
    }

    /* JADX INFO: renamed from: t */
    public void m40529t(int i10, int i11, int i12, int i13) {
        this.f38151i.m40625p(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: u */
    public void m40530u(@NonNull int[] iArr, int i10) {
        this.f38151i.m40626q(iArr, i10);
    }

    /* JADX INFO: renamed from: v */
    public void m40531v(int i10) {
        this.f38151i.m40627r(i10);
    }

    /* JADX INFO: renamed from: w */
    public void m40532w(ColorStateList colorStateList) {
        if (this.f38150h == null) {
            this.f38150h = new C10209z0();
        }
        C10209z0 c10209z0 = this.f38150h;
        c10209z0.f38473a = colorStateList;
        c10209z0.f38476d = colorStateList != null;
        m40535z();
    }

    /* JADX INFO: renamed from: x */
    public void m40533x(PorterDuff.Mode mode) {
        if (this.f38150h == null) {
            this.f38150h = new C10209z0();
        }
        C10209z0 c10209z0 = this.f38150h;
        c10209z0.f38474b = mode;
        c10209z0.f38475c = mode != null;
        m40535z();
    }

    /* JADX INFO: renamed from: y */
    public final void m40534y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f38143a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f38143a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f38143a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f38143a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f38143a.getCompoundDrawables();
        TextView textView2 = this.f38143a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX INFO: renamed from: z */
    public final void m40535z() {
        C10209z0 c10209z0 = this.f38150h;
        this.f38144b = c10209z0;
        this.f38145c = c10209z0;
        this.f38146d = c10209z0;
        this.f38147e = c10209z0;
        this.f38148f = c10209z0;
        this.f38149g = c10209z0;
    }
}
