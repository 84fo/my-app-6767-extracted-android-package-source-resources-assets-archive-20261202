package p129fd;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import androidx.annotation.NonNull;
import p435s2.C10875a;

/* JADX INFO: renamed from: fd.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5160h {
    /* JADX INFO: renamed from: a */
    public static Typeface m24083a(@NonNull Context context, @NonNull Typeface typeface) {
        return m24084b(context.getResources().getConfiguration(), typeface);
    }

    /* JADX INFO: renamed from: b */
    public static Typeface m24084b(@NonNull Configuration configuration, @NonNull Typeface typeface) {
        int i10;
        if (Build.VERSION.SDK_INT < 31 || (i10 = configuration.fontWeightAdjustment) == Integer.MAX_VALUE || i10 == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, C10875a.m42897c(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
    }
}
