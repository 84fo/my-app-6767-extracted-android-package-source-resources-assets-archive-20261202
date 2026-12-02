package p589yc;

import android.content.Context;
import android.graphics.Color;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0339c;
import p129fd.C5154b;
import p217jc.C6833b;
import vc.C12025a;

/* JADX INFO: renamed from: yc.a */
/* JADX INFO: loaded from: classes2.dex */
public class C13184a {

    /* JADX INFO: renamed from: f */
    public static final int f48345f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a */
    public final boolean f48346a;

    /* JADX INFO: renamed from: b */
    public final int f48347b;

    /* JADX INFO: renamed from: c */
    public final int f48348c;

    /* JADX INFO: renamed from: d */
    public final int f48349d;

    /* JADX INFO: renamed from: e */
    public final float f48350e;

    public C13184a(@NonNull Context context) {
        this(C5154b.m24050b(context, C6833b.f26328s, false), C12025a.m46586b(context, C6833b.f26327r, 0), C12025a.m46586b(context, C6833b.f26326q, 0), C12025a.m46586b(context, C6833b.f26324o, 0), context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: a */
    public float m50381a(float f10) {
        float f11 = this.f48350e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* JADX INFO: renamed from: b */
    public int m50382b(int i10, float f10) {
        int i11;
        float fM50381a = m50381a(f10);
        int iAlpha = Color.alpha(i10);
        int iM46594j = C12025a.m46594j(C0339c.m1924l(i10, 255), this.f48347b, fM50381a);
        if (fM50381a > 0.0f && (i11 = this.f48348c) != 0) {
            iM46594j = C12025a.m46593i(iM46594j, C0339c.m1924l(i11, f48345f));
        }
        return C0339c.m1924l(iM46594j, iAlpha);
    }

    /* JADX INFO: renamed from: c */
    public int m50383c(int i10, float f10) {
        return (this.f48346a && m50385e(i10)) ? m50382b(i10, f10) : i10;
    }

    /* JADX INFO: renamed from: d */
    public boolean m50384d() {
        return this.f48346a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m50385e(int i10) {
        return C0339c.m1924l(i10, 255) == this.f48349d;
    }

    public C13184a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f48346a = z10;
        this.f48347b = i10;
        this.f48348c = i11;
        this.f48349d = i12;
        this.f48350e = f10;
    }
}
