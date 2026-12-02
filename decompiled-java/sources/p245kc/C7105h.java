package p245kc;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import p519w1.C12405j;

/* JADX INFO: renamed from: kc.h */
/* JADX INFO: loaded from: classes2.dex */
public class C7105h {

    /* JADX INFO: renamed from: a */
    public final C12405j<String, C7106i> f27850a = new C12405j<>();

    /* JADX INFO: renamed from: b */
    public final C12405j<String, PropertyValuesHolder[]> f27851b = new C12405j<>();

    /* JADX INFO: renamed from: a */
    public static void m29617a(@NonNull C7105h c7105h, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c7105h.m29624h(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c7105h.m29625i(objectAnimator.getPropertyName(), C7106i.m29626b(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C7105h m29618b(@NonNull Context context, @NonNull TypedArray typedArray, int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return m29619c(context, resourceId);
    }

    /* JADX INFO: renamed from: c */
    public static C7105h m29619c(@NonNull Context context, int i10) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i10);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return m29620d(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return m29620d(arrayList);
        } catch (Exception e10) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i10), e10);
            return null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C7105h m29620d(@NonNull List<Animator> list) {
        C7105h c7105h = new C7105h();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            m29617a(c7105h, list.get(i10));
        }
        return c7105h;
    }

    /* JADX INFO: renamed from: e */
    public C7106i m29621e(String str) {
        if (m29623g(str)) {
            return this.f27850a.get(str);
        }
        throw new IllegalArgumentException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7105h) {
            return this.f27850a.equals(((C7105h) obj).f27850a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public long m29622f() {
        int size = this.f27850a.getSize();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            C7106i c7106iM47908j = this.f27850a.m47908j(i10);
            jMax = Math.max(jMax, c7106iM47908j.m29629c() + c7106iM47908j.m29630d());
        }
        return jMax;
    }

    /* JADX INFO: renamed from: g */
    public boolean m29623g(String str) {
        return this.f27850a.get(str) != null;
    }

    /* JADX INFO: renamed from: h */
    public void m29624h(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.f27851b.put(str, propertyValuesHolderArr);
    }

    public int hashCode() {
        return this.f27850a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public void m29625i(String str, C7106i c7106i) {
        this.f27850a.put(str, c7106i);
    }

    @NonNull
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f27850a + "}\n";
    }
}
