package bd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.core.view.C0394l1;
import androidx.core.view.C0400o0;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import p261l2.C7418b;
import p557xc.C12832c;

/* JADX INFO: renamed from: bd.r */
/* JADX INFO: loaded from: classes2.dex */
public class C1203r {

    /* JADX INFO: renamed from: bd.r$a */
    public class a implements InterfaceC0419y {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ c f5020a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ d f5021b;

        public a(c cVar, d dVar) {
            this.f5020a = cVar;
            this.f5021b = dVar;
        }

        @Override // androidx.core.view.InterfaceC0419y
        /* JADX INFO: renamed from: J */
        public WindowInsetsCompat mo1838J(View view, WindowInsetsCompat windowInsetsCompat) {
            return this.f5020a.mo6608a(view, windowInsetsCompat, new d(this.f5021b));
        }
    }

    /* JADX INFO: renamed from: bd.r$b */
    public class b implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NonNull View view) {
            view.removeOnAttachStateChangeListener(this);
            C0400o0.m2277j0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: bd.r$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        WindowInsetsCompat mo6608a(View view, WindowInsetsCompat windowInsetsCompat, d dVar);
    }

    /* JADX INFO: renamed from: b */
    public static void m6595b(View view, @NonNull ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m6596c(@NonNull View view, @NonNull c cVar) {
        C0400o0.m2222A0(view, new a(cVar, new d(C0400o0.m2229E(view), view.getPaddingTop(), C0400o0.m2227D(view), view.getPaddingBottom())));
        m6605l(view);
    }

    /* JADX INFO: renamed from: d */
    public static float m6597d(@NonNull Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: e */
    public static Integer m6598e(@NonNull View view) {
        ColorStateList colorStateListM49118g = C12832c.m49118g(view.getBackground());
        if (colorStateListM49118g != null) {
            return Integer.valueOf(colorStateListM49118g.getDefaultColor());
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static InputMethodManager m6599f(@NonNull View view) {
        return (InputMethodManager) C7418b.m30991k(view.getContext(), InputMethodManager.class);
    }

    /* JADX INFO: renamed from: g */
    public static float m6600g(@NonNull View view) {
        float fM2298u = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fM2298u += C0400o0.m2298u((View) parent);
        }
        return fM2298u;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6601h(View view) {
        return C0400o0.m2308z(view) == 1;
    }

    /* JADX INFO: renamed from: i */
    public static PorterDuff.Mode m6602i(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m6603j(View view, @NonNull ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            m6604k(view.getViewTreeObserver(), onGlobalLayoutListener);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m6604k(@NonNull ViewTreeObserver viewTreeObserver, @NonNull ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    /* JADX INFO: renamed from: l */
    public static void m6605l(@NonNull View view) {
        if (C0400o0.m2248Q(view)) {
            C0400o0.m2277j0(view);
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m6606m(@NonNull final View view, final boolean z10) {
        view.requestFocus();
        view.post(new Runnable() { // from class: bd.q
            @Override // java.lang.Runnable
            public final void run() {
                C1203r.m6607n(view, z10);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public static void m6607n(@NonNull View view, boolean z10) {
        C0394l1 c0394l1M2239J;
        if (!z10 || (c0394l1M2239J = C0400o0.m2239J(view)) == null) {
            m6599f(view).showSoftInput(view, 1);
        } else {
            c0394l1M2239J.m2195f(WindowInsetsCompat.Type.ime());
        }
    }

    /* JADX INFO: renamed from: bd.r$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public int f5022a;

        /* JADX INFO: renamed from: b */
        public int f5023b;

        /* JADX INFO: renamed from: c */
        public int f5024c;

        /* JADX INFO: renamed from: d */
        public int f5025d;

        public d(int i10, int i11, int i12, int i13) {
            this.f5022a = i10;
            this.f5023b = i11;
            this.f5024c = i12;
            this.f5025d = i13;
        }

        public d(@NonNull d dVar) {
            this.f5022a = dVar.f5022a;
            this.f5023b = dVar.f5023b;
            this.f5024c = dVar.f5024c;
            this.f5025d = dVar.f5025d;
        }
    }
}
