package com.roblox.client.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import p302n5.C8607d;

/* JADX INFO: loaded from: classes2.dex */
public class CustomSwipeRefreshLayout extends C8607d {

    /* JADX INFO: renamed from: R */
    public int f11629R;

    /* JADX INFO: renamed from: S */
    public float f11630S;

    public CustomSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11629R = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // p302n5.C8607d, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f11630S = MotionEvent.obtain(motionEvent).getX();
        } else if (action == 2 && Math.abs(motionEvent.getX() - this.f11630S) > this.f11629R) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
