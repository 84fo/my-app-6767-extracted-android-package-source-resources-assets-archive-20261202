package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import p102ed.C4182c;
import p102ed.C4184e;
import p102ed.C4185f;
import p102ed.C4189j;
import p217jc.C6833b;
import p217jc.C6841j;

/* JADX INFO: loaded from: classes2.dex */
public class CircularProgressIndicator extends AbstractC2689a<C4184e> {

    /* JADX INFO: renamed from: p */
    public static final int f10420p = C6841j.f26544t;

    public CircularProgressIndicator(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26311f);
    }

    public int getIndicatorDirection() {
        return ((C4184e) this.f10422a).f17229j;
    }

    public int getIndicatorInset() {
        return ((C4184e) this.f10422a).f17228i;
    }

    public int getIndicatorSize() {
        return ((C4184e) this.f10422a).f17227h;
    }

    @Override // com.google.android.material.progressindicator.AbstractC2689a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C4184e mo13224i(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new C4184e(context, attributeSet);
    }

    /* JADX INFO: renamed from: s */
    public final void m13226s() {
        C4182c c4182c = new C4182c((C4184e) this.f10422a);
        setIndeterminateDrawable(C4189j.m20653t(getContext(), (C4184e) this.f10422a, c4182c));
        setProgressDrawable(C4185f.m20619v(getContext(), (C4184e) this.f10422a, c4182c));
    }

    public void setIndicatorDirection(int i10) {
        ((C4184e) this.f10422a).f17229j = i10;
        invalidate();
    }

    public void setIndicatorInset(int i10) {
        S s8 = this.f10422a;
        if (((C4184e) s8).f17228i != i10) {
            ((C4184e) s8).f17228i = i10;
            invalidate();
        }
    }

    public void setIndicatorSize(int i10) {
        int iMax = Math.max(i10, getTrackThickness() * 2);
        S s8 = this.f10422a;
        if (((C4184e) s8).f17227h != iMax) {
            ((C4184e) s8).f17227h = iMax;
            ((C4184e) s8).m20582e();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC2689a
    public void setTrackThickness(int i10) {
        super.setTrackThickness(i10);
        ((C4184e) this.f10422a).m20582e();
    }

    public CircularProgressIndicator(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, f10420p);
        m13226s();
    }
}
