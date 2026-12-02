package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.ActionMenuView;
import p183i.C6375j;
import p352p.InterfaceC9816f;
import p371q.AbstractViewOnTouchListenerC10187o0;
import p371q.C10156c0;
import p371q.C10166f1;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C10156c0 implements InterfaceC0232j.a, View.OnClickListener, ActionMenuView.InterfaceC0243a {

    /* JADX INFO: renamed from: h */
    public C0229g f826h;

    /* JADX INFO: renamed from: i */
    public CharSequence f827i;

    /* JADX INFO: renamed from: j */
    public Drawable f828j;

    /* JADX INFO: renamed from: k */
    public C0227e.b f829k;

    /* JADX INFO: renamed from: l */
    public AbstractViewOnTouchListenerC10187o0 f830l;

    /* JADX INFO: renamed from: m */
    public AbstractC0222b f831m;

    /* JADX INFO: renamed from: n */
    public boolean f832n;

    /* JADX INFO: renamed from: o */
    public boolean f833o;

    /* JADX INFO: renamed from: p */
    public int f834p;

    /* JADX INFO: renamed from: q */
    public int f835q;

    /* JADX INFO: renamed from: r */
    public int f836r;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    public class C0221a extends AbstractViewOnTouchListenerC10187o0 {
        public C0221a() {
            super(ActionMenuItemView.this);
        }

        @Override // p371q.AbstractViewOnTouchListenerC10187o0
        /* JADX INFO: renamed from: b */
        public InterfaceC9816f mo809b() {
            AbstractC0222b abstractC0222b = ActionMenuItemView.this.f831m;
            if (abstractC0222b != null) {
                return abstractC0222b.mo811a();
            }
            return null;
        }

        @Override // p371q.AbstractViewOnTouchListenerC10187o0
        /* JADX INFO: renamed from: c */
        public boolean mo810c() {
            InterfaceC9816f interfaceC9816fMo809b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C0227e.b bVar = actionMenuItemView.f829k;
            return bVar != null && bVar.mo813b(actionMenuItemView.f826h) && (interfaceC9816fMo809b = mo809b()) != null && interfaceC9816fMo809b.mo841a();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    public static abstract class AbstractC0222b {
        /* JADX INFO: renamed from: a */
        public abstract InterfaceC9816f mo811a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0243a
    /* JADX INFO: renamed from: a */
    public boolean mo802a() {
        return m806s();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0243a
    /* JADX INFO: renamed from: b */
    public boolean mo803b() {
        return m806s() && this.f826h.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j.a
    /* JADX INFO: renamed from: c */
    public void mo804c(C0229g c0229g, int i10) {
        this.f826h = c0229g;
        setIcon(c0229g.getIcon());
        setTitle(c0229g.m939i(this));
        setId(c0229g.getItemId());
        setVisibility(c0229g.isVisible() ? 0 : 8);
        setEnabled(c0229g.isEnabled());
        if (c0229g.hasSubMenu() && this.f830l == null) {
            this.f830l = new C0221a();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j.a
    /* JADX INFO: renamed from: d */
    public boolean mo805d() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j.a
    public C0229g getItemData() {
        return this.f826h;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0227e.b bVar = this.f829k;
        if (bVar != null) {
            bVar.mo813b(this.f826h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f832n = m807t();
        m808u();
    }

    @Override // p371q.C10156c0, android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        boolean zM806s = m806s();
        if (zM806s && (i12 = this.f835q) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f834p) : this.f834p;
        if (mode != 1073741824 && this.f834p > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i11);
        }
        if (zM806s || this.f828j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f828j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC10187o0 abstractViewOnTouchListenerC10187o0;
        if (this.f826h.hasSubMenu() && (abstractViewOnTouchListenerC10187o0 = this.f830l) != null && abstractViewOnTouchListenerC10187o0.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: s */
    public boolean m806s() {
        return !TextUtils.isEmpty(getText());
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f833o != z10) {
            this.f833o = z10;
            C0229g c0229g = this.f826h;
            if (c0229g != null) {
                c0229g.m934c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f828j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f836r;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        m808u();
    }

    public void setItemInvoker(C0227e.b bVar) {
        this.f829k = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f835q = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(AbstractC0222b abstractC0222b) {
        this.f831m = abstractC0222b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f827i = charSequence;
        m808u();
    }

    /* JADX INFO: renamed from: t */
    public final boolean m807t() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            return (i10 >= 640 && i11 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    /* JADX INFO: renamed from: u */
    public final void m808u() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f827i);
        if (this.f828j != null && (!this.f826h.m931B() || (!this.f832n && !this.f833o))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f827i : null);
        CharSequence contentDescription = this.f826h.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z12 ? null : this.f826h.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f826h.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            C10166f1.m40650a(this, z12 ? null : this.f826h.getTitle());
        } else {
            C10166f1.m40650a(this, tooltipText);
        }
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f832n = m807t();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6375j.f24670v, i10, 0);
        this.f834p = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6375j.f24675w, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f836r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f835q = -1;
        setSaveEnabled(false);
    }
}
