package p308nd;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import p129fd.C5154b;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6842k;
import p333od.C9636a;
import p371q.C10156c0;

/* JADX INFO: renamed from: nd.a */
/* JADX INFO: loaded from: classes2.dex */
public class C8666a extends C10156c0 {
    public C8666a(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m35595t(Context context) {
        return C5154b.m24050b(context, C6833b.f26312f0, true);
    }

    /* JADX INFO: renamed from: u */
    public static int m35596u(@NonNull Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C6842k.f26973u4, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C6842k.f26982v4, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: w */
    public static int m35597w(@NonNull Context context, @NonNull TypedArray typedArray, @NonNull int... iArr) {
        int iM24057c = -1;
        for (int i10 = 0; i10 < iArr.length && iM24057c < 0; i10++) {
            iM24057c = C5155c.m24057c(context, typedArray, iArr[i10], -1);
        }
        return iM24057c;
    }

    /* JADX INFO: renamed from: x */
    public static boolean m35598x(@NonNull Context context, @NonNull Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, C6842k.f26973u4, i10, i11);
        int iM35597w = m35597w(context, typedArrayObtainStyledAttributes, C6842k.f26991w4, C6842k.f27000x4);
        typedArrayObtainStyledAttributes.recycle();
        return iM35597w != -1;
    }

    /* JADX INFO: renamed from: s */
    public final void m35599s(@NonNull Resources.Theme theme, int i10) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i10, C6842k.f26937q4);
        int iM35597w = m35597w(getContext(), typedArrayObtainStyledAttributes, C6842k.f26955s4, C6842k.f26964t4);
        typedArrayObtainStyledAttributes.recycle();
        if (iM35597w >= 0) {
            setLineHeight(iM35597w);
        }
    }

    @Override // p371q.C10156c0, android.widget.TextView
    public void setTextAppearance(@NonNull Context context, int i10) {
        super.setTextAppearance(context, i10);
        if (m35595t(context)) {
            m35599s(context.getTheme(), i10);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m35600v(AttributeSet attributeSet, int i10, int i11) {
        int iM35596u;
        Context context = getContext();
        if (m35595t(context)) {
            Resources.Theme theme = context.getTheme();
            if (m35598x(context, theme, attributeSet, i10, i11) || (iM35596u = m35596u(theme, attributeSet, i10, i11)) == -1) {
                return;
            }
            m35599s(theme, iM35596u);
        }
    }

    public C8666a(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(C9636a.m38607c(context, attributeSet, i10, 0), attributeSet, i10);
        m35600v(attributeSet, i10, 0);
    }
}
