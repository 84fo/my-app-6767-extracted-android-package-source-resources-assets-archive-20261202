package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import p217jc.C6839h;

/* JADX INFO: renamed from: com.google.android.material.datepicker.v */
/* JADX INFO: loaded from: classes2.dex */
public class C2674v extends RecyclerView.AbstractC0761h<b> {

    /* JADX INFO: renamed from: d */
    public final C2661i<?> f10243d;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.v$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f10244a;

        public a(int i10) {
            this.f10244a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C2674v.this.f10243d.m13007v2(C2674v.this.f10243d.m13001m2().m12938k(C2666n.m13038k(this.f10244a, C2674v.this.f10243d.m13003o2().f10214b)));
            C2674v.this.f10243d.m13008w2(C2661i.l.DAY);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.v$b */
    public static class b extends RecyclerView.AbstractC0760g0 {

        /* JADX INFO: renamed from: u */
        public final TextView f10246u;

        public b(TextView textView) {
            super(textView);
            this.f10246u = textView;
        }
    }

    public C2674v(C2661i<?> c2661i) {
        this.f10243d = c2661i;
    }

    @NonNull
    /* JADX INFO: renamed from: D */
    public final View.OnClickListener m13092D(int i10) {
        return new a(i10);
    }

    /* JADX INFO: renamed from: E */
    public int m13093E(int i10) {
        return i10 - this.f10243d.m13001m2().m12944r().f10215c;
    }

    /* JADX INFO: renamed from: F */
    public int m13094F(int i10) {
        return this.f10243d.m13001m2().m12944r().f10215c + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo4229r(@NonNull b bVar, int i10) {
        int iM13094F = m13094F(i10);
        bVar.f10246u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM13094F)));
        TextView textView = bVar.f10246u;
        textView.setContentDescription(C2657e.m12969e(textView.getContext(), iM13094F));
        C2655c c2655cM13002n2 = this.f10243d.m13002n2();
        Calendar calendarM13085g = C2673u.m13085g();
        C2654b c2654b = calendarM13085g.get(1) == iM13094F ? c2655cM13002n2.f10121f : c2655cM13002n2.f10119d;
        Iterator<Long> it = this.f10243d.m13004p2().m12961W2().iterator();
        while (it.hasNext()) {
            calendarM13085g.setTimeInMillis(it.next().longValue());
            if (calendarM13085g.get(1) == iM13094F) {
                c2654b = c2655cM13002n2.f10120e;
            }
        }
        c2654b.m12954d(bVar.f10246u);
        bVar.f10246u.setOnClickListener(m13092D(iM13094F));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    @NonNull
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public b mo4231t(@NonNull ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C6839h.f26493s, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: e */
    public int mo4216e() {
        return this.f10243d.m13001m2().m12945s();
    }
}
