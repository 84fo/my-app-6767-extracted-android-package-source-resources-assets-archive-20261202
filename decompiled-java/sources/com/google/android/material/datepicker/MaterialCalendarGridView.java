package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.core.view.C0359a;
import androidx.core.view.C0400o0;
import bd.C1203r;
import java.util.Calendar;
import p217jc.C6837f;
import p549x2.C12774c;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes2.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: a */
    public final Calendar f10093a;

    /* JADX INFO: renamed from: b */
    public final boolean f10094b;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$a */
    public class C2652a extends C0359a {
        public C2652a() {
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            c13038p.m49778n0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: d */
    public static int m12928d(@NonNull View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m12929e(Long l10, Long l11, Long l12, Long l13) {
        return l10 == null || l11 == null || l12 == null || l13 == null || l12.longValue() > l11.longValue() || l13.longValue() < l10.longValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m12930a(int i10, Rect rect) {
        if (i10 == 33) {
            setSelection(getAdapter().m13063m());
        } else if (i10 == 130) {
            setSelection(getAdapter().m13052b());
        } else {
            super.onFocusChanged(true, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C2667o getAdapter() {
        return (C2667o) super.getAdapter();
    }

    /* JADX INFO: renamed from: c */
    public final View m12932c(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        int iM13051a;
        int iM12928d;
        int iM13051a2;
        int iM12928d2;
        int width;
        int i10;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C2667o adapter = materialCalendarGridView.getAdapter();
        InterfaceC2656d<?> interfaceC2656d = adapter.f10223b;
        C2655c c2655c = adapter.f10225d;
        int iMax = Math.max(adapter.m13052b(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(adapter.m13063m(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(iMax);
        Long item2 = adapter.getItem(iMin);
        for (C12774c<Long, Long> c12774c : interfaceC2656d.m12960U1()) {
            Long l10 = c12774c.f46429a;
            if (l10 == null) {
                materialCalendarGridView = this;
            } else if (c12774c.f46430b != null) {
                Long l11 = l10;
                long jLongValue = l11.longValue();
                Long l12 = c12774c.f46430b;
                long jLongValue2 = l12.longValue();
                if (!m12929e(item, item2, l11, l12)) {
                    boolean zM6601h = C1203r.m6601h(materialCalendarGridView);
                    if (jLongValue < item.longValue()) {
                        iM12928d = adapter.m13058h(iMax) ? 0 : !zM6601h ? materialCalendarGridView.m12932c(iMax - 1).getRight() : materialCalendarGridView.m12932c(iMax - 1).getLeft();
                        iM13051a = iMax;
                    } else {
                        materialCalendarGridView.f10093a.setTimeInMillis(jLongValue);
                        iM13051a = adapter.m13051a(materialCalendarGridView.f10093a.get(5));
                        iM12928d = m12928d(materialCalendarGridView.m12932c(iM13051a));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        iM12928d2 = adapter.m13059i(iMin) ? materialCalendarGridView.getWidth() : !zM6601h ? materialCalendarGridView.m12932c(iMin).getRight() : materialCalendarGridView.m12932c(iMin).getLeft();
                        iM13051a2 = iMin;
                    } else {
                        materialCalendarGridView.f10093a.setTimeInMillis(jLongValue2);
                        iM13051a2 = adapter.m13051a(materialCalendarGridView.f10093a.get(5));
                        iM12928d2 = m12928d(materialCalendarGridView.m12932c(iM13051a2));
                    }
                    int itemId = (int) adapter.getItemId(iM13051a);
                    int i11 = iMax;
                    int i12 = iMin;
                    int itemId2 = (int) adapter.getItemId(iM13051a2);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        int numColumns2 = (numColumns + materialCalendarGridView.getNumColumns()) - 1;
                        View viewM12932c = materialCalendarGridView.m12932c(numColumns);
                        int top = viewM12932c.getTop() + c2655c.f10116a.m12953c();
                        C2667o c2667o = adapter;
                        int bottom = viewM12932c.getBottom() - c2655c.f10116a.m12952b();
                        if (zM6601h) {
                            int i13 = iM13051a2 > numColumns2 ? 0 : iM12928d2;
                            width = numColumns > iM13051a ? getWidth() : iM12928d;
                            i10 = i13;
                        } else {
                            i10 = numColumns > iM13051a ? 0 : iM12928d;
                            width = iM13051a2 > numColumns2 ? getWidth() : iM12928d2;
                        }
                        canvas.drawRect(i10, top, width, bottom, c2655c.f10123h);
                        itemId++;
                        materialCalendarGridView = this;
                        adapter = c2667o;
                    }
                    materialCalendarGridView = this;
                    iMax = i11;
                    iMin = i12;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (z10) {
            m12930a(i10, rect);
        } else {
            super.onFocusChanged(false, i10, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().m13052b()) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(getAdapter().m13052b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (!this.f10094b) {
            super.onMeasure(i10, i11);
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i10) {
        if (i10 < getAdapter().m13052b()) {
            super.setSelection(getAdapter().m13052b());
        } else {
            super.setSelection(i10);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10093a = C2673u.m13087i();
        if (C2663k.m13015J2(getContext())) {
            setNextFocusLeftId(C6837f.f26446a);
            setNextFocusRightId(C6837f.f26449d);
        }
        this.f10094b = C2663k.m13016L2(getContext());
        C0400o0.m2283m0(this, new C2652a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C2667o)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C2667o.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
