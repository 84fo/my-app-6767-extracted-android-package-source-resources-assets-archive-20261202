package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.AbstractC0362b;
import androidx.core.view.C0400o0;
import p183i.C6369d;
import p183i.C6371f;
import p183i.C6372g;
import p183i.C6373h;
import p183i.C6375j;
import p352p.InterfaceC9816f;
import p371q.AbstractViewOnTouchListenerC10187o0;
import p371q.C10154b1;
import p371q.C10155c;
import p371q.C10189p0;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final C0253f f1104a;

    /* JADX INFO: renamed from: b */
    public final ViewOnClickListenerC0254g f1105b;

    /* JADX INFO: renamed from: c */
    public final View f1106c;

    /* JADX INFO: renamed from: d */
    public final Drawable f1107d;

    /* JADX INFO: renamed from: e */
    public final FrameLayout f1108e;

    /* JADX INFO: renamed from: f */
    public final ImageView f1109f;

    /* JADX INFO: renamed from: g */
    public final FrameLayout f1110g;

    /* JADX INFO: renamed from: h */
    public final ImageView f1111h;

    /* JADX INFO: renamed from: i */
    public final int f1112i;

    /* JADX INFO: renamed from: j */
    public AbstractC0362b f1113j;

    /* JADX INFO: renamed from: k */
    public final DataSetObserver f1114k;

    /* JADX INFO: renamed from: l */
    public final ViewTreeObserver.OnGlobalLayoutListener f1115l;

    /* JADX INFO: renamed from: m */
    public C10189p0 f1116m;

    /* JADX INFO: renamed from: n */
    public PopupWindow.OnDismissListener f1117n;

    /* JADX INFO: renamed from: o */
    public boolean f1118o;

    /* JADX INFO: renamed from: p */
    public int f1119p;

    /* JADX INFO: renamed from: q */
    public boolean f1120q;

    /* JADX INFO: renamed from: r */
    public int f1121r;

    public static class InnerLayout extends LinearLayout {

        /* JADX INFO: renamed from: a */
        public static final int[] f1122a = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            C10154b1 c10154b1M40544u = C10154b1.m40544u(context, attributeSet, f1122a);
            setBackgroundDrawable(c10154b1M40544u.m40552g(0));
            c10154b1M40544u.m40566x();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActivityChooserView$a */
    public class C0248a extends DataSetObserver {
        public C0248a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.f1104a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.f1104a.notifyDataSetInvalidated();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActivityChooserView$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC0249b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC0249b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ActivityChooserView.this.m1036b()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().show();
                AbstractC0362b abstractC0362b = ActivityChooserView.this.f1113j;
                if (abstractC0362b != null) {
                    abstractC0362b.m2056k(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActivityChooserView$c */
    public class C0250c extends View.AccessibilityDelegate {
        public C0250c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            C13038p.m49708O0(accessibilityNodeInfo).m49768i0(true);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActivityChooserView$d */
    public class C0251d extends AbstractViewOnTouchListenerC10187o0 {
        public C0251d(View view) {
            super(view);
        }

        @Override // p371q.AbstractViewOnTouchListenerC10187o0
        /* JADX INFO: renamed from: b */
        public InterfaceC9816f mo809b() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // p371q.AbstractViewOnTouchListenerC10187o0
        /* JADX INFO: renamed from: c */
        public boolean mo810c() {
            ActivityChooserView.this.m1037c();
            return true;
        }

        @Override // p371q.AbstractViewOnTouchListenerC10187o0
        /* JADX INFO: renamed from: d */
        public boolean mo1040d() {
            ActivityChooserView.this.m1035a();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActivityChooserView$e */
    public class C0252e extends DataSetObserver {
        public C0252e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.m1039e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActivityChooserView$f */
    public class C0253f extends BaseAdapter {

        /* JADX INFO: renamed from: a */
        public C10155c f1128a;

        /* JADX INFO: renamed from: b */
        public int f1129b = 4;

        /* JADX INFO: renamed from: c */
        public boolean f1130c;

        /* JADX INFO: renamed from: d */
        public boolean f1131d;

        /* JADX INFO: renamed from: e */
        public boolean f1132e;

        public C0253f() {
        }

        /* JADX INFO: renamed from: a */
        public int m1041a() {
            return this.f1128a.m40572f();
        }

        /* JADX INFO: renamed from: b */
        public C10155c m1042b() {
            return this.f1128a;
        }

        /* JADX INFO: renamed from: c */
        public ResolveInfo m1043c() {
            return this.f1128a.m40574h();
        }

        /* JADX INFO: renamed from: d */
        public int m1044d() {
            return this.f1128a.m40575i();
        }

        /* JADX INFO: renamed from: e */
        public boolean m1045e() {
            return this.f1130c;
        }

        /* JADX INFO: renamed from: f */
        public int m1046f() {
            int i10 = this.f1129b;
            this.f1129b = Integer.MAX_VALUE;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = getCount();
            int iMax = 0;
            View view = null;
            for (int i11 = 0; i11 < count; i11++) {
                view = getView(i11, view, null);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, view.getMeasuredWidth());
            }
            this.f1129b = i10;
            return iMax;
        }

        /* JADX INFO: renamed from: g */
        public void m1047g(C10155c c10155c) {
            C10155c c10155cM1042b = ActivityChooserView.this.f1104a.m1042b();
            if (c10155cM1042b != null && ActivityChooserView.this.isShown()) {
                c10155cM1042b.unregisterObserver(ActivityChooserView.this.f1114k);
            }
            this.f1128a = c10155c;
            if (c10155c != null && ActivityChooserView.this.isShown()) {
                c10155c.registerObserver(ActivityChooserView.this.f1114k);
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int iM40572f = this.f1128a.m40572f();
            if (!this.f1130c && this.f1128a.m40574h() != null) {
                iM40572f--;
            }
            int iMin = Math.min(iM40572f, this.f1129b);
            return this.f1132e ? iMin + 1 : iMin;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (!this.f1130c && this.f1128a.m40574h() != null) {
                i10++;
            }
            return this.f1128a.m40571e(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i10) {
            return (this.f1132e && i10 == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View viewInflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C6372g.f24404f, viewGroup, false);
                viewInflate.setId(1);
                ((TextView) viewInflate.findViewById(C6371f.f24369R)).setText(ActivityChooserView.this.getContext().getString(C6373h.f24421b));
                return viewInflate;
            }
            if (view == null || view.getId() != C6371f.f24396x) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C6372g.f24404f, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(C6371f.f24394v);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i10);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(C6371f.f24369R)).setText(resolveInfo.loadLabel(packageManager));
            if (this.f1130c && i10 == 0 && this.f1131d) {
                view.setActivated(true);
                return view;
            }
            view.setActivated(false);
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        /* JADX INFO: renamed from: h */
        public void m1048h(int i10) {
            if (this.f1129b != i10) {
                this.f1129b = i10;
                notifyDataSetChanged();
            }
        }

        /* JADX INFO: renamed from: i */
        public void m1049i(boolean z10, boolean z11) {
            if (this.f1130c == z10 && this.f1131d == z11) {
                return;
            }
            this.f1130c = z10;
            this.f1131d = z11;
            notifyDataSetChanged();
        }

        /* JADX INFO: renamed from: j */
        public void m1050j(boolean z10) {
            if (this.f1132e != z10) {
                this.f1132e = z10;
                notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActivityChooserView$g */
    public class ViewOnClickListenerC0254g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        public ViewOnClickListenerC0254g() {
        }

        /* JADX INFO: renamed from: a */
        public final void m1051a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f1117n;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f1110g) {
                if (view != activityChooserView.f1108e) {
                    throw new IllegalArgumentException();
                }
                activityChooserView.f1118o = false;
                activityChooserView.m1038d(activityChooserView.f1119p);
                return;
            }
            activityChooserView.m1035a();
            Intent intentM40569b = ActivityChooserView.this.f1104a.m1042b().m40569b(ActivityChooserView.this.f1104a.m1042b().m40573g(ActivityChooserView.this.f1104a.m1043c()));
            if (intentM40569b != null) {
                intentM40569b.addFlags(524288);
                ActivityChooserView.this.getContext().startActivity(intentM40569b);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            m1051a();
            AbstractC0362b abstractC0362b = ActivityChooserView.this.f1113j;
            if (abstractC0362b != null) {
                abstractC0362b.m2056k(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            int itemViewType = ((C0253f) adapterView.getAdapter()).getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.m1038d(Integer.MAX_VALUE);
                return;
            }
            ActivityChooserView.this.m1035a();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (activityChooserView.f1118o) {
                if (i10 > 0) {
                    activityChooserView.f1104a.m1042b().m40581o(i10);
                    return;
                }
                return;
            }
            if (!activityChooserView.f1104a.m1045e()) {
                i10++;
            }
            Intent intentM40569b = ActivityChooserView.this.f1104a.m1042b().m40569b(i10);
            if (intentM40569b != null) {
                intentM40569b.addFlags(524288);
                ActivityChooserView.this.getContext().startActivity(intentM40569b);
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f1110g) {
                throw new IllegalArgumentException();
            }
            if (activityChooserView.f1104a.getCount() > 0) {
                ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                activityChooserView2.f1118o = true;
                activityChooserView2.m1038d(activityChooserView2.f1119p);
            }
            return true;
        }
    }

    public ActivityChooserView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public boolean m1035a() {
        if (!m1036b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f1115l);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m1036b() {
        return getListPopupWindow().mo841a();
    }

    /* JADX INFO: renamed from: c */
    public boolean m1037c() {
        if (m1036b() || !this.f1120q) {
            return false;
        }
        this.f1118o = false;
        m1038d(this.f1119p);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: d */
    public void m1038d(int i10) {
        if (this.f1104a.m1042b() == null) {
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.f1115l);
        ?? r10 = this.f1110g.getVisibility() == 0 ? 1 : 0;
        int iM1041a = this.f1104a.m1041a();
        if (i10 == Integer.MAX_VALUE || iM1041a <= i10 + r10) {
            this.f1104a.m1050j(false);
            this.f1104a.m1048h(i10);
        } else {
            this.f1104a.m1050j(true);
            this.f1104a.m1048h(i10 - 1);
        }
        C10189p0 listPopupWindow = getListPopupWindow();
        if (listPopupWindow.mo841a()) {
            return;
        }
        if (this.f1118o || r10 == 0) {
            this.f1104a.m1049i(true, r10);
        } else {
            this.f1104a.m1049i(false, false);
        }
        listPopupWindow.m40770E(Math.min(this.f1104a.m1046f(), this.f1112i));
        listPopupWindow.show();
        AbstractC0362b abstractC0362b = this.f1113j;
        if (abstractC0362b != null) {
            abstractC0362b.m2056k(true);
        }
        listPopupWindow.mo846o().setContentDescription(getContext().getString(C6373h.f24422c));
        listPopupWindow.mo846o().setSelector(new ColorDrawable(0));
    }

    /* JADX INFO: renamed from: e */
    public void m1039e() {
        if (this.f1104a.getCount() > 0) {
            this.f1108e.setEnabled(true);
        } else {
            this.f1108e.setEnabled(false);
        }
        int iM1041a = this.f1104a.m1041a();
        int iM1044d = this.f1104a.m1044d();
        if (iM1041a == 1 || (iM1041a > 1 && iM1044d > 0)) {
            this.f1110g.setVisibility(0);
            ResolveInfo resolveInfoM1043c = this.f1104a.m1043c();
            PackageManager packageManager = getContext().getPackageManager();
            this.f1111h.setImageDrawable(resolveInfoM1043c.loadIcon(packageManager));
            if (this.f1121r != 0) {
                this.f1110g.setContentDescription(getContext().getString(this.f1121r, resolveInfoM1043c.loadLabel(packageManager)));
            }
        } else {
            this.f1110g.setVisibility(8);
        }
        if (this.f1110g.getVisibility() == 0) {
            this.f1106c.setBackgroundDrawable(this.f1107d);
        } else {
            this.f1106c.setBackgroundDrawable(null);
        }
    }

    public C10155c getDataModel() {
        return this.f1104a.m1042b();
    }

    public C10189p0 getListPopupWindow() {
        if (this.f1116m == null) {
            C10189p0 c10189p0 = new C10189p0(getContext());
            this.f1116m = c10189p0;
            c10189p0.mo40789m(this.f1104a);
            this.f1116m.m40768C(this);
            this.f1116m.m40774I(true);
            this.f1116m.m40776K(this.f1105b);
            this.f1116m.m40775J(this.f1105b);
        }
        return this.f1116m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C10155c c10155cM1042b = this.f1104a.m1042b();
        if (c10155cM1042b != null) {
            c10155cM1042b.registerObserver(this.f1114k);
        }
        this.f1120q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C10155c c10155cM1042b = this.f1104a.m1042b();
        if (c10155cM1042b != null) {
            c10155cM1042b.unregisterObserver(this.f1114k);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f1115l);
        }
        if (m1036b()) {
            m1035a();
        }
        this.f1120q = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f1106c.layout(0, 0, i12 - i10, i13 - i11);
        if (m1036b()) {
            return;
        }
        m1035a();
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        View view = this.f1106c;
        if (this.f1110g.getVisibility() != 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11), 1073741824);
        }
        measureChild(view, i10, i11);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(C10155c c10155c) {
        this.f1104a.m1047g(c10155c);
        if (m1036b()) {
            m1035a();
            m1037c();
        }
    }

    public void setDefaultActionButtonContentDescription(int i10) {
        this.f1121r = i10;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i10) {
        this.f1109f.setContentDescription(getContext().getString(i10));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f1109f.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i10) {
        this.f1119p = i10;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f1117n = onDismissListener;
    }

    public void setProvider(AbstractC0362b abstractC0362b) {
        this.f1113j = abstractC0362b;
    }

    public ActivityChooserView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1114k = new C0248a();
        this.f1115l = new ViewTreeObserverOnGlobalLayoutListenerC0249b();
        this.f1119p = 4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6375j.f24461E, i10, 0);
        C0400o0.m2279k0(this, context, C6375j.f24461E, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        this.f1119p = typedArrayObtainStyledAttributes.getInt(C6375j.f24471G, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C6375j.f24466F);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(C6372g.f24403e, (ViewGroup) this, true);
        ViewOnClickListenerC0254g viewOnClickListenerC0254g = new ViewOnClickListenerC0254g();
        this.f1105b = viewOnClickListenerC0254g;
        View viewFindViewById = findViewById(C6371f.f24382j);
        this.f1106c = viewFindViewById;
        this.f1107d = viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(C6371f.f24390r);
        this.f1110g = frameLayout;
        frameLayout.setOnClickListener(viewOnClickListenerC0254g);
        frameLayout.setOnLongClickListener(viewOnClickListenerC0254g);
        this.f1111h = (ImageView) frameLayout.findViewById(C6371f.f24395w);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(C6371f.f24392t);
        frameLayout2.setOnClickListener(viewOnClickListenerC0254g);
        frameLayout2.setAccessibilityDelegate(new C0250c());
        frameLayout2.setOnTouchListener(new C0251d(frameLayout2));
        this.f1108e = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(C6371f.f24395w);
        this.f1109f = imageView;
        imageView.setImageDrawable(drawable);
        C0253f c0253f = new C0253f();
        this.f1104a = c0253f;
        c0253f.registerDataSetObserver(new C0252e());
        Resources resources = context.getResources();
        this.f1112i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C6369d.f24299d));
    }
}
