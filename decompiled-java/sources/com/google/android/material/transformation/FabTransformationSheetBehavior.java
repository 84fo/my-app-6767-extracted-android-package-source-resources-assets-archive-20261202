package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0400o0;
import java.util.HashMap;
import java.util.Map;
import p217jc.C6832a;
import p245kc.C7105h;
import p245kc.C7107j;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* JADX INFO: renamed from: i */
    public Map<View, Integer> f10840i;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    /* JADX INFO: renamed from: L */
    public boolean mo13679L(@NonNull View view, @NonNull View view2, boolean z10, boolean z11) {
        m13705k0(view2, z10);
        return super.mo13679L(view, view2, z10, z11);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    @NonNull
    /* JADX INFO: renamed from: i0 */
    public FabTransformationBehavior.C2754e mo13702i0(Context context, boolean z10) {
        int i10 = z10 ? C6832a.f26274d : C6832a.f26273c;
        FabTransformationBehavior.C2754e c2754e = new FabTransformationBehavior.C2754e();
        c2754e.f10833a = C7105h.m29619c(context, i10);
        c2754e.f10834b = new C7107j(17, 0.0f, 0.0f);
        return c2754e;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m13705k0(@NonNull View view, boolean z10) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                this.f10840i = new HashMap(childCount);
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                boolean z11 = (childAt.getLayoutParams() instanceof CoordinatorLayout.C0328f) && (((CoordinatorLayout.C0328f) childAt.getLayoutParams()).m1874f() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z11) {
                    if (z10) {
                        this.f10840i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        C0400o0.m2303w0(childAt, 4);
                    } else {
                        Map<View, Integer> map = this.f10840i;
                        if (map != null && map.containsKey(childAt)) {
                            C0400o0.m2303w0(childAt, this.f10840i.get(childAt).intValue());
                        }
                    }
                }
            }
            if (z10) {
                return;
            }
            this.f10840i = null;
        }
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
