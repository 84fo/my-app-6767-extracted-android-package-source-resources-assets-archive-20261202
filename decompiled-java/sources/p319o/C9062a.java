package p319o;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import p183i.C6366a;
import p183i.C6367b;
import p183i.C6369d;
import p183i.C6375j;

/* JADX INFO: renamed from: o.a */
/* JADX INFO: loaded from: classes.dex */
public class C9062a {

    /* JADX INFO: renamed from: a */
    public Context f34477a;

    public C9062a(Context context) {
        this.f34477a = context;
    }

    /* JADX INFO: renamed from: b */
    public static C9062a m37043b(Context context) {
        return new C9062a(context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m37044a() {
        return this.f34477a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* JADX INFO: renamed from: c */
    public int m37045c() {
        return this.f34477a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* JADX INFO: renamed from: d */
    public int m37046d() {
        Configuration configuration = this.f34477a.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600) {
            return 5;
        }
        if (i10 > 960 && i11 > 720) {
            return 5;
        }
        if (i10 > 720 && i11 > 960) {
            return 5;
        }
        if (i10 >= 500) {
            return 4;
        }
        if (i10 > 640 && i11 > 480) {
            return 4;
        }
        if (i10 <= 480 || i11 <= 640) {
            return i10 >= 360 ? 3 : 2;
        }
        return 4;
    }

    /* JADX INFO: renamed from: e */
    public int m37047e() {
        return this.f34477a.getResources().getDimensionPixelSize(C6369d.f24297b);
    }

    /* JADX INFO: renamed from: f */
    public int m37048f() {
        TypedArray typedArrayObtainStyledAttributes = this.f34477a.obtainStyledAttributes(null, C6375j.f24565a, C6366a.f24263c, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(C6375j.f24610j, 0);
        Resources resources = this.f34477a.getResources();
        if (!m37049g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C6369d.f24296a));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* JADX INFO: renamed from: g */
    public boolean m37049g() {
        return this.f34477a.getResources().getBoolean(C6367b.f24287a);
    }

    /* JADX INFO: renamed from: h */
    public boolean m37050h() {
        return true;
    }
}
