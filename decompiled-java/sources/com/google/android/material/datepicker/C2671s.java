package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C0797l;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.google.android.material.datepicker.s */
/* JADX INFO: loaded from: classes2.dex */
public class C2671s extends LinearLayoutManager {

    /* JADX INFO: renamed from: com.google.android.material.datepicker.s$a */
    public class a extends C0797l {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C0797l
        /* JADX INFO: renamed from: v */
        public float mo4736v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    public C2671s(Context context, int i10, boolean z10) {
        super(context, i10, z10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
    /* JADX INFO: renamed from: N1 */
    public void mo3906N1(RecyclerView recyclerView, RecyclerView.C0752c0 c0752c0, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.m4126p(i10);
        m4318O1(aVar);
    }
}
