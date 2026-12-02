package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.C0320c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.C0400o0;
import id.C6502g;
import id.C6504i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p217jc.C6837f;
import p217jc.C6839h;
import p217jc.C6842k;

/* JADX INFO: renamed from: com.google.android.material.timepicker.d */
/* JADX INFO: loaded from: classes2.dex */
public class C2745d extends ConstraintLayout {

    /* JADX INFO: renamed from: A */
    public int f10798A;

    /* JADX INFO: renamed from: B */
    public C6502g f10799B;

    /* JADX INFO: renamed from: z */
    public final Runnable f10800z;

    public C2745d(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: I */
    public static boolean m13665I(View view) {
        return "skip".equals(view.getTag());
    }

    /* JADX INFO: renamed from: D */
    public final void m13666D(List<View> list, C0320c c0320c, int i10) {
        Iterator<View> it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            c0320c.m1757j(it.next().getId(), C6837f.f26448c, i10, size);
            size += 360.0f / list.size();
        }
    }

    /* JADX INFO: renamed from: E */
    public final Drawable m13667E() {
        C6502g c6502g = new C6502g();
        this.f10799B = c6502g;
        c6502g.m27692Y(new C6504i(0.5f));
        this.f10799B.m27694a0(ColorStateList.valueOf(-1));
        return this.f10799B;
    }

    /* JADX INFO: renamed from: F */
    public int m13668F(int i10) {
        return i10 == 2 ? Math.round(this.f10798A * 0.66f) : this.f10798A;
    }

    /* JADX INFO: renamed from: G */
    public int m13669G() {
        return this.f10798A;
    }

    /* JADX INFO: renamed from: H */
    public void mo13636H(int i10) {
        this.f10798A = i10;
        mo13637J();
    }

    /* JADX INFO: renamed from: J */
    public void mo13637J() {
        C0320c c0320c = new C0320c();
        c0320c.m1753f(this);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != C6837f.f26448c && !m13665I(childAt)) {
                int i11 = (Integer) childAt.getTag(C6837f.f26458m);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!map.containsKey(i11)) {
                    map.put(i11, new ArrayList());
                }
                ((List) map.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            m13666D((List) entry.getValue(), c0320c, m13668F(((Integer) entry.getKey()).intValue()));
        }
        c0320c.m1750c(this);
    }

    /* JADX INFO: renamed from: K */
    public final void m13670K() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f10800z);
            handler.post(this.f10800z);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            view.setId(C0400o0.m2278k());
        }
        m13670K();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        mo13637J();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m13670K();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f10799B.m27694a0(ColorStateList.valueOf(i10));
    }

    public C2745d(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(C6839h.f26483i, this);
        C0400o0.m2291q0(this, m13667E());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26763X4, i10, 0);
        this.f10798A = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f26772Y4, 0);
        this.f10800z = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f10797a.mo13637J();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }
}
