package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import p183i.C6366a;
import p204j.AbstractC6689a;
import p319o.C9062a;
import p371q.C10154b1;
import p371q.C10156c0;
import p371q.C10166f1;
import p371q.C10190q;
import p371q.C10208z;

/* JADX INFO: renamed from: androidx.appcompat.widget.c */
/* JADX INFO: loaded from: classes.dex */
public class C0289c extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: j */
    public static final Interpolator f1380j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public Runnable f1381a;

    /* JADX INFO: renamed from: b */
    public c f1382b;

    /* JADX INFO: renamed from: c */
    public C0288b f1383c;

    /* JADX INFO: renamed from: d */
    public Spinner f1384d;

    /* JADX INFO: renamed from: e */
    public boolean f1385e;

    /* JADX INFO: renamed from: f */
    public int f1386f;

    /* JADX INFO: renamed from: g */
    public int f1387g;

    /* JADX INFO: renamed from: h */
    public int f1388h;

    /* JADX INFO: renamed from: i */
    public int f1389i;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f1390a;

        public a(View view) {
            this.f1390a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0289c.this.smoothScrollTo(this.f1390a.getLeft() - ((C0289c.this.getWidth() - this.f1390a.getWidth()) / 2), 0);
            C0289c.this.f1381a = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$b */
    public class b extends BaseAdapter {
        public b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return C0289c.this.f1383c.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return ((d) C0289c.this.f1383c.getChildAt(i10)).m1238b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                return C0289c.this.m1233c((AbstractC6689a.c) getItem(i10), true);
            }
            ((d) view).m1237a((AbstractC6689a.c) getItem(i10));
            return view;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((d) view).m1238b().m28297e();
            int childCount = C0289c.this.f1383c.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = C0289c.this.f1383c.getChildAt(i10);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$d */
    public class d extends LinearLayout {

        /* JADX INFO: renamed from: a */
        public final int[] f1394a;

        /* JADX INFO: renamed from: b */
        public AbstractC6689a.c f1395b;

        /* JADX INFO: renamed from: c */
        public TextView f1396c;

        /* JADX INFO: renamed from: d */
        public ImageView f1397d;

        /* JADX INFO: renamed from: e */
        public View f1398e;

        public d(Context context, AbstractC6689a.c cVar, boolean z10) {
            super(context, null, C6366a.f24264d);
            int[] iArr = {R.attr.background};
            this.f1394a = iArr;
            this.f1395b = cVar;
            C10154b1 c10154b1M40545v = C10154b1.m40545v(context, null, iArr, C6366a.f24264d, 0);
            if (c10154b1M40545v.m40564s(0)) {
                setBackgroundDrawable(c10154b1M40545v.m40552g(0));
            }
            c10154b1M40545v.m40566x();
            if (z10) {
                setGravity(8388627);
            }
            m1239c();
        }

        /* JADX INFO: renamed from: a */
        public void m1237a(AbstractC6689a.c cVar) {
            this.f1395b = cVar;
            m1239c();
        }

        /* JADX INFO: renamed from: b */
        public AbstractC6689a.c m1238b() {
            return this.f1395b;
        }

        /* JADX INFO: renamed from: c */
        public void m1239c() {
            AbstractC6689a.c cVar = this.f1395b;
            View viewM28294b = cVar.m28294b();
            if (viewM28294b != null) {
                ViewParent parent = viewM28294b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewM28294b);
                    }
                    addView(viewM28294b);
                }
                this.f1398e = viewM28294b;
                TextView textView = this.f1396c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1397d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1397d.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1398e;
            if (view != null) {
                removeView(view);
                this.f1398e = null;
            }
            Drawable drawableM28295c = cVar.m28295c();
            CharSequence charSequenceM28296d = cVar.m28296d();
            if (drawableM28295c != null) {
                if (this.f1397d == null) {
                    C10190q c10190q = new C10190q(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    c10190q.setLayoutParams(layoutParams);
                    addView(c10190q, 0);
                    this.f1397d = c10190q;
                }
                this.f1397d.setImageDrawable(drawableM28295c);
                this.f1397d.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1397d;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1397d.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceM28296d);
            if (zIsEmpty) {
                TextView textView2 = this.f1396c;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1396c.setText((CharSequence) null);
                }
            } else {
                if (this.f1396c == null) {
                    C10156c0 c10156c0 = new C10156c0(getContext(), null, C6366a.f24265e);
                    c10156c0.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    c10156c0.setLayoutParams(layoutParams2);
                    addView(c10156c0);
                    this.f1396c = c10156c0;
                }
                this.f1396c.setText(charSequenceM28296d);
                this.f1396c.setVisibility(0);
            }
            ImageView imageView3 = this.f1397d;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.m28293a());
            }
            C10166f1.m40650a(this, zIsEmpty ? cVar.m28293a() : null);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (C0289c.this.f1386f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = C0289c.this.f1386f;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            boolean z11 = isSelected() != z10;
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1231a(int i10) {
        View childAt = this.f1383c.getChildAt(i10);
        Runnable runnable = this.f1381a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        a aVar = new a(childAt);
        this.f1381a = aVar;
        post(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final Spinner m1232b() {
        C10208z c10208z = new C10208z(getContext(), null, C6366a.f24268h);
        c10208z.setLayoutParams(new C0288b.a(-2, -1));
        c10208z.setOnItemSelectedListener(this);
        return c10208z;
    }

    /* JADX INFO: renamed from: c */
    public d m1233c(AbstractC6689a.c cVar, boolean z10) {
        d dVar = new d(getContext(), cVar, z10);
        if (z10) {
            dVar.setBackgroundDrawable(null);
            dVar.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1388h));
            return dVar;
        }
        dVar.setFocusable(true);
        if (this.f1382b == null) {
            this.f1382b = new c();
        }
        dVar.setOnClickListener(this.f1382b);
        return dVar;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1234d() {
        Spinner spinner = this.f1384d;
        return spinner != null && spinner.getParent() == this;
    }

    /* JADX INFO: renamed from: e */
    public final void m1235e() {
        if (m1234d()) {
            return;
        }
        if (this.f1384d == null) {
            this.f1384d = m1232b();
        }
        removeView(this.f1383c);
        addView(this.f1384d, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1384d.getAdapter() == null) {
            this.f1384d.setAdapter((SpinnerAdapter) new b());
        }
        Runnable runnable = this.f1381a;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1381a = null;
        }
        this.f1384d.setSelection(this.f1389i);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1236f() {
        if (!m1234d()) {
            return false;
        }
        removeView(this.f1384d);
        addView(this.f1383c, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1384d.getSelectedItemPosition());
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1381a;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C9062a c9062aM37043b = C9062a.m37043b(getContext());
        setContentHeight(c9062aM37043b.m37048f());
        this.f1387g = c9062aM37043b.m37047e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1381a;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((d) view).m1238b().m28297e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        int childCount = this.f1383c.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1386f = -1;
        } else {
            if (childCount > 2) {
                this.f1386f = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f1386f = View.MeasureSpec.getSize(i10) / 2;
            }
            this.f1386f = Math.min(this.f1386f, this.f1387g);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1388h, 1073741824);
        if (z10 || !this.f1385e) {
            m1236f();
        } else {
            this.f1383c.measure(0, iMakeMeasureSpec);
            if (this.f1383c.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                m1235e();
            } else {
                m1236f();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f1389i);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z10) {
        this.f1385e = z10;
    }

    public void setContentHeight(int i10) {
        this.f1388h = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        this.f1389i = i10;
        int childCount = this.f1383c.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.f1383c.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                m1231a(i10);
            }
            i11++;
        }
        Spinner spinner = this.f1384d;
        if (spinner == null || i10 < 0) {
            return;
        }
        spinner.setSelection(i10);
    }
}
