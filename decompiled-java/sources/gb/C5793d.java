package gb;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: renamed from: gb.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5793d {

    /* JADX INFO: renamed from: b */
    public final int f22845b;

    /* JADX INFO: renamed from: c */
    public int f22846c = -1;

    /* JADX INFO: renamed from: d */
    public int f22847d = 0;

    /* JADX INFO: renamed from: e */
    public int f22848e = 0;

    /* JADX INFO: renamed from: f */
    public int f22849f = 0;

    /* JADX INFO: renamed from: g */
    public int f22850g = 0;

    /* JADX INFO: renamed from: a */
    public IBinder f22844a = null;

    public C5793d(int i10, IBinder iBinder) {
        this.f22845b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m25998a() {
        Bundle bundle = new Bundle();
        bundle.putInt("popupLocationInfo.gravity", this.f22845b);
        bundle.putInt("popupLocationInfo.displayId", this.f22846c);
        bundle.putInt("popupLocationInfo.left", this.f22847d);
        bundle.putInt("popupLocationInfo.top", this.f22848e);
        bundle.putInt("popupLocationInfo.right", this.f22849f);
        bundle.putInt("popupLocationInfo.bottom", this.f22850g);
        return bundle;
    }
}
