package p040c4;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C0670c;

/* JADX INFO: renamed from: c4.h */
/* JADX INFO: loaded from: classes.dex */
public class C1464h implements TransformationMethod {

    /* JADX INFO: renamed from: a */
    public final TransformationMethod f6214a;

    public C1464h(TransformationMethod transformationMethod) {
        this.f6214a = transformationMethod;
    }

    /* JADX INFO: renamed from: a */
    public TransformationMethod m8047a() {
        return this.f6214a;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, @NonNull View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f6214a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || C0670c.m3510c().m3516e() != 1) ? charSequence : C0670c.m3510c().m3523p(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z10, int i10, Rect rect) {
        TransformationMethod transformationMethod = this.f6214a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z10, i10, rect);
        }
    }
}
