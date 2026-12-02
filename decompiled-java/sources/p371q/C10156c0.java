package p371q;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0351k;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p065d3.C3552i;
import p065d3.InterfaceC3545b;
import p232k.C6936a;
import p520w2.C12412e;

/* JADX INFO: renamed from: q.c0 */
/* JADX INFO: loaded from: classes.dex */
public class C10156c0 extends TextView implements InterfaceC3545b {

    /* JADX INFO: renamed from: a */
    public final C10161e f38189a;

    /* JADX INFO: renamed from: b */
    public final C10153b0 f38190b;

    /* JADX INFO: renamed from: c */
    public final C10150a0 f38191c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public C10184n f38192d;

    /* JADX INFO: renamed from: e */
    public boolean f38193e;

    /* JADX INFO: renamed from: f */
    public a f38194f;

    /* JADX INFO: renamed from: g */
    public Future<C12412e> f38195g;

    /* JADX INFO: renamed from: q.c0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo40600a(int[] iArr, int i10);

        /* JADX INFO: renamed from: b */
        void mo40601b(int i10);

        /* JADX INFO: renamed from: c */
        void mo40602c(int i10, float f10);

        /* JADX INFO: renamed from: d */
        int[] mo40603d();

        /* JADX INFO: renamed from: e */
        TextClassifier mo40604e();

        /* JADX INFO: renamed from: f */
        int mo40605f();

        /* JADX INFO: renamed from: g */
        void mo40606g(TextClassifier textClassifier);

        int getAutoSizeMinTextSize();

        int getAutoSizeStepGranularity();

        int getAutoSizeTextType();

        /* JADX INFO: renamed from: h */
        void mo40607h(int i10);

        /* JADX INFO: renamed from: i */
        void mo40608i(int i10);

