package p371q;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.appcompat.app.DialogInterfaceC0220a;
import p183i.C6366a;
import p183i.C6372g;
import p183i.C6375j;
import p232k.C6936a;
import p319o.C9065d;
import p352p.InterfaceC9816f;
import p549x2.C12773b;

/* JADX INFO: renamed from: q.z */
/* JADX INFO: loaded from: classes.dex */
public class C10208z extends Spinner {

    /* JADX INFO: renamed from: i */
    @SuppressLint({"ResourceType"})
    public static final int[] f38444i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a */
    public final C10161e f38445a;

    /* JADX INFO: renamed from: b */
    public final Context f38446b;

    /* JADX INFO: renamed from: c */
    public AbstractViewOnTouchListenerC10187o0 f38447c;

    /* JADX INFO: renamed from: d */
    public SpinnerAdapter f38448d;

    /* JADX INFO: renamed from: e */
    public final boolean f38449e;

    /* JADX INFO: renamed from: f */
    public h f38450f;

    /* JADX INFO: renamed from: g */
    public int f38451g;

    /* JADX INFO: renamed from: h */
    public final Rect f38452h;

    /* JADX INFO: renamed from: q.z$a */
    public class a extends AbstractViewOnTouchListenerC10187o0 {

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ f f38453j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, f fVar) {
            super(view);
            this.f38453j = fVar;
        }

        @Override // p371q.AbstractViewOnTouchListenerC10187o0
        /* JADX INFO: renamed from: b */
        public InterfaceC9816f mo809b() {
            return this.f38453j;
        }

