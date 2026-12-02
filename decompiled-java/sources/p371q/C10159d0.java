package p371q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import p183i.C6375j;

/* JADX INFO: renamed from: q.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C10159d0 {

    /* JADX INFO: renamed from: l */
    public static final RectF f38204l = new RectF();

    /* JADX INFO: renamed from: m */
    @SuppressLint({"BanConcurrentHashMap"})
    public static ConcurrentHashMap<String, Method> f38205m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public int f38206a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f38207b = false;

    /* JADX INFO: renamed from: c */
    public float f38208c = -1.0f;

    /* JADX INFO: renamed from: d */
    public float f38209d = -1.0f;

    /* JADX INFO: renamed from: e */
    public float f38210e = -1.0f;

    /* JADX INFO: renamed from: f */
    public int[] f38211f = new int[0];

    /* JADX INFO: renamed from: g */
    public boolean f38212g = false;

    /* JADX INFO: renamed from: h */
    public TextPaint f38213h;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final TextView f38214i;

    /* JADX INFO: renamed from: j */
    public final Context f38215j;

    /* JADX INFO: renamed from: k */
    public final d f38216k;

    /* JADX INFO: renamed from: q.d0$a */
    public static final class a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public static StaticLayout m40636a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i10, int i11, @NonNull TextView textView, @NonNull TextPaint textPaint, @NonNull d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                dVar.mo40637a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: renamed from: q.d0$b */
    public static class b extends d {
        @Override // p371q.C10159d0.d
        /* JADX INFO: renamed from: a */
        public void mo40637a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) C10159d0.m40611m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: renamed from: q.d0$c */
    public static class c extends b {
        @Override // p371q.C10159d0.b, p371q.C10159d0.d
        /* JADX INFO: renamed from: a */
        public void mo40637a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // p371q.C10159d0.d
        /* JADX INFO: renamed from: b */
        public boolean mo40638b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: renamed from: q.d0$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public void mo40637a(StaticLayout.Builder builder, TextView textView) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo40638b(TextView textView) {
            return ((Boolean) C10159d0.m40611m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    public C10159d0(@NonNull TextView textView) {
        this.f38214i = textView;
        this.f38215j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f38216k = new c();
        } else {
            this.f38216k = new b();
        }
    }

    /* JADX INFO: renamed from: k */
    public static Method m40610k(@NonNull String str) {
        try {
            Method declaredMethod = f38205m.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            f38205m.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* JADX INFO: renamed from: m */
    public static <T> T m40611m(@NonNull Object obj, @NonNull String str, @NonNull T t8) {
        try {
            return (T) m40610k(str).invoke(obj, null);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return t8;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40612a() {
        if (m40623n()) {
            if (this.f38207b) {
                if (this.f38214i.getMeasuredHeight() <= 0 || this.f38214i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f38216k.mo40638b(this.f38214i) ? 1048576 : (this.f38214i.getMeasuredWidth() - this.f38214i.getTotalPaddingLeft()) - this.f38214i.getTotalPaddingRight();
                int height = (this.f38214i.getHeight() - this.f38214i.getCompoundPaddingBottom()) - this.f38214i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f38204l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM40616e = m40616e(rectF);
                        if (fM40616e != this.f38214i.getTextSize()) {
                            m40629t(0, fM40616e);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.f38207b = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int[] m40613b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    public final void m40614c() {
        this.f38206a = 0;
        this.f38209d = -1.0f;
        this.f38210e = -1.0f;
        this.f38208c = -1.0f;
        this.f38211f = new int[0];
        this.f38207b = false;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public StaticLayout m40615d(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i10, int i11) {
        return a.m40636a(charSequence, alignment, i10, i11, this.f38214i, this.f38213h, this.f38216k);
    }

    /* JADX INFO: renamed from: e */
    public final int m40616e(RectF rectF) {
        int length = this.f38211f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (i10 <= i11) {
            int i13 = (i10 + i11) / 2;
            if (m40633x(this.f38211f[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
        return this.f38211f[i12];
    }

    /* JADX INFO: renamed from: f */
    public int m40617f() {
        return Math.round(this.f38210e);
    }

    /* JADX INFO: renamed from: g */
    public int m40618g() {
        return Math.round(this.f38209d);
    }

    /* JADX INFO: renamed from: h */
    public int m40619h() {
        return Math.round(this.f38208c);
    }

    /* JADX INFO: renamed from: i */
    public int[] m40620i() {
        return this.f38211f;
    }

    /* JADX INFO: renamed from: j */
    public int m40621j() {
        return this.f38206a;
    }

    /* JADX INFO: renamed from: l */
    public void m40622l(int i10) {
        TextPaint textPaint = this.f38213h;
        if (textPaint == null) {
            this.f38213h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f38213h.set(this.f38214i.getPaint());
        this.f38213h.setTextSize(i10);
    }

    /* JADX INFO: renamed from: n */
    public boolean m40623n() {
        return m40634y() && this.f38206a != 0;
    }

    /* JADX INFO: renamed from: o */
    public void m40624o(AttributeSet attributeSet, int i10) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f38215j.obtainStyledAttributes(attributeSet, C6375j.f24606i0, i10, 0);
        TextView textView = this.f38214i;
        C0400o0.m2279k0(textView, textView.getContext(), C6375j.f24606i0, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        if (typedArrayObtainStyledAttributes.hasValue(C6375j.f24631n0)) {
            this.f38206a = typedArrayObtainStyledAttributes.getInt(C6375j.f24631n0, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(C6375j.f24626m0) ? typedArrayObtainStyledAttributes.getDimension(C6375j.f24626m0, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(C6375j.f24616k0) ? typedArrayObtainStyledAttributes.getDimension(C6375j.f24616k0, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(C6375j.f24611j0) ? typedArrayObtainStyledAttributes.getDimension(C6375j.f24611j0, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(C6375j.f24621l0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24621l0, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m40631v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!m40634y()) {
            this.f38206a = 0;
            return;
        }
        if (this.f38206a == 1) {
            if (!this.f38212g) {
                DisplayMetrics displayMetrics = this.f38215j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m40635z(dimension2, dimension3, dimension);
            }
            m40630u();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m40625p(int i10, int i11, int i12, int i13) {
        if (m40634y()) {
            DisplayMetrics displayMetrics = this.f38215j.getResources().getDisplayMetrics();
            m40635z(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (m40630u()) {
                m40612a();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m40626q(@NonNull int[] iArr, int i10) {
        if (m40634y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f38215j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.f38211f = m40613b(iArrCopyOf);
                if (!m40632w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f38212g = false;
            }
            if (m40630u()) {
                m40612a();
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public void m40627r(int i10) {
        if (m40634y()) {
            if (i10 == 0) {
                m40614c();
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i10);
            }
            DisplayMetrics displayMetrics = this.f38215j.getResources().getDisplayMetrics();
            m40635z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m40630u()) {
                m40612a();
            }
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* JADX INFO: renamed from: s */
    public final void m40628s(float f10) {
        if (f10 != this.f38214i.getPaint().getTextSize()) {
            this.f38214i.getPaint().setTextSize(f10);
            boolean zIsInLayout = this.f38214i.isInLayout();
            if (this.f38214i.getLayout() != null) {
                this.f38207b = false;
                try {
                    Method methodM40610k = m40610k("nullLayouts");
                    if (methodM40610k != null) {
                        methodM40610k.invoke(this.f38214i, null);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (zIsInLayout) {
                    this.f38214i.forceLayout();
                } else {
                    this.f38214i.requestLayout();
                }
                this.f38214i.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m40629t(int i10, float f10) {
        Context context = this.f38215j;
        m40628s(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    /* JADX INFO: renamed from: u */
    public final boolean m40630u() {
        if (m40634y() && this.f38206a == 1) {
            if (!this.f38212g || this.f38211f.length == 0) {
                int iFloor = ((int) Math.floor((this.f38210e - this.f38209d) / this.f38208c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round(this.f38209d + (i10 * this.f38208c));
                }
                this.f38211f = m40613b(iArr);
            }
            this.f38207b = true;
        } else {
            this.f38207b = false;
        }
        return this.f38207b;
    }

    /* JADX INFO: renamed from: v */
    public final void m40631v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f38211f = m40613b(iArr);
            m40632w();
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m40632w() {
        int[] iArr = this.f38211f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f38212g = z10;
        if (z10) {
            this.f38206a = 1;
            this.f38209d = iArr[0];
            this.f38210e = iArr[length - 1];
            this.f38208c = -1.0f;
        }
        return z10;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m40633x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f38214i.getText();
        TransformationMethod transformationMethod = this.f38214i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f38214i)) != null) {
            text = transformation;
        }
        int maxLines = this.f38214i.getMaxLines();
        m40622l(i10);
        StaticLayout staticLayoutM40615d = m40615d(text, (Layout.Alignment) m40611m(this.f38214i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutM40615d.getLineCount() <= maxLines && staticLayoutM40615d.getLineEnd(staticLayoutM40615d.getLineCount() - 1) == text.length())) && ((float) staticLayoutM40615d.getHeight()) <= rectF.bottom;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m40634y() {
        return !(this.f38214i instanceof C10180l);
    }

    /* JADX INFO: renamed from: z */
    public final void m40635z(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f38206a = 1;
        this.f38209d = f10;
        this.f38210e = f11;
        this.f38208c = f12;
        this.f38212g = false;
    }
}
