package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p207j2.C6721e;
import p580y2.C13038p;
import p580y2.InterfaceC13041s;

/* JADX INFO: renamed from: androidx.core.view.o0 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C0400o0 {

    /* JADX INFO: renamed from: a */
    public static WeakHashMap<View, C0420y0> f2142a = null;

    /* JADX INFO: renamed from: b */
    public static Field f2143b = null;

    /* JADX INFO: renamed from: c */
    public static boolean f2144c = false;

    /* JADX INFO: renamed from: d */
    public static final int[] f2145d = {C6721e.f25922b, C6721e.f25923c, C6721e.f25934n, C6721e.f25945y, C6721e.f25901B, C6721e.f25902C, C6721e.f25903D, C6721e.f25904E, C6721e.f25905F, C6721e.f25906G, C6721e.f25924d, C6721e.f25925e, C6721e.f25926f, C6721e.f25927g, C6721e.f25928h, C6721e.f25929i, C6721e.f25930j, C6721e.f25931k, C6721e.f25932l, C6721e.f25933m, C6721e.f25935o, C6721e.f25936p, C6721e.f25937q, C6721e.f25938r, C6721e.f25939s, C6721e.f25940t, C6721e.f25941u, C6721e.f25942v, C6721e.f25943w, C6721e.f25944x, C6721e.f25946z, C6721e.f25900A};

    /* JADX INFO: renamed from: e */
    public static final InterfaceC0360a0 f2146e = new InterfaceC0360a0() { // from class: androidx.core.view.n0
        @Override // androidx.core.view.InterfaceC0360a0
        /* JADX INFO: renamed from: a */
        public final C0368d mo2048a(C0368d c0368d) {
            return C0400o0.m2258a(c0368d);
        }
    };

    /* JADX INFO: renamed from: f */
    public static final e f2147f = new e();

    /* JADX INFO: renamed from: androidx.core.view.o0$a */
    public class a extends f<Boolean> {
        public a(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo2310c(View view) {
            return Boolean.valueOf(k.m2360c(view));
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo2311d(View view, Boolean bool) {
            k.m2363f(view, bool.booleanValue());
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo2312g(Boolean bool, Boolean bool2) {
            return !m2330a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$b */
    public class b extends f<CharSequence> {
        public b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence mo2310c(View view) {
            return k.m2358a(view);
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo2311d(View view, CharSequence charSequence) {
            k.m2362e(view, charSequence);
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo2312g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$c */
    public class c extends f<CharSequence> {
        public c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence mo2310c(View view) {
            return m.m2367b(view);
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo2311d(View view, CharSequence charSequence) {
            m.m2369d(view, charSequence);
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo2312g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$d */
    public class d extends f<Boolean> {
        public d(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo2310c(View view) {
            return Boolean.valueOf(k.m2359b(view));
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo2311d(View view, Boolean bool) {
            k.m2361d(view, bool.booleanValue());
        }

        @Override // androidx.core.view.C0400o0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo2312g(Boolean bool, Boolean bool2) {
            return !m2330a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$e */
    public static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final WeakHashMap<View, Boolean> f2148a = new WeakHashMap<>();

        /* JADX INFO: renamed from: a */
        public void m2325a(View view) {
            this.f2148a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                m2327c(view);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m2326b(Map.Entry<View, Boolean> entry) {
            View key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            boolean z10 = key.isShown() && key.getWindowVisibility() == 0;
            if (zBooleanValue != z10) {
                C0400o0.m2253V(key, z10 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z10));
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m2327c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        /* JADX INFO: renamed from: d */
        public void m2328d(View view) {
            this.f2148a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            m2329e(view);
        }

        /* JADX INFO: renamed from: e */
        public final void m2329e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator<Map.Entry<View, Boolean>> it = this.f2148a.entrySet().iterator();
                while (it.hasNext()) {
                    m2326b(it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m2327c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$f */
    public static abstract class f<T> {

        /* JADX INFO: renamed from: a */
        public final int f2149a;

        /* JADX INFO: renamed from: b */
        public final Class<T> f2150b;

        /* JADX INFO: renamed from: c */
        public final int f2151c;

        /* JADX INFO: renamed from: d */
        public final int f2152d;

        public f(int i10, Class<T> cls, int i11) {
            this(i10, cls, 0, i11);
        }

        /* JADX INFO: renamed from: a */
        public boolean m2330a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        /* JADX INFO: renamed from: b */
        public final boolean m2331b() {
            return Build.VERSION.SDK_INT >= this.f2151c;
        }

        /* JADX INFO: renamed from: c */
        public abstract T mo2310c(View view);

        /* JADX INFO: renamed from: d */
        public abstract void mo2311d(View view, T t8);

        /* JADX INFO: renamed from: e */
        public T m2332e(View view) {
            if (m2331b()) {
                return mo2310c(view);
            }
            T t8 = (T) view.getTag(this.f2149a);
            if (this.f2150b.isInstance(t8)) {
                return t8;
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public void m2333f(View view, T t8) {
            if (m2331b()) {
                mo2311d(view, t8);
            } else if (mo2312g(m2332e(view), t8)) {
                C0400o0.m2276j(view);
                view.setTag(this.f2149a, t8);
                C0400o0.m2253V(view, this.f2152d);
            }
        }

        /* JADX INFO: renamed from: g */
        public abstract boolean mo2312g(T t8, T t10);

        public f(int i10, Class<T> cls, int i11, int i12) {
            this.f2149a = i10;
            this.f2150b = cls;
            this.f2152d = i11;
            this.f2151c = i12;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$g */
    public static class g {
        /* JADX INFO: renamed from: a */
        public static WindowInsets m2334a(View view, WindowInsets windowInsets) {
            return C0410t0.f2170b ? C0410t0.m2420b(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: b */
        public static WindowInsets m2335b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: c */
        public static void m2336c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$h */
    public static class h {

        /* JADX INFO: renamed from: androidx.core.view.o0$h$a */
        public class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a */
            public WindowInsetsCompat f2153a = null;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ View f2154b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC0419y f2155c;

            public a(View view, InterfaceC0419y interfaceC0419y) {
                this.f2154b = view;
                this.f2155c = interfaceC0419y;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    h.m2337a(windowInsets, this.f2154b);
                    if (windowInsetsCompat.equals(this.f2153a)) {
                        return this.f2155c.mo1838J(view, windowInsetsCompat).toWindowInsets();
                    }
                }
                this.f2153a = windowInsetsCompat;
                WindowInsetsCompat windowInsetsCompatMo1838J = this.f2155c.mo1838J(view, windowInsetsCompat);
                if (i10 >= 30) {
                    return windowInsetsCompatMo1838J.toWindowInsets();
                }
                C0400o0.m2277j0(view);
                return windowInsetsCompatMo1838J.toWindowInsets();
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m2337a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(C6721e.f25920U);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        /* JADX INFO: renamed from: b */
        public static WindowInsetsCompat m2338b(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
            WindowInsets windowInsets = windowInsetsCompat.toWindowInsets();
            if (windowInsets != null) {
                return WindowInsetsCompat.toWindowInsetsCompat(view.computeSystemWindowInsets(windowInsets, rect), view);
            }
            rect.setEmpty();
            return windowInsetsCompat;
        }

        /* JADX INFO: renamed from: c */
        public static ColorStateList m2339c(View view) {
            return view.getBackgroundTintList();
        }

        /* JADX INFO: renamed from: d */
        public static PorterDuff.Mode m2340d(View view) {
            return view.getBackgroundTintMode();
        }

        /* JADX INFO: renamed from: e */
        public static float m2341e(View view) {
            return view.getElevation();
        }

        /* JADX INFO: renamed from: f */
        public static String m2342f(View view) {
            return view.getTransitionName();
        }

        /* JADX INFO: renamed from: g */
        public static float m2343g(View view) {
            return view.getTranslationZ();
        }

        /* JADX INFO: renamed from: h */
        public static float m2344h(View view) {
            return view.getZ();
        }

        /* JADX INFO: renamed from: i */
        public static boolean m2345i(View view) {
            return view.isNestedScrollingEnabled();
        }

        /* JADX INFO: renamed from: j */
        public static void m2346j(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        /* JADX INFO: renamed from: k */
        public static void m2347k(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        /* JADX INFO: renamed from: l */
        public static void m2348l(View view, float f10) {
            view.setElevation(f10);
        }

        /* JADX INFO: renamed from: m */
        public static void m2349m(View view, InterfaceC0419y interfaceC0419y) {
            a aVar = interfaceC0419y != null ? new a(view, interfaceC0419y) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(C6721e.f25912M, aVar);
            }
            if (view.getTag(C6721e.f25911L) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(C6721e.f25920U));
            }
        }

        /* JADX INFO: renamed from: n */
        public static void m2350n(View view, String str) {
            view.setTransitionName(str);
        }

        /* JADX INFO: renamed from: o */
        public static void m2351o(View view, float f10) {
            view.setTranslationZ(f10);
        }

        /* JADX INFO: renamed from: p */
        public static void m2352p(View view, float f10) {
            view.setZ(f10);
        }

        /* JADX INFO: renamed from: q */
        public static void m2353q(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$i */
    public static class i {
        /* JADX INFO: renamed from: a */
        public static WindowInsetsCompat m2354a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(rootWindowInsets);
            windowInsetsCompat.setRootWindowInsets(windowInsetsCompat);
            windowInsetsCompat.copyRootViewBounds(view.getRootView());
            return windowInsetsCompat;
        }

        /* JADX INFO: renamed from: b */
        public static void m2355b(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$j */
    public static class j {
        /* JADX INFO: renamed from: a */
        public static int m2356a(View view) {
            return view.getImportantForAutofill();
        }

        /* JADX INFO: renamed from: b */
        public static void m2357b(View view, int i10) {
            view.setImportantForAutofill(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$k */
    public static class k {
        /* JADX INFO: renamed from: a */
        public static CharSequence m2358a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m2359b(View view) {
            return view.isAccessibilityHeading();
        }

        /* JADX INFO: renamed from: c */
        public static boolean m2360c(View view) {
            return view.isScreenReaderFocusable();
        }

        /* JADX INFO: renamed from: d */
        public static void m2361d(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        /* JADX INFO: renamed from: e */
        public static void m2362e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        /* JADX INFO: renamed from: f */
        public static void m2363f(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$l */
    public static class l {
        /* JADX INFO: renamed from: a */
        public static View.AccessibilityDelegate m2364a(View view) {
            return view.getAccessibilityDelegate();
        }

        /* JADX INFO: renamed from: b */
        public static void m2365b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$m */
    public static class m {
        /* JADX INFO: renamed from: a */
        public static WindowInsets m2366a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: b */
        public static CharSequence m2367b(View view) {
            return view.getStateDescription();
        }

        /* JADX INFO: renamed from: c */
        public static C0394l1 m2368c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return C0394l1.m2189g(windowInsetsController);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static void m2369d(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$n */
    public static final class n {
        /* JADX INFO: renamed from: a */
        public static String[] m2370a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        /* JADX INFO: renamed from: b */
        public static C0368d m2371b(View view, C0368d c0368d) {
            ContentInfo contentInfoM2073f = c0368d.m2073f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoM2073f);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoM2073f ? c0368d : C0368d.m2069g(contentInfoPerformReceiveContent);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$o */
    public interface o {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: androidx.core.view.o0$p */
    public static class p {

        /* JADX INFO: renamed from: d */
        public static final ArrayList<WeakReference<View>> f2156d = new ArrayList<>();

        /* JADX INFO: renamed from: a */
        public WeakHashMap<View, Boolean> f2157a = null;

        /* JADX INFO: renamed from: b */
        public SparseArray<WeakReference<View>> f2158b = null;

        /* JADX INFO: renamed from: c */
        public WeakReference<KeyEvent> f2159c = null;

        /* JADX INFO: renamed from: a */
        public static p m2372a(View view) {
            p pVar = (p) view.getTag(C6721e.f25918S);
            if (pVar != null) {
                return pVar;
            }
            p pVar2 = new p();
            view.setTag(C6721e.f25918S, pVar2);
            return pVar2;
        }

        /* JADX INFO: renamed from: b */
        public boolean m2373b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m2378g();
            }
            View viewM2374c = m2374c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewM2374c != null && !KeyEvent.isModifierKey(keyCode)) {
                    m2375d().put(keyCode, new WeakReference<>(viewM2374c));
                }
            }
            return viewM2374c != null;
        }

        /* JADX INFO: renamed from: c */
        public final View m2374c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f2157a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewM2374c = m2374c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewM2374c != null) {
                            return viewM2374c;
                        }
                    }
                }
                if (m2376e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public final SparseArray<WeakReference<View>> m2375d() {
            if (this.f2158b == null) {
                this.f2158b = new SparseArray<>();
            }
            return this.f2158b;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m2376e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(C6721e.f25919T);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((o) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public boolean m2377f(KeyEvent keyEvent) {
            WeakReference<View> weakReferenceValueAt;
            int iIndexOfKey;
            WeakReference<KeyEvent> weakReference = this.f2159c;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f2159c = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> sparseArrayM2375d = m2375d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayM2375d.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReferenceValueAt = null;
            } else {
                weakReferenceValueAt = sparseArrayM2375d.valueAt(iIndexOfKey);
                sparseArrayM2375d.removeAt(iIndexOfKey);
            }
            if (weakReferenceValueAt == null) {
                weakReferenceValueAt = sparseArrayM2375d.get(keyEvent.getKeyCode());
            }
            if (weakReferenceValueAt == null) {
                return false;
            }
            View view = weakReferenceValueAt.get();
            if (view != null && view.isAttachedToWindow()) {
                m2376e(view, keyEvent);
            }
            return true;
        }

        /* JADX INFO: renamed from: g */
        public final void m2378g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f2157a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f2156d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f2157a == null) {
                        this.f2157a = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = f2156d;
                        View view = arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f2157a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f2157a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: A */
    public static int m2221A(View view) {
        return view.getMinimumHeight();
    }

    /* JADX INFO: renamed from: A0 */
    public static void m2222A0(View view, InterfaceC0419y interfaceC0419y) {
        h.m2349m(view, interfaceC0419y);
    }

    @Deprecated
    /* JADX INFO: renamed from: B */
    public static int m2223B(View view) {
        return view.getMinimumWidth();
    }

    @Deprecated
    /* JADX INFO: renamed from: B0 */
    public static void m2224B0(View view, int i10, int i11, int i12, int i13) {
        view.setPaddingRelative(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: C */
    public static String[] m2225C(View view) {
        return Build.VERSION.SDK_INT >= 31 ? n.m2370a(view) : (String[]) view.getTag(C6721e.f25914O);
    }

    /* JADX INFO: renamed from: C0 */
    public static void m2226C0(View view, boolean z10) {
        m2281l0().m2333f(view, Boolean.valueOf(z10));
    }

    @Deprecated
    /* JADX INFO: renamed from: D */
    public static int m2227D(View view) {
        return view.getPaddingEnd();
    }

    /* JADX INFO: renamed from: D0 */
    public static void m2228D0(View view, int i10, int i11) {
        i.m2355b(view, i10, i11);
    }

    @Deprecated
    /* JADX INFO: renamed from: E */
    public static int m2229E(View view) {
        return view.getPaddingStart();
    }

    /* JADX INFO: renamed from: E0 */
    public static void m2230E0(View view, CharSequence charSequence) {
        m2240J0().m2333f(view, charSequence);
    }

    /* JADX INFO: renamed from: F */
    public static WindowInsetsCompat m2231F(View view) {
        return i.m2354a(view);
    }

    /* JADX INFO: renamed from: F0 */
    public static void m2232F0(View view, String str) {
        h.m2350n(view, str);
    }

    /* JADX INFO: renamed from: G */
    public static CharSequence m2233G(View view) {
        return m2240J0().m2332e(view);
    }

    /* JADX INFO: renamed from: G0 */
    public static void m2234G0(View view, float f10) {
        h.m2351o(view, f10);
    }

    /* JADX INFO: renamed from: H */
    public static String m2235H(View view) {
        return h.m2342f(view);
    }

    /* JADX INFO: renamed from: H0 */
    public static void m2236H0(View view, C0370d1.b bVar) {
        C0370d1.m2085e(view, bVar);
    }

    /* JADX INFO: renamed from: I */
    public static float m2237I(View view) {
        return h.m2343g(view);
    }

    /* JADX INFO: renamed from: I0 */
    public static void m2238I0(View view, float f10) {
        h.m2352p(view, f10);
    }

    @Deprecated
    /* JADX INFO: renamed from: J */
    public static C0394l1 m2239J(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return m.m2368c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return C0367c1.m2062a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J0 */
    public static f<CharSequence> m2240J0() {
        return new c(C6721e.f25916Q, CharSequence.class, 64, 30);
    }

    @Deprecated
    /* JADX INFO: renamed from: K */
    public static int m2241K(View view) {
        return view.getWindowSystemUiVisibility();
    }

    /* JADX INFO: renamed from: K0 */
    public static void m2242K0(View view) {
        h.m2353q(view);
    }

    /* JADX INFO: renamed from: L */
    public static float m2243L(View view) {
        return h.m2344h(view);
    }

    /* JADX INFO: renamed from: M */
    public static boolean m2244M(View view) {
        return m2282m(view) != null;
    }

    @Deprecated
    /* JADX INFO: renamed from: N */
    public static boolean m2245N(View view) {
        return view.hasOnClickListeners();
    }

    @Deprecated
    /* JADX INFO: renamed from: O */
    public static boolean m2246O(View view) {
        return view.hasTransientState();
    }

    /* JADX INFO: renamed from: P */
    public static boolean m2247P(View view) {
        Boolean boolM2332e = m2260b().m2332e(view);
        return boolM2332e != null && boolM2332e.booleanValue();
    }

    @Deprecated
    /* JADX INFO: renamed from: Q */
    public static boolean m2248Q(View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    /* JADX INFO: renamed from: R */
    public static boolean m2249R(View view) {
        return view.isLaidOut();
    }

    /* JADX INFO: renamed from: S */
    public static boolean m2250S(View view) {
        return h.m2345i(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: T */
    public static boolean m2251T(View view) {
        return view.isPaddingRelative();
    }

    /* JADX INFO: renamed from: U */
    public static boolean m2252U(View view) {
        Boolean boolM2332e = m2281l0().m2332e(view);
        return boolM2332e != null && boolM2332e.booleanValue();
    }

    /* JADX INFO: renamed from: V */
    public static void m2253V(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = m2286o(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : Barcode.FORMAT_PDF417);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(m2286o(view));
                    m2305x0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i10);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(m2286o(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public static void m2254W(View view, int i10) {
        view.offsetLeftAndRight(i10);
    }

    /* JADX INFO: renamed from: X */
    public static void m2255X(View view, int i10) {
        view.offsetTopAndBottom(i10);
    }

    /* JADX INFO: renamed from: Y */
    public static WindowInsetsCompat m2256Y(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets windowInsets = windowInsetsCompat.toWindowInsets();
        if (windowInsets != null) {
            WindowInsets windowInsetsM2335b = g.m2335b(view, windowInsets);
            if (!windowInsetsM2335b.equals(windowInsets)) {
                return WindowInsetsCompat.toWindowInsetsCompat(windowInsetsM2335b, view);
            }
        }
        return windowInsetsCompat;
    }

    @Deprecated
    /* JADX INFO: renamed from: Z */
    public static void m2257Z(View view, C13038p c13038p) {
        view.onInitializeAccessibilityNodeInfo(c13038p.m49742N0());
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C0368d m2258a(C0368d c0368d) {
        return c0368d;
    }

    /* JADX INFO: renamed from: a0 */
    public static f<CharSequence> m2259a0() {
        return new b(C6721e.f25910K, CharSequence.class, 8, 28);
    }

    /* JADX INFO: renamed from: b */
    public static f<Boolean> m2260b() {
        return new d(C6721e.f25909J, Boolean.class, 28);
    }

    @Deprecated
    /* JADX INFO: renamed from: b0 */
    public static boolean m2261b0(View view, int i10, Bundle bundle) {
        return view.performAccessibilityAction(i10, bundle);
    }

    /* JADX INFO: renamed from: c */
    public static int m2262c(View view, CharSequence charSequence, InterfaceC13041s interfaceC13041s) {
        int iM2290q = m2290q(view, charSequence);
        if (iM2290q != -1) {
            m2264d(view, new C13038p.a(iM2290q, charSequence, interfaceC13041s));
        }
        return iM2290q;
    }

    /* JADX INFO: renamed from: c0 */
    public static C0368d m2263c0(View view, C0368d c0368d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0368d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return n.m2371b(view, c0368d);
        }
        InterfaceC0421z interfaceC0421z = (InterfaceC0421z) view.getTag(C6721e.f25913N);
        if (interfaceC0421z == null) {
            return m2300v(view).mo2048a(c0368d);
        }
        C0368d c0368dMo2479a = interfaceC0421z.mo2479a(view, c0368d);
        if (c0368dMo2479a == null) {
            return null;
        }
        return m2300v(view).mo2048a(c0368dMo2479a);
    }

    /* JADX INFO: renamed from: d */
    public static void m2264d(View view, C13038p.a aVar) {
        m2276j(view);
        m2273h0(aVar.m49802b(), view);
        m2288p(view).add(aVar);
        m2253V(view, 0);
    }

    @Deprecated
    /* JADX INFO: renamed from: d0 */
    public static void m2265d0(View view) {
        view.postInvalidateOnAnimation();
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public static C0420y0 m2266e(View view) {
        if (f2142a == null) {
            f2142a = new WeakHashMap<>();
        }
        C0420y0 c0420y0 = f2142a.get(view);
        if (c0420y0 != null) {
            return c0420y0;
        }
        C0420y0 c0420y1 = new C0420y0(view);
        f2142a.put(view, c0420y1);
        return c0420y1;
    }

    @Deprecated
    /* JADX INFO: renamed from: e0 */
    public static void m2267e0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* JADX INFO: renamed from: f */
    public static WindowInsetsCompat m2268f(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
        return h.m2338b(view, windowInsetsCompat, rect);
    }

    @SuppressLint({"LambdaLast"})
    @Deprecated
    /* JADX INFO: renamed from: f0 */
    public static void m2269f0(View view, Runnable runnable, long j10) {
        view.postOnAnimationDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: g */
    public static WindowInsetsCompat m2270g(View view, WindowInsetsCompat windowInsetsCompat) {
        int i10 = Build.VERSION.SDK_INT;
        WindowInsets windowInsets = windowInsetsCompat.toWindowInsets();
        if (windowInsets != null) {
            WindowInsets windowInsetsM2366a = i10 >= 30 ? m.m2366a(view, windowInsets) : g.m2334a(view, windowInsets);
            if (!windowInsetsM2366a.equals(windowInsets)) {
                return WindowInsetsCompat.toWindowInsetsCompat(windowInsetsM2366a, view);
            }
        }
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: g0 */
    public static void m2271g0(View view, int i10) {
        m2273h0(i10, view);
        m2253V(view, 0);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m2272h(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return p.m2372a(view).m2373b(view, keyEvent);
    }

    /* JADX INFO: renamed from: h0 */
    public static void m2273h0(int i10, View view) {
        List<C13038p.a> listM2288p = m2288p(view);
        for (int i11 = 0; i11 < listM2288p.size(); i11++) {
            if (listM2288p.get(i11).m49802b() == i10) {
                listM2288p.remove(i11);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m2274i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return p.m2372a(view).m2377f(keyEvent);
    }

    /* JADX INFO: renamed from: i0 */
    public static void m2275i0(View view, C13038p.a aVar, CharSequence charSequence, InterfaceC13041s interfaceC13041s) {
        if (interfaceC13041s == null && charSequence == null) {
            m2271g0(view, aVar.m49802b());
        } else {
            m2264d(view, aVar.m49801a(charSequence, interfaceC13041s));
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m2276j(View view) {
        C0359a c0359aM2280l = m2280l(view);
        if (c0359aM2280l == null) {
            c0359aM2280l = new C0359a();
        }
        m2283m0(view, c0359aM2280l);
    }

    /* JADX INFO: renamed from: j0 */
    public static void m2277j0(View view) {
        g.m2336c(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: k */
    public static int m2278k() {
        return View.generateViewId();
    }

    /* JADX INFO: renamed from: k0 */
    public static void m2279k0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            l.m2365b(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    /* JADX INFO: renamed from: l */
    public static C0359a m2280l(View view) {
        View.AccessibilityDelegate accessibilityDelegateM2282m = m2282m(view);
        if (accessibilityDelegateM2282m == null) {
            return null;
        }
        return accessibilityDelegateM2282m instanceof C0359a.a ? ((C0359a.a) accessibilityDelegateM2282m).f2043a : new C0359a(accessibilityDelegateM2282m);
    }

    /* JADX INFO: renamed from: l0 */
    public static f<Boolean> m2281l0() {
        return new a(C6721e.f25915P, Boolean.class, 28);
    }

    /* JADX INFO: renamed from: m */
    public static View.AccessibilityDelegate m2282m(View view) {
        return Build.VERSION.SDK_INT >= 29 ? l.m2364a(view) : m2284n(view);
    }

    /* JADX INFO: renamed from: m0 */
    public static void m2283m0(View view, C0359a c0359a) {
        if (c0359a == null && (m2282m(view) instanceof C0359a.a)) {
            c0359a = new C0359a();
        }
        m2305x0(view);
        view.setAccessibilityDelegate(c0359a == null ? null : c0359a.m2038d());
    }

    /* JADX INFO: renamed from: n */
    public static View.AccessibilityDelegate m2284n(View view) {
        if (f2144c) {
            return null;
        }
        if (f2143b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f2143b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f2144c = true;
                return null;
            }
        }
        try {
            Object obj = f2143b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f2144c = true;
            return null;
        }
    }

    /* JADX INFO: renamed from: n0 */
    public static void m2285n0(View view, boolean z10) {
        m2260b().m2333f(view, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: o */
    public static CharSequence m2286o(View view) {
        return m2259a0().m2332e(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: o0 */
    public static void m2287o0(View view, int i10) {
        view.setAccessibilityLiveRegion(i10);
    }

    /* JADX INFO: renamed from: p */
    public static List<C13038p.a> m2288p(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(C6721e.f25907H);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(C6721e.f25907H, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: p0 */
    public static void m2289p0(View view, CharSequence charSequence) {
        m2259a0().m2333f(view, charSequence);
        if (charSequence != null) {
            f2147f.m2325a(view);
        } else {
            f2147f.m2328d(view);
        }
    }

    /* JADX INFO: renamed from: q */
    public static int m2290q(View view, CharSequence charSequence) {
        List<C13038p.a> listM2288p = m2288p(view);
        for (int i10 = 0; i10 < listM2288p.size(); i10++) {
            if (TextUtils.equals(charSequence, listM2288p.get(i10).m49803c())) {
                return listM2288p.get(i10).m49802b();
            }
        }
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int[] iArr = f2145d;
            if (i12 >= iArr.length || i11 != -1) {
                break;
            }
            int i13 = iArr[i12];
            boolean z10 = true;
            for (int i14 = 0; i14 < listM2288p.size(); i14++) {
                z10 &= listM2288p.get(i14).m49802b() != i13;
            }
            if (z10) {
                i11 = i13;
            }
            i12++;
        }
        return i11;
    }

    @Deprecated
    /* JADX INFO: renamed from: q0 */
    public static void m2291q0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    /* JADX INFO: renamed from: r */
    public static ColorStateList m2292r(View view) {
        return h.m2339c(view);
    }

    /* JADX INFO: renamed from: r0 */
    public static void m2293r0(View view, ColorStateList colorStateList) {
        h.m2346j(view, colorStateList);
    }

    /* JADX INFO: renamed from: s */
    public static PorterDuff.Mode m2294s(View view) {
        return h.m2340d(view);
    }

    /* JADX INFO: renamed from: s0 */
    public static void m2295s0(View view, PorterDuff.Mode mode) {
        h.m2347k(view, mode);
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    public static Display m2296t(View view) {
        return view.getDisplay();
    }

    @Deprecated
    /* JADX INFO: renamed from: t0 */
    public static void m2297t0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    /* JADX INFO: renamed from: u */
    public static float m2298u(View view) {
        return h.m2341e(view);
    }

    /* JADX INFO: renamed from: u0 */
    public static void m2299u0(View view, float f10) {
        h.m2348l(view, f10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public static InterfaceC0360a0 m2300v(View view) {
        return view instanceof InterfaceC0360a0 ? (InterfaceC0360a0) view : f2146e;
    }

    @Deprecated
    /* JADX INFO: renamed from: v0 */
    public static void m2301v0(View view, boolean z10) {
        view.setFitsSystemWindows(z10);
    }

    @Deprecated
    /* JADX INFO: renamed from: w */
    public static boolean m2302w(View view) {
        return view.getFitsSystemWindows();
    }

    @Deprecated
    /* JADX INFO: renamed from: w0 */
    public static void m2303w0(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: x */
    public static int m2304x(View view) {
        return view.getImportantForAccessibility();
    }

    /* JADX INFO: renamed from: x0 */
    public static void m2305x0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: y */
    public static int m2306y(View view) {
        return j.m2356a(view);
    }

    /* JADX INFO: renamed from: y0 */
    public static void m2307y0(View view, int i10) {
        j.m2357b(view, i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: z */
    public static int m2308z(View view) {
        return view.getLayoutDirection();
    }

    @Deprecated
    /* JADX INFO: renamed from: z0 */
    public static void m2309z0(View view, int i10) {
        view.setLabelFor(i10);
    }
}
