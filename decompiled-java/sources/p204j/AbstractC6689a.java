package p204j;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import p183i.C6375j;
import p319o.AbstractC9063b;

/* JADX INFO: renamed from: j.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6689a {

    /* JADX INFO: renamed from: j.a$b */
    public interface b {
        void onMenuVisibilityChanged(boolean z10);
    }

    /* JADX INFO: renamed from: j.a$c */
    @Deprecated
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public abstract CharSequence m28293a();

        /* JADX INFO: renamed from: b */
        public abstract View m28294b();

        /* JADX INFO: renamed from: c */
        public abstract Drawable m28295c();

        /* JADX INFO: renamed from: d */
        public abstract CharSequence m28296d();

        /* JADX INFO: renamed from: e */
        public abstract void m28297e();
    }

    /* JADX INFO: renamed from: f */
    public boolean m28277f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo28278g();

    /* JADX INFO: renamed from: h */
    public abstract void mo28279h(boolean z10);

    /* JADX INFO: renamed from: i */
    public abstract int mo28280i();

    /* JADX INFO: renamed from: j */
    public abstract Context mo28281j();

    /* JADX INFO: renamed from: k */
    public abstract void mo28282k();

    /* JADX INFO: renamed from: l */
    public boolean m28283l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo28284m(Configuration configuration);

    /* JADX INFO: renamed from: n */
    public void m28285n() {
    }

    /* JADX INFO: renamed from: o */
    public abstract boolean mo28286o(int i10, KeyEvent keyEvent);

    /* JADX INFO: renamed from: p */
    public boolean m28287p(KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public boolean m28288q() {
        return false;
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo28289r(boolean z10);

    /* JADX INFO: renamed from: s */
    public abstract void mo28290s(boolean z10);

    /* JADX INFO: renamed from: t */
    public abstract void mo28291t(CharSequence charSequence);

    /* JADX INFO: renamed from: u */
    public abstract AbstractC9063b mo28292u(AbstractC9063b.a aVar);

    /* JADX INFO: renamed from: j.a$a */
    public static class a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public int f25686a;

        public a(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25686a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6375j.f24660t);
            this.f25686a = typedArrayObtainStyledAttributes.getInt(C6375j.f24665u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(int i10, int i11) {
            super(i10, i11);
            this.f25686a = 8388627;
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f25686a = 0;
            this.f25686a = aVar.f25686a;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f25686a = 0;
        }
    }
}