        void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13);
    }

    /* JADX INFO: renamed from: q.c0$b */
    public class b implements a {
        public b() {
        }

        @Override // p371q.C10156c0.a
        /* JADX INFO: renamed from: a */
        public void mo40600a(int[] iArr, int i10) {
            C10156c0.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        @Override // p371q.C10156c0.a
        /* JADX INFO: renamed from: b */
        public void mo40601b(int i10) {
        }

        @Override // p371q.C10156c0.a
        /* JADX INFO: renamed from: c */
        public void mo40602c(int i10, float f10) {
        }

        @Override // p371q.C10156c0.a
        /* JADX INFO: renamed from: d */
        public int[] mo40603d() {
            return C10156c0.super.getAutoSizeTextAvailableSizes();
        }

        @Override // p371q.C10156c0.a
        /* JADX INFO: renamed from: e */
        public TextClassifier mo40604e() {
            return C10156c0.super.getTextClassifier();
        }

        @Override // p371q.C10156c0.a
        /* JADX INFO: renamed from: f */
        public int mo40605f() {
            return C10156c0.super.getAutoSizeMaxTextSize();
        }

        @Override // p371q.C10156c0.a
        /* JADX INFO: renamed from: g */
        public void mo40606g(TextClassifier textClassifier) {
            C10156c0.super.setTextClassifier(textClassifier);
        }

        @Override // p371q.C10156c0.a
        public int getAutoSizeMinTextSize() {
            return C10156c0.super.getAutoSizeMinTextSize();
        }

        @Override // p371q.C10156c0.a
        public int getAutoSizeStepGranularity() {
            return C10156c0.super.getAutoSizeStepGranularity();
        }

        @Override // p371q.C10156c0.a
        public int getAutoSizeTextType() {
            return C10156c0.super.getAutoSizeTextType();
        }

        @Override // p371q.C10156c0.a
        /* JADX INFO: renamed from: h */
        public void mo40607h(int i10) {
        }

        @Override // p371q.C10156c0.a
        /* JADX INFO: renamed from: i */
        public void mo40608i(int i10) {
            C10156c0.super.setAutoSizeTextTypeWithDefaults(i10);
        }

        @Override // p371q.C10156c0.a
        public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
            C10156c0.super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: q.c0$c */
    public class c extends b {
        public c() {
            super();
        }

        @Override // p371q.C10156c0.b, p371q.C10156c0.a
        /* JADX INFO: renamed from: b */
        public void mo40601b(int i10) {
            C10156c0.super.setLastBaselineToBottomHeight(i10);
        }

        @Override // p371q.C10156c0.b, p371q.C10156c0.a
        /* JADX INFO: renamed from: h */
        public void mo40607h(int i10) {
            C10156c0.super.setFirstBaselineToTopHeight(i10);
        }
    }

    /* JADX INFO: renamed from: q.c0$d */
    public class d extends c {
        public d() {
            super();
        }

        @Override // p371q.C10156c0.b, p371q.C10156c0.a
        /* JADX INFO: renamed from: c */
        public void mo40602c(int i10, float f10) {
            C10156c0.super.setLineHeight(i10, f10);
        }
    }

    public C10156c0(@NonNull Context context) {
        this(context, null);
    }

    @NonNull
    private C10184n getEmojiTextViewHelper() {
        if (this.f38192d == null) {
            this.f38192d = new C10184n(this);
        }
        return this.f38192d;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10161e c10161e = this.f38189a;
        if (c10161e != null) {
            c10161e.m40640b();
        }
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40512b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (C10172h1.f38243c) {
            return getSuperCaller().mo40605f();
        }
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            return c10153b0.m40514e();
        }
        return -1;
    }

    @Override // android.widget.TextView, p065d3.InterfaceC3545b
    public int getAutoSizeMinTextSize() {
        if (C10172h1.f38243c) {
            return getSuperCaller().getAutoSizeMinTextSize();
        }
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            return c10153b0.m40515f();
        }
        return -1;
    }

    @Override // android.widget.TextView, p065d3.InterfaceC3545b
    public int getAutoSizeStepGranularity() {
        if (C10172h1.f38243c) {
            return getSuperCaller().getAutoSizeStepGranularity();
        }
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            return c10153b0.m40516g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (C10172h1.f38243c) {
            return getSuperCaller().mo40603d();
        }
        C10153b0 c10153b0 = this.f38190b;
        return c10153b0 != null ? c10153b0.m40517h() : new int[0];
    }

    @Override // android.widget.TextView, p065d3.InterfaceC3545b
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (C10172h1.f38243c) {
            return getSuperCaller().getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            return c10153b0.m40518i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C3552i.m18851u(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return C3552i.m18835e(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return C3552i.m18836f(this);
    }

    public a getSuperCaller() {
        if (this.f38194f == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f38194f = new d();
            } else if (i10 >= 28) {
                this.f38194f = new c();
            } else {
                this.f38194f = new b();
            }
        }
        return this.f38194f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10161e c10161e = this.f38189a;
        if (c10161e != null) {
            return c10161e.m40641c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10161e c10161e = this.f38189a;
        if (c10161e != null) {
            return c10161e.m40642d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f38190b.m40519j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f38190b.m40520k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m40599r();
        return super.getText();
    }

    @Override // android.widget.TextView
    @NonNull
    public TextClassifier getTextClassifier() {
        C10150a0 c10150a0;
        return (Build.VERSION.SDK_INT >= 28 || (c10150a0 = this.f38191c) == null) ? getSuperCaller().mo40604e() : c10150a0.m40503a();
    }

    @NonNull
    public C12412e.a getTextMetricsParamsCompat() {
        return C3552i.m18839i(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f38190b.m40527r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return C10186o.m40746a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40524o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        m40599r();
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 == null || C10172h1.f38243c || !c10153b0.m40521l()) {
            return;
        }
        this.f38190b.m40513c();
    }

    /* JADX INFO: renamed from: r */
    public final void m40599r() {
        Future<C12412e> future = this.f38195g;
        if (future != null) {
            try {
                this.f38195g = null;
                C3552i.m18848r(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m40742d(z10);
    }

    @Override // android.widget.TextView, p065d3.InterfaceC3545b
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (C10172h1.f38243c) {
            getSuperCaller().setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40529t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] iArr, int i10) {
        if (C10172h1.f38243c) {
            getSuperCaller().mo40600a(iArr, i10);
            return;
        }
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40530u(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (C10172h1.f38243c) {
            getSuperCaller().mo40608i(i10);
            return;
        }
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40531v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10161e c10161e = this.f38189a;
        if (c10161e != null) {
            c10161e.m40644f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C10161e c10161e = this.f38189a;
        if (c10161e != null) {
            c10161e.m40645g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C3552i.m18852v(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m40743e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m40739a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo40607h(i10);
        } else {
            C3552i.m18844n(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo40601b(i10);
        } else {
            C3552i.m18845o(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        C3552i.m18846p(this, i10);
    }

    public void setPrecomputedText(@NonNull C12412e c12412e) {
        C3552i.m18848r(this, c12412e);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10161e c10161e = this.f38189a;
        if (c10161e != null) {
            c10161e.m40647i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10161e c10161e = this.f38189a;
        if (c10161e != null) {
            c10161e.m40648j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f38190b.m40532w(colorStateList);
        this.f38190b.m40512b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f38190b.m40533x(mode);
        this.f38190b.m40512b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40526q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C10150a0 c10150a0;
        if (Build.VERSION.SDK_INT >= 28 || (c10150a0 = this.f38191c) == null) {
            getSuperCaller().mo40606g(textClassifier);
        } else {
            c10150a0.m40504b(textClassifier);
        }
    }

    public void setTextFuture(Future<C12412e> future) {
        this.f38195g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@NonNull C12412e.a aVar) {
        C3552i.m18850t(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (C10172h1.f38243c) {
            super.setTextSize(i10, f10);
            return;
        }
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40508A(i10, f10);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i10) {
        if (this.f38193e) {
            return;
        }
        Typeface typefaceM1981a = (typeface == null || i10 <= 0) ? null : C0351k.m1981a(getContext(), typeface, i10);
        this.f38193e = true;
        if (typefaceM1981a != null) {
            typeface = typefaceM1981a;
        }
        try {
            super.setTypeface(typeface, i10);
        } finally {
            this.f38193e = false;
        }
    }

    public C10156c0(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10, float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().mo40602c(i10, f10);
        } else {
            C3552i.m18847q(this, i10, f10);
        }
    }

    public C10156c0(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(C10207y0.m40890b(context), attributeSet, i10);
        this.f38193e = false;
        this.f38194f = null;
        C10203w0.m40878a(this, getContext());
        C10161e c10161e = new C10161e(this);
        this.f38189a = c10161e;
        c10161e.m40643e(attributeSet, i10);
        C10153b0 c10153b0 = new C10153b0(this);
        this.f38190b = c10153b0;
        c10153b0.m40522m(attributeSet, i10);
        c10153b0.m40512b();
        this.f38191c = new C10150a0(this);
        getEmojiTextViewHelper().m40741c(attributeSet, i10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? C6936a.m29095b(context, i10) : null, i11 != 0 ? C6936a.m29095b(context, i11) : null, i12 != 0 ? C6936a.m29095b(context, i12) : null, i13 != 0 ? C6936a.m29095b(context, i13) : null);
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? C6936a.m29095b(context, i10) : null, i11 != 0 ? C6936a.m29095b(context, i11) : null, i12 != 0 ? C6936a.m29095b(context, i12) : null, i13 != 0 ? C6936a.m29095b(context, i13) : null);
        C10153b0 c10153b0 = this.f38190b;
        if (c10153b0 != null) {
            c10153b0.m40525p();
        }
    }
}
