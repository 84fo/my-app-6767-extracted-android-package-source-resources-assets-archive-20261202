package gd;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import id.C6502g;
import id.C6506k;
import id.InterfaceC6509n;

/* JADX INFO: renamed from: gd.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5872a extends Drawable implements InterfaceC6509n {

    /* JADX INFO: renamed from: a */
    public b f22944a;

    @Override // android.graphics.drawable.Drawable
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C5872a mutate() {
        this.f22944a = new b(this.f22944a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f22944a;
        if (bVar.f22946b) {
            bVar.f22945a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f22944a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f22944a.f22945a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        this.f22944a.f22945a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(@NonNull int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f22944a.f22945a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zM26070b = C5873b.m26070b(iArr);
        b bVar = this.f22944a;
        if (bVar.f22946b == zM26070b) {
            return zOnStateChange;
        }
        bVar.f22946b = zM26070b;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f22944a.f22945a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f22944a.f22945a.setColorFilter(colorFilter);
    }

    @Override // id.InterfaceC6509n
    public void setShapeAppearanceModel(@NonNull C6506k c6506k) {
        this.f22944a.f22945a.setShapeAppearanceModel(c6506k);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        this.f22944a.f22945a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f22944a.f22945a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f22944a.f22945a.setTintMode(mode);
    }

    public C5872a(C6506k c6506k) {
        this(new b(new C6502g(c6506k)));
    }

    /* JADX INFO: renamed from: gd.a$b */
    public static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        @NonNull
        public C6502g f22945a;

        /* JADX INFO: renamed from: b */
        public boolean f22946b;

        public b(C6502g c6502g) {
            this.f22945a = c6502g;
            this.f22946b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5872a newDrawable() {
            return new C5872a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(@NonNull b bVar) {
            this.f22945a = (C6502g) bVar.f22945a.getConstantState().newDrawable();
            this.f22946b = bVar.f22946b;
        }
    }

    public C5872a(b bVar) {
        this.f22944a = bVar;
    }
}
