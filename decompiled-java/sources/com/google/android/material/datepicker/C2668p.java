package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import androidx.recyclerview.widget.RecyclerView;
import p217jc.C6837f;
import p217jc.C6839h;

/* JADX INFO: renamed from: com.google.android.material.datepicker.p */
/* JADX INFO: loaded from: classes2.dex */
public class C2668p extends RecyclerView.AbstractC0761h<b> {

    /* JADX INFO: renamed from: d */
    @NonNull
    public final C2653a f10228d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC2656d<?> f10229e;

    /* JADX INFO: renamed from: f */
    public final AbstractC2659g f10230f;

    /* JADX INFO: renamed from: g */
    public final C2661i.m f10231g;

    /* JADX INFO: renamed from: h */
    public final int f10232h;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.p$a */
    public class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MaterialCalendarGridView f10233a;

        public a(MaterialCalendarGridView materialCalendarGridView) {
            this.f10233a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            if (this.f10233a.getAdapter().m13068r(i10)) {
                C2668p.this.f10231g.mo13011a(this.f10233a.getAdapter().getItem(i10).longValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.p$b */
    public static class b extends RecyclerView.AbstractC0760g0 {

        /* JADX INFO: renamed from: u */
        public final TextView f10235u;

        /* JADX INFO: renamed from: v */
        public final MaterialCalendarGridView f10236v;

        public b(@NonNull LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(C6837f.f26468w);
            this.f10235u = textView;
            C0400o0.m2285n0(textView, true);
            this.f10236v = (MaterialCalendarGridView) linearLayout.findViewById(C6837f.f26464s);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public C2668p(@NonNull Context context, InterfaceC2656d<?> interfaceC2656d, @NonNull C2653a c2653a, AbstractC2659g abstractC2659g, C2661i.m mVar) {
        C2666n c2666nM12944r = c2653a.m12944r();
        C2666n c2666nM12940n = c2653a.m12940n();
        C2666n c2666nM12943q = c2653a.m12943q();
        if (c2666nM12944r.compareTo(c2666nM12943q) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (c2666nM12943q.compareTo(c2666nM12940n) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f10232h = (C2667o.f10220g * C2661i.m12994q2(context)) + (C2663k.m13015J2(context) ? C2661i.m12994q2(context) : 0);
        this.f10228d = c2653a;
        this.f10229e = interfaceC2656d;
        this.f10230f = abstractC2659g;
        this.f10231g = mVar;
        m4210A(true);
    }

    @NonNull
    /* JADX INFO: renamed from: D */
    public C2666n m13070D(int i10) {
        return this.f10228d.m12944r().m13047w(i10);
    }

    @NonNull
    /* JADX INFO: renamed from: E */
    public CharSequence m13071E(int i10) {
        return m13070D(i10).m13045u();
    }

    /* JADX INFO: renamed from: F */
    public int m13072F(@NonNull C2666n c2666n) {
        return this.f10228d.m12944r().m13048x(c2666n);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void mo4229r(@NonNull b bVar, int i10) {
        C2666n c2666nM13047w = this.f10228d.m12944r().m13047w(i10);
        bVar.f10235u.setText(c2666nM13047w.m13045u());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f10236v.findViewById(C6837f.f26464s);
        if (materialCalendarGridView.getAdapter() == null || !c2666nM13047w.equals(materialCalendarGridView.getAdapter().f10222a)) {
            C2667o c2667o = new C2667o(c2666nM13047w, this.f10229e, this.f10228d, this.f10230f);
            materialCalendarGridView.setNumColumns(c2666nM13047w.f10216d);
            materialCalendarGridView.setAdapter((ListAdapter) c2667o);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().m13067q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    @NonNull
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public b mo4231t(@NonNull ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(C6839h.f26491q, viewGroup, false);
        if (!C2663k.m13015J2(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.C0771r(-1, this.f10232h));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: e */
    public int mo4216e() {
        return this.f10228d.m12942p();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: f */
    public long mo4217f(int i10) {
        return this.f10228d.m12944r().m13047w(i10).m13046v();
    }
}
