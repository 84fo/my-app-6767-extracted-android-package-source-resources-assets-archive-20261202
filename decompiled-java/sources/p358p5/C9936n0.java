package p358p5;

import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.n0 */
/* JADX INFO: loaded from: classes.dex */
public class C9936n0 extends C9934m0 {
    @Override // p358p5.C9928j0
    /* JADX INFO: renamed from: b */
    public float mo39659b(@NonNull View view) {
        return view.getTransitionAlpha();
    }

    @Override // p358p5.C9932l0, p358p5.C9928j0
    /* JADX INFO: renamed from: d */
    public void mo39661d(@NonNull View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // p358p5.C9928j0
    /* JADX INFO: renamed from: e */
    public void mo39662e(@NonNull View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // p358p5.C9934m0, p358p5.C9928j0
    /* JADX INFO: renamed from: f */
    public void mo39663f(@NonNull View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // p358p5.C9930k0, p358p5.C9928j0
    /* JADX INFO: renamed from: g */
    public void mo39664g(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p358p5.C9930k0, p358p5.C9928j0
    /* JADX INFO: renamed from: h */
    public void mo39665h(@NonNull View view, @NonNull Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