        @Override // p371q.AbstractViewOnTouchListenerC10187o0
        /* JADX INFO: renamed from: c */
        public boolean mo810c() {
            if (C10208z.this.getInternalPopup().mo40894a()) {
                return true;
            }
            C10208z.this.m40892b();
            return true;
        }
    }

    /* JADX INFO: renamed from: q.z$b */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!C10208z.this.getInternalPopup().mo40894a()) {
                C10208z.this.m40892b();
            }
            ViewTreeObserver viewTreeObserver = C10208z.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: renamed from: q.z$c */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static void m40893a(@NonNull ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (C12773b.m48572a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: q.z$d */
    public class d implements h, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        public DialogInterfaceC0220a f38456a;

        /* JADX INFO: renamed from: b */
        public ListAdapter f38457b;

        /* JADX INFO: renamed from: c */
        public CharSequence f38458c;

        public d() {
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: a */
        public boolean mo40894a() {
            DialogInterfaceC0220a dialogInterfaceC0220a = this.f38456a;
            if (dialogInterfaceC0220a != null) {
                return dialogInterfaceC0220a.isShowing();
            }
            return false;
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: b */
        public void mo40895b(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: c */
        public int mo40896c() {
            return 0;
        }

        @Override // p371q.C10208z.h
        public void dismiss() {
            DialogInterfaceC0220a dialogInterfaceC0220a = this.f38456a;
            if (dialogInterfaceC0220a != null) {
                dialogInterfaceC0220a.dismiss();
                this.f38456a = null;
            }
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: e */
        public void mo40897e(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: f */
        public CharSequence mo40898f() {
            return this.f38458c;
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: g */
        public Drawable mo40899g() {
            return null;
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: h */
        public void mo40900h(CharSequence charSequence) {
            this.f38458c = charSequence;
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: i */
        public void mo40901i(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: j */
        public void mo40902j(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: k */
        public void mo40903k(int i10, int i11) {
            if (this.f38457b == null) {
                return;
            }
            DialogInterfaceC0220a.a aVar = new DialogInterfaceC0220a.a(C10208z.this.getPopupContext());
            CharSequence charSequence = this.f38458c;
            if (charSequence != null) {
                aVar.m800q(charSequence);
            }
            DialogInterfaceC0220a dialogInterfaceC0220aM784a = aVar.m798o(this.f38457b, C10208z.this.getSelectedItemPosition(), this).m784a();
            this.f38456a = dialogInterfaceC0220aM784a;
            ListView listViewM779q = dialogInterfaceC0220aM784a.m779q();
            listViewM779q.setTextDirection(i10);
            listViewM779q.setTextAlignment(i11);
            this.f38456a.show();
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: l */
        public int mo40904l() {
            return 0;
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: m */
        public void mo40789m(ListAdapter listAdapter) {
            this.f38457b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            C10208z.this.setSelection(i10);
            if (C10208z.this.getOnItemClickListener() != null) {
                C10208z.this.performItemClick(null, i10, this.f38457b.getItemId(i10));
            }
            dismiss();
        }
    }

    /* JADX INFO: renamed from: q.z$e */
    public static class e implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a */
        public SpinnerAdapter f38460a;

        /* JADX INFO: renamed from: b */
        public ListAdapter f38461b;

        public e(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f38460a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f38461b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    c.m40893a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof InterfaceC10205x0) {
                    InterfaceC10205x0 interfaceC10205x0 = (InterfaceC10205x0) spinnerAdapter;
                    if (interfaceC10205x0.getDropDownViewTheme() == null) {
                        interfaceC10205x0.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f38461b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f38460a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f38460a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f38460a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f38460a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f38460a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f38461b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f38460a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f38460a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: q.z$f */
    public class f extends C10189p0 implements h {

        /* JADX INFO: renamed from: I */
        public CharSequence f38462I;

        /* JADX INFO: renamed from: J */
        public ListAdapter f38463J;

        /* JADX INFO: renamed from: K */
        public final Rect f38464K;

        /* JADX INFO: renamed from: L */
        public int f38465L;

        /* JADX INFO: renamed from: q.z$f$a */
        public class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C10208z f38467a;

            public a(C10208z c10208z) {
                this.f38467a = c10208z;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                C10208z.this.setSelection(i10);
                if (C10208z.this.getOnItemClickListener() != null) {
                    f fVar = f.this;
                    C10208z.this.performItemClick(view, i10, fVar.f38463J.getItemId(i10));
                }
                f.this.dismiss();
            }
        }

        /* JADX INFO: renamed from: q.z$f$b */
        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                f fVar = f.this;
                if (!fVar.m40908U(C10208z.this)) {
                    f.this.dismiss();
                } else {
                    f.this.m40906S();
                    f.super.show();
                }
            }
        }

        /* JADX INFO: renamed from: q.z$f$c */
        public class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f38470a;

            public c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f38470a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = C10208z.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f38470a);
                }
            }
        }

        public f(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f38464K = new Rect();
            m40768C(C10208z.this);
            m40774I(true);
            m40780O(0);
            m40776K(new a(C10208z.this));
        }

        /* JADX INFO: renamed from: S */
        public void m40906S() {
            int i10;
            Drawable drawableM40786g = m40786g();
            if (drawableM40786g != null) {
                drawableM40786g.getPadding(C10208z.this.f38452h);
                i10 = C10172h1.m40656b(C10208z.this) ? C10208z.this.f38452h.right : -C10208z.this.f38452h.left;
            } else {
                Rect rect = C10208z.this.f38452h;
                rect.right = 0;
                rect.left = 0;
                i10 = 0;
            }
            int paddingLeft = C10208z.this.getPaddingLeft();
            int paddingRight = C10208z.this.getPaddingRight();
            int width = C10208z.this.getWidth();
            C10208z c10208z = C10208z.this;
            int i11 = c10208z.f38451g;
            if (i11 == -2) {
                int iM40891a = c10208z.m40891a((SpinnerAdapter) this.f38463J, m40786g());
                int i12 = C10208z.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = C10208z.this.f38452h;
                int i13 = (i12 - rect2.left) - rect2.right;
                if (iM40891a > i13) {
                    iM40891a = i13;
                }
                m40770E(Math.max(iM40891a, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                m40770E((width - paddingLeft) - paddingRight);
            } else {
                m40770E(i11);
            }
            m40785e(C10172h1.m40656b(C10208z.this) ? i10 + (((width - paddingRight) - m40799y()) - m40907T()) : i10 + paddingLeft + m40907T());
        }

        /* JADX INFO: renamed from: T */
        public int m40907T() {
            return this.f38465L;
        }

        /* JADX INFO: renamed from: U */
        public boolean m40908U(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.f38464K);
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: f */
        public CharSequence mo40898f() {
            return this.f38462I;
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: h */
        public void mo40900h(CharSequence charSequence) {
            this.f38462I = charSequence;
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: j */
        public void mo40902j(int i10) {
            this.f38465L = i10;
        }

        @Override // p371q.C10208z.h
        /* JADX INFO: renamed from: k */
        public void mo40903k(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean zMo841a = mo841a();
            m40906S();
            m40773H(2);
            super.show();
            ListView listViewMo846o = mo846o();
            listViewMo846o.setChoiceMode(1);
            listViewMo846o.setTextDirection(i10);
            listViewMo846o.setTextAlignment(i11);
            m40781P(C10208z.this.getSelectedItemPosition());
            if (zMo841a || (viewTreeObserver = C10208z.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            m40775J(new c(bVar));
        }

        @Override // p371q.C10189p0, p371q.C10208z.h
        /* JADX INFO: renamed from: m */
        public void mo40789m(ListAdapter listAdapter) {
            super.mo40789m(listAdapter);
            this.f38463J = listAdapter;
        }
    }

    /* JADX INFO: renamed from: q.z$g */
    public static class g extends View.BaseSavedState {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public boolean f38472a;

        /* JADX INFO: renamed from: q.z$g$a */
        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f38472a ? (byte) 1 : (byte) 0);
        }

        public g(Parcel parcel) {
            super(parcel);
            this.f38472a = parcel.readByte() != 0;
        }
    }

    /* JADX INFO: renamed from: q.z$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        boolean mo40894a();

        /* JADX INFO: renamed from: b */
        void mo40895b(Drawable drawable);

        /* JADX INFO: renamed from: c */
        int mo40896c();

        void dismiss();

        /* JADX INFO: renamed from: e */
        void mo40897e(int i10);

        /* JADX INFO: renamed from: f */
        CharSequence mo40898f();

        /* JADX INFO: renamed from: g */
        Drawable mo40899g();

        /* JADX INFO: renamed from: h */
        void mo40900h(CharSequence charSequence);

        /* JADX INFO: renamed from: i */
        void mo40901i(int i10);

        /* JADX INFO: renamed from: j */
        void mo40902j(int i10);

        /* JADX INFO: renamed from: k */
        void mo40903k(int i10, int i11);

        /* JADX INFO: renamed from: l */
        int mo40904l();

        /* JADX INFO: renamed from: m */
        void mo40789m(ListAdapter listAdapter);
    }

    public C10208z(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24256M);
    }

    /* JADX INFO: renamed from: a */
    public int m40891a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f38452h);
        Rect rect = this.f38452h;
        return iMax2 + rect.left + rect.right;
    }

    /* JADX INFO: renamed from: b */
    public void m40892b() {
        this.f38450f.mo40903k(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10161e c10161e = this.f38445a;
        if (c10161e != null) {
            c10161e.m40640b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        h hVar = this.f38450f;
        return hVar != null ? hVar.mo40896c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        h hVar = this.f38450f;
        return hVar != null ? hVar.mo40904l() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f38450f != null ? this.f38451g : super.getDropDownWidth();
    }

    public final h getInternalPopup() {
        return this.f38450f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        h hVar = this.f38450f;
        return hVar != null ? hVar.mo40899g() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f38446b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        h hVar = this.f38450f;
        return hVar != null ? hVar.mo40898f() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10161e c10161e = this.f38445a;
        if (c10161e != null) {
            return c10161e.m40641c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10161e c10161e = this.f38445a;
        if (c10161e != null) {
            return c10161e.m40642d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h hVar = this.f38450f;
        if (hVar == null || !hVar.mo40894a()) {
            return;
        }
        this.f38450f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f38450f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m40891a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        if (!gVar.f38472a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        h hVar = this.f38450f;
        gVar.f38472a = hVar != null && hVar.mo40894a();
        return gVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC10187o0 abstractViewOnTouchListenerC10187o0 = this.f38447c;
        if (abstractViewOnTouchListenerC10187o0 == null || !abstractViewOnTouchListenerC10187o0.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        h hVar = this.f38450f;
        if (hVar == null) {
            return super.performClick();
        }
        if (hVar.mo40894a()) {
            return true;
        }
        m40892b();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10161e c10161e = this.f38445a;
        if (c10161e != null) {
            c10161e.m40644f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C10161e c10161e = this.f38445a;
        if (c10161e != null) {
            c10161e.m40645g(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        h hVar = this.f38450f;
        if (hVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            hVar.mo40902j(i10);
            this.f38450f.mo40897e(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        h hVar = this.f38450f;
        if (hVar != null) {
            hVar.mo40901i(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f38450f != null) {
            this.f38451g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        h hVar = this.f38450f;
        if (hVar != null) {
            hVar.mo40895b(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(C6936a.m29095b(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        h hVar = this.f38450f;
        if (hVar != null) {
            hVar.mo40900h(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10161e c10161e = this.f38445a;
        if (c10161e != null) {
            c10161e.m40647i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10161e c10161e = this.f38445a;
        if (c10161e != null) {
            c10161e.m40648j(mode);
        }
    }

    public C10208z(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f38449e) {
            this.f38448d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f38450f != null) {
            Context context = this.f38446b;
            if (context == null) {
                context = getContext();
            }
            this.f38450f.mo40789m(new e(spinnerAdapter, context.getTheme()));
        }
    }

    public C10208z(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, q.z] */
    public C10208z(@NonNull Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrM40562q;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.f38452h = new Rect();
        C10203w0.m40878a(this, getContext());
        C10154b1 c10154b1M40545v = C10154b1.m40545v(context, attributeSet, C6375j.f24693z2, i10, 0);
        this.f38445a = new C10161e(this);
        if (theme != null) {
            this.f38446b = new C9065d(context, theme);
        } else {
            int iM40559n = c10154b1M40545v.m40559n(C6375j.f24464E2, 0);
            if (iM40559n != 0) {
                this.f38446b = new C9065d(context, iM40559n);
            } else {
                this.f38446b = context;
            }
        }
        ?? r11 = -1;
        ?? r10 = 0;
        try {
            if (i11 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f38444i, i10, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r11 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r11 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                        r11 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i11 != 0) {
                            d dVar = new d();
                            this.f38450f = dVar;
                            dVar.mo40900h(c10154b1M40545v.m40560o(C6375j.f24454C2));
                        } else if (i11 == 1) {
                            f fVar = new f(this.f38446b, attributeSet, i10);
                            C10154b1 c10154b1M40545v2 = C10154b1.m40545v(this.f38446b, attributeSet, C6375j.f24693z2, i10, 0);
                            this.f38451g = c10154b1M40545v2.m40558m(C6375j.f24459D2, -2);
                            fVar.m40783b(c10154b1M40545v2.m40552g(C6375j.f24449B2));
                            fVar.mo40900h(c10154b1M40545v.m40560o(C6375j.f24454C2));
                            c10154b1M40545v2.m40566x();
                            this.f38450f = fVar;
                            this.f38447c = new a(this, fVar);
                        }
                        charSequenceArrM40562q = c10154b1M40545v.m40562q(C6375j.f24444A2);
                        if (charSequenceArrM40562q != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrM40562q);
                            arrayAdapter.setDropDownViewResource(C6372g.f24419u);
                            setAdapter(arrayAdapter);
                        }
                        c10154b1M40545v.m40566x();
                        this.f38449e = true;
                        spinnerAdapter = this.f38448d;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f38448d = null;
                        }
                        this.f38445a.m40643e(attributeSet, i10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r10 != 0) {
                        r10.recycle();
                    }
                    throw th;
                }
                r11.recycle();
            }
            if (i11 != 0) {
                d dVar2 = new d();
                this.f38450f = dVar2;
                dVar2.mo40900h(c10154b1M40545v.m40560o(C6375j.f24454C2));
            } else if (i11 == 1) {
                f fVar2 = new f(this.f38446b, attributeSet, i10);
                C10154b1 c10154b1M40545v3 = C10154b1.m40545v(this.f38446b, attributeSet, C6375j.f24693z2, i10, 0);
                this.f38451g = c10154b1M40545v3.m40558m(C6375j.f24459D2, -2);
                fVar2.m40783b(c10154b1M40545v3.m40552g(C6375j.f24449B2));
                fVar2.mo40900h(c10154b1M40545v.m40560o(C6375j.f24454C2));
                c10154b1M40545v3.m40566x();
                this.f38450f = fVar2;
                this.f38447c = new a(this, fVar2);
            }
            charSequenceArrM40562q = c10154b1M40545v.m40562q(C6375j.f24444A2);
            if (charSequenceArrM40562q != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrM40562q);
                arrayAdapter2.setDropDownViewResource(C6372g.f24419u);
                setAdapter(arrayAdapter2);
            }
            c10154b1M40545v.m40566x();
            this.f38449e = true;
            spinnerAdapter = this.f38448d;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f38448d = null;
            }
            this.f38445a.m40643e(attributeSet, i10);
        } catch (Throwable th3) {
            th = th3;
            r10 = r11;
        }
    }
}
