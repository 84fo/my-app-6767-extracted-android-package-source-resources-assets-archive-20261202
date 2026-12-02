package p371q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import p232k.C6936a;
import p299n2.C8591h;

/* JADX INFO: renamed from: q.b1 */
/* JADX INFO: loaded from: classes.dex */
public class C10154b1 {

    /* JADX INFO: renamed from: a */
    public final Context f38164a;

    /* JADX INFO: renamed from: b */
    public final TypedArray f38165b;

    /* JADX INFO: renamed from: c */
    public TypedValue f38166c;

    public C10154b1(Context context, TypedArray typedArray) {
        this.f38164a = context;
        this.f38165b = typedArray;
    }

    /* JADX INFO: renamed from: t */
    public static C10154b1 m40543t(Context context, int i10, int[] iArr) {
        return new C10154b1(context, context.obtainStyledAttributes(i10, iArr));
    }

    /* JADX INFO: renamed from: u */
    public static C10154b1 m40544u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C10154b1(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* JADX INFO: renamed from: v */
    public static C10154b1 m40545v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new C10154b1(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    /* JADX INFO: renamed from: a */
    public boolean m40546a(int i10, boolean z10) {
        return this.f38165b.getBoolean(i10, z10);
    }

    /* JADX INFO: renamed from: b */
    public int m40547b(int i10, int i11) {
        return this.f38165b.getColor(i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public ColorStateList m40548c(int i10) {
        int resourceId;
        ColorStateList colorStateListM29094a;
        return (!this.f38165b.hasValue(i10) || (resourceId = this.f38165b.getResourceId(i10, 0)) == 0 || (colorStateListM29094a = C6936a.m29094a(this.f38164a, resourceId)) == null) ? this.f38165b.getColorStateList(i10) : colorStateListM29094a;
    }

    /* JADX INFO: renamed from: d */
    public float m40549d(int i10, float f10) {
        return this.f38165b.getDimension(i10, f10);
    }

    /* JADX INFO: renamed from: e */
    public int m40550e(int i10, int i11) {
        return this.f38165b.getDimensionPixelOffset(i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public int m40551f(int i10, int i11) {
        return this.f38165b.getDimensionPixelSize(i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public Drawable m40552g(int i10) {
        int resourceId;
        return (!this.f38165b.hasValue(i10) || (resourceId = this.f38165b.getResourceId(i10, 0)) == 0) ? this.f38165b.getDrawable(i10) : C6936a.m29095b(this.f38164a, resourceId);
    }

    /* JADX INFO: renamed from: h */
    public Drawable m40553h(int i10) {
        int resourceId;
        if (!this.f38165b.hasValue(i10) || (resourceId = this.f38165b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return C10178k.m40677b().m40682d(this.f38164a, resourceId, true);
    }

    /* JADX INFO: renamed from: i */
    public float m40554i(int i10, float f10) {
        return this.f38165b.getFloat(i10, f10);
    }

    /* JADX INFO: renamed from: j */
    public Typeface m40555j(int i10, int i11, C8591h.f fVar) {
        int resourceId = this.f38165b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f38166c == null) {
            this.f38166c = new TypedValue();
        }
        return C8591h.m35380i(this.f38164a, resourceId, this.f38166c, i11, fVar);
    }

    /* JADX INFO: renamed from: k */
    public int m40556k(int i10, int i11) {
        return this.f38165b.getInt(i10, i11);
    }

    /* JADX INFO: renamed from: l */
    public int m40557l(int i10, int i11) {
        return this.f38165b.getInteger(i10, i11);
    }

    /* JADX INFO: renamed from: m */
    public int m40558m(int i10, int i11) {
        return this.f38165b.getLayoutDimension(i10, i11);
    }

    /* JADX INFO: renamed from: n */
    public int m40559n(int i10, int i11) {
        return this.f38165b.getResourceId(i10, i11);
    }

    /* JADX INFO: renamed from: o */
    public String m40560o(int i10) {
        return this.f38165b.getString(i10);
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m40561p(int i10) {
        return this.f38165b.getText(i10);
    }

    /* JADX INFO: renamed from: q */
    public CharSequence[] m40562q(int i10) {
        return this.f38165b.getTextArray(i10);
    }

    /* JADX INFO: renamed from: r */
    public TypedArray m40563r() {
        return this.f38165b;
    }

    /* JADX INFO: renamed from: s */
    public boolean m40564s(int i10) {
        return this.f38165b.hasValue(i10);
    }

    /* JADX INFO: renamed from: w */
    public TypedValue m40565w(int i10) {
        return this.f38165b.peekValue(i10);
    }

    /* JADX INFO: renamed from: x */
    public void m40566x() {
        this.f38165b.recycle();
    }
}
