package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import p204j.C6701m;

/* JADX INFO: renamed from: com.google.android.material.bottomsheet.b */
/* JADX INFO: loaded from: classes2.dex */
public class C2627b extends C6701m {

    /* JADX INFO: renamed from: v0 */
    public boolean f9878v0;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.b$b */
    public class b extends BottomSheetBehavior.AbstractC2623g {
        public b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: b */
        public void mo12541b(@NonNull View view, float f10) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: c */
        public void mo12542c(@NonNull View view, int i10) {
            if (i10 == 5) {
                C2627b.this.m12565v2();
            }
        }
    }

    @Override // p121f4.DialogInterfaceOnCancelListenerC4915o
    /* JADX INFO: renamed from: e2 */
    public void mo12564e2() {
        if (m12567x2(false)) {
            return;
        }
        super.mo12564e2();
    }

    @Override // p204j.C6701m, p121f4.DialogInterfaceOnCancelListenerC4915o
    @NonNull
    /* JADX INFO: renamed from: k2 */
    public Dialog mo6837k2(Bundle bundle) {
        return new DialogC2626a(mo17065v(), m23415j2());
    }

    /* JADX INFO: renamed from: v2 */
    public final void m12565v2() {
        if (this.f9878v0) {
            super.m23411f2();
        } else {
            super.mo12564e2();
        }
    }

    /* JADX INFO: renamed from: w2 */
    public final void m12566w2(@NonNull BottomSheetBehavior<?> bottomSheetBehavior, boolean z10) {
        this.f9878v0 = z10;
        if (bottomSheetBehavior.m12533v0() == 5) {
            m12565v2();
            return;
        }
        if (m23413h2() instanceof DialogC2626a) {
            ((DialogC2626a) m23413h2()).m12559y();
        }
        bottomSheetBehavior.m12504c0(new b());
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: x2 */
    public final boolean m12567x2(boolean z10) {
        Dialog dialogM23413h2 = m23413h2();
        if (!(dialogM23413h2 instanceof DialogC2626a)) {
            return false;
        }
        DialogC2626a dialogC2626a = (DialogC2626a) dialogM23413h2;
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorM12557v = dialogC2626a.m12557v();
        if (!bottomSheetBehaviorM12557v.m12474B0() || !dialogC2626a.m12558w()) {
            return false;
        }
        m12566w2(bottomSheetBehaviorM12557v, z10);
        return true;
    }
}
