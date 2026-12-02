package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import p183i.C6366a;
import p183i.C6371f;
import p183i.C6372g;
import p183i.C6375j;
import p371q.C10154b1;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC0232j.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a */
    public C0229g f841a;

    /* JADX INFO: renamed from: b */
    public ImageView f842b;

    /* JADX INFO: renamed from: c */
    public RadioButton f843c;

    /* JADX INFO: renamed from: d */
    public TextView f844d;

    /* JADX INFO: renamed from: e */
    public CheckBox f845e;

    /* JADX INFO: renamed from: f */
    public TextView f846f;

    /* JADX INFO: renamed from: g */
    public ImageView f847g;

    /* JADX INFO: renamed from: h */
    public ImageView f848h;

    /* JADX INFO: renamed from: i */
    public LinearLayout f849i;

    /* JADX INFO: renamed from: j */
    public Drawable f850j;

    /* JADX INFO: renamed from: k */
    public int f851k;

    /* JADX INFO: renamed from: l */
    public Context f852l;

    /* JADX INFO: renamed from: m */
    public boolean f853m;

    /* JADX INFO: renamed from: n */
    public Drawable f854n;

    /* JADX INFO: renamed from: o */
    public boolean f855o;

    /* JADX INFO: renamed from: p */
    public LayoutInflater f856p;

    /* JADX INFO: renamed from: q */
    public boolean f857q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24249F);
    }

    private LayoutInflater getInflater() {
        if (this.f856p == null) {
            this.f856p = LayoutInflater.from(getContext());
        }
        return this.f856p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f847g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m814a(View view) {
        m815b(view, -1);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f848h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f848h.getLayoutParams();
        rect.top += this.f848h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: b */
    public final void m815b(View view, int i10) {
        LinearLayout linearLayout = this.f849i;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j.a
    /* JADX INFO: renamed from: c */
    public void mo804c(C0229g c0229g, int i10) {
        this.f841a = c0229g;
        setVisibility(c0229g.isVisible() ? 0 : 8);
        setTitle(c0229g.m939i(this));
        setCheckable(c0229g.isCheckable());
        m819h(c0229g.m930A(), c0229g.m937g());
        setIcon(c0229g.getIcon());
        setEnabled(c0229g.isEnabled());
        setSubMenuArrowVisible(c0229g.hasSubMenu());
        setContentDescription(c0229g.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j.a
    /* JADX INFO: renamed from: d */
    public boolean mo805d() {
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m816e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(C6372g.f24408j, (ViewGroup) this, false);
        this.f845e = checkBox;
        m814a(checkBox);
    }

    /* JADX INFO: renamed from: f */
    public final void m817f() {
        ImageView imageView = (ImageView) getInflater().inflate(C6372g.f24409k, (ViewGroup) this, false);
        this.f842b = imageView;
        m815b(imageView, 0);
    }

    /* JADX INFO: renamed from: g */
    public final void m818g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(C6372g.f24411m, (ViewGroup) this, false);
        this.f843c = radioButton;
        m814a(radioButton);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0232j.a
    public C0229g getItemData() {
        return this.f841a;
    }

    /* JADX INFO: renamed from: h */
    public void m819h(boolean z10, char c10) {
        int i10 = (z10 && this.f841a.m930A()) ? 0 : 8;
        if (i10 == 0) {
            this.f846f.setText(this.f841a.m938h());
        }
        if (this.f846f.getVisibility() != i10) {
            this.f846f.setVisibility(i10);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f850j);
        TextView textView = (TextView) findViewById(C6371f.f24369R);
        this.f844d = textView;
        int i10 = this.f851k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f852l, i10);
        }
        this.f846f = (TextView) findViewById(C6371f.f24362K);
        ImageView imageView = (ImageView) findViewById(C6371f.f24365N);
        this.f847g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f854n);
        }
        this.f848h = (ImageView) findViewById(C6371f.f24393u);
        this.f849i = (LinearLayout) findViewById(C6371f.f24385m);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f842b != null && this.f853m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f842b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f843c == null && this.f845e == null) {
            return;
        }
        if (this.f841a.m943m()) {
            if (this.f843c == null) {
                m818g();
            }
            compoundButton = this.f843c;
            view = this.f845e;
        } else {
            if (this.f845e == null) {
                m816e();
            }
            compoundButton = this.f845e;
            view = this.f843c;
        }
        if (z10) {
            compoundButton.setChecked(this.f841a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f845e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f843c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f841a.m943m()) {
            if (this.f843c == null) {
                m818g();
            }
            compoundButton = this.f843c;
        } else {
            if (this.f845e == null) {
                m816e();
            }
            compoundButton = this.f845e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f857q = z10;
        this.f853m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f848h;
        if (imageView != null) {
            imageView.setVisibility((this.f855o || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.f841a.m956z() || this.f857q;
        if (z10 || this.f853m) {
            ImageView imageView = this.f842b;
            if (imageView == null && drawable == null && !this.f853m) {
                return;
            }
            if (imageView == null) {
                m817f();
            }
            if (drawable == null && !this.f853m) {
                this.f842b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f842b;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f842b.getVisibility() != 0) {
                this.f842b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f844d.getVisibility() != 8) {
                this.f844d.setVisibility(8);
            }
        } else {
            this.f844d.setText(charSequence);
            if (this.f844d.getVisibility() != 0) {
                this.f844d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        C10154b1 c10154b1M40545v = C10154b1.m40545v(getContext(), attributeSet, C6375j.f24547V1, i10, 0);
        this.f850j = c10154b1M40545v.m40552g(C6375j.f24555X1);
        this.f851k = c10154b1M40545v.m40559n(C6375j.f24551W1, -1);
        this.f853m = c10154b1M40545v.m40546a(C6375j.f24559Y1, false);
        this.f852l = context;
        this.f854n = c10154b1M40545v.m40552g(C6375j.f24563Z1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, C6366a.f24246C, 0);
        this.f855o = typedArrayObtainStyledAttributes.hasValue(0);
        c10154b1M40545v.m40566x();
        typedArrayObtainStyledAttributes.recycle();
    }
}
