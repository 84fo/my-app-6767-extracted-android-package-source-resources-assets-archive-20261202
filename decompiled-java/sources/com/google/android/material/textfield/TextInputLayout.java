package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0359a;
import androidx.core.view.C0397n;
import androidx.core.view.C0400o0;
import bd.C1186a;
import bd.C1188c;
import bd.C1200o;
import bd.C1203r;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.mlkit.vision.barcode.common.Barcode;
import id.C6502g;
import id.C6506k;
import java.util.Iterator;
import java.util.LinkedHashSet;
import md.C8026h;
import md.C8035q;
import md.C8038t;
import md.C8042x;
import p065d3.C3552i;
import p074dd.C3707h;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6834c;
import p217jc.C6835d;
import p217jc.C6837f;
import p217jc.C6840i;
import p217jc.C6841j;
import p217jc.C6842k;
import p232k.C6936a;
import p245kc.C7098a;
import p261l2.C7418b;
import p333od.C9636a;
import p358p5.C9917e;
import p358p5.C9949y;
import p371q.C10154b1;
import p371q.C10156c0;
import p371q.C10178k;
import p371q.C10181l0;
import p374q2.C10220a;
import p407r3.AbstractC10584a;
import p520w2.C12408a;
import p580y2.C13038p;
import vc.C12025a;

