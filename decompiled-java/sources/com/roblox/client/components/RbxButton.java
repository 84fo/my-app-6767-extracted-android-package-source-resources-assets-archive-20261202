package com.roblox.client.components;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import p309nh.C8720e;
import p309nh.C8721f;

/* JADX INFO: loaded from: classes2.dex */
public class RbxButton extends Button {

    /* JADX INFO: renamed from: a */
    public RbxButton f11639a;

    /* JADX INFO: renamed from: b */
    public C8721f f11640b;

    /* JADX INFO: renamed from: c */
    public View.OnClickListener f11641c;

    public RbxButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11639a = null;
        this.f11640b = null;
        C8720e.m35730c(this, context, attributeSet);
        m15415a(attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public final void m15415a(AttributeSet attributeSet) {
        this.f11639a = this;
        this.f11640b = new C8721f(this, attributeSet);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        this.f11640b.m35743i(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f11640b.m35746l(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f11641c = onClickListener;
    }
}
