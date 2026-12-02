package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0359a;
import androidx.core.view.C0400o0;
import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6834c;
import p217jc.C6835d;
import p217jc.C6837f;
import p217jc.C6839h;
import p217jc.C6841j;
import p217jc.C6842k;
import p232k.C6936a;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes2.dex */
class ClockFaceView extends C2745d implements ClockHandView.InterfaceC2736b {

    /* JADX INFO: renamed from: C */
    public final ClockHandView f10747C;

    /* JADX INFO: renamed from: D */
    public final Rect f10748D;

    /* JADX INFO: renamed from: E */
    public final RectF f10749E;

    /* JADX INFO: renamed from: F */
    public final Rect f10750F;

    /* JADX INFO: renamed from: G */
    public final SparseArray<TextView> f10751G;

    /* JADX INFO: renamed from: H */
    public final C0359a f10752H;

    /* JADX INFO: renamed from: I */
    public final int[] f10753I;

    /* JADX INFO: renamed from: J */
    public final float[] f10754J;

    /* JADX INFO: renamed from: K */
    public final int f10755K;

    /* JADX INFO: renamed from: L */
    public final int f10756L;

    /* JADX INFO: renamed from: M */
    public final int f10757M;

    /* JADX INFO: renamed from: N */
    public final int f10758N;

    /* JADX INFO: renamed from: O */
    public String[] f10759O;

    /* JADX INFO: renamed from: P */
    public float f10760P;

    /* JADX INFO: renamed from: Q */
    public final ColorStateList f10761Q;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    public class ViewTreeObserverOnPreDrawListenerC2733a implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC2733a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.mo13636H(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f10747C.m13652i()) - ClockFaceView.this.f10755K);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    public class C2734b extends C0359a {
        public C2734b() {
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            int iIntValue = ((Integer) view.getTag(C6837f.f26463r)).intValue();
            if (iIntValue > 0) {
                c13038p.m49738L0((View) ClockFaceView.this.f10751G.get(iIntValue - 1));
            }
            c13038p.m49780o0(C13038p.g.m49821b(0, 1, iIntValue, 1, false, view.isSelected()));
            c13038p.m49776m0(true);
            c13038p.m49754b(C13038p.a.f47758i);
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: j */
        public boolean mo2044j(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.mo2044j(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f10748D);
            float fCenterX = ClockFaceView.this.f10748D.centerX();
            float fCenterY = ClockFaceView.this.f10748D.centerY();
            ClockFaceView.this.f10747C.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f10747C.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26276B);
    }

    /* JADX INFO: renamed from: S */
    public static float m13635S(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    @Override // com.google.android.material.timepicker.C2745d
    /* JADX INFO: renamed from: H */
    public void mo13636H(int i10) {
        if (i10 != m13669G()) {
            super.mo13636H(i10);
            this.f10747C.m13655l(m13669G());
        }
    }

    @Override // com.google.android.material.timepicker.C2745d
    /* JADX INFO: renamed from: J */
    public void mo13637J() {
        super.mo13637J();
        for (int i10 = 0; i10 < this.f10751G.size(); i10++) {
            this.f10751G.get(i10).setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m13638P() {
        RectF rectFM13648e = this.f10747C.m13648e();
        TextView textViewM13640R = m13640R(rectFM13648e);
        for (int i10 = 0; i10 < this.f10751G.size(); i10++) {
            TextView textView = this.f10751G.get(i10);
            if (textView != null) {
                textView.setSelected(textView == textViewM13640R);
                textView.getPaint().setShader(m13639Q(rectFM13648e, textView));
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public final RadialGradient m13639Q(RectF rectF, TextView textView) {
        textView.getHitRect(this.f10748D);
        this.f10749E.set(this.f10748D);
        textView.getLineBounds(0, this.f10750F);
        RectF rectF2 = this.f10749E;
        Rect rect = this.f10750F;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f10749E)) {
            return new RadialGradient(rectF.centerX() - this.f10749E.left, rectF.centerY() - this.f10749E.top, rectF.width() * 0.5f, this.f10753I, this.f10754J, Shader.TileMode.CLAMP);
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    public final TextView m13640R(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.f10751G.size(); i10++) {
            TextView textView2 = this.f10751G.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.f10748D);
                this.f10749E.set(this.f10748D);
                this.f10749E.union(rectF);
                float fWidth = this.f10749E.width() * this.f10749E.height();
                if (fWidth < f10) {
                    textView = textView2;
                    f10 = fWidth;
                }
            }
        }
        return textView;
    }

    /* JADX INFO: renamed from: T */
    public void m13641T(String[] strArr, int i10) {
        this.f10759O = strArr;
        m13642U(i10);
    }

    /* JADX INFO: renamed from: U */
    public final void m13642U(int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f10751G.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.f10759O.length, size); i11++) {
            TextView textView = this.f10751G.get(i11);
            if (i11 >= this.f10759O.length) {
                removeView(textView);
                this.f10751G.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(C6839h.f26481g, (ViewGroup) this, false);
                    this.f10751G.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.f10759O[i11]);
                textView.setTag(C6837f.f26463r, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(C6837f.f26458m, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                C0400o0.m2283m0(textView, this.f10752H);
                textView.setTextColor(this.f10761Q);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.f10759O[i11]));
                }
            }
        }
        this.f10747C.m13659p(z10);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.InterfaceC2736b
    /* JADX INFO: renamed from: a */
    public void mo13643a(float f10, boolean z10) {
        if (Math.abs(this.f10760P - f10) > 0.001f) {
            this.f10760P = f10;
            m13638P();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C13038p.m49708O0(accessibilityNodeInfo).m49778n0(C13038p.f.m49819b(1, this.f10759O.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m13638P();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iM13635S = (int) (this.f10758N / m13635S(this.f10756L / displayMetrics.heightPixels, this.f10757M / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM13635S, 1073741824);
        setMeasuredDimension(iM13635S, iM13635S);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10748D = new Rect();
        this.f10749E = new RectF();
        this.f10750F = new Rect();
        this.f10751G = new SparseArray<>();
        this.f10754J = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26862i1, i10, C6841j.f26523C);
        Resources resources = getResources();
        ColorStateList colorStateListM24055a = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26880k1);
        this.f10761Q = colorStateListM24055a;
        LayoutInflater.from(context).inflate(C6839h.f26482h, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(C6837f.f26457l);
        this.f10747C = clockHandView;
        this.f10755K = resources.getDimensionPixelSize(C6835d.f26406w);
        int colorForState = colorStateListM24055a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM24055a.getDefaultColor());
        this.f10753I = new int[]{colorForState, colorForState, colorStateListM24055a.getDefaultColor()};
        clockHandView.m13645b(this);
        int defaultColor = C6936a.m29094a(context, C6834c.f26341f).getDefaultColor();
        ColorStateList colorStateListM24055a2 = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26871j1);
        setBackgroundColor(colorStateListM24055a2 != null ? colorStateListM24055a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC2733a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f10752H = new C2734b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, BuildConfig.FLAVOR);
        m13641T(strArr, 0);
        this.f10756L = resources.getDimensionPixelSize(C6835d.f26357L);
        this.f10757M = resources.getDimensionPixelSize(C6835d.f26358M);
        this.f10758N = resources.getDimensionPixelSize(C6835d.f26408y);
    }
}
