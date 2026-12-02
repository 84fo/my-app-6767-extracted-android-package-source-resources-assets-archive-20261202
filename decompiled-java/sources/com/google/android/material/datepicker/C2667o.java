package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.Collection;
import java.util.Iterator;
import p217jc.C6839h;
import p549x2.C12774c;

/* JADX INFO: renamed from: com.google.android.material.datepicker.o */
/* JADX INFO: loaded from: classes2.dex */
public class C2667o extends BaseAdapter {

    /* JADX INFO: renamed from: g */
    public static final int f10220g = C2673u.m13087i().getMaximum(4);

    /* JADX INFO: renamed from: h */
    public static final int f10221h = (C2673u.m13087i().getMaximum(5) + C2673u.m13087i().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: a */
    public final C2666n f10222a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2656d<?> f10223b;

    /* JADX INFO: renamed from: c */
    public Collection<Long> f10224c;

    /* JADX INFO: renamed from: d */
    public C2655c f10225d;

    /* JADX INFO: renamed from: e */
    public final C2653a f10226e;

    /* JADX INFO: renamed from: f */
    public final AbstractC2659g f10227f;

    public C2667o(C2666n c2666n, InterfaceC2656d<?> interfaceC2656d, C2653a c2653a, AbstractC2659g abstractC2659g) {
        this.f10222a = c2666n;
        this.f10223b = interfaceC2656d;
        this.f10226e = c2653a;
        this.f10227f = abstractC2659g;
        this.f10224c = interfaceC2656d.m12961W2();
    }

    /* JADX INFO: renamed from: a */
    public int m13051a(int i10) {
        return m13052b() + (i10 - 1);
    }

    /* JADX INFO: renamed from: b */
    public int m13052b() {
        return this.f10222a.m13042q(this.f10226e.m12941o());
    }

    /* JADX INFO: renamed from: c */
    public final String m13053c(Context context, long j10) {
        return C2657e.m12965a(context, j10, m13062l(j10), m13061k(j10), m13057g(j10));
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < m13052b() || i10 > m13063m()) {
            return null;
        }
        return Long.valueOf(this.f10222a.m13043r(m13064n(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    @NonNull
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, @NonNull ViewGroup viewGroup) {
        int i11;
        m13056f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C6839h.f26488n, viewGroup, false);
        }
        int iM13052b = i10 - m13052b();
        if (iM13052b >= 0) {
            C2666n c2666n = this.f10222a;
            if (iM13052b >= c2666n.f10217e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iM13052b + 1;
                textView.setTag(c2666n);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        m13065o(textView, item.longValue(), i11);
        return textView;
    }

    /* JADX INFO: renamed from: f */
    public final void m13056f(Context context) {
        if (this.f10225d == null) {
            this.f10225d = new C2655c(context);
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m13057g(long j10) {
        Iterator<C12774c<Long, Long>> it = this.f10223b.m12960U1().iterator();
        while (it.hasNext()) {
            Long l10 = it.next().f46430b;
            if (l10 != null && l10.longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f10221h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f10222a.f10216d;
    }

    /* JADX INFO: renamed from: h */
    public boolean m13058h(int i10) {
        return i10 % this.f10222a.f10216d == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* JADX INFO: renamed from: i */
    public boolean m13059i(int i10) {
        return (i10 + 1) % this.f10222a.f10216d == 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m13060j(long j10) {
        Iterator<Long> it = this.f10223b.m12961W2().iterator();
        while (it.hasNext()) {
            if (C2673u.m13079a(j10) == C2673u.m13079a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m13061k(long j10) {
        Iterator<C12774c<Long, Long>> it = this.f10223b.m12960U1().iterator();
        while (it.hasNext()) {
            Long l10 = it.next().f46429a;
            if (l10 != null && l10.longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m13062l(long j10) {
        return C2673u.m13085g().getTimeInMillis() == j10;
    }

    /* JADX INFO: renamed from: m */
    public int m13063m() {
        return (m13052b() + this.f10222a.f10217e) - 1;
    }

    /* JADX INFO: renamed from: n */
    public int m13064n(int i10) {
        return (i10 - m13052b()) + 1;
    }

    /* JADX INFO: renamed from: o */
    public final void m13065o(TextView textView, long j10, int i10) {
        boolean zM13060j;
        C2654b c2654b;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String strM13053c = m13053c(context, j10);
        textView.setContentDescription(strM13053c);
        boolean zMo12950X0 = this.f10226e.m12939l().mo12950X0(j10);
        if (zMo12950X0) {
            textView.setEnabled(true);
            zM13060j = m13060j(j10);
            textView.setSelected(zM13060j);
            if (zM13060j) {
                c2654b = this.f10225d.f10117b;
            } else {
                c2654b = m13062l(j10) ? this.f10225d.f10118c : this.f10225d.f10116a;
            }
        } else {
            zM13060j = false;
            textView.setEnabled(false);
            c2654b = this.f10225d.f10122g;
        }
        boolean z10 = zM13060j;
        AbstractC2659g abstractC2659g = this.f10227f;
        if (abstractC2659g == null || i10 == -1) {
            c2654b.m12954d(textView);
            return;
        }
        C2666n c2666n = this.f10222a;
        int i11 = c2666n.f10215c;
        int i12 = c2666n.f10214b;
        c2654b.m12955e(textView, abstractC2659g.m12977a(context, i11, i12, i10, zMo12950X0, z10), this.f10227f.m12983l(context, i11, i12, i10, zMo12950X0, z10));
        textView.setCompoundDrawables(this.f10227f.m12979g(context, i11, i12, i10, zMo12950X0, z10), this.f10227f.m12981j(context, i11, i12, i10, zMo12950X0, z10), this.f10227f.m12980i(context, i11, i12, i10, zMo12950X0, z10), this.f10227f.m12978f(context, i11, i12, i10, zMo12950X0, z10));
        textView.setContentDescription(this.f10227f.m12982k(context, i11, i12, i10, zMo12950X0, z10, strM13053c));
    }

    /* JADX INFO: renamed from: p */
    public final void m13066p(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (C2666n.m13039o(j10).equals(this.f10222a)) {
            int iM13044s = this.f10222a.m13044s(j10);
            m13065o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().m13051a(iM13044s) - materialCalendarGridView.getFirstVisiblePosition()), j10, iM13044s);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m13067q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.f10224c.iterator();
        while (it.hasNext()) {
            m13066p(materialCalendarGridView, it.next().longValue());
        }
        InterfaceC2656d<?> interfaceC2656d = this.f10223b;
        if (interfaceC2656d != null) {
            Iterator<Long> it2 = interfaceC2656d.m12961W2().iterator();
            while (it2.hasNext()) {
                m13066p(materialCalendarGridView, it2.next().longValue());
            }
            this.f10224c = this.f10223b.m12961W2();
        }
    }

    /* JADX INFO: renamed from: r */
    public boolean m13068r(int i10) {
        return i10 >= m13052b() && i10 <= m13063m();
    }
}
