package bd;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import p129fd.C5154b;
import p217jc.C6833b;
import p217jc.C6842k;
import p371q.C10154b1;

/* JADX INFO: renamed from: bd.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C1200o {

    /* JADX INFO: renamed from: a */
    public static final int[] f5015a = {C6833b.f26321l};

    /* JADX INFO: renamed from: b */
    public static final int[] f5016b = {C6833b.f26322m};

    /* JADX INFO: renamed from: a */
    public static void m6576a(@NonNull Context context) {
        m6580e(context, f5015a, "Theme.AppCompat");
    }

    /* JADX INFO: renamed from: b */
    public static void m6577b(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26703Q7, i10, i11);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(C6842k.f26721S7, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z10) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C6833b.f26332w, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m6578c(context);
            }
        }
        m6576a(context);
    }

    /* JADX INFO: renamed from: c */
    public static void m6578c(@NonNull Context context) {
        m6580e(context, f5016b, "Theme.MaterialComponents");
    }

    /* JADX INFO: renamed from: d */
    public static void m6579d(@NonNull Context context, AttributeSet attributeSet, @NonNull int[] iArr, int i10, int i11, int... iArr2) {
        boolean zM6581f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6842k.f26703Q7, i10, i11);
        if (!typedArrayObtainStyledAttributes.getBoolean(C6842k.f26730T7, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zM6581f = typedArrayObtainStyledAttributes.getResourceId(C6842k.f26712R7, -1) != -1;
        } else {
            zM6581f = m6581f(context, attributeSet, iArr, i10, i11, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zM6581f) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m6580e(@NonNull Context context, @NonNull int[] iArr, String str) {
        if (m6583h(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    /* JADX INFO: renamed from: f */
    public static boolean m6581f(@NonNull Context context, AttributeSet attributeSet, @NonNull int[] iArr, int i10, int i11, @NonNull int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
        for (int i12 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i12, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m6582g(@NonNull Context context) {
        return C5154b.m24050b(context, C6833b.f26331v, false);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6583h(@NonNull Context context, @NonNull int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public static TypedArray m6584i(@NonNull Context context, AttributeSet attributeSet, @NonNull int[] iArr, int i10, int i11, int... iArr2) {
        m6577b(context, attributeSet, i10, i11);
        m6579d(context, attributeSet, iArr, i10, i11, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
    }

    /* JADX INFO: renamed from: j */
    public static C10154b1 m6585j(@NonNull Context context, AttributeSet attributeSet, @NonNull int[] iArr, int i10, int i11, int... iArr2) {
        m6577b(context, attributeSet, i10, i11);
        m6579d(context, attributeSet, iArr, i10, i11, iArr2);
        return C10154b1.m40545v(context, attributeSet, iArr, i10, i11);
    }
}
