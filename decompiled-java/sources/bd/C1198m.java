package bd;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import p129fd.AbstractC5158f;
import p129fd.C5156d;

/* JADX INFO: renamed from: bd.m */
/* JADX INFO: loaded from: classes2.dex */
public class C1198m {

    /* JADX INFO: renamed from: c */
    public float f5009c;

    /* JADX INFO: renamed from: d */
    public float f5010d;

    /* JADX INFO: renamed from: g */
    public C5156d f5013g;

    /* JADX INFO: renamed from: a */
    public final TextPaint f5007a = new TextPaint(1);

    /* JADX INFO: renamed from: b */
    public final AbstractC5158f f5008b = new a();

    /* JADX INFO: renamed from: e */
    public boolean f5011e = true;

    /* JADX INFO: renamed from: f */
    public WeakReference<b> f5012f = new WeakReference<>(null);

    /* JADX INFO: renamed from: bd.m$a */
    public class a extends AbstractC5158f {
        public a() {
        }

        @Override // p129fd.AbstractC5158f
        /* JADX INFO: renamed from: a */
        public void mo6573a(int i10) {
            C1198m.this.f5011e = true;
            b bVar = (b) C1198m.this.f5012f.get();
            if (bVar != null) {
                bVar.mo6575a();
            }
        }

        @Override // p129fd.AbstractC5158f
        /* JADX INFO: renamed from: b */
        public void mo6574b(@NonNull Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            C1198m.this.f5011e = true;
            b bVar = (b) C1198m.this.f5012f.get();
            if (bVar != null) {
                bVar.mo6575a();
            }
        }
    }

    /* JADX INFO: renamed from: bd.m$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo6575a();

        @NonNull
        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C1198m(b bVar) {
        m6569i(bVar);
    }

    /* JADX INFO: renamed from: c */
    public final float m6563c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f5007a.getFontMetrics().ascent);
    }

    /* JADX INFO: renamed from: d */
    public final float m6564d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f5007a.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: e */
    public C5156d m6565e() {
        return this.f5013g;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public TextPaint m6566f() {
        return this.f5007a;
    }

    /* JADX INFO: renamed from: g */
    public float m6567g(String str) {
        if (!this.f5011e) {
            return this.f5009c;
        }
        m6568h(str);
        return this.f5009c;
    }

    /* JADX INFO: renamed from: h */
    public final void m6568h(String str) {
        this.f5009c = m6564d(str);
        this.f5010d = m6563c(str);
        this.f5011e = false;
    }

    /* JADX INFO: renamed from: i */
    public void m6569i(b bVar) {
        this.f5012f = new WeakReference<>(bVar);
    }

    /* JADX INFO: renamed from: j */
    public void m6570j(C5156d c5156d, Context context) {
        if (this.f5013g != c5156d) {
            this.f5013g = c5156d;
            if (c5156d != null) {
                c5156d.m24077o(context, this.f5007a, this.f5008b);
                b bVar = this.f5012f.get();
                if (bVar != null) {
                    this.f5007a.drawableState = bVar.getState();
                }
                c5156d.m24076n(context, this.f5007a, this.f5008b);
                this.f5011e = true;
            }
            b bVar2 = this.f5012f.get();
            if (bVar2 != null) {
                bVar2.mo6575a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m6571k(boolean z10) {
        this.f5011e = z10;
    }

    /* JADX INFO: renamed from: l */
    public void m6572l(Context context) {
        this.f5013g.m24076n(context, this.f5007a, this.f5008b);
    }
}
