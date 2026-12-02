package p129fd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import p232k.C6936a;
import p371q.C10154b1;

/* JADX INFO: renamed from: fd.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5155c {
    /* JADX INFO: renamed from: a */
    public static ColorStateList m24055a(@NonNull Context context, @NonNull TypedArray typedArray, int i10) {
        int resourceId;
        ColorStateList colorStateListM29094a;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListM29094a = C6936a.m29094a(context, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListM29094a;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m24056b(@NonNull Context context, @NonNull C10154b1 c10154b1, int i10) {
        int iM40559n;
        ColorStateList colorStateListM29094a;
        return (!c10154b1.m40564s(i10) || (iM40559n = c10154b1.m40559n(i10, 0)) == 0 || (colorStateListM29094a = C6936a.m29094a(context, iM40559n)) == null) ? c10154b1.m40548c(i10) : colorStateListM29094a;
    }

    /* JADX INFO: renamed from: c */
    public static int m24057c(@NonNull Context context, @NonNull TypedArray typedArray, int i10, int i11) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i10, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i10, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i11);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* JADX INFO: renamed from: d */
    public static Drawable m24058d(@NonNull Context context, @NonNull TypedArray typedArray, int i10) {
        int resourceId;
        Drawable drawableM29095b;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (drawableM29095b = C6936a.m29095b(context, resourceId)) == null) ? typedArray.getDrawable(i10) : drawableM29095b;
    }

    /* JADX INFO: renamed from: e */
    public static int m24059e(@NonNull TypedArray typedArray, int i10, int i11) {
        return typedArray.hasValue(i10) ? i10 : i11;
    }

    /* JADX INFO: renamed from: f */
    public static C5156d m24060f(@NonNull Context context, @NonNull TypedArray typedArray, int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return new C5156d(context, resourceId);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m24061g(@NonNull Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m24062h(@NonNull Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}
