package p102ed;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import bd.C1200o;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6842k;

/* JADX INFO: renamed from: ed.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4184e extends AbstractC4181b {

    /* JADX INFO: renamed from: h */
    public int f17227h;

    /* JADX INFO: renamed from: i */
    public int f17228i;

    /* JADX INFO: renamed from: j */
    public int f17229j;

    public C4184e(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26311f);
    }

    public C4184e(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, CircularProgressIndicator.f10420p);
    }

    public C4184e(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C6835d.f26381e0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C6835d.f26379d0);
        TypedArray typedArrayM6584i = C1200o.m6584i(context, attributeSet, C6842k.f26826e1, i10, i11, new int[0]);
        this.f17227h = Math.max(C5155c.m24057c(context, typedArrayM6584i, C6842k.f26853h1, dimensionPixelSize), this.f17200a * 2);
        this.f17228i = C5155c.m24057c(context, typedArrayM6584i, C6842k.f26844g1, dimensionPixelSize2);
        this.f17229j = typedArrayM6584i.getInt(C6842k.f26835f1, 0);
        typedArrayM6584i.recycle();
        m20582e();
    }
}
