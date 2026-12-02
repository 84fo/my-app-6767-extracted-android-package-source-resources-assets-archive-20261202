package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import p183i.C6366a;
import p371q.C10161e;
import p371q.C10188p;
import p371q.C10203w0;
import p371q.C10207y0;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageButton extends ImageButton {

    /* JADX INFO: renamed from: a */
    public final C10161e f1135a;

    /* JADX INFO: renamed from: b */
    public final C10188p f1136b;

    /* JADX INFO: renamed from: c */
    public boolean f1137c;

    public AppCompatImageButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24248E);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10161e c10161e = this.f1135a;
        if (c10161e != null) {
            c10161e.m40640b();
        }
        C10188p c10188p = this.f1136b;
        if (c10188p != null) {
            c10188p.m40756c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10161e c10161e = this.f1135a;
        if (c10161e != null) {
            return c10161e.m40641c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10161e c10161e = this.f1135a;
        if (c10161e != null) {
            return c10161e.m40642d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C10188p c10188p = this.f1136b;
        if (c10188p != null) {
            return c10188p.m40757d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C10188p c10188p = this.f1136b;
        if (c10188p != null) {
            return c10188p.m40758e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f1136b.m40759f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10161e c10161e = this.f1135a;
        if (c10161e != null) {
            c10161e.m40644f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C10161e c10161e = this.f1135a;
        if (c10161e != null) {
            c10161e.m40645g(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C10188p c10188p = this.f1136b;
        if (c10188p != null) {
            c10188p.m40756c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C10188p c10188p = this.f1136b;
        if (c10188p != null && drawable != null && !this.f1137c) {
            c10188p.m40761h(drawable);
        }
        super.setImageDrawable(drawable);
        C10188p c10188p2 = this.f1136b;
        if (c10188p2 != null) {
            c10188p2.m40756c();
            if (this.f1137c) {
                return;
            }
            this.f1136b.m40755b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f1137c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f1136b.m40762i(i10);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C10188p c10188p = this.f1136b;
        if (c10188p != null) {
            c10188p.m40756c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10161e c10161e = this.f1135a;
        if (c10161e != null) {
            c10161e.m40647i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10161e c10161e = this.f1135a;
        if (c10161e != null) {
            c10161e.m40648j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C10188p c10188p = this.f1136b;
        if (c10188p != null) {
            c10188p.m40763j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C10188p c10188p = this.f1136b;
        if (c10188p != null) {
            c10188p.m40764k(mode);
        }
    }

    public AppCompatImageButton(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(C10207y0.m40890b(context), attributeSet, i10);
        this.f1137c = false;
        C10203w0.m40878a(this, getContext());
        C10161e c10161e = new C10161e(this);
        this.f1135a = c10161e;
        c10161e.m40643e(attributeSet, i10);
        C10188p c10188p = new C10188p(this);
        this.f1136b = c10188p;
        c10188p.m40760g(attributeSet, i10);
    }
}
