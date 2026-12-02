package androidx.recyclerview.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.recyclerview.widget.h */
/* JADX INFO: loaded from: classes.dex */
public class C0793h extends RecyclerView.AbstractC0769p {

    /* JADX INFO: renamed from: d */
    public static final int[] f3587d = {R.attr.listDivider};

    /* JADX INFO: renamed from: a */
    public Drawable f3588a;

    /* JADX INFO: renamed from: b */
    public int f3589b;

    /* JADX INFO: renamed from: c */
    public final Rect f3590c = new Rect();

    @SuppressLint({"UnknownNullness"})
    public C0793h(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f3587d);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f3588a = drawable;
        if (drawable == null) {
            Log.w("DividerItem", "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        typedArrayObtainStyledAttributes.recycle();
        m4691n(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0769p
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: e */
    public void mo4280e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C0752c0 c0752c0) {
        Drawable drawable = this.f3588a;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f3589b == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0769p
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: g */
    public void mo4282g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C0752c0 c0752c0) {
        if (recyclerView.getLayoutManager() == null || this.f3588a == null) {
            return;
        }
        if (this.f3589b == 1) {
            m4688k(canvas, recyclerView);
        } else {
            m4687j(canvas, recyclerView);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m4687j(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.getLayoutManager().mo4326U(childAt, this.f3590c);
            int iRound = this.f3590c.right + Math.round(childAt.getTranslationX());
            this.f3588a.setBounds(iRound - this.f3588a.getIntrinsicWidth(), paddingTop, iRound, height);
            this.f3588a.draw(canvas);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: k */
    public final void m4688k(Canvas canvas, RecyclerView recyclerView) {
        int width;
        int paddingLeft;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.m4075o0(childAt, this.f3590c);
            int iRound = this.f3590c.bottom + Math.round(childAt.getTranslationY());
            this.f3588a.setBounds(paddingLeft, iRound - this.f3588a.getIntrinsicHeight(), width, iRound);
            this.f3588a.draw(canvas);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: l */
    public Drawable m4689l() {
        return this.f3588a;
    }

    /* JADX INFO: renamed from: m */
    public void m4690m(@NonNull Drawable drawable) {
        if (drawable == null) {
            throw new IllegalArgumentException("Drawable cannot be null.");
        }
        this.f3588a = drawable;
    }

    /* JADX INFO: renamed from: n */
    public void m4691n(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
        this.f3589b = i10;
    }
}
