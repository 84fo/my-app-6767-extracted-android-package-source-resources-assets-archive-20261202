package com.roblox.client.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import bh.C1291n0;
import bh.C1294o0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class LoadingBar extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final ArrayList<ImageView> f11631a;

    /* JADX INFO: renamed from: b */
    public boolean f11632b;

    /* JADX INFO: renamed from: com.roblox.client.components.LoadingBar$a */
    public class AnimationAnimationListenerC2945a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        public ImageView f11633a;

        /* JADX INFO: renamed from: b */
        public AnimationAnimationListenerC2946b f11634b;

        /* JADX INFO: renamed from: a */
        public void m15413a(ImageView imageView) {
            this.f11633a = imageView;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f11633a.startAnimation(LoadingBar.this.m15410d(this.f11634b));
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public AnimationAnimationListenerC2945a() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.components.LoadingBar$b */
    public class AnimationAnimationListenerC2946b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        public ImageView f11636a;

        /* JADX INFO: renamed from: b */
        public AnimationAnimationListenerC2945a f11637b;

        /* JADX INFO: renamed from: a */
        public void m15414a(ImageView imageView) {
            this.f11636a = imageView;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f11636a.startAnimation(LoadingBar.this.m15409c(this.f11637b));
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public AnimationAnimationListenerC2946b() {
        }
    }

    public LoadingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11631a = new ArrayList<>(3);
        m15411e();
    }

    /* JADX INFO: renamed from: c */
    public final AlphaAnimation m15409c(Animation.AnimationListener animationListener) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(800L);
        alphaAnimation.setAnimationListener(animationListener);
        return alphaAnimation;
    }

    /* JADX INFO: renamed from: d */
    public final AlphaAnimation m15410d(Animation.AnimationListener animationListener) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(800L);
        alphaAnimation.setAnimationListener(animationListener);
        return alphaAnimation;
    }

    /* JADX INFO: renamed from: e */
    public final void m15411e() {
        View.inflate(getContext(), C1294o0.f5343q, this);
        this.f11631a.add((ImageView) findViewById(C1291n0.f5303t));
        this.f11631a.add((ImageView) findViewById(C1291n0.f5305u));
        this.f11631a.add((ImageView) findViewById(C1291n0.f5307v));
    }

    /* JADX INFO: renamed from: f */
    public final void m15412f() {
        int size = this.f11631a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ImageView imageView = this.f11631a.get(i10);
            AnimationAnimationListenerC2946b animationAnimationListenerC2946b = new AnimationAnimationListenerC2946b();
            AnimationAnimationListenerC2945a animationAnimationListenerC2945a = new AnimationAnimationListenerC2945a();
            animationAnimationListenerC2945a.m15413a(imageView);
            animationAnimationListenerC2945a.f11634b = animationAnimationListenerC2946b;
            animationAnimationListenerC2946b.f11637b = animationAnimationListenerC2945a;
            animationAnimationListenerC2946b.m15414a(imageView);
            AlphaAnimation alphaAnimationM15410d = m15410d(animationAnimationListenerC2946b);
            alphaAnimationM15410d.setStartOffset(i10 * 400);
            imageView.startAnimation(alphaAnimationM15410d);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 != 0 || this.f11632b) {
            return;
        }
        this.f11632b = true;
        m15412f();
    }
}
