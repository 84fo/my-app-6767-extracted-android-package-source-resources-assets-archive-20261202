package p129fd;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: fd.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5154b {
    /* JADX INFO: renamed from: a */
    public static TypedValue m24049a(@NonNull Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m24050b(@NonNull Context context, int i10, boolean z10) {
        TypedValue typedValueM24049a = m24049a(context, i10);
        if (typedValueM24049a == null || typedValueM24049a.type != 18) {
            return z10;
        }
        return typedValueM24049a.data != 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m24051c(@NonNull Context context, int i10, int i11) {
        TypedValue typedValueM24049a = m24049a(context, i10);
        return (typedValueM24049a == null || typedValueM24049a.type != 16) ? i11 : typedValueM24049a.data;
    }

    /* JADX INFO: renamed from: d */
    public static int m24052d(@NonNull Context context, int i10, @NonNull String str) {
        return m24053e(context, i10, str).data;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public static TypedValue m24053e(@NonNull Context context, int i10, @NonNull String str) {
        TypedValue typedValueM24049a = m24049a(context, i10);
        if (typedValueM24049a != null) {
            return typedValueM24049a;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public static TypedValue m24054f(@NonNull View view, int i10) {
        return m24053e(view.getContext(), i10, view.getClass().getCanonicalName());
    }
}
