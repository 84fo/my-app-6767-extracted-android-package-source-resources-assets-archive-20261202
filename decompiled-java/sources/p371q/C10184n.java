package p371q;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import p040c4.C1462f;
import p183i.C6375j;

/* JADX INFO: renamed from: q.n */
/* JADX INFO: loaded from: classes.dex */
public class C10184n {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final TextView f38303a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C1462f f38304b;

    public C10184n(@NonNull TextView textView) {
        this.f38303a = textView;
        this.f38304b = new C1462f(textView, false);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public InputFilter[] m40739a(@NonNull InputFilter[] inputFilterArr) {
        return this.f38304b.m8024a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40740b() {
        return this.f38304b.m8025b();
    }

    /* JADX INFO: renamed from: c */
    public void m40741c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f38303a.getContext().obtainStyledAttributes(attributeSet, C6375j.f24606i0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(C6375j.f24676w0) ? typedArrayObtainStyledAttributes.getBoolean(C6375j.f24676w0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m40743e(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m40742d(boolean z10) {
        this.f38304b.m8026c(z10);
    }

    /* JADX INFO: renamed from: e */
    public void m40743e(boolean z10) {
        this.f38304b.m8027d(z10);
    }

    /* JADX INFO: renamed from: f */
    public TransformationMethod m40744f(TransformationMethod transformationMethod) {
        return this.f38304b.m8028e(transformationMethod);
    }
}
