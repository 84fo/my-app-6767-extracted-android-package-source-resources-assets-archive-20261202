package p023b3;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.graphics.Insets;
import androidx.core.view.C0370d1;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: b3.g */
/* JADX INFO: loaded from: classes.dex */
public class C1108g {

    /* JADX INFO: renamed from: a */
    public final View f4618a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<c> f4619b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public Insets f4620c;

    /* JADX INFO: renamed from: d */
    public Insets f4621d;

    /* JADX INFO: renamed from: e */
    public int f4622e;

    /* JADX INFO: renamed from: b3.g$a */
    public class a extends View {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewGroup f4623a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, ViewGroup viewGroup) {
            super(context);
            this.f4623a = viewGroup;
        }

        @Override // android.view.View
        public void onConfigurationChanged(Configuration configuration) {
            Drawable background = this.f4623a.getBackground();
            int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
            if (C1108g.this.f4622e != color) {
                C1108g.this.f4622e = color;
                for (int size = C1108g.this.f4619b.size() - 1; size >= 0; size--) {
                    ((c) C1108g.this.f4619b.get(size)).mo6260e(color);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b3.g$b */
    public class b extends C0370d1.b {

        /* JADX INFO: renamed from: c */
        public final HashMap<C0370d1, Integer> f4625c;

        public b(int i10) {
            super(i10);
            this.f4625c = new HashMap<>();
        }

        @Override // androidx.core.view.C0370d1.b
        /* JADX INFO: renamed from: b */
        public void mo2097b(C0370d1 c0370d1) {
            if (m6282f(c0370d1)) {
                this.f4625c.remove(c0370d1);
                for (int size = C1108g.this.f4619b.size() - 1; size >= 0; size--) {
                    ((c) C1108g.this.f4619b.get(size)).mo6259d();
                }
            }
        }

        @Override // androidx.core.view.C0370d1.b
        /* JADX INFO: renamed from: c */
        public void mo2098c(C0370d1 c0370d1) {
            if (m6282f(c0370d1)) {
                for (int size = C1108g.this.f4619b.size() - 1; size >= 0; size--) {
                    ((c) C1108g.this.f4619b.get(size)).mo6258c();
                }
            }
        }

        @Override // androidx.core.view.C0370d1.b
        /* JADX INFO: renamed from: d */
        public WindowInsetsCompat mo2099d(WindowInsetsCompat windowInsetsCompat, List<C0370d1> list) {
            RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
            int i10 = 0;
            for (int size = list.size() - 1; size >= 0; size--) {
                C0370d1 c0370d1 = list.get(size);
                Integer num = this.f4625c.get(c0370d1);
                if (num != null) {
                    int iIntValue = num.intValue();
                    float fM2087a = c0370d1.m2087a();
                    if ((iIntValue & 1) != 0) {
                        rectF.left = fM2087a;
                    }
                    if ((iIntValue & 2) != 0) {
                        rectF.top = fM2087a;
                    }
                    if ((iIntValue & 4) != 0) {
                        rectF.right = fM2087a;
                    }
                    if ((iIntValue & 8) != 0) {
                        rectF.bottom = fM2087a;
                    }
                    i10 |= iIntValue;
                }
            }
            Insets insetsM6278i = C1108g.this.m6278i(windowInsetsCompat);
            for (int size2 = C1108g.this.f4619b.size() - 1; size2 >= 0; size2--) {
                ((c) C1108g.this.f4619b.get(size2)).mo6256a(i10, insetsM6278i, rectF);
            }
            return windowInsetsCompat;
        }

        @Override // androidx.core.view.C0370d1.b
        /* JADX INFO: renamed from: e */
        public C0370d1.a mo2100e(C0370d1 c0370d1, C0370d1.a aVar) {
            if (!m6282f(c0370d1)) {
                return aVar;
            }
            Insets insetsM2094b = aVar.m2094b();
            Insets insetsM2093a = aVar.m2093a();
            int i10 = insetsM2094b.left != insetsM2093a.left ? 1 : 0;
            if (insetsM2094b.top != insetsM2093a.top) {
                i10 |= 2;
            }
            if (insetsM2094b.right != insetsM2093a.right) {
                i10 |= 4;
            }
            if (insetsM2094b.bottom != insetsM2093a.bottom) {
                i10 |= 8;
            }
            this.f4625c.put(c0370d1, Integer.valueOf(i10));
            return aVar;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m6282f(C0370d1 c0370d1) {
            return (c0370d1.m2090d() & WindowInsetsCompat.Type.systemBars()) != 0;
        }
    }

    /* JADX INFO: renamed from: b3.g$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo6256a(int i10, Insets insets, RectF rectF);

        /* JADX INFO: renamed from: b */
        void mo6257b(Insets insets, Insets insets2);

        /* JADX INFO: renamed from: c */
        void mo6258c();

        /* JADX INFO: renamed from: d */
        void mo6259d();

        /* JADX INFO: renamed from: e */
        void mo6260e(int i10);
    }

    public C1108g(ViewGroup viewGroup) {
        Insets insets = Insets.NONE;
        this.f4620c = insets;
        this.f4621d = insets;
        Drawable background = viewGroup.getBackground();
        this.f4622e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        a aVar = new a(viewGroup.getContext(), viewGroup);
        this.f4618a = aVar;
        aVar.setWillNotDraw(true);
        C0400o0.m2222A0(aVar, new InterfaceC0419y() { // from class: b3.e
            @Override // androidx.core.view.InterfaceC0419y
            /* JADX INFO: renamed from: J */
            public final WindowInsetsCompat mo1838J(View view, WindowInsetsCompat windowInsetsCompat) {
                return C1108g.m6271b(this.f4616a, view, windowInsetsCompat);
            }
        });
        C0400o0.m2236H0(aVar, new b(0));
        viewGroup.addView(aVar, 0);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6270a(C1108g c1108g) {
        ViewParent parent = c1108g.f4618a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(c1108g.f4618a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ WindowInsetsCompat m6271b(C1108g c1108g, View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insetsM6278i = c1108g.m6278i(windowInsetsCompat);
        Insets insetsM6279j = c1108g.m6279j(windowInsetsCompat);
        if (!insetsM6278i.equals(c1108g.f4620c) || !insetsM6279j.equals(c1108g.f4621d)) {
            c1108g.f4620c = insetsM6278i;
            c1108g.f4621d = insetsM6279j;
            for (int size = c1108g.f4619b.size() - 1; size >= 0; size--) {
                c1108g.f4619b.get(size).mo6257b(insetsM6278i, insetsM6279j);
            }
        }
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: g */
    public void m6276g(c cVar) {
        if (this.f4619b.contains(cVar)) {
            return;
        }
        this.f4619b.add(cVar);
        cVar.mo6257b(this.f4620c, this.f4621d);
        cVar.mo6260e(this.f4622e);
    }

    /* JADX INFO: renamed from: h */
    public void m6277h() {
        this.f4618a.post(new Runnable() { // from class: b3.f
            @Override // java.lang.Runnable
            public final void run() {
                C1108g.m6270a(this.f4617a);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final Insets m6278i(WindowInsetsCompat windowInsetsCompat) {
        return Insets.min(windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()), windowInsetsCompat.getInsets(WindowInsetsCompat.Type.tappableElement()));
    }

    /* JADX INFO: renamed from: j */
    public final Insets m6279j(WindowInsetsCompat windowInsetsCompat) {
        return Insets.min(windowInsetsCompat.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars()), windowInsetsCompat.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.tappableElement()));
    }

    /* JADX INFO: renamed from: k */
    public boolean m6280k() {
        return !this.f4619b.isEmpty();
    }

    /* JADX INFO: renamed from: l */
    public void m6281l(c cVar) {
        this.f4619b.remove(cVar);
    }
}
