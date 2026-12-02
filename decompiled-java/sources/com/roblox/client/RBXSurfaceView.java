package com.roblox.client;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.SurfaceView;
import bi.C1336h;
import p309nh.C8725j;
import p340ok.C9721q;

/* JADX INFO: loaded from: classes2.dex */
public class RBXSurfaceView extends SurfaceView {

    /* JADX INFO: renamed from: a */
    public Context f11491a;

    /* JADX INFO: renamed from: b */
    public C8725j f11492b;

    public RBXSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11491a = null;
        m15167a();
        this.f11491a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m15167a() {
        C8725j c8725j = new C8725j();
        this.f11492b = c8725j;
        c8725j.m35754a(C1336h.m7066a().mo7159N0());
    }

    @Override // android.view.View
    public boolean onFilterTouchEventForSecurity(MotionEvent motionEvent) {
        return this.f11492b.m35755b(motionEvent) && super.onFilterTouchEventForSecurity(motionEvent);
    }

    @Override // android.view.View
    @TargetApi(24)
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        return PointerIcon.getSystemIcon(this.f11491a, 0);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        C9721q.m38948h("RBXSurfaceView", "SurfaceView size has changed: old width " + i12 + " new width " + i10 + " old height " + i13 + " new height " + i11);
    }
}
