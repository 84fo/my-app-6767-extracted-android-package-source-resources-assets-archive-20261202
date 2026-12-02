package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import androidx.emoji2.text.C0670c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import p065d3.C3552i;
import p183i.C6366a;
import p183i.C6373h;
import p183i.C6375j;
import p232k.C6936a;
import p296n.C8438a;
import p371q.C10153b0;
import p371q.C10154b1;
import p371q.C10172h1;
import p371q.C10181l0;
import p371q.C10184n;
import p371q.C10203w0;
import p374q2.C10220a;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: S */
    public static final Property<SwitchCompat, Float> f1230S = new C0275a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: T */
    public static final int[] f1231T = {R.attr.state_checked};

    /* JADX INFO: renamed from: A */
    public int f1232A;

    /* JADX INFO: renamed from: B */
    public int f1233B;

    /* JADX INFO: renamed from: C */
    public int f1234C;

    /* JADX INFO: renamed from: D */
    public int f1235D;

    /* JADX INFO: renamed from: E */
    public int f1236E;

    /* JADX INFO: renamed from: F */
    public int f1237F;

    /* JADX INFO: renamed from: G */
    public int f1238G;

    /* JADX INFO: renamed from: H */
    public boolean f1239H;

    /* JADX INFO: renamed from: I */
    public final TextPaint f1240I;

    /* JADX INFO: renamed from: J */
    public ColorStateList f1241J;

    /* JADX INFO: renamed from: K */
    public Layout f1242K;

    /* JADX INFO: renamed from: L */
    public Layout f1243L;

    /* JADX INFO: renamed from: M */
    public TransformationMethod f1244M;

    /* JADX INFO: renamed from: N */
    public ObjectAnimator f1245N;

    /* JADX INFO: renamed from: O */
    public final C10153b0 f1246O;

    /* JADX INFO: renamed from: P */
    @NonNull
    public C10184n f1247P;

    /* JADX INFO: renamed from: Q */
    public C0276b f1248Q;

    /* JADX INFO: renamed from: R */
    public final Rect f1249R;

    /* JADX INFO: renamed from: a */
    public Drawable f1250a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f1251b;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f1252c;

    /* JADX INFO: renamed from: d */
    public boolean f1253d;

    /* JADX INFO: renamed from: e */
    public boolean f1254e;

    /* JADX INFO: renamed from: f */
    public Drawable f1255f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f1256g;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f1257h;

    /* JADX INFO: renamed from: i */
    public boolean f1258i;

    /* JADX INFO: renamed from: j */
    public boolean f1259j;

    /* JADX INFO: renamed from: k */
    public int f1260k;

    /* JADX INFO: renamed from: l */
    public int f1261l;

    /* JADX INFO: renamed from: m */
    public int f1262m;

    /* JADX INFO: renamed from: n */
    public boolean f1263n;

    /* JADX INFO: renamed from: o */
    public CharSequence f1264o;

    /* JADX INFO: renamed from: p */
    public CharSequence f1265p;

    /* JADX INFO: renamed from: q */
    public CharSequence f1266q;

    /* JADX INFO: renamed from: r */
    public CharSequence f1267r;

    /* JADX INFO: renamed from: s */
    public boolean f1268s;

    /* JADX INFO: renamed from: t */
    public int f1269t;

    /* JADX INFO: renamed from: u */
    public int f1270u;

    /* JADX INFO: renamed from: v */
    public float f1271v;

    /* JADX INFO: renamed from: w */
    public float f1272w;

    /* JADX INFO: renamed from: x */
    public VelocityTracker f1273x;

    /* JADX INFO: renamed from: y */
    public int f1274y;

    /* JADX INFO: renamed from: z */
    public float f1275z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.SwitchCompat$a */
    public class C0275a extends Property<SwitchCompat, Float> {
        public C0275a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f1275z);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f10) {
            switchCompat.setThumbPosition(f10.floatValue());
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SwitchCompat$b */
    public static class C0276b extends C0670c.f {

        /* JADX INFO: renamed from: a */
        public final Reference<SwitchCompat> f1276a;

        public C0276b(SwitchCompat switchCompat) {
            this.f1276a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.C0670c.f
        /* JADX INFO: renamed from: a */
        public void mo1135a(Throwable th2) {
            SwitchCompat switchCompat = this.f1276a.get();
            if (switchCompat != null) {
                switchCompat.m1125j();
            }
        }

        @Override // androidx.emoji2.text.C0670c.f
        /* JADX INFO: renamed from: b */
        public void mo1136b() {
            SwitchCompat switchCompat = this.f1276a.get();
            if (switchCompat != null) {
                switchCompat.m1125j();
            }
        }
    }

    public SwitchCompat(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24257N);
    }

    /* JADX INFO: renamed from: f */
    public static float m1116f(float f10, float f11, float f12) {
        if (f10 < f11) {
            return f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    @NonNull
    private C10184n getEmojiTextViewHelper() {
        if (this.f1247P == null) {
            this.f1247P = new C10184n(this);
        }
        return this.f1247P;
    }

    private boolean getTargetCheckedState() {
        return this.f1275z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((C10172h1.m40656b(this) ? 1.0f - this.f1275z : this.f1275z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f1255f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f1249R;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f1250a;
        Rect rectM40707d = drawable2 != null ? C10181l0.m40707d(drawable2) : C10181l0.f38274c;
        return ((((this.f1232A - this.f1234C) - rect.left) - rect.right) - rectM40707d.left) - rectM40707d.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f1266q = charSequence;
        this.f1267r = m1122g(charSequence);
        this.f1243L = null;
        if (this.f1268s) {
            m1131p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f1264o = charSequence;
        this.f1265p = m1122g(charSequence);
        this.f1242K = null;
        if (this.f1268s) {
            m1131p();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1117a(boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f1230S, z10 ? 1.0f : 0.0f);
        this.f1245N = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f1245N.setAutoCancel(true);
        this.f1245N.start();
    }

    /* JADX INFO: renamed from: b */
    public final void m1118b() {
        Drawable drawable = this.f1250a;
        if (drawable != null) {
            if (this.f1253d || this.f1254e) {
                Drawable drawableMutate = C10220a.m40955r(drawable).mutate();
                this.f1250a = drawableMutate;
                if (this.f1253d) {
                    C10220a.m40952o(drawableMutate, this.f1251b);
                }
                if (this.f1254e) {
                    C10220a.m40953p(this.f1250a, this.f1252c);
                }
                if (this.f1250a.isStateful()) {
                    this.f1250a.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1119c() {
        Drawable drawable = this.f1255f;
        if (drawable != null) {
            if (this.f1258i || this.f1259j) {
                Drawable drawableMutate = C10220a.m40955r(drawable).mutate();
                this.f1255f = drawableMutate;
                if (this.f1258i) {
                    C10220a.m40952o(drawableMutate, this.f1256g);
                }
                if (this.f1259j) {
                    C10220a.m40953p(this.f1255f, this.f1257h);
                }
                if (this.f1255f.isStateful()) {
                    this.f1255f.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1120d() {
        ObjectAnimator objectAnimator = this.f1245N;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        int i10;
        int i11;
        Rect rect = this.f1249R;
        int i12 = this.f1235D;
        int i13 = this.f1236E;
        int i14 = this.f1237F;
        int i15 = this.f1238G;
        int thumbOffset = getThumbOffset() + i12;
        Drawable drawable = this.f1250a;
        Rect rectM40707d = drawable != null ? C10181l0.m40707d(drawable) : C10181l0.f38274c;
        Drawable drawable2 = this.f1255f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i16 = rect.left;
            thumbOffset += i16;
            if (rectM40707d != null) {
                int i17 = rectM40707d.left;
                if (i17 > i16) {
                    i12 += i17 - i16;
                }
                int i18 = rectM40707d.top;
                int i19 = rect.top;
                i10 = i18 > i19 ? (i18 - i19) + i13 : i13;
                int i20 = rectM40707d.right;
                int i21 = rect.right;
                if (i20 > i21) {
                    i14 -= i20 - i21;
                }
                int i22 = rectM40707d.bottom;
                int i23 = rect.bottom;
                if (i22 > i23) {
                    i11 = i15 - (i22 - i23);
                }
                this.f1255f.setBounds(i12, i10, i14, i11);
            } else {
                i10 = i13;
            }
            i11 = i15;
            this.f1255f.setBounds(i12, i10, i14, i11);
        }
        Drawable drawable3 = this.f1250a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i24 = thumbOffset - rect.left;
            int i25 = thumbOffset + this.f1234C + rect.right;
            this.f1250a.setBounds(i24, i13, i25, i15);
            Drawable background = getBackground();
            if (background != null) {
                C10220a.m40949l(background, i24, i13, i25, i15);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f10, float f11) {
        super.drawableHotspotChanged(f10, f11);
        Drawable drawable = this.f1250a;
        if (drawable != null) {
            C10220a.m40948k(drawable, f10, f11);
        }
        Drawable drawable2 = this.f1255f;
        if (drawable2 != null) {
            C10220a.m40948k(drawable2, f10, f11);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1250a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f1255f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1121e(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: g */
    public final CharSequence m1122g(CharSequence charSequence) {
        TransformationMethod transformationMethodM40744f = getEmojiTextViewHelper().m40744f(this.f1244M);
        return transformationMethodM40744f != null ? transformationMethodM40744f.getTransformation(charSequence, this) : charSequence;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!C10172h1.m40656b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f1232A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f1262m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (C10172h1.m40656b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f1232A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f1262m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C3552i.m18851u(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f1268s;
    }

    public boolean getSplitTrack() {
        return this.f1263n;
    }

    public int getSwitchMinWidth() {
        return this.f1261l;
    }

    public int getSwitchPadding() {
        return this.f1262m;
    }

    public CharSequence getTextOff() {
        return this.f1266q;
    }

    public CharSequence getTextOn() {
        return this.f1264o;
    }

    public Drawable getThumbDrawable() {
        return this.f1250a;
    }

    public final float getThumbPosition() {
        return this.f1275z;
    }

    public int getThumbTextPadding() {
        return this.f1260k;
    }

    public ColorStateList getThumbTintList() {
        return this.f1251b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f1252c;
    }

    public Drawable getTrackDrawable() {
        return this.f1255f;
    }

    public ColorStateList getTrackTintList() {
        return this.f1256g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f1257h;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1123h(float f10, float f11) {
        if (this.f1250a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f1250a.getPadding(this.f1249R);
        int i10 = this.f1236E;
        int i11 = this.f1270u;
        int i12 = i10 - i11;
        int i13 = (this.f1235D + thumbOffset) - i11;
        int i14 = this.f1234C + i13;
        Rect rect = this.f1249R;
        return f10 > ((float) i13) && f10 < ((float) (((i14 + rect.left) + rect.right) + i11)) && f11 > ((float) i12) && f11 < ((float) (this.f1238G + i11));
    }

    /* JADX INFO: renamed from: i */
    public final Layout m1124i(CharSequence charSequence) {
        TextPaint textPaint = this.f1240I;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* JADX INFO: renamed from: j */
    public void m1125j() {
        setTextOnInternal(this.f1264o);
        setTextOffInternal(this.f1266q);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1250a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1255f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f1245N;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f1245N.end();
        this.f1245N = null;
    }

    /* JADX INFO: renamed from: k */
    public final void m1126k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f1266q;
            if (string == null) {
                string = getResources().getString(C6373h.f24423d);
            }
            C0400o0.m2230E0(this, string);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1127l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f1264o;
            if (string == null) {
                string = getResources().getString(C6373h.f24424e);
            }
            C0400o0.m2230E0(this, string);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m1128m(Context context, int i10) {
        C10154b1 c10154b1M40543t = C10154b1.m40543t(context, i10, C6375j.f24544U2);
        ColorStateList colorStateListM40548c = c10154b1M40543t.m40548c(C6375j.f24560Y2);
        if (colorStateListM40548c != null) {
            this.f1241J = colorStateListM40548c;
        } else {
            this.f1241J = getTextColors();
        }
        int iM40551f = c10154b1M40543t.m40551f(C6375j.f24548V2, 0);
        if (iM40551f != 0) {
            float f10 = iM40551f;
            if (f10 != this.f1240I.getTextSize()) {
                this.f1240I.setTextSize(f10);
                requestLayout();
            }
        }
        m1130o(c10154b1M40543t.m40556k(C6375j.f24552W2, -1), c10154b1M40543t.m40556k(C6375j.f24556X2, -1));
        if (c10154b1M40543t.m40546a(C6375j.f24584d3, false)) {
            this.f1244M = new C8438a(getContext());
        } else {
            this.f1244M = null;
        }
        setTextOnInternal(this.f1264o);
        setTextOffInternal(this.f1266q);
        c10154b1M40543t.m40566x();
    }

    /* JADX INFO: renamed from: n */
    public void m1129n(Typeface typeface, int i10) {
        if (i10 <= 0) {
            this.f1240I.setFakeBoldText(false);
            this.f1240I.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i10) : Typeface.create(typeface, i10);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i11 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i10;
            this.f1240I.setFakeBoldText((i11 & 1) != 0);
            this.f1240I.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m1130o(int i10, int i11) {
        Typeface typeface;
        if (i10 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i10 != 2) {
            typeface = i10 != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        m1129n(typeface, i11);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f1231T);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f1249R;
        Drawable drawable = this.f1255f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i10 = this.f1236E;
        int i11 = this.f1238G;
        int i12 = i10 + rect.top;
        int i13 = i11 - rect.bottom;
        Drawable drawable2 = this.f1250a;
        if (drawable != null) {
            if (!this.f1263n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM40707d = C10181l0.m40707d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM40707d.left;
                rect.right -= rectM40707d.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f1242K : this.f1243L;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f1241J;
            if (colorStateList != null) {
                this.f1240I.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f1240I.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i12 + i13) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f1264o : this.f1266q;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(text);
            sb2.append(' ');
            sb2.append(charSequence);
            accessibilityNodeInfo.setText(sb2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iMax;
        int width;
        int paddingLeft;
        int i14;
        int paddingTop;
        int height;
        super.onLayout(z10, i10, i11, i12, i13);
        int iMax2 = 0;
        if (this.f1250a != null) {
            Rect rect = this.f1249R;
            Drawable drawable = this.f1255f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM40707d = C10181l0.m40707d(this.f1250a);
            iMax = Math.max(0, rectM40707d.left - rect.left);
            iMax2 = Math.max(0, rectM40707d.right - rect.right);
        } else {
            iMax = 0;
        }
        if (C10172h1.m40656b(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f1232A + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f1232A) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i14 = this.f1233B;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f1233B;
            }
            this.f1235D = paddingLeft;
            this.f1236E = paddingTop;
            this.f1238G = height;
            this.f1237F = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i14 = this.f1233B;
        paddingTop = paddingTop2 - (i14 / 2);
        height = i14 + paddingTop;
        this.f1235D = paddingLeft;
        this.f1236E = paddingTop;
        this.f1238G = height;
        this.f1237F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f1268s) {
            if (this.f1242K == null) {
                this.f1242K = m1124i(this.f1265p);
            }
            if (this.f1243L == null) {
                this.f1243L = m1124i(this.f1267r);
            }
        }
        Rect rect = this.f1249R;
        Drawable drawable = this.f1250a;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f1250a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f1250a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f1234C = Math.max(this.f1268s ? Math.max(this.f1242K.getWidth(), this.f1243L.getWidth()) + (this.f1260k * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f1255f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f1255f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f1250a;
        if (drawable3 != null) {
            Rect rectM40707d = C10181l0.m40707d(drawable3);
            iMax = Math.max(iMax, rectM40707d.left);
            iMax2 = Math.max(iMax2, rectM40707d.right);
        }
        int iMax3 = this.f1239H ? Math.max(this.f1261l, (this.f1234C * 2) + iMax + iMax2) : this.f1261l;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f1232A = iMax3;
        this.f1233B = iMax4;
        super.onMeasure(i10, i11);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f1264o : this.f1266q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f10;
        this.f1273x.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (isEnabled() && m1123h(x5, y10)) {
                this.f1269t = 1;
                this.f1271v = x5;
                this.f1272w = y10;
            }
        } else if (actionMasked == 1) {
            if (this.f1269t == 2) {
                m1132q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f1269t = 0;
            this.f1273x.clear();
        } else if (actionMasked == 2) {
            int i10 = this.f1269t;
            if (i10 == 1) {
                float x10 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (Math.abs(x10 - this.f1271v) > this.f1270u || Math.abs(y11 - this.f1272w) > this.f1270u) {
                    this.f1269t = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f1271v = x10;
                    this.f1272w = y11;
                    return true;
                }
            } else if (i10 == 2) {
                float x11 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f11 = x11 - this.f1271v;
                if (thumbScrollRange != 0) {
                    f10 = f11 / thumbScrollRange;
                } else {
                    f10 = f11 > 0.0f ? 1.0f : -1.0f;
                }
                if (C10172h1.m40656b(this)) {
                    f10 = -f10;
                }
                float fM1116f = m1116f(this.f1275z + f10, 0.0f, 1.0f);
                if (fM1116f != this.f1275z) {
                    this.f1271v = x11;
                    setThumbPosition(fM1116f);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.f1269t == 2) {
                m1132q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f1269t = 0;
            this.f1273x.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p */
    public final void m1131p() {
        if (this.f1248Q == null && this.f1247P.m40740b() && C0670c.m3514i()) {
            C0670c c0670cM3510c = C0670c.m3510c();
            int iM3516e = c0670cM3510c.m3516e();
            if (iM3516e == 3 || iM3516e == 0) {
                C0276b c0276b = new C0276b(this);
                this.f1248Q = c0276b;
                c0670cM3510c.m3527t(c0276b);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m1132q(MotionEvent motionEvent) {
        this.f1269t = 0;
        boolean targetCheckedState = true;
        boolean z10 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z10) {
            this.f1273x.computeCurrentVelocity(1000);
            float xVelocity = this.f1273x.getXVelocity();
            if (Math.abs(xVelocity) <= this.f1274y) {
                targetCheckedState = getTargetCheckedState();
            } else if (!C10172h1.m40656b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        m1121e(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m40742d(z10);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        super.setChecked(z10);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            m1127l();
        } else {
            m1126k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            m1117a(zIsChecked);
        } else {
            m1120d();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C3552i.m18852v(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m40743e(z10);
        setTextOnInternal(this.f1264o);
        setTextOffInternal(this.f1266q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z10) {
        this.f1239H = z10;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m40739a(inputFilterArr));
    }

    public void setShowText(boolean z10) {
        if (this.f1268s != z10) {
            this.f1268s = z10;
            requestLayout();
            if (z10) {
                m1131p();
            }
        }
    }

    public void setSplitTrack(boolean z10) {
        this.f1263n = z10;
        invalidate();
    }

    public void setSwitchMinWidth(int i10) {
        this.f1261l = i10;
        requestLayout();
    }

    public void setSwitchPadding(int i10) {
        this.f1262m = i10;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f1240I.getTypeface() == null || this.f1240I.getTypeface().equals(typeface)) && (this.f1240I.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f1240I.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        m1126k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            m1127l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1250a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1250a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f10) {
        this.f1275z = f10;
        invalidate();
    }

    public void setThumbResource(int i10) {
        setThumbDrawable(C6936a.m29095b(getContext(), i10));
    }

    public void setThumbTextPadding(int i10) {
        this.f1260k = i10;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f1251b = colorStateList;
        this.f1253d = true;
        m1118b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f1252c = mode;
        this.f1254e = true;
        m1118b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f1255f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1255f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i10) {
        setTrackDrawable(C6936a.m29095b(getContext(), i10));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f1256g = colorStateList;
        this.f1258i = true;
        m1119c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f1257h = mode;
        this.f1259j = true;
        m1119c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1250a || drawable == this.f1255f;
    }

    public SwitchCompat(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1251b = null;
        this.f1252c = null;
        this.f1253d = false;
        this.f1254e = false;
        this.f1256g = null;
        this.f1257h = null;
        this.f1258i = false;
        this.f1259j = false;
        this.f1273x = VelocityTracker.obtain();
        this.f1239H = true;
        this.f1249R = new Rect();
        C10203w0.m40878a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f1240I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        C10154b1 c10154b1M40545v = C10154b1.m40545v(context, attributeSet, C6375j.f24469F2, i10, 0);
        C0400o0.m2279k0(this, context, C6375j.f24469F2, attributeSet, c10154b1M40545v.m40563r(), i10, 0);
        Drawable drawableM40552g = c10154b1M40545v.m40552g(C6375j.f24484I2);
        this.f1250a = drawableM40552g;
        if (drawableM40552g != null) {
            drawableM40552g.setCallback(this);
        }
        Drawable drawableM40552g2 = c10154b1M40545v.m40552g(C6375j.f24529R2);
        this.f1255f = drawableM40552g2;
        if (drawableM40552g2 != null) {
            drawableM40552g2.setCallback(this);
        }
        setTextOnInternal(c10154b1M40545v.m40561p(C6375j.f24474G2));
        setTextOffInternal(c10154b1M40545v.m40561p(C6375j.f24479H2));
        this.f1268s = c10154b1M40545v.m40546a(C6375j.f24489J2, true);
        this.f1260k = c10154b1M40545v.m40551f(C6375j.f24514O2, 0);
        this.f1261l = c10154b1M40545v.m40551f(C6375j.f24499L2, 0);
        this.f1262m = c10154b1M40545v.m40551f(C6375j.f24504M2, 0);
        this.f1263n = c10154b1M40545v.m40546a(C6375j.f24494K2, false);
        ColorStateList colorStateListM40548c = c10154b1M40545v.m40548c(C6375j.f24519P2);
        if (colorStateListM40548c != null) {
            this.f1251b = colorStateListM40548c;
            this.f1253d = true;
        }
        PorterDuff.Mode modeM40708e = C10181l0.m40708e(c10154b1M40545v.m40556k(C6375j.f24524Q2, -1), null);
        if (this.f1252c != modeM40708e) {
            this.f1252c = modeM40708e;
            this.f1254e = true;
        }
        if (this.f1253d || this.f1254e) {
            m1118b();
        }
        ColorStateList colorStateListM40548c2 = c10154b1M40545v.m40548c(C6375j.f24534S2);
        if (colorStateListM40548c2 != null) {
            this.f1256g = colorStateListM40548c2;
            this.f1258i = true;
        }
        PorterDuff.Mode modeM40708e2 = C10181l0.m40708e(c10154b1M40545v.m40556k(C6375j.f24539T2, -1), null);
        if (this.f1257h != modeM40708e2) {
            this.f1257h = modeM40708e2;
            this.f1259j = true;
        }
        if (this.f1258i || this.f1259j) {
            m1119c();
        }
        int iM40559n = c10154b1M40545v.m40559n(C6375j.f24509N2, 0);
        if (iM40559n != 0) {
            m1128m(context, iM40559n);
        }
        C10153b0 c10153b0 = new C10153b0(this);
        this.f1246O = c10153b0;
        c10153b0.m40522m(attributeSet, i10);
        c10154b1M40545v.m40566x();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1270u = viewConfiguration.getScaledTouchSlop();
        this.f1274y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m40741c(attributeSet, i10);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
