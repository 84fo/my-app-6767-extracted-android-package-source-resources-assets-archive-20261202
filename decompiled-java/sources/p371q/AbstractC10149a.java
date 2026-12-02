package p371q;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.C0287a;
import androidx.core.view.C0400o0;
import androidx.core.view.C0420y0;
import androidx.core.view.InterfaceC0422z0;
import p183i.C6366a;
import p183i.C6375j;

/* JADX INFO: renamed from: q.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10149a extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final a f38128a;

    /* JADX INFO: renamed from: b */
    public final Context f38129b;

    /* JADX INFO: renamed from: c */
    public ActionMenuView f38130c;

    /* JADX INFO: renamed from: d */
    public C0287a f38131d;

    /* JADX INFO: renamed from: e */
    public int f38132e;

    /* JADX INFO: renamed from: f */
    public C0420y0 f38133f;

    /* JADX INFO: renamed from: g */
    public boolean f38134g;

    /* JADX INFO: renamed from: h */
    public boolean f38135h;

    /* JADX INFO: renamed from: q.a$a */
    public class a implements InterfaceC0422z0 {

        /* JADX INFO: renamed from: a */
        public boolean f38136a = false;

        /* JADX INFO: renamed from: b */
        public int f38137b;

        public a() {
        }

        @Override // androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: a */
        public void mo1273a(View view) {
            this.f38136a = true;
        }

        @Override // androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: b */
        public void mo1274b(View view) {
            if (this.f38136a) {
                return;
            }
            AbstractC10149a abstractC10149a = AbstractC10149a.this;
            abstractC10149a.f38133f = null;
            AbstractC10149a.super.setVisibility(this.f38137b);
        }

        @Override // androidx.core.view.InterfaceC0422z0
        /* JADX INFO: renamed from: c */
        public void mo1275c(View view) {
            AbstractC10149a.super.setVisibility(0);
            this.f38136a = false;
        }

        /* JADX INFO: renamed from: d */
        public a m40502d(C0420y0 c0420y0, int i10) {
            AbstractC10149a.this.f38133f = c0420y0;
            this.f38137b = i10;
            return this;
        }
    }

    public AbstractC10149a(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: d */
    public static int m40499d(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    /* JADX INFO: renamed from: c */
    public int m40500c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    /* JADX INFO: renamed from: e */
    public int m40501e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    /* JADX INFO: renamed from: f */
    public C0420y0 mo976f(int i10, long j10) {
        C0420y0 c0420y0 = this.f38133f;
        if (c0420y0 != null) {
            c0420y0.m2469c();
        }
        if (i10 != 0) {
            C0420y0 c0420y0M2468b = C0400o0.m2266e(this).m2468b(0.0f);
            c0420y0M2468b.m2471e(j10);
            c0420y0M2468b.m2473g(this.f38128a.m40502d(c0420y0M2468b, i10));
            return c0420y0M2468b;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C0420y0 c0420y0M2468b2 = C0400o0.m2266e(this).m2468b(1.0f);
        c0420y0M2468b2.m2471e(j10);
        c0420y0M2468b2.m2473g(this.f38128a.m40502d(c0420y0M2468b2, i10));
        return c0420y0M2468b2;
    }

    public int getAnimatedVisibility() {
        return this.f38133f != null ? this.f38128a.f38137b : getVisibility();
    }

    public int getContentHeight() {
        return this.f38132e;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, C6375j.f24565a, C6366a.f24263c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(C6375j.f24610j, 0));
        typedArrayObtainStyledAttributes.recycle();
        C0287a c0287a = this.f38131d;
        if (c0287a != null) {
            c0287a.m1205G(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f38135h = false;
        }
        if (!this.f38135h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f38135h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f38135h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f38134g = false;
        }
        if (!this.f38134g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f38134g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f38134g = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f38132e = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            C0420y0 c0420y0 = this.f38133f;
            if (c0420y0 != null) {
                c0420y0.m2469c();
            }
            super.setVisibility(i10);
        }
    }

    public AbstractC10149a(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f38128a = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C6366a.f24261a, typedValue, true) || typedValue.resourceId == 0) {
            this.f38129b = context;
        } else {
            this.f38129b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
