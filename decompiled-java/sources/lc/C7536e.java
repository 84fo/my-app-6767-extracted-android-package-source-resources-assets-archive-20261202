package lc;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.view.View;
import androidx.annotation.NonNull;
import p217jc.C6833b;
import p217jc.C6838g;

/* JADX INFO: renamed from: lc.e */
/* JADX INFO: loaded from: classes2.dex */
public class C7536e {

    /* JADX INFO: renamed from: a */
    public static final int[] f28779a = {R.attr.stateListAnimator};

    /* JADX INFO: renamed from: a */
    public static void m31267a(@NonNull View view, float f10) {
        int integer = view.getResources().getInteger(C6838g.f26472a);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j10 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, C6833b.f26306c0, -C6833b.f26308d0}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j10));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(view, "elevation", f10).setDuration(j10));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }
}
