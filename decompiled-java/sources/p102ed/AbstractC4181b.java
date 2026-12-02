package p102ed;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import bd.C1200o;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6842k;
import vc.C12025a;

/* JADX INFO: renamed from: ed.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4181b {

    /* JADX INFO: renamed from: a */
    public int f17200a;

    /* JADX INFO: renamed from: b */
    public int f17201b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public int[] f17202c = new int[0];

    /* JADX INFO: renamed from: d */
    public int f17203d;

    /* JADX INFO: renamed from: e */
    public int f17204e;

    /* JADX INFO: renamed from: f */
    public int f17205f;

    /* JADX INFO: renamed from: g */
    public int f17206g;

    public AbstractC4181b(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C6835d.f26383f0);
        TypedArray typedArrayM6584i = C1200o.m6584i(context, attributeSet, C6842k.f26995x, i10, i11, new int[0]);
        this.f17200a = C5155c.m24057c(context, typedArrayM6584i, C6842k.f26605G, dimensionPixelSize);
        this.f17201b = Math.min(C5155c.m24057c(context, typedArrayM6584i, C6842k.f26596F, 0), this.f17200a / 2);
        this.f17204e = typedArrayM6584i.getInt(C6842k.f26569C, 0);
        this.f17205f = typedArrayM6584i.getInt(C6842k.f27004y, 0);
        this.f17206g = typedArrayM6584i.getDimensionPixelSize(C6842k.f26551A, 0);
        m20580c(context, typedArrayM6584i);
        m20581d(context, typedArrayM6584i);
        typedArrayM6584i.recycle();
    }

    /* JADX INFO: renamed from: a */
    public boolean m20578a() {
        return this.f17205f != 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m20579b() {
        return this.f17204e != 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m20580c(@NonNull Context context, @NonNull TypedArray typedArray) {
        if (!typedArray.hasValue(C6842k.f27013z)) {
            this.f17202c = new int[]{C12025a.m46586b(context, C6833b.f26321l, -1)};
            return;
        }
        if (typedArray.peekValue(C6842k.f27013z).type != 1) {
            this.f17202c = new int[]{typedArray.getColor(C6842k.f27013z, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(C6842k.f27013z, -1));
        this.f17202c = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m20581d(@NonNull Context context, @NonNull TypedArray typedArray) {
        if (typedArray.hasValue(C6842k.f26587E)) {
            this.f17203d = typedArray.getColor(C6842k.f26587E, -1);
            return;
        }
        this.f17203d = this.f17202c[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f10 = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f17203d = C12025a.m46585a(this.f17203d, (int) (f10 * 255.0f));
    }

    /* JADX INFO: renamed from: e */
    public void m20582e() {
        if (this.f17206g < 0) {
            throw new IllegalArgumentException("indicatorTrackGapSize must be >= 0.");
        }
    }
}