/* JADX INFO: loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: C0 */
    public static final int f10624C0 = C6841j.f26534j;

    /* JADX INFO: renamed from: D0 */
    public static final int[][] f10625D0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* JADX INFO: renamed from: A */
    public ColorStateList f10626A;

    /* JADX INFO: renamed from: A0 */
    public boolean f10627A0;

    /* JADX INFO: renamed from: B */
    public ColorStateList f10628B;

    /* JADX INFO: renamed from: B0 */
    public boolean f10629B0;

    /* JADX INFO: renamed from: C */
    public boolean f10630C;

    /* JADX INFO: renamed from: D */
    public CharSequence f10631D;

    /* JADX INFO: renamed from: E */
    public boolean f10632E;

    /* JADX INFO: renamed from: F */
    public C6502g f10633F;

    /* JADX INFO: renamed from: G */
    public C6502g f10634G;

    /* JADX INFO: renamed from: H */
    public StateListDrawable f10635H;

    /* JADX INFO: renamed from: I */
    public boolean f10636I;

    /* JADX INFO: renamed from: J */
    public C6502g f10637J;

    /* JADX INFO: renamed from: K */
    public C6502g f10638K;

    /* JADX INFO: renamed from: L */
    @NonNull
    public C6506k f10639L;

    /* JADX INFO: renamed from: M */
    public boolean f10640M;

    /* JADX INFO: renamed from: N */
    public final int f10641N;

    /* JADX INFO: renamed from: O */
    public int f10642O;

    /* JADX INFO: renamed from: P */
    public int f10643P;

    /* JADX INFO: renamed from: Q */
    public int f10644Q;

    /* JADX INFO: renamed from: R */
    public int f10645R;

    /* JADX INFO: renamed from: S */
    public int f10646S;

    /* JADX INFO: renamed from: T */
    public int f10647T;

    /* JADX INFO: renamed from: U */
    public int f10648U;

    /* JADX INFO: renamed from: V */
    public final Rect f10649V;

    /* JADX INFO: renamed from: W */
    public final Rect f10650W;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f10651a;

    /* JADX INFO: renamed from: a0 */
    public final RectF f10652a0;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C8042x f10653b;

    /* JADX INFO: renamed from: b0 */
    public Typeface f10654b0;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C2730a f10655c;

    /* JADX INFO: renamed from: c0 */
    public Drawable f10656c0;

    /* JADX INFO: renamed from: d */
    public EditText f10657d;

    /* JADX INFO: renamed from: d0 */
    public int f10658d0;

    /* JADX INFO: renamed from: e */
    public CharSequence f10659e;

    /* JADX INFO: renamed from: e0 */
    public final LinkedHashSet<InterfaceC2727f> f10660e0;

    /* JADX INFO: renamed from: f */
    public int f10661f;

    /* JADX INFO: renamed from: f0 */
    public Drawable f10662f0;

    /* JADX INFO: renamed from: g */
    public int f10663g;

    /* JADX INFO: renamed from: g0 */
    public int f10664g0;

    /* JADX INFO: renamed from: h */
    public int f10665h;

    /* JADX INFO: renamed from: h0 */
    public Drawable f10666h0;

    /* JADX INFO: renamed from: i */
    public int f10667i;

    /* JADX INFO: renamed from: i0 */
    public ColorStateList f10668i0;

    /* JADX INFO: renamed from: j */
    public final C8038t f10669j;

    /* JADX INFO: renamed from: j0 */
    public ColorStateList f10670j0;

    /* JADX INFO: renamed from: k */
    public boolean f10671k;

    /* JADX INFO: renamed from: k0 */
    public int f10672k0;

    /* JADX INFO: renamed from: l */
    public int f10673l;

    /* JADX INFO: renamed from: l0 */
    public int f10674l0;

    /* JADX INFO: renamed from: m */
    public boolean f10675m;

    /* JADX INFO: renamed from: m0 */
    public int f10676m0;

    /* JADX INFO: renamed from: n */
    @NonNull
    public InterfaceC2726e f10677n;

    /* JADX INFO: renamed from: n0 */
    public ColorStateList f10678n0;

    /* JADX INFO: renamed from: o */
    public TextView f10679o;

    /* JADX INFO: renamed from: o0 */
    public int f10680o0;

    /* JADX INFO: renamed from: p */
    public int f10681p;

    /* JADX INFO: renamed from: p0 */
    public int f10682p0;

    /* JADX INFO: renamed from: q */
    public int f10683q;

    /* JADX INFO: renamed from: q0 */
    public int f10684q0;

    /* JADX INFO: renamed from: r */
    public CharSequence f10685r;

    /* JADX INFO: renamed from: r0 */
    public int f10686r0;

    /* JADX INFO: renamed from: s */
    public boolean f10687s;

    /* JADX INFO: renamed from: s0 */
    public int f10688s0;

    /* JADX INFO: renamed from: t */
    public TextView f10689t;

    /* JADX INFO: renamed from: t0 */
    public int f10690t0;

    /* JADX INFO: renamed from: u */
    public ColorStateList f10691u;

    /* JADX INFO: renamed from: u0 */
    public boolean f10692u0;

    /* JADX INFO: renamed from: v */
    public int f10693v;

    /* JADX INFO: renamed from: v0 */
    public final C1186a f10694v0;

    /* JADX INFO: renamed from: w */
    public C9917e f10695w;

    /* JADX INFO: renamed from: w0 */
    public boolean f10696w0;

    /* JADX INFO: renamed from: x */
    public C9917e f10697x;

    /* JADX INFO: renamed from: x0 */
    public boolean f10698x0;

    /* JADX INFO: renamed from: y */
    public ColorStateList f10699y;

    /* JADX INFO: renamed from: y0 */
    public ValueAnimator f10700y0;

    /* JADX INFO: renamed from: z */
    public ColorStateList f10701z;

    /* JADX INFO: renamed from: z0 */
    public boolean f10702z0;

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$a */
    public class C2722a implements TextWatcher {

        /* JADX INFO: renamed from: a */
        public int f10703a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EditText f10704b;

        public C2722a(EditText editText) {
            this.f10704b = editText;
            this.f10703a = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NonNull Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.m13525u0(!textInputLayout.f10627A0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f10671k) {
                textInputLayout2.m13506k0(editable);
            }
            if (TextInputLayout.this.f10687s) {
                TextInputLayout.this.m13533y0(editable);
            }
            int lineCount = this.f10704b.getLineCount();
            int i10 = this.f10703a;
            if (lineCount != i10) {
                if (lineCount < i10) {
                    int iM2221A = C0400o0.m2221A(this.f10704b);
                    int i11 = TextInputLayout.this.f10690t0;
                    if (iM2221A != i11) {
                        this.f10704b.setMinimumHeight(i11);
                    }
                }
                this.f10703a = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$b */
    public class RunnableC2723b implements Runnable {
        public RunnableC2723b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f10655c.m13582h();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$c */
    public class C2724c implements ValueAnimator.AnimatorUpdateListener {
        public C2724c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TextInputLayout.this.f10694v0.m6502c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$d */
    public static class C2725d extends C0359a {

        /* JADX INFO: renamed from: d */
        public final TextInputLayout f10708d;

        public C2725d(@NonNull TextInputLayout textInputLayout) {
            this.f10708d = textInputLayout;
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(@NonNull View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            EditText editText = this.f10708d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f10708d.getHint();
            CharSequence error = this.f10708d.getError();
            CharSequence placeholderText = this.f10708d.getPlaceholderText();
            int counterMaxLength = this.f10708d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f10708d.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zM13483P = this.f10708d.m13483P();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z10 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : BuildConfig.FLAVOR;
            this.f10708d.f10653b.m32767A(c13038p);
            if (!zIsEmpty) {
                c13038p.m49736K0(text);
            } else if (!TextUtils.isEmpty(string)) {
                c13038p.m49736K0(string);
                if (!zM13483P && placeholderText != null) {
                    c13038p.m49736K0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                c13038p.m49736K0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                c13038p.m49796x0(string);
                c13038p.m49730H0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c13038p.m49800z0(counterMaxLength);
            if (z10) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                c13038p.m49787s0(error);
            }
            View viewM32757t = this.f10708d.f10669j.m32757t();
            if (viewM32757t != null) {
                c13038p.m49798y0(viewM32757t);
            }
            this.f10708d.f10655c.m13592m().mo32703o(view, c13038p);
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: h */
        public void mo2042h(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.mo2042h(view, accessibilityEvent);
            this.f10708d.f10655c.m13592m().mo32704p(view, accessibilityEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$e */
    public interface InterfaceC2726e {
        /* JADX INFO: renamed from: a */
        int mo13536a(Editable editable);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$f */
    public interface InterfaceC2727f {
        /* JADX INFO: renamed from: a */
        void mo13537a(@NonNull TextInputLayout textInputLayout);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$g */
    public interface InterfaceC2728g {
        /* JADX INFO: renamed from: a */
        void m13538a(@NonNull TextInputLayout textInputLayout, int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$h */
    public static class C2729h extends AbstractC10584a {
        public static final Parcelable.Creator<C2729h> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public CharSequence f10709c;

        /* JADX INFO: renamed from: d */
        public boolean f10710d;

        /* JADX INFO: renamed from: com.google.android.material.textfield.TextInputLayout$h$a */
        public class a implements Parcelable.ClassLoaderCreator<C2729h> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C2729h createFromParcel(@NonNull Parcel parcel) {
                return new C2729h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C2729h createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new C2729h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C2729h[] newArray(int i10) {
                return new C2729h[i10];
            }
        }

        public C2729h(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f10709c) + "}";
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f10709c, parcel, i10);
            parcel.writeInt(this.f10710d ? 1 : 0);
        }

        public C2729h(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f10709c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f10710d = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26314g0);
    }

    /* JADX INFO: renamed from: H */
    public static Drawable m13457H(C6502g c6502g, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{C12025a.m46594j(i11, i10, 0.1f), i10}), c6502g, c6502g);
    }

    /* JADX INFO: renamed from: K */
    public static Drawable m13458K(Context context, C6502g c6502g, int i10, int[][] iArr) {
        int iM46587c = C12025a.m46587c(context, C6833b.f26324o, "TextInputLayout");
        C6502g c6502g2 = new C6502g(c6502g.m27673E());
        int iM46594j = C12025a.m46594j(i10, iM46587c, 0.1f);
        c6502g2.m27694a0(new ColorStateList(iArr, new int[]{iM46594j, 0}));
        c6502g2.setTint(iM46587c);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM46594j, iM46587c});
        C6502g c6502g3 = new C6502g(c6502g.m27673E());
        c6502g3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, c6502g2, c6502g3), c6502g});
    }

    /* JADX INFO: renamed from: X */
    public static void m13459X(@NonNull ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                m13459X((ViewGroup) childAt, z10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m13461b(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f10657d;
        if (!(editText instanceof AutoCompleteTextView) || C8035q.m32706a(editText)) {
            return this.f10633F;
        }
        int iM46588d = C12025a.m46588d(this.f10657d, C6833b.f26315h);
        int i10 = this.f10642O;
        if (i10 == 2) {
            return m13458K(getContext(), this.f10633F, iM46588d, f10625D0);
        }
        if (i10 == 1) {
            return m13457H(this.f10633F, this.f10648U, iM46588d, f10625D0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f10635H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f10635H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f10635H.addState(new int[0], m13476G(false));
        }
        return this.f10635H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f10634G == null) {
            this.f10634G = m13476G(true);
        }
        return this.f10634G;
    }

    /* JADX INFO: renamed from: l0 */
    public static void m13468l0(@NonNull Context context, @NonNull TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? C6840i.f26500c : C6840i.f26499b, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private void setEditText(EditText editText) {
        if (this.f10657d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f10657d = editText;
        int i10 = this.f10661f;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.f10665h);
        }
        int i11 = this.f10663g;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.f10667i);
        }
        this.f10636I = false;
        m13488U();
        setTextInputAccessibilityDelegate(new C2725d(this));
        this.f10694v0.m6514i0(this.f10657d.getTypeface());
        this.f10694v0.m6498a0(this.f10657d.getTextSize());
        int i12 = Build.VERSION.SDK_INT;
        this.f10694v0.m6495X(this.f10657d.getLetterSpacing());
        int gravity = this.f10657d.getGravity();
        this.f10694v0.m6490S((gravity & (-113)) | 48);
        this.f10694v0.m6497Z(gravity);
        this.f10690t0 = C0400o0.m2221A(editText);
        this.f10657d.addTextChangedListener(new C2722a(editText));
        if (this.f10668i0 == null) {
            this.f10668i0 = this.f10657d.getHintTextColors();
        }
        if (this.f10630C) {
            if (TextUtils.isEmpty(this.f10631D)) {
                CharSequence hint = this.f10657d.getHint();
                this.f10659e = hint;
                setHint(hint);
                this.f10657d.setHint((CharSequence) null);
            }
            this.f10632E = true;
        }
        if (i12 >= 29) {
            m13511n0();
        }
        if (this.f10679o != null) {
            m13506k0(this.f10657d.getText());
        }
        m13515p0();
        this.f10669j.m32743f();
        this.f10653b.bringToFront();
        this.f10655c.bringToFront();
        m13472C();
        this.f10655c.m13615x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m13527v0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f10631D)) {
            return;
        }
        this.f10631D = charSequence;
        this.f10694v0.m6510g0(charSequence);
        if (this.f10692u0) {
            return;
        }
        m13489V();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f10687s == z10) {
            return;
        }
        if (z10) {
            m13503j();
        } else {
            m13492Z();
            this.f10689t = null;
        }
        this.f10687s = z10;
    }

    /* JADX INFO: renamed from: A */
    public final C9917e m13469A() {
        C9917e c9917e = new C9917e();
        c9917e.mo39600x0(C3707h.m19257f(getContext(), C6833b.f26285K, 87));
        c9917e.mo39603z0(C3707h.m19258g(getContext(), C6833b.f26291Q, C7098a.f27837a));
        return c9917e;
    }

    /* JADX INFO: renamed from: A0 */
    public void m13470A0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f10633F == null || this.f10642O == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.f10657d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f10657d) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.f10647T = this.f10688s0;
        } else if (m13496d0()) {
            if (this.f10678n0 != null) {
                m13535z0(z11, z10);
            } else {
                this.f10647T = getErrorCurrentTextColors();
            }
        } else if (!this.f10675m || (textView = this.f10679o) == null) {
            if (z11) {
                this.f10647T = this.f10676m0;
            } else if (z10) {
                this.f10647T = this.f10674l0;
            } else {
                this.f10647T = this.f10672k0;
            }
        } else if (this.f10678n0 != null) {
            m13535z0(z11, z10);
        } else {
            this.f10647T = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            m13511n0();
        }
        this.f10655c.m13556I();
        m13491Y();
        if (this.f10642O == 2) {
            int i10 = this.f10644Q;
            if (z11 && isEnabled()) {
                this.f10644Q = this.f10646S;
            } else {
                this.f10644Q = this.f10645R;
            }
            if (this.f10644Q != i10) {
                m13490W();
            }
        }
        if (this.f10642O == 1) {
            if (!isEnabled()) {
                this.f10648U = this.f10682p0;
            } else if (z10 && !z11) {
                this.f10648U = this.f10686r0;
            } else if (z11) {
                this.f10648U = this.f10684q0;
            } else {
                this.f10648U = this.f10680o0;
            }
        }
        m13508m();
    }

    /* JADX INFO: renamed from: B */
    public final boolean m13471B() {
        return this.f10630C && !TextUtils.isEmpty(this.f10631D) && (this.f10633F instanceof C8026h);
    }

    /* JADX INFO: renamed from: C */
    public final void m13472C() {
        Iterator<InterfaceC2727f> it = this.f10660e0.iterator();
        while (it.hasNext()) {
            it.next().mo13537a(this);
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m13473D(Canvas canvas) {
        C6502g c6502g;
        if (this.f10638K == null || (c6502g = this.f10637J) == null) {
            return;
        }
        c6502g.draw(canvas);
        if (this.f10657d.isFocused()) {
            Rect bounds = this.f10638K.getBounds();
            Rect bounds2 = this.f10637J.getBounds();
            float fM6530x = this.f10694v0.m6530x();
            int iCenterX = bounds2.centerX();
            bounds.left = C7098a.m29607c(iCenterX, bounds2.left, fM6530x);
            bounds.right = C7098a.m29607c(iCenterX, bounds2.right, fM6530x);
            this.f10638K.draw(canvas);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m13474E(@NonNull Canvas canvas) {
        if (this.f10630C) {
            this.f10694v0.m6518l(canvas);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m13475F(boolean z10) {
        ValueAnimator valueAnimator = this.f10700y0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f10700y0.cancel();
        }
        if (z10 && this.f10698x0) {
            m13507l(0.0f);
        } else {
            this.f10694v0.m6502c0(0.0f);
        }
        if (m13471B() && ((C8026h) this.f10633F).m32676q0()) {
            m13532y();
        }
        this.f10692u0 = true;
        m13479L();
        this.f10653b.m32781l(true);
        this.f10655c.m13555H(true);
    }

    /* JADX INFO: renamed from: G */
    public final C6502g m13476G(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(C6835d.f26385g0);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f10657d;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(C6835d.f26401r);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(C6835d.f26373a0);
        C6506k c6506kM27781m = C6506k.m27737a().m27775A(f10).m27779E(f10).m27786s(dimensionPixelOffset).m27790w(dimensionPixelOffset).m27781m();
        EditText editText2 = this.f10657d;
        C6502g c6502gM27668m = C6502g.m27668m(getContext(), popupElevation, editText2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText2).getDropDownBackgroundTintList() : null);
        c6502gM27668m.setShapeAppearanceModel(c6506kM27781m);
        c6502gM27668m.m27696c0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return c6502gM27668m;
    }

    /* JADX INFO: renamed from: I */
    public final int m13477I(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.f10657d.getCompoundPaddingLeft() : this.f10655c.m13616y();
        } else {
            compoundPaddingLeft = this.f10653b.m32772c();
        }
        return i10 + compoundPaddingLeft;
    }

    /* JADX INFO: renamed from: J */
    public final int m13478J(int i10, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.f10657d.getCompoundPaddingRight() : this.f10653b.m32772c();
        } else {
            compoundPaddingRight = this.f10655c.m13616y();
        }
        return i10 - compoundPaddingRight;
    }

    /* JADX INFO: renamed from: L */
    public final void m13479L() {
        TextView textView = this.f10689t;
        if (textView == null || !this.f10687s) {
            return;
        }
        textView.setText((CharSequence) null);
        C9949y.m39756a(this.f10651a, this.f10697x);
        this.f10689t.setVisibility(4);
    }

    /* JADX INFO: renamed from: M */
    public boolean m13480M() {
        return this.f10655c.m13553F();
    }

    /* JADX INFO: renamed from: N */
    public boolean m13481N() {
        return this.f10669j.m32723A();
    }

    /* JADX INFO: renamed from: O */
    public boolean m13482O() {
        return this.f10669j.m32724B();
    }

    /* JADX INFO: renamed from: P */
    public final boolean m13483P() {
        return this.f10692u0;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m13484Q() {
        if (m13496d0()) {
            return true;
        }
        return this.f10679o != null && this.f10675m;
    }

    /* JADX INFO: renamed from: R */
    public boolean m13485R() {
        return this.f10632E;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m13486S() {
        return this.f10642O == 1 && this.f10657d.getMinLines() <= 1;
    }

    /* JADX INFO: renamed from: T */
    public boolean m13487T() {
        return this.f10653b.m32780k();
    }

    /* JADX INFO: renamed from: U */
    public final void m13488U() {
        m13514p();
        m13519r0();
        m13470A0();
        m13500h0();
        m13505k();
        if (this.f10642O != 0) {
            m13523t0();
        }
        m13494b0();
    }

    /* JADX INFO: renamed from: V */
    public final void m13489V() {
        if (m13471B()) {
            RectF rectF = this.f10652a0;
            this.f10694v0.m6521o(rectF, this.f10657d.getWidth(), this.f10657d.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            m13512o(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f10644Q);
            ((C8026h) this.f10633F).m32679t0(rectF);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m13490W() {
        if (!m13471B() || this.f10692u0) {
            return;
        }
        m13532y();
        m13489V();
    }

    /* JADX INFO: renamed from: Y */
    public void m13491Y() {
        this.f10653b.m32782m();
    }

    /* JADX INFO: renamed from: Z */
    public final void m13492Z() {
        TextView textView = this.f10689t;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m13493a0(float f10, float f11, float f12, float f13) {
        boolean zM6601h = C1203r.m6601h(this);
        this.f10640M = zM6601h;
        float f14 = zM6601h ? f11 : f10;
        if (!zM6601h) {
            f10 = f11;
        }
        float f15 = zM6601h ? f13 : f12;
        if (!zM6601h) {
            f12 = f13;
        }
        C6502g c6502g = this.f10633F;
        if (c6502g != null && c6502g.m27678J() == f14 && this.f10633F.m27679K() == f10 && this.f10633F.m27719s() == f15 && this.f10633F.m27720t() == f12) {
            return;
        }
        this.f10639L = this.f10639L.m27758v().m27775A(f14).m27779E(f10).m27786s(f15).m27790w(f12).m27781m();
        m13508m();
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i10, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f10651a.addView(view, layoutParams2);
        this.f10651a.setLayoutParams(layoutParams);
        m13523t0();
        setEditText((EditText) view);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m13494b0() {
        EditText editText = this.f10657d;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.f10642O;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m13495c0(@NonNull TextView textView, int i10) {
        try {
            C3552i.m18849s(textView, i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        C3552i.m18849s(textView, C6841j.f26526b);
        textView.setTextColor(C7418b.m30983c(getContext(), C6834c.f26336a));
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m13496d0() {
        return this.f10669j.m32749l();
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(@NonNull ViewStructure viewStructure, int i10) {
        EditText editText = this.f10657d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f10659e != null) {
            boolean z10 = this.f10632E;
            this.f10632E = false;
            CharSequence hint = editText.getHint();
            this.f10657d.setHint(this.f10659e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.f10657d.setHint(hint);
                this.f10632E = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.f10651a.getChildCount());
        for (int i11 = 0; i11 < this.f10651a.getChildCount(); i11++) {
            View childAt = this.f10651a.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.f10657d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        this.f10627A0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f10627A0 = false;
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        m13474E(canvas);
        m13473D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f10702z0) {
            return;
        }
        this.f10702z0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C1186a c1186a = this.f10694v0;
        boolean zM6508f0 = c1186a != null ? c1186a.m6508f0(drawableState) : false;
        if (this.f10657d != null) {
            m13525u0(C0400o0.m2249R(this) && isEnabled());
        }
        m13515p0();
        m13470A0();
        if (zM6508f0) {
            invalidate();
        }
        this.f10702z0 = false;
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m13497e0() {
        return (this.f10655c.m13554G() || ((this.f10655c.m13548A() && m13480M()) || this.f10655c.m13612w() != null)) && this.f10655c.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m13498f0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f10653b.getMeasuredWidth() > 0;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m13499g0() {
        if (this.f10689t == null || !this.f10687s || TextUtils.isEmpty(this.f10685r)) {
            return;
        }
        this.f10689t.setText(this.f10685r);
        C9949y.m39756a(this.f10651a, this.f10695w);
        this.f10689t.setVisibility(0);
        this.f10689t.bringToFront();
        announceForAccessibility(this.f10685r);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f10657d;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m13526v() : super.getBaseline();
    }

    @NonNull
    public C6502g getBoxBackground() {
        int i10 = this.f10642O;
        if (i10 == 1 || i10 == 2) {
            return this.f10633F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f10648U;
    }

    public int getBoxBackgroundMode() {
        return this.f10642O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f10643P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return C1203r.m6601h(this) ? this.f10639L.m27747j().mo27658a(this.f10652a0) : this.f10639L.m27749l().mo27658a(this.f10652a0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return C1203r.m6601h(this) ? this.f10639L.m27749l().mo27658a(this.f10652a0) : this.f10639L.m27747j().mo27658a(this.f10652a0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return C1203r.m6601h(this) ? this.f10639L.m27754r().mo27658a(this.f10652a0) : this.f10639L.m27756t().mo27658a(this.f10652a0);
    }

    public float getBoxCornerRadiusTopStart() {
        return C1203r.m6601h(this) ? this.f10639L.m27756t().mo27658a(this.f10652a0) : this.f10639L.m27754r().mo27658a(this.f10652a0);
    }

    public int getBoxStrokeColor() {
        return this.f10676m0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f10678n0;
    }

    public int getBoxStrokeWidth() {
        return this.f10645R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f10646S;
    }

    public int getCounterMaxLength() {
        return this.f10673l;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f10671k && this.f10675m && (textView = this.f10679o) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f10701z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f10699y;
    }

    public ColorStateList getCursorColor() {
        return this.f10626A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f10628B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f10668i0;
    }

    public EditText getEditText() {
        return this.f10657d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f10655c.m13590l();
    }

    public Drawable getEndIconDrawable() {
        return this.f10655c.m13594n();
    }

    public int getEndIconMinSize() {
        return this.f10655c.m13596o();
    }

    public int getEndIconMode() {
        return this.f10655c.m13598p();
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.f10655c.m13600q();
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.f10655c.m13602r();
    }

    public CharSequence getError() {
        if (this.f10669j.m32723A()) {
            return this.f10669j.m32753p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f10669j.m32751n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f10669j.m32752o();
    }

    public int getErrorCurrentTextColors() {
        return this.f10669j.m32754q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f10655c.m13604s();
    }

    public CharSequence getHelperText() {
        if (this.f10669j.m32724B()) {
            return this.f10669j.m32756s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f10669j.m32758u();
    }

    public CharSequence getHint() {
        if (this.f10630C) {
            return this.f10631D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f10694v0.m6523q();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.f10694v0.m6526t();
    }

    public ColorStateList getHintTextColor() {
        return this.f10670j0;
    }

    @NonNull
    public InterfaceC2726e getLengthCounter() {
        return this.f10677n;
    }

    public int getMaxEms() {
        return this.f10663g;
    }

    public int getMaxWidth() {
        return this.f10667i;
    }

    public int getMinEms() {
        return this.f10661f;
    }

    public int getMinWidth() {
        return this.f10665h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f10655c.m13608u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f10655c.m13610v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f10687s) {
            return this.f10685r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f10693v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f10691u;
    }

    public CharSequence getPrefixText() {
        return this.f10653b.m32770a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f10653b.m32771b();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f10653b.m32773d();
    }

    @NonNull
    public C6506k getShapeAppearanceModel() {
        return this.f10639L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f10653b.m32774e();
    }

    public Drawable getStartIconDrawable() {
        return this.f10653b.m32775f();
    }

    public int getStartIconMinSize() {
        return this.f10653b.m32776g();
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.f10653b.m32777h();
    }

    public CharSequence getSuffixText() {
        return this.f10655c.m13612w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f10655c.m13614x();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f10655c.m13618z();
    }

    public Typeface getTypeface() {
        return this.f10654b0;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m13500h0() {
        if (this.f10642O == 1) {
            if (C5155c.m24062h(getContext())) {
                this.f10643P = getResources().getDimensionPixelSize(C6835d.f26352G);
            } else if (C5155c.m24061g(getContext())) {
                this.f10643P = getResources().getDimensionPixelSize(C6835d.f26351F);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m13501i(@NonNull InterfaceC2727f interfaceC2727f) {
        this.f10660e0.add(interfaceC2727f);
        if (this.f10657d != null) {
            interfaceC2727f.mo13537a(this);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m13502i0(@NonNull Rect rect) {
        C6502g c6502g = this.f10637J;
        if (c6502g != null) {
            int i10 = rect.bottom;
            c6502g.setBounds(rect.left, i10 - this.f10645R, rect.right, i10);
        }
        C6502g c6502g2 = this.f10638K;
        if (c6502g2 != null) {
            int i11 = rect.bottom;
            c6502g2.setBounds(rect.left, i11 - this.f10646S, rect.right, i11);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m13503j() {
        TextView textView = this.f10689t;
        if (textView != null) {
            this.f10651a.addView(textView);
            this.f10689t.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m13504j0() {
        if (this.f10679o != null) {
            EditText editText = this.f10657d;
            m13506k0(editText == null ? null : editText.getText());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m13505k() {
        if (this.f10657d == null || this.f10642O != 1) {
            return;
        }
        if (C5155c.m24062h(getContext())) {
            EditText editText = this.f10657d;
            C0400o0.m2224B0(editText, C0400o0.m2229E(editText), getResources().getDimensionPixelSize(C6835d.f26350E), C0400o0.m2227D(this.f10657d), getResources().getDimensionPixelSize(C6835d.f26349D));
        } else if (C5155c.m24061g(getContext())) {
            EditText editText2 = this.f10657d;
            C0400o0.m2224B0(editText2, C0400o0.m2229E(editText2), getResources().getDimensionPixelSize(C6835d.f26348C), C0400o0.m2227D(this.f10657d), getResources().getDimensionPixelSize(C6835d.f26347B));
        }
    }

    /* JADX INFO: renamed from: k0 */
    public void m13506k0(Editable editable) {
        int iMo13536a = this.f10677n.mo13536a(editable);
        boolean z10 = this.f10675m;
        int i10 = this.f10673l;
        if (i10 == -1) {
            this.f10679o.setText(String.valueOf(iMo13536a));
            this.f10679o.setContentDescription(null);
            this.f10675m = false;
        } else {
            this.f10675m = iMo13536a > i10;
            m13468l0(getContext(), this.f10679o, iMo13536a, this.f10673l, this.f10675m);
            if (z10 != this.f10675m) {
                m13509m0();
            }
            this.f10679o.setText(C12408a.m47924c().m47931j(getContext().getString(C6840i.f26501d, Integer.valueOf(iMo13536a), Integer.valueOf(this.f10673l))));
        }
        if (this.f10657d == null || z10 == this.f10675m) {
            return;
        }
        m13525u0(false);
        m13470A0();
        m13515p0();
    }

    /* JADX INFO: renamed from: l */
    public void m13507l(float f10) {
        if (this.f10694v0.m6530x() == f10) {
            return;
        }
        if (this.f10700y0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f10700y0 = valueAnimator;
            valueAnimator.setInterpolator(C3707h.m19258g(getContext(), C6833b.f26290P, C7098a.f27838b));
            this.f10700y0.setDuration(C3707h.m19257f(getContext(), C6833b.f26283I, 167));
            this.f10700y0.addUpdateListener(new C2724c());
        }
        this.f10700y0.setFloatValues(this.f10694v0.m6530x(), f10);
        this.f10700y0.start();
    }

    /* JADX INFO: renamed from: m */
    public final void m13508m() {
        C6502g c6502g = this.f10633F;
        if (c6502g == null) {
            return;
        }
        C6506k c6506kM27673E = c6502g.m27673E();
        C6506k c6506k = this.f10639L;
        if (c6506kM27673E != c6506k) {
            this.f10633F.setShapeAppearanceModel(c6506k);
        }
        if (m13528w()) {
            this.f10633F.m27702g0(this.f10644Q, this.f10647T);
        }
        int iM13516q = m13516q();
        this.f10648U = iM13516q;
        this.f10633F.m27694a0(ColorStateList.valueOf(iM13516q));
        m13510n();
        m13519r0();
    }

    /* JADX INFO: renamed from: m0 */
    public final void m13509m0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f10679o;
        if (textView != null) {
            m13495c0(textView, this.f10675m ? this.f10681p : this.f10683q);
            if (!this.f10675m && (colorStateList2 = this.f10699y) != null) {
                this.f10679o.setTextColor(colorStateList2);
            }
            if (!this.f10675m || (colorStateList = this.f10701z) == null) {
                return;
            }
            this.f10679o.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m13510n() {
        if (this.f10637J == null || this.f10638K == null) {
            return;
        }
        if (m13530x()) {
            this.f10637J.m27694a0(this.f10657d.isFocused() ? ColorStateList.valueOf(this.f10672k0) : ColorStateList.valueOf(this.f10647T));
            this.f10638K.m27694a0(ColorStateList.valueOf(this.f10647T));
        }
        invalidate();
    }

    /* JADX INFO: renamed from: n0 */
    public final void m13511n0() {
        ColorStateList colorStateList;
        ColorStateList colorStateListM46591g = this.f10626A;
        if (colorStateListM46591g == null) {
            colorStateListM46591g = C12025a.m46591g(getContext(), C6833b.f26313g);
        }
        EditText editText = this.f10657d;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = C10220a.m40955r(this.f10657d.getTextCursorDrawable()).mutate();
        if (m13484Q() && (colorStateList = this.f10628B) != null) {
            colorStateListM46591g = colorStateList;
        }
        C10220a.m40952o(drawableMutate, colorStateListM46591g);
    }

    /* JADX INFO: renamed from: o */
    public final void m13512o(@NonNull RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.f10641N;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX INFO: renamed from: o0 */
    public boolean m13513o0() {
        boolean z10;
        if (this.f10657d == null) {
            return false;
        }
        boolean z11 = true;
        if (m13498f0()) {
            int measuredWidth = this.f10653b.getMeasuredWidth() - this.f10657d.getPaddingLeft();
            if (this.f10656c0 == null || this.f10658d0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f10656c0 = colorDrawable;
                this.f10658d0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrM18834d = C3552i.m18834d(this.f10657d);
            Drawable drawable = drawableArrM18834d[0];
            Drawable drawable2 = this.f10656c0;
            if (drawable != drawable2) {
                C3552i.m18843m(this.f10657d, drawable2, drawableArrM18834d[1], drawableArrM18834d[2], drawableArrM18834d[3]);
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.f10656c0 != null) {
            Drawable[] drawableArrM18834d2 = C3552i.m18834d(this.f10657d);
            C3552i.m18843m(this.f10657d, null, drawableArrM18834d2[1], drawableArrM18834d2[2], drawableArrM18834d2[3]);
            this.f10656c0 = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if (m13497e0()) {
            int measuredWidth2 = this.f10655c.m13618z().getMeasuredWidth() - this.f10657d.getPaddingRight();
            CheckableImageButton checkableImageButtonM13588k = this.f10655c.m13588k();
            if (checkableImageButtonM13588k != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonM13588k.getMeasuredWidth() + C0397n.m2218b((ViewGroup.MarginLayoutParams) checkableImageButtonM13588k.getLayoutParams());
            }
            Drawable[] drawableArrM18834d3 = C3552i.m18834d(this.f10657d);
            Drawable drawable3 = this.f10662f0;
            if (drawable3 != null && this.f10664g0 != measuredWidth2) {
                this.f10664g0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                C3552i.m18843m(this.f10657d, drawableArrM18834d3[0], drawableArrM18834d3[1], this.f10662f0, drawableArrM18834d3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f10662f0 = colorDrawable2;
                this.f10664g0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = drawableArrM18834d3[2];
            Drawable drawable5 = this.f10662f0;
            if (drawable4 != drawable5) {
                this.f10666h0 = drawable4;
                C3552i.m18843m(this.f10657d, drawableArrM18834d3[0], drawableArrM18834d3[1], drawable5, drawableArrM18834d3[3]);
                return true;
            }
        } else if (this.f10662f0 != null) {
            Drawable[] drawableArrM18834d4 = C3552i.m18834d(this.f10657d);
            if (drawableArrM18834d4[2] == this.f10662f0) {
                C3552i.m18843m(this.f10657d, drawableArrM18834d4[0], drawableArrM18834d4[1], this.f10666h0, drawableArrM18834d4[3]);
            } else {
                z11 = z10;
            }
            this.f10662f0 = null;
            return z11;
        }
        return z10;
    }

    @Override // android.view.View
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f10694v0.m6480H(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f10655c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f10629B0 = false;
        boolean zM13521s0 = m13521s0();
        boolean zM13513o0 = m13513o0();
        if (zM13521s0 || zM13513o0) {
            this.f10657d.post(new Runnable() { // from class: md.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f30180a.f10657d.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f10657d;
        if (editText != null) {
            Rect rect = this.f10649V;
            C1188c.m6535a(this, editText, rect);
            m13502i0(rect);
            if (this.f10630C) {
                this.f10694v0.m6498a0(this.f10657d.getTextSize());
                int gravity = this.f10657d.getGravity();
                this.f10694v0.m6490S((gravity & (-113)) | 48);
                this.f10694v0.m6497Z(gravity);
                this.f10694v0.m6486O(m13518r(rect));
                this.f10694v0.m6494W(m13524u(rect));
                this.f10694v0.m6482J();
                if (!m13471B() || this.f10692u0) {
                    return;
                }
                m13489V();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.f10629B0) {
            this.f10655c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f10629B0 = true;
        }
        m13529w0();
        this.f10655c.m13615x0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2729h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2729h c2729h = (C2729h) parcelable;
        super.onRestoreInstanceState(c2729h.m41866a());
        setError(c2729h.f10709c);
        if (c2729h.f10710d) {
            post(new RunnableC2723b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.f10640M) {
            float fMo27658a = this.f10639L.m27754r().mo27658a(this.f10652a0);
            float fMo27658a2 = this.f10639L.m27756t().mo27658a(this.f10652a0);
            C6506k c6506kM27781m = C6506k.m27737a().m27793z(this.f10639L.m27755s()).m27778D(this.f10639L.m27753q()).m27785r(this.f10639L.m27748k()).m27789v(this.f10639L.m27746i()).m27775A(fMo27658a2).m27779E(fMo27658a).m27786s(this.f10639L.m27749l().mo27658a(this.f10652a0)).m27790w(this.f10639L.m27747j().mo27658a(this.f10652a0)).m27781m();
            this.f10640M = z10;
            setShapeAppearanceModel(c6506kM27781m);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C2729h c2729h = new C2729h(super.onSaveInstanceState());
        if (m13496d0()) {
            c2729h.f10709c = getError();
        }
        c2729h.f10710d = this.f10655c.m13552E();
        return c2729h;
    }

    /* JADX INFO: renamed from: p */
    public final void m13514p() {
        int i10 = this.f10642O;
        if (i10 == 0) {
            this.f10633F = null;
            this.f10637J = null;
            this.f10638K = null;
            return;
        }
        if (i10 == 1) {
            this.f10633F = new C6502g(this.f10639L);
            this.f10637J = new C6502g();
            this.f10638K = new C6502g();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(this.f10642O + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f10630C || (this.f10633F instanceof C8026h)) {
                this.f10633F = new C6502g(this.f10639L);
            } else {
                this.f10633F = C8026h.m32674o0(this.f10639L);
            }
            this.f10637J = null;
            this.f10638K = null;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public void m13515p0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f10657d;
        if (editText == null || this.f10642O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (C10181l0.m40704a(background)) {
            background = background.mutate();
        }
        if (m13496d0()) {
            background.setColorFilter(C10178k.m40678e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f10675m && (textView = this.f10679o) != null) {
            background.setColorFilter(C10178k.m40678e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            C10220a.m40940c(background);
            this.f10657d.refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: q */
    public final int m13516q() {
        return this.f10642O == 1 ? C12025a.m46593i(C12025a.m46589e(this, C6833b.f26324o, 0), this.f10648U) : this.f10648U;
    }

    /* JADX INFO: renamed from: q0 */
    public final void m13517q0() {
        C0400o0.m2291q0(this.f10657d, getEditTextBoxBackground());
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public final Rect m13518r(@NonNull Rect rect) {
        if (this.f10657d == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f10650W;
        boolean zM6601h = C1203r.m6601h(this);
        rect2.bottom = rect.bottom;
        int i10 = this.f10642O;
        if (i10 == 1) {
            rect2.left = m13477I(rect.left, zM6601h);
            rect2.top = rect.top + this.f10643P;
            rect2.right = m13478J(rect.right, zM6601h);
            return rect2;
        }
        if (i10 != 2) {
            rect2.left = m13477I(rect.left, zM6601h);
            rect2.top = getPaddingTop();
            rect2.right = m13478J(rect.right, zM6601h);
            return rect2;
        }
        rect2.left = rect.left + this.f10657d.getPaddingLeft();
        rect2.top = rect.top - m13526v();
        rect2.right = rect.right - this.f10657d.getPaddingRight();
        return rect2;
    }

    /* JADX INFO: renamed from: r0 */
    public void m13519r0() {
        EditText editText = this.f10657d;
        if (editText == null || this.f10633F == null) {
            return;
        }
        if ((this.f10636I || editText.getBackground() == null) && this.f10642O != 0) {
            m13517q0();
            this.f10636I = true;
        }
    }

    /* JADX INFO: renamed from: s */
    public final int m13520s(@NonNull Rect rect, @NonNull Rect rect2, float f10) {
        return m13486S() ? (int) (rect2.top + f10) : rect.bottom - this.f10657d.getCompoundPaddingBottom();
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m13521s0() {
        int iMax;
        if (this.f10657d == null || this.f10657d.getMeasuredHeight() >= (iMax = Math.max(this.f10655c.getMeasuredHeight(), this.f10653b.getMeasuredHeight()))) {
            return false;
        }
        this.f10657d.setMinimumHeight(iMax);
        return true;
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.f10648U != i10) {
            this.f10648U = i10;
            this.f10680o0 = i10;
            this.f10684q0 = i10;
            this.f10686r0 = i10;
            m13508m();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(C7418b.m30983c(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f10680o0 = defaultColor;
        this.f10648U = defaultColor;
        this.f10682p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f10684q0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f10686r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m13508m();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.f10642O) {
            return;
        }
        this.f10642O = i10;
        if (this.f10657d != null) {
            m13488U();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.f10643P = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.f10639L = this.f10639L.m27758v().m27792y(i10, this.f10639L.m27754r()).m27777C(i10, this.f10639L.m27756t()).m27784q(i10, this.f10639L.m27747j()).m27788u(i10, this.f10639L.m27749l()).m27781m();
        m13508m();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f10676m0 != i10) {
            this.f10676m0 = i10;
            m13470A0();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f10672k0 = colorStateList.getDefaultColor();
            this.f10688s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f10674l0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f10676m0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f10676m0 != colorStateList.getDefaultColor()) {
            this.f10676m0 = colorStateList.getDefaultColor();
        }
        m13470A0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f10678n0 != colorStateList) {
            this.f10678n0 = colorStateList;
            m13470A0();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.f10645R = i10;
        m13470A0();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.f10646S = i10;
        m13470A0();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f10671k != z10) {
            if (z10) {
                C10156c0 c10156c0 = new C10156c0(getContext());
                this.f10679o = c10156c0;
                c10156c0.setId(C6837f.f26438P);
                Typeface typeface = this.f10654b0;
                if (typeface != null) {
                    this.f10679o.setTypeface(typeface);
                }
                this.f10679o.setMaxLines(1);
                this.f10669j.m32742e(this.f10679o, 2);
                C0397n.m2220d((ViewGroup.MarginLayoutParams) this.f10679o.getLayoutParams(), getResources().getDimensionPixelOffset(C6835d.f26395l0));
                m13509m0();
                m13504j0();
            } else {
                this.f10669j.m32725C(this.f10679o, 2);
                this.f10679o = null;
            }
            this.f10671k = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f10673l != i10) {
            if (i10 > 0) {
                this.f10673l = i10;
            } else {
                this.f10673l = -1;
            }
            if (this.f10671k) {
                m13504j0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f10681p != i10) {
            this.f10681p = i10;
            m13509m0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f10701z != colorStateList) {
            this.f10701z = colorStateList;
            m13509m0();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f10683q != i10) {
            this.f10683q = i10;
            m13509m0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f10699y != colorStateList) {
            this.f10699y = colorStateList;
            m13509m0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f10626A != colorStateList) {
            this.f10626A = colorStateList;
            m13511n0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f10628B != colorStateList) {
            this.f10628B = colorStateList;
            if (m13484Q()) {
                m13511n0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f10668i0 = colorStateList;
        this.f10670j0 = colorStateList;
        if (this.f10657d != null) {
            m13525u0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        m13459X(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f10655c.m13561N(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f10655c.m13562O(z10);
    }

    public void setEndIconContentDescription(int i10) {
        this.f10655c.m13563P(i10);
    }

    public void setEndIconDrawable(int i10) {
        this.f10655c.m13565R(i10);
    }

    public void setEndIconMinSize(int i10) {
        this.f10655c.m13567T(i10);
    }

    public void setEndIconMode(int i10) {
        this.f10655c.m13568U(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f10655c.m13569V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f10655c.m13570W(onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f10655c.m13571X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f10655c.m13572Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f10655c.m13573Z(mode);
    }

    public void setEndIconVisible(boolean z10) {
        this.f10655c.m13574a0(z10);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f10669j.m32723A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f10669j.m32760w();
        } else {
            this.f10669j.m32739Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.f10669j.m32727E(i10);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f10669j.m32728F(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.f10669j.m32729G(z10);
    }

    public void setErrorIconDrawable(int i10) {
        this.f10655c.m13575b0(i10);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f10655c.m13577d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f10655c.m13578e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f10655c.m13579f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f10655c.m13581g0(mode);
    }

    public void setErrorTextAppearance(int i10) {
        this.f10669j.m32730H(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f10669j.m32731I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f10696w0 != z10) {
            this.f10696w0 = z10;
            m13525u0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (m13482O()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!m13482O()) {
                setHelperTextEnabled(true);
            }
            this.f10669j.m32740R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f10669j.m32734L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.f10669j.m32733K(z10);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.f10669j.m32732J(i10);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f10630C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(Barcode.FORMAT_PDF417);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f10698x0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f10630C) {
            this.f10630C = z10;
            if (z10) {
                CharSequence hint = this.f10657d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f10631D)) {
                        setHint(hint);
                    }
                    this.f10657d.setHint((CharSequence) null);
                }
                this.f10632E = true;
            } else {
                this.f10632E = false;
                if (!TextUtils.isEmpty(this.f10631D) && TextUtils.isEmpty(this.f10657d.getHint())) {
                    this.f10657d.setHint(this.f10631D);
                }
                setHintInternal(null);
            }
            if (this.f10657d != null) {
                m13523t0();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        this.f10694v0.m6487P(i10);
        this.f10670j0 = this.f10694v0.m6522p();
        if (this.f10657d != null) {
            m13525u0(false);
            m13523t0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f10670j0 != colorStateList) {
            if (this.f10668i0 == null) {
                this.f10694v0.m6489R(colorStateList);
            }
            this.f10670j0 = colorStateList;
            if (this.f10657d != null) {
                m13525u0(false);
            }
        }
    }

    public void setLengthCounter(@NonNull InterfaceC2726e interfaceC2726e) {
        this.f10677n = interfaceC2726e;
    }

    public void setMaxEms(int i10) {
        this.f10663g = i10;
        EditText editText = this.f10657d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.f10667i = i10;
        EditText editText = this.f10657d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f10661f = i10;
        EditText editText = this.f10657d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.f10665h = i10;
        EditText editText = this.f10657d;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        this.f10655c.m13585i0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        this.f10655c.m13589k0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        this.f10655c.m13593m0(z10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f10655c.m13595n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f10655c.m13597o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f10689t == null) {
            C10156c0 c10156c0 = new C10156c0(getContext());
            this.f10689t = c10156c0;
            c10156c0.setId(C6837f.f26441S);
            C0400o0.m2303w0(this.f10689t, 2);
            C9917e c9917eM13469A = m13469A();
            this.f10695w = c9917eM13469A;
            c9917eM13469A.mo39570C0(67L);
            this.f10697x = m13469A();
            setPlaceholderTextAppearance(this.f10693v);
            setPlaceholderTextColor(this.f10691u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f10687s) {
                setPlaceholderTextEnabled(true);
            }
            this.f10685r = charSequence;
        }
        m13531x0();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f10693v = i10;
        TextView textView = this.f10689t;
        if (textView != null) {
            C3552i.m18849s(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f10691u != colorStateList) {
            this.f10691u = colorStateList;
            TextView textView = this.f10689t;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f10653b.m32783n(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.f10653b.m32784o(i10);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f10653b.m32785p(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull C6506k c6506k) {
        C6502g c6502g = this.f10633F;
        if (c6502g == null || c6502g.m27673E() == c6506k) {
            return;
        }
        this.f10639L = c6506k;
        m13508m();
    }

    public void setStartIconCheckable(boolean z10) {
        this.f10653b.m32786q(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? C6936a.m29095b(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        this.f10653b.m32789t(i10);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f10653b.m32790u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f10653b.m32791v(onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f10653b.m32792w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f10653b.m32793x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f10653b.m32794y(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.f10653b.m32795z(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f10655c.m13599p0(charSequence);
    }

    public void setSuffixTextAppearance(int i10) {
        this.f10655c.m13601q0(i10);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f10655c.m13603r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C2725d c2725d) {
        EditText editText = this.f10657d;
        if (editText != null) {
            C0400o0.m2283m0(editText, c2725d);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f10654b0) {
            this.f10654b0 = typeface;
            this.f10694v0.m6514i0(typeface);
            this.f10669j.m32736N(typeface);
            TextView textView = this.f10679o;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final int m13522t(@NonNull Rect rect, float f10) {
        return m13486S() ? (int) (rect.centerY() - (f10 / 2.0f)) : rect.top + this.f10657d.getCompoundPaddingTop();
    }

    /* JADX INFO: renamed from: t0 */
    public final void m13523t0() {
        if (this.f10642O != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f10651a.getLayoutParams();
            int iM13526v = m13526v();
            if (iM13526v != layoutParams.topMargin) {
                layoutParams.topMargin = iM13526v;
                this.f10651a.requestLayout();
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public final Rect m13524u(@NonNull Rect rect) {
        if (this.f10657d == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f10650W;
        float fM6529w = this.f10694v0.m6529w();
        rect2.left = rect.left + this.f10657d.getCompoundPaddingLeft();
        rect2.top = m13522t(rect, fM6529w);
        rect2.right = rect.right - this.f10657d.getCompoundPaddingRight();
        rect2.bottom = m13520s(rect, rect2, fM6529w);
        return rect2;
    }

    /* JADX INFO: renamed from: u0 */
    public void m13525u0(boolean z10) {
        m13527v0(z10, false);
    }

    /* JADX INFO: renamed from: v */
    public final int m13526v() {
        float fM6523q;
        if (!this.f10630C) {
            return 0;
        }
        int i10 = this.f10642O;
        if (i10 == 0) {
            fM6523q = this.f10694v0.m6523q();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fM6523q = this.f10694v0.m6523q() / 2.0f;
        }
        return (int) fM6523q;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m13527v0(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f10657d;
        boolean z12 = false;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f10657d;
        if (editText2 != null && editText2.hasFocus()) {
            z12 = true;
        }
        ColorStateList colorStateList2 = this.f10668i0;
        if (colorStateList2 != null) {
            this.f10694v0.m6484M(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f10668i0;
            this.f10694v0.m6484M(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f10688s0) : this.f10688s0));
        } else if (m13496d0()) {
            this.f10694v0.m6484M(this.f10669j.m32755r());
        } else if (this.f10675m && (textView = this.f10679o) != null) {
            this.f10694v0.m6484M(textView.getTextColors());
        } else if (z12 && (colorStateList = this.f10670j0) != null) {
            this.f10694v0.m6489R(colorStateList);
        }
        if (z13 || !this.f10696w0 || (isEnabled() && z12)) {
            if (z11 || this.f10692u0) {
                m13534z(z10);
                return;
            }
            return;
        }
        if (z11 || !this.f10692u0) {
            m13475F(z10);
        }
    }

    /* JADX INFO: renamed from: w */
    public final boolean m13528w() {
        return this.f10642O == 2 && m13530x();
    }

    /* JADX INFO: renamed from: w0 */
    public final void m13529w0() {
        EditText editText;
        if (this.f10689t == null || (editText = this.f10657d) == null) {
            return;
        }
        this.f10689t.setGravity(editText.getGravity());
        this.f10689t.setPadding(this.f10657d.getCompoundPaddingLeft(), this.f10657d.getCompoundPaddingTop(), this.f10657d.getCompoundPaddingRight(), this.f10657d.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: x */
    public final boolean m13530x() {
        return this.f10644Q > -1 && this.f10647T != 0;
    }

    /* JADX INFO: renamed from: x0 */
    public final void m13531x0() {
        EditText editText = this.f10657d;
        m13533y0(editText == null ? null : editText.getText());
    }

    /* JADX INFO: renamed from: y */
    public final void m13532y() {
        if (m13471B()) {
            ((C8026h) this.f10633F).m32677r0();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m13533y0(Editable editable) {
        if (this.f10677n.mo13536a(editable) != 0 || this.f10692u0) {
            m13479L();
        } else {
            m13499g0();
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m13534z(boolean z10) {
        ValueAnimator valueAnimator = this.f10700y0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f10700y0.cancel();
        }
        if (z10 && this.f10698x0) {
            m13507l(1.0f);
        } else {
            this.f10694v0.m6502c0(1.0f);
        }
        this.f10692u0 = false;
        if (m13471B()) {
            m13489V();
        }
        m13531x0();
        this.f10653b.m32781l(false);
        this.f10655c.m13555H(false);
    }

    /* JADX INFO: renamed from: z0 */
    public final void m13535z0(boolean z10, boolean z11) {
        int defaultColor = this.f10678n0.getDefaultColor();
        int colorForState = this.f10678n0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f10678n0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.f10647T = colorForState2;
        } else if (z11) {
            this.f10647T = colorForState;
        } else {
            this.f10647T = defaultColor;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        int i11 = f10624C0;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f10661f = -1;
        this.f10663g = -1;
        this.f10665h = -1;
        this.f10667i = -1;
        this.f10669j = new C8038t(this);
        this.f10677n = new InterfaceC2726e() { // from class: md.z
            @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC2726e
            /* JADX INFO: renamed from: a */
            public final int mo13536a(Editable editable) {
                return TextInputLayout.m13461b(editable);
            }
        };
        this.f10649V = new Rect();
        this.f10650W = new Rect();
        this.f10652a0 = new RectF();
        this.f10660e0 = new LinkedHashSet<>();
        C1186a c1186a = new C1186a(this);
        this.f10694v0 = c1186a;
        this.f10629B0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f10651a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = C7098a.f27837a;
        c1186a.m6512h0(timeInterpolator);
        c1186a.m6506e0(timeInterpolator);
        c1186a.m6490S(8388659);
        C10154b1 c10154b1M6585j = C1200o.m6585j(context2, attributeSet, C6842k.f26984v6, i10, i11, C6842k.f26720S6, C6842k.f26702Q6, C6842k.f26886k7, C6842k.f26931p7, C6842k.f26967t7);
        C8042x c8042x = new C8042x(this, c10154b1M6585j);
        this.f10653b = c8042x;
        this.f10630C = c10154b1M6585j.m40546a(C6842k.f26958s7, true);
        setHint(c10154b1M6585j.m40561p(C6842k.f26558A6));
        this.f10698x0 = c10154b1M6585j.m40546a(C6842k.f26949r7, true);
        this.f10696w0 = c10154b1M6585j.m40546a(C6842k.f26904m7, true);
        if (c10154b1M6585j.m40564s(C6842k.f26576C6)) {
            setMinEms(c10154b1M6585j.m40556k(C6842k.f26576C6, -1));
        } else if (c10154b1M6585j.m40564s(C6842k.f27020z6)) {
            setMinWidth(c10154b1M6585j.m40551f(C6842k.f27020z6, -1));
        }
        if (c10154b1M6585j.m40564s(C6842k.f26567B6)) {
            setMaxEms(c10154b1M6585j.m40556k(C6842k.f26567B6, -1));
        } else if (c10154b1M6585j.m40564s(C6842k.f27011y6)) {
            setMaxWidth(c10154b1M6585j.m40551f(C6842k.f27011y6, -1));
        }
        this.f10639L = C6506k.m27741e(context2, attributeSet, i10, i11).m27781m();
        this.f10641N = context2.getResources().getDimensionPixelOffset(C6835d.f26389i0);
        this.f10643P = c10154b1M6585j.m40550e(C6842k.f26603F6, 0);
        this.f10645R = c10154b1M6585j.m40551f(C6842k.f26666M6, context2.getResources().getDimensionPixelSize(C6835d.f26391j0));
        this.f10646S = c10154b1M6585j.m40551f(C6842k.f26675N6, context2.getResources().getDimensionPixelSize(C6835d.f26393k0));
        this.f10644Q = this.f10645R;
        float fM40549d = c10154b1M6585j.m40549d(C6842k.f26639J6, -1.0f);
        float fM40549d2 = c10154b1M6585j.m40549d(C6842k.f26630I6, -1.0f);
        float fM40549d3 = c10154b1M6585j.m40549d(C6842k.f26612G6, -1.0f);
        float fM40549d4 = c10154b1M6585j.m40549d(C6842k.f26621H6, -1.0f);
        C6506k.b bVarM27758v = this.f10639L.m27758v();
        if (fM40549d >= 0.0f) {
            bVarM27758v.m27775A(fM40549d);
        }
        if (fM40549d2 >= 0.0f) {
            bVarM27758v.m27779E(fM40549d2);
        }
        if (fM40549d3 >= 0.0f) {
            bVarM27758v.m27790w(fM40549d3);
        }
        if (fM40549d4 >= 0.0f) {
            bVarM27758v.m27786s(fM40549d4);
        }
        this.f10639L = bVarM27758v.m27781m();
        ColorStateList colorStateListM24056b = C5155c.m24056b(context2, c10154b1M6585j, C6842k.f26585D6);
        if (colorStateListM24056b != null) {
            int defaultColor = colorStateListM24056b.getDefaultColor();
            this.f10680o0 = defaultColor;
            this.f10648U = defaultColor;
            if (colorStateListM24056b.isStateful()) {
                this.f10682p0 = colorStateListM24056b.getColorForState(new int[]{-16842910}, -1);
                this.f10684q0 = colorStateListM24056b.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f10686r0 = colorStateListM24056b.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f10684q0 = this.f10680o0;
                ColorStateList colorStateListM29094a = C6936a.m29094a(context2, C6834c.f26342g);
                this.f10682p0 = colorStateListM29094a.getColorForState(new int[]{-16842910}, -1);
                this.f10686r0 = colorStateListM29094a.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f10648U = 0;
            this.f10680o0 = 0;
            this.f10682p0 = 0;
            this.f10684q0 = 0;
            this.f10686r0 = 0;
        }
        if (c10154b1M6585j.m40564s(C6842k.f27002x6)) {
            ColorStateList colorStateListM40548c = c10154b1M6585j.m40548c(C6842k.f27002x6);
            this.f10670j0 = colorStateListM40548c;
            this.f10668i0 = colorStateListM40548c;
        }
        ColorStateList colorStateListM24056b2 = C5155c.m24056b(context2, c10154b1M6585j, C6842k.f26648K6);
        this.f10676m0 = c10154b1M6585j.m40547b(C6842k.f26648K6, 0);
        this.f10672k0 = C7418b.m30983c(context2, C6834c.f26343h);
        this.f10688s0 = C7418b.m30983c(context2, C6834c.f26344i);
        this.f10674l0 = C7418b.m30983c(context2, C6834c.f26345j);
        if (colorStateListM24056b2 != null) {
            setBoxStrokeColorStateList(colorStateListM24056b2);
        }
        if (c10154b1M6585j.m40564s(C6842k.f26657L6)) {
            setBoxStrokeErrorColor(C5155c.m24056b(context2, c10154b1M6585j, C6842k.f26657L6));
        }
        if (c10154b1M6585j.m40559n(C6842k.f26967t7, -1) != -1) {
            setHintTextAppearance(c10154b1M6585j.m40559n(C6842k.f26967t7, 0));
        }
        this.f10626A = c10154b1M6585j.m40548c(C6842k.f26738U6);
        this.f10628B = c10154b1M6585j.m40548c(C6842k.f26747V6);
        int iM40559n = c10154b1M6585j.m40559n(C6842k.f26886k7, 0);
        CharSequence charSequenceM40561p = c10154b1M6585j.m40561p(C6842k.f26841f7);
        int iM40556k = c10154b1M6585j.m40556k(C6842k.f26832e7, 1);
        boolean zM40546a = c10154b1M6585j.m40546a(C6842k.f26850g7, false);
        int iM40559n2 = c10154b1M6585j.m40559n(C6842k.f26931p7, 0);
        boolean zM40546a2 = c10154b1M6585j.m40546a(C6842k.f26922o7, false);
        CharSequence charSequenceM40561p2 = c10154b1M6585j.m40561p(C6842k.f26913n7);
        int iM40559n3 = c10154b1M6585j.m40559n(C6842k.f26568B7, 0);
        CharSequence charSequenceM40561p3 = c10154b1M6585j.m40561p(C6842k.f26559A7);
        boolean zM40546a3 = c10154b1M6585j.m40546a(C6842k.f26684O6, false);
        setCounterMaxLength(c10154b1M6585j.m40556k(C6842k.f26693P6, -1));
        this.f10683q = c10154b1M6585j.m40559n(C6842k.f26720S6, 0);
        this.f10681p = c10154b1M6585j.m40559n(C6842k.f26702Q6, 0);
        setBoxBackgroundMode(c10154b1M6585j.m40556k(C6842k.f26594E6, 0));
        setErrorContentDescription(charSequenceM40561p);
        setErrorAccessibilityLiveRegion(iM40556k);
        setCounterOverflowTextAppearance(this.f10681p);
        setHelperTextTextAppearance(iM40559n2);
        setErrorTextAppearance(iM40559n);
        setCounterTextAppearance(this.f10683q);
        setPlaceholderText(charSequenceM40561p3);
        setPlaceholderTextAppearance(iM40559n3);
        if (c10154b1M6585j.m40564s(C6842k.f26895l7)) {
            setErrorTextColor(c10154b1M6585j.m40548c(C6842k.f26895l7));
        }
        if (c10154b1M6585j.m40564s(C6842k.f26940q7)) {
            setHelperTextColor(c10154b1M6585j.m40548c(C6842k.f26940q7));
        }
        if (c10154b1M6585j.m40564s(C6842k.f26976u7)) {
            setHintTextColor(c10154b1M6585j.m40548c(C6842k.f26976u7));
        }
        if (c10154b1M6585j.m40564s(C6842k.f26729T6)) {
            setCounterTextColor(c10154b1M6585j.m40548c(C6842k.f26729T6));
        }
        if (c10154b1M6585j.m40564s(C6842k.f26711R6)) {
            setCounterOverflowTextColor(c10154b1M6585j.m40548c(C6842k.f26711R6));
        }
        if (c10154b1M6585j.m40564s(C6842k.f26577C7)) {
            setPlaceholderTextColor(c10154b1M6585j.m40548c(C6842k.f26577C7));
        }
        C2730a c2730a = new C2730a(this, c10154b1M6585j);
        this.f10655c = c2730a;
        boolean zM40546a4 = c10154b1M6585j.m40546a(C6842k.f26993w6, true);
        c10154b1M6585j.m40566x();
        C0400o0.m2303w0(this, 2);
        C0400o0.m2307y0(this, 1);
        frameLayout.addView(c8042x);
        frameLayout.addView(c2730a);
        addView(frameLayout);
        setEnabled(zM40546a4);
        setHelperTextEnabled(zM40546a2);
        setErrorEnabled(zM40546a);
        setCounterEnabled(zM40546a3);
        setHelperText(charSequenceM40561p2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f10655c.m13564Q(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f10655c.m13566S(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f10655c.m13576c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f10655c.m13587j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f10655c.m13591l0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f10653b.m32787r(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f10653b.m32788s(drawable);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }
}
