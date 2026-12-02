package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import p074dd.C3707h;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6837f;
import p245kc.C7098a;
import p246kd.InterfaceC7109a;
import vc.C12025a;

/* JADX INFO: loaded from: classes2.dex */
public class SnackbarContentLayout extends LinearLayout implements InterfaceC7109a {

    /* JADX INFO: renamed from: a */
    public TextView f10597a;

    /* JADX INFO: renamed from: b */
    public Button f10598b;

    /* JADX INFO: renamed from: c */
    public final TimeInterpolator f10599c;

    /* JADX INFO: renamed from: d */
    public int f10600d;

    public SnackbarContentLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10599c = C3707h.m19258g(context, C6833b.f26290P, C7098a.f27838b);
    }

    /* JADX INFO: renamed from: d */
    public static void m13419d(@NonNull View view, int i10, int i11) {
        if (C0400o0.m2251T(view)) {
            C0400o0.m2224B0(view, C0400o0.m2229E(view), i10, C0400o0.m2227D(view), i11);
        } else {
            view.setPadding(view.getPaddingLeft(), i10, view.getPaddingRight(), i11);
        }
    }

    @Override // p246kd.InterfaceC7109a
    /* JADX INFO: renamed from: a */
    public void mo13420a(int i10, int i11) {
        this.f10597a.setAlpha(0.0f);
        long j10 = i11;
        long j11 = i10;
        this.f10597a.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f10599c).setStartDelay(j11).start();
        if (this.f10598b.getVisibility() == 0) {
            this.f10598b.setAlpha(0.0f);
            this.f10598b.animate().alpha(1.0f).setDuration(j10).setInterpolator(this.f10599c).setStartDelay(j11).start();
        }
    }

    @Override // p246kd.InterfaceC7109a
    /* JADX INFO: renamed from: b */
    public void mo13421b(int i10, int i11) {
        this.f10597a.setAlpha(1.0f);
        long j10 = i11;
        long j11 = i10;
        this.f10597a.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f10599c).setStartDelay(j11).start();
        if (this.f10598b.getVisibility() == 0) {
            this.f10598b.setAlpha(1.0f);
            this.f10598b.animate().alpha(0.0f).setDuration(j10).setInterpolator(this.f10599c).setStartDelay(j11).start();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m13422c(float f10) {
        if (f10 != 1.0f) {
            this.f10598b.setTextColor(C12025a.m46594j(C12025a.m46588d(this, C6833b.f26324o), this.f10598b.getCurrentTextColor(), f10));
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m13423e(int i10, int i11, int i12) {
        boolean z10;
        if (i10 != getOrientation()) {
            setOrientation(i10);
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f10597a.getPaddingTop() == i11 && this.f10597a.getPaddingBottom() == i12) {
            return z10;
        }
        m13419d(this.f10597a, i11, i12);
        return true;
    }

    public Button getActionView() {
        return this.f10598b;
    }

    public TextView getMessageView() {
        return this.f10597a;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f10597a = (TextView) findViewById(C6837f.f26435M);
        this.f10598b = (Button) findViewById(C6837f.f26434L);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(C6835d.f26382f);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C6835d.f26380e);
        Layout layout = this.f10597a.getLayout();
        boolean z10 = layout != null && layout.getLineCount() > 1;
        if (!z10 || this.f10600d <= 0 || this.f10598b.getMeasuredWidth() <= this.f10600d) {
            if (!z10) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m13423e(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m13423e(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setMaxInlineActionWidth(int i10) {
        this.f10600d = i10;
    }
}
