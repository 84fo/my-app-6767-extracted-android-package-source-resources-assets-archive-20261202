package p121f4;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import androidx.core.view.ViewTreeObserverOnPreDrawListenerC0363b0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p467u2.C11582e;

/* JADX INFO: renamed from: f4.w0 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnknownNullness"})
public abstract class AbstractC4932w0 {

    /* JADX INFO: renamed from: f4.w0$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f20086a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f20087b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ArrayList f20088c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ArrayList f20089d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ArrayList f20090e;

        public a(int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f20086a = i10;
            this.f20087b = arrayList;
            this.f20088c = arrayList2;
            this.f20089d = arrayList3;
            this.f20090e = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i10 = 0; i10 < this.f20086a; i10++) {
                C0400o0.m2232F0((View) this.f20087b.get(i10), (String) this.f20088c.get(i10));
                C0400o0.m2232F0((View) this.f20089d.get(i10), (String) this.f20090e.get(i10));
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m23654f(List<View> list, View view) {
        int size = list.size();
        if (m23655i(list, view, size)) {
            return;
        }
        if (C0400o0.m2235H(view) != null) {
            list.add(view);
        }
        for (int i10 = size; i10 < list.size(); i10++) {
            View view2 = list.get(i10);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    if (!m23655i(list, childAt, size) && C0400o0.m2235H(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m23655i(List<View> list, View view, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (list.get(i11) == view) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m23656l(List list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo23632A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* JADX INFO: renamed from: B */
    public abstract Object mo23633B(Object obj);

    /* JADX INFO: renamed from: a */
    public abstract void mo23635a(@NonNull Object obj, @NonNull View view);

    /* JADX INFO: renamed from: b */
    public abstract void mo23636b(@NonNull Object obj, @NonNull ArrayList<View> arrayList);

    /* JADX INFO: renamed from: c */
    public void mo23657c(@NonNull Object obj) {
    }

    /* JADX INFO: renamed from: d */
    public void mo23658d(@NonNull Object obj, @NonNull Runnable runnable) {
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo23637e(@NonNull ViewGroup viewGroup, Object obj);

    /* JADX INFO: renamed from: g */
    public abstract boolean mo23638g(@NonNull Object obj);

    /* JADX INFO: renamed from: h */
    public abstract Object mo23639h(Object obj);

    /* JADX INFO: renamed from: j */
    public Object mo23659j(@NonNull ViewGroup viewGroup, @NonNull Object obj) {
        return null;
    }

    /* JADX INFO: renamed from: k */
    public void m23660k(View view, Rect rect) {
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean mo23640m() {
        if (!AbstractC4908k0.m23245N0(4)) {
            return false;
        }
        Log.i("FragmentManager", "Older versions of AndroidX Transition do not support seeking. Add dependency on AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo23641n(@NonNull Object obj) {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public abstract Object mo23642o(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: p */
    public abstract Object mo23643p(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: q */
    public ArrayList<String> m23661q(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = arrayList.get(i10);
            arrayList2.add(C0400o0.m2235H(view));
            C0400o0.m2232F0(view, null);
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo23644r(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList);

    /* JADX INFO: renamed from: s */
    public abstract void mo23645s(@NonNull Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* JADX INFO: renamed from: t */
    public void mo23662t(@NonNull Object obj, float f10) {
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo23646u(@NonNull Object obj, @NonNull Rect rect);

    /* JADX INFO: renamed from: v */
    public abstract void mo23647v(@NonNull Object obj, View view);

    /* JADX INFO: renamed from: w */
    public void mo23648w(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, @NonNull Object obj, @NonNull C11582e c11582e, @NonNull Runnable runnable) {
        mo23663x(componentCallbacksC4919q, obj, c11582e, null, runnable);
    }

    /* JADX INFO: renamed from: x */
    public void mo23663x(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, @NonNull Object obj, @NonNull C11582e c11582e, Runnable runnable, @NonNull Runnable runnable2) {
        runnable2.run();
    }

    /* JADX INFO: renamed from: y */
    public void m23664y(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = arrayList.get(i10);
            String strM2235H = C0400o0.m2235H(view2);
            arrayList4.add(strM2235H);
            if (strM2235H != null) {
                C0400o0.m2232F0(view2, null);
                String str = map.get(strM2235H);
                for (int i11 = 0; i11 < size; i11++) {
                    if (str.equals(arrayList3.get(i11))) {
                        C0400o0.m2232F0(arrayList2.get(i11), strM2235H);
                        break;
                    }
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC0363b0.m2057a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* JADX INFO: renamed from: z */
    public abstract void mo23649z(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList);
}
