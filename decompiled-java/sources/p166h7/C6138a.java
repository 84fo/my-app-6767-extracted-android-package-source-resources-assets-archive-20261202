package p166h7;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import p454t7.C11201j;

/* JADX INFO: renamed from: h7.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6138a extends Paint {
    public C6138a() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(C11201j.m44088c(i10, 0, 255));
        } else {
            setColor((C11201j.m44088c(i10, 0, 255) << 24) | (getColor() & 16777215));
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(@NonNull LocaleList localeList) {
    }

    public C6138a(int i10) {
        super(i10);
    }

    public C6138a(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public C6138a(int i10, PorterDuff.Mode mode) {
        super(i10);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
