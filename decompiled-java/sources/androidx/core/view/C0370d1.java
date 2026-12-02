package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.core.graphics.Insets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p163h4.C6093a;
import p207j2.C6721e;

/* JADX INFO: renamed from: androidx.core.view.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0370d1 {

    /* JADX INFO: renamed from: a */
    public e f2064a;

    /* JADX INFO: renamed from: androidx.core.view.d1$b */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public WindowInsetsCompat f2067a;

        /* JADX INFO: renamed from: b */
        public final int f2068b;

        public b(int i10) {
            this.f2068b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m2096a() {
            return this.f2068b;
        }

        /* JADX INFO: renamed from: b */
        public void mo2097b(C0370d1 c0370d1) {
        }

        /* JADX INFO: renamed from: c */
        public void mo2098c(C0370d1 c0370d1) {
        }

        /* JADX INFO: renamed from: d */
        public abstract WindowInsetsCompat mo2099d(WindowInsetsCompat windowInsetsCompat, List<C0370d1> list);

        /* JADX INFO: renamed from: e */
        public abstract a mo2100e(C0370d1 c0370d1, a aVar);
    }

    /* JADX INFO: renamed from: androidx.core.view.d1$c */
    public static class c extends e {

        /* JADX INFO: renamed from: f */
        public static final Interpolator f2069f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: g */
        public static final Interpolator f2070g = new C6093a();

        /* JADX INFO: renamed from: h */
        public static final Interpolator f2071h = new DecelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: i */
        public static final Interpolator f2072i = new AccelerateInterpolator(1.5f);

        /* JADX INFO: renamed from: androidx.core.view.d1$c$a */
        public static class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a */
            public final b f2073a;

            /* JADX INFO: renamed from: b */
            public WindowInsetsCompat f2074b;

            /* JADX INFO: renamed from: androidx.core.view.d1$c$a$a, reason: collision with other inner class name */
            public class C13977a implements ValueAnimator.AnimatorUpdateListener {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C0370d1 f2075a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ WindowInsetsCompat f2076b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ WindowInsetsCompat f2077c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f2078d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ View f2079e;

                public C13977a(C0370d1 c0370d1, WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int i10, View view) {
                    this.f2075a = c0370d1;
                    this.f2076b = windowInsetsCompat;
                    this.f2077c = windowInsetsCompat2;
                    this.f2078d = i10;
                    this.f2079e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f2075a.m2091f(valueAnimator.getAnimatedFraction());
                    c.m2107l(this.f2079e, c.m2111p(this.f2076b, this.f2077c, this.f2075a.m2089c(), this.f2078d), Collections.singletonList(this.f2075a));
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.d1$c$a$b */
            public class b extends AnimatorListenerAdapter {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C0370d1 f2081a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ View f2082b;

                public b(C0370d1 c0370d1, View view) {
                    this.f2081a = c0370d1;
                    this.f2082b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f2081a.m2091f(1.0f);
                    c.m2105j(this.f2082b, this.f2081a);
                }
            }

            /* JADX INFO: renamed from: androidx.core.view.d1$c$a$c, reason: collision with other inner class name */
            public class RunnableC13978c implements Runnable {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ View f2084a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C0370d1 f2085b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ a f2086c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ ValueAnimator f2087d;

                public RunnableC13978c(View view, C0370d1 c0370d1, a aVar, ValueAnimator valueAnimator) {
                    this.f2084a = view;
                    this.f2085b = c0370d1;
                    this.f2086c = aVar;
                    this.f2087d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.m2108m(this.f2084a, this.f2085b, this.f2086c);
                    this.f2087d.start();
                }
            }

            public a(View view, b bVar) {
                this.f2073a = bVar;
                WindowInsetsCompat windowInsetsCompatM2231F = C0400o0.m2231F(view);
                this.f2074b = windowInsetsCompatM2231F != null ? new WindowInsetsCompat.Builder(windowInsetsCompatM2231F).build() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f2074b = WindowInsetsCompat.toWindowInsetsCompat(windowInsets, view);
                    return c.m2109n(view, windowInsets);
                }
                WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(windowInsets, view);
                if (this.f2074b == null) {
                    this.f2074b = C0400o0.m2231F(view);
                }
                if (this.f2074b == null) {
                    this.f2074b = windowInsetsCompat;
                    return c.m2109n(view, windowInsets);
                }
                b bVarM2110o = c.m2110o(view);
                if (bVarM2110o != null && Objects.equals(bVarM2110o.f2067a, windowInsetsCompat)) {
                    return c.m2109n(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.m2101f(windowInsetsCompat, this.f2074b, iArr, iArr2);
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.f2074b = windowInsetsCompat;
                    return c.m2109n(view, windowInsets);
                }
                WindowInsetsCompat windowInsetsCompat2 = this.f2074b;
                C0370d1 c0370d1 = new C0370d1(i12, c.m2103h(i10, i11), (WindowInsetsCompat.Type.ime() & i12) != 0 ? 160L : 250L);
                c0370d1.m2091f(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c0370d1.m2088b());
                a aVarM2102g = c.m2102g(windowInsetsCompat, windowInsetsCompat2, i12);
                c.m2106k(view, c0370d1, windowInsetsCompat, false);
                duration.addUpdateListener(new C13977a(c0370d1, windowInsetsCompat, windowInsetsCompat2, i12, view));
                duration.addListener(new b(c0370d1, view));
                ViewTreeObserverOnPreDrawListenerC0363b0.m2057a(view, new RunnableC13978c(view, c0370d1, aVarM2102g, duration));
                this.f2074b = windowInsetsCompat;
                return c.m2109n(view, windowInsets);
            }
        }

        public c(int i10, Interpolator interpolator, long j10) {
            super(i10, interpolator, j10);
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: f */
        public static void m2101f(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int[] iArr, int[] iArr2) {
            for (int i10 = 1; i10 <= 512; i10 <<= 1) {
                Insets insets = windowInsetsCompat.getInsets(i10);
                Insets insets2 = windowInsetsCompat2.getInsets(i10);
                int i11 = insets.left;
                int i12 = insets2.left;
                boolean z10 = i11 > i12 || insets.top > insets2.top || insets.right > insets2.right || insets.bottom > insets2.bottom;
                if (z10 != (i11 < i12 || insets.top < insets2.top || insets.right < insets2.right || insets.bottom < insets2.bottom)) {
                    if (z10) {
                        iArr[0] = iArr[0] | i10;
                    } else {
                        iArr2[0] = iArr2[0] | i10;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public static a m2102g(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int i10) {
            Insets insets = windowInsetsCompat.getInsets(i10);
            Insets insets2 = windowInsetsCompat2.getInsets(i10);
            return new a(Insets.m1907of(Math.min(insets.left, insets2.left), Math.min(insets.top, insets2.top), Math.min(insets.right, insets2.right), Math.min(insets.bottom, insets2.bottom)), Insets.m1907of(Math.max(insets.left, insets2.left), Math.max(insets.top, insets2.top), Math.max(insets.right, insets2.right), Math.max(insets.bottom, insets2.bottom)));
        }

        /* JADX INFO: renamed from: h */
        public static Interpolator m2103h(int i10, int i11) {
            if ((WindowInsetsCompat.Type.ime() & i10) != 0) {
                return f2069f;
            }
            if ((WindowInsetsCompat.Type.ime() & i11) != 0) {
                return f2070g;
            }
            if ((i10 & WindowInsetsCompat.Type.systemBars()) != 0) {
                return f2071h;
            }
            if ((WindowInsetsCompat.Type.systemBars() & i11) != 0) {
                return f2072i;
            }
            return null;
        }

        /* JADX INFO: renamed from: i */
        public static View.OnApplyWindowInsetsListener m2104i(View view, b bVar) {
            return new a(view, bVar);
        }

        /* JADX INFO: renamed from: j */
        public static void m2105j(View view, C0370d1 c0370d1) {
            b bVarM2110o = m2110o(view);
            if (bVarM2110o != null) {
                bVarM2110o.mo2097b(c0370d1);
                if (bVarM2110o.m2096a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m2105j(viewGroup.getChildAt(i10), c0370d1);
                }
            }
        }

        /* JADX INFO: renamed from: k */
        public static void m2106k(View view, C0370d1 c0370d1, WindowInsetsCompat windowInsetsCompat, boolean z10) {
            b bVarM2110o = m2110o(view);
            if (bVarM2110o != null) {
                bVarM2110o.f2067a = windowInsetsCompat;
                if (!z10) {
                    bVarM2110o.mo2098c(c0370d1);
                    z10 = bVarM2110o.m2096a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m2106k(viewGroup.getChildAt(i10), c0370d1, windowInsetsCompat, z10);
                }
            }
        }

        /* JADX INFO: renamed from: l */
        public static void m2107l(View view, WindowInsetsCompat windowInsetsCompat, List<C0370d1> list) {
            b bVarM2110o = m2110o(view);
            if (bVarM2110o != null) {
                windowInsetsCompat = bVarM2110o.mo2099d(windowInsetsCompat, list);
                if (bVarM2110o.m2096a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m2107l(viewGroup.getChildAt(i10), windowInsetsCompat, list);
                }
            }
        }

        /* JADX INFO: renamed from: m */
        public static void m2108m(View view, C0370d1 c0370d1, a aVar) {
            b bVarM2110o = m2110o(view);
            if (bVarM2110o != null) {
                bVarM2110o.mo2100e(c0370d1, aVar);
                if (bVarM2110o.m2096a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    m2108m(viewGroup.getChildAt(i10), c0370d1, aVar);
                }
            }
        }

        /* JADX INFO: renamed from: n */
        public static WindowInsets m2109n(View view, WindowInsets windowInsets) {
            return view.getTag(C6721e.f25912M) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: o */
        public static b m2110o(View view) {
            Object tag = view.getTag(C6721e.f25920U);
            if (tag instanceof a) {
                return ((a) tag).f2073a;
            }
            return null;
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: p */
        public static WindowInsetsCompat m2111p(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, float f10, int i10) {
            WindowInsetsCompat.Builder builder = new WindowInsetsCompat.Builder(windowInsetsCompat);
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) == 0) {
                    builder.setInsets(i11, windowInsetsCompat.getInsets(i11));
                } else {
                    Insets insets = windowInsetsCompat.getInsets(i11);
                    Insets insets2 = windowInsetsCompat2.getInsets(i11);
                    float f11 = 1.0f - f10;
                    builder.setInsets(i11, WindowInsetsCompat.insetInsets(insets, (int) (((double) ((insets.left - insets2.left) * f11)) + 0.5d), (int) (((double) ((insets.top - insets2.top) * f11)) + 0.5d), (int) (((double) ((insets.right - insets2.right) * f11)) + 0.5d), (int) (((double) ((insets.bottom - insets2.bottom) * f11)) + 0.5d)));
                }
            }
            return builder.build();
        }

        /* JADX INFO: renamed from: q */
        public static void m2112q(View view, b bVar) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerM2104i = bVar != null ? m2104i(view, bVar) : null;
            view.setTag(C6721e.f25920U, onApplyWindowInsetsListenerM2104i);
            if (view.getTag(C6721e.f25911L) == null && view.getTag(C6721e.f25912M) == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerM2104i);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d1$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final int f2094a;

        /* JADX INFO: renamed from: b */
        public float f2095b;

        /* JADX INFO: renamed from: c */
        public final Interpolator f2096c;

        /* JADX INFO: renamed from: d */
        public final long f2097d;

        /* JADX INFO: renamed from: e */
        public float f2098e = 1.0f;

        public e(int i10, Interpolator interpolator, long j10) {
            this.f2094a = i10;
            this.f2096c = interpolator;
            this.f2097d = j10;
        }

        /* JADX INFO: renamed from: a */
        public float mo2117a() {
            return this.f2098e;
        }

        /* JADX INFO: renamed from: b */
        public long mo2118b() {
            return this.f2097d;
        }

        /* JADX INFO: renamed from: c */
        public float mo2119c() {
            Interpolator interpolator = this.f2096c;
            return interpolator != null ? interpolator.getInterpolation(this.f2095b) : this.f2095b;
        }

        /* JADX INFO: renamed from: d */
        public int mo2120d() {
            return this.f2094a;
        }

        /* JADX INFO: renamed from: e */
        public void mo2121e(float f10) {
            this.f2095b = f10;
        }
    }

    public C0370d1(int i10, Interpolator interpolator, long j10) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f2064a = new d(i10, interpolator, j10);
        } else {
            this.f2064a = new c(i10, interpolator, j10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m2085e(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.m2116i(view, bVar);
        } else {
            c.m2112q(view, bVar);
        }
    }

    /* JADX INFO: renamed from: g */
    public static C0370d1 m2086g(WindowInsetsAnimation windowInsetsAnimation) {
        return new C0370d1(windowInsetsAnimation);
    }

    /* JADX INFO: renamed from: a */
    public float m2087a() {
        return this.f2064a.mo2117a();
    }

    /* JADX INFO: renamed from: b */
    public long m2088b() {
        return this.f2064a.mo2118b();
    }

    /* JADX INFO: renamed from: c */
    public float m2089c() {
        return this.f2064a.mo2119c();
    }

    /* JADX INFO: renamed from: d */
    public int m2090d() {
        return this.f2064a.mo2120d();
    }

    /* JADX INFO: renamed from: f */
    public void m2091f(float f10) {
        this.f2064a.mo2121e(f10);
    }

    /* JADX INFO: renamed from: androidx.core.view.d1$d */
    public static class d extends e {

        /* JADX INFO: renamed from: f */
        public final WindowInsetsAnimation f2089f;

        /* JADX INFO: renamed from: androidx.core.view.d1$d$a */
        public static class a extends WindowInsetsAnimation$Callback {

            /* JADX INFO: renamed from: a */
            public final b f2090a;

            /* JADX INFO: renamed from: b */
            public List<C0370d1> f2091b;

            /* JADX INFO: renamed from: c */
            public ArrayList<C0370d1> f2092c;

            /* JADX INFO: renamed from: d */
            public final HashMap<WindowInsetsAnimation, C0370d1> f2093d;

            public a(b bVar) {
                super(bVar.m2096a());
                this.f2093d = new HashMap<>();
                this.f2090a = bVar;
            }

            /* JADX INFO: renamed from: a */
            public final C0370d1 m2122a(WindowInsetsAnimation windowInsetsAnimation) {
                C0370d1 c0370d1 = this.f2093d.get(windowInsetsAnimation);
                if (c0370d1 != null) {
                    return c0370d1;
                }
                C0370d1 c0370d1M2086g = C0370d1.m2086g(windowInsetsAnimation);
                this.f2093d.put(windowInsetsAnimation, c0370d1M2086g);
                return c0370d1M2086g;
            }

            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f2090a.mo2097b(m2122a(windowInsetsAnimation));
                this.f2093d.remove(windowInsetsAnimation);
            }

            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f2090a.mo2098c(m2122a(windowInsetsAnimation));
            }

            public WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> list) {
                ArrayList<C0370d1> arrayList = this.f2092c;
                if (arrayList == null) {
                    ArrayList<C0370d1> arrayList2 = new ArrayList<>(list.size());
                    this.f2092c = arrayList2;
                    this.f2091b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationM2148a = C0382h1.m2148a(list.get(size));
                    C0370d1 c0370d1M2122a = m2122a(windowInsetsAnimationM2148a);
                    c0370d1M2122a.m2091f(windowInsetsAnimationM2148a.getFraction());
                    this.f2092c.add(c0370d1M2122a);
                }
                return this.f2090a.mo2099d(WindowInsetsCompat.toWindowInsetsCompat(windowInsets), this.f2091b).toWindowInsets();
            }

            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f2090a.mo2100e(m2122a(windowInsetsAnimation), a.m2092d(bounds)).m2095c();
            }
        }

        public d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f2089f = windowInsetsAnimation;
        }

        /* JADX INFO: renamed from: f */
        public static WindowInsetsAnimation.Bounds m2113f(a aVar) {
            C0379g1.m2140a();
            return C0376f1.m2138a(aVar.m2093a().toPlatformInsets(), aVar.m2094b().toPlatformInsets());
        }

        /* JADX INFO: renamed from: g */
        public static Insets m2114g(WindowInsetsAnimation.Bounds bounds) {
            return Insets.toCompatInsets(bounds.getUpperBound());
        }

        /* JADX INFO: renamed from: h */
        public static Insets m2115h(WindowInsetsAnimation.Bounds bounds) {
            return Insets.toCompatInsets(bounds.getLowerBound());
        }

        /* JADX INFO: renamed from: i */
        public static void m2116i(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // androidx.core.view.C0370d1.e
        /* JADX INFO: renamed from: a */
        public float mo2117a() {
            return this.f2089f.getAlpha();
        }

        @Override // androidx.core.view.C0370d1.e
        /* JADX INFO: renamed from: b */
        public long mo2118b() {
            return this.f2089f.getDurationMillis();
        }

        @Override // androidx.core.view.C0370d1.e
        /* JADX INFO: renamed from: c */
        public float mo2119c() {
            return this.f2089f.getInterpolatedFraction();
        }

        @Override // androidx.core.view.C0370d1.e
        /* JADX INFO: renamed from: d */
        public int mo2120d() {
            return this.f2089f.getTypeMask();
        }

        @Override // androidx.core.view.C0370d1.e
        /* JADX INFO: renamed from: e */
        public void mo2121e(float f10) {
            this.f2089f.setFraction(f10);
        }

        public d(int i10, Interpolator interpolator, long j10) {
            this(C0373e1.m2133a(i10, interpolator, j10));
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.d1$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Insets f2065a;

        /* JADX INFO: renamed from: b */
        public final Insets f2066b;

        public a(Insets insets, Insets insets2) {
            this.f2065a = insets;
            this.f2066b = insets2;
        }

        /* JADX INFO: renamed from: d */
        public static a m2092d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        /* JADX INFO: renamed from: a */
        public Insets m2093a() {
            return this.f2065a;
        }

        /* JADX INFO: renamed from: b */
        public Insets m2094b() {
            return this.f2066b;
        }

        /* JADX INFO: renamed from: c */
        public WindowInsetsAnimation.Bounds m2095c() {
            return d.m2113f(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f2065a + " upper=" + this.f2066b + "}";
        }

        public a(WindowInsetsAnimation.Bounds bounds) {
            this.f2065a = d.m2115h(bounds);
            this.f2066b = d.m2114g(bounds);
        }
    }

    public C0370d1(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f2064a = new d(windowInsetsAnimation);
        }
    }
}
