package p047ce;

import com.google.android.gms.common.api.Status;
import ee.C4190a;
import p268l9.C7481b;

/* JADX INFO: renamed from: ce.a */
/* JADX INFO: loaded from: classes2.dex */
public class C1533a extends C7481b {
    public C1533a(int i10) {
        super(new Status(i10, String.format("Split Install Error(%d): %s", Integer.valueOf(i10), C4190a.m20661b(i10))));
        if (i10 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }

    /* JADX INFO: renamed from: c */
    public int m8253c() {
        return super.m31188b();
    }
}
