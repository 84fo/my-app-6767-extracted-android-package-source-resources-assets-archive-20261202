package p333od;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import p217jc.C6833b;
import p319o.C9065d;

/* JADX INFO: renamed from: od.a */
/* JADX INFO: loaded from: classes2.dex */
public class C9636a {

    /* JADX INFO: renamed from: a */
    public static final int[] f36259a = {R.attr.theme, C6833b.f26316h0};

    /* JADX INFO: renamed from: b */
    public static final int[] f36260b = {C6833b.f26279E};

    /* JADX INFO: renamed from: a */
    public static int m38605a(@NonNull Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f36259a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* JADX INFO: renamed from: b */
    public static int m38606b(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f36260b, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static Context m38607c(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        int iM38606b = m38606b(context, attributeSet, i10, i11);
        boolean z10 = (context instanceof C9065d) && ((C9065d) context).m37057c() == iM38606b;
        if (iM38606b == 0 || z10) {
            return context;
        }
        C9065d c9065d = new C9065d(context, iM38606b);
        int iM38605a = m38605a(context, attributeSet);
        if (iM38605a != 0) {
            c9065d.getTheme().applyStyle(iM38605a, true);
        }
        return c9065d;
    }
}
