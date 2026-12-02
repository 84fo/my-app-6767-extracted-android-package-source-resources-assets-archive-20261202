package p062d0;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import java.util.ArrayList;
import java.util.Comparator;
import p036c0.C1434e;
import p353p0.C9823e;

/* JADX INFO: renamed from: d0.w */
/* JADX INFO: loaded from: classes.dex */
public class C3513w {

    /* JADX INFO: renamed from: b */
    public static final Size f15164b = new Size(320, 240);

    /* JADX INFO: renamed from: c */
    public static final Comparator<Size> f15165c = new C9823e();

    /* JADX INFO: renamed from: a */
    public final RepeatingStreamConstraintForVideoRecordingQuirk f15166a = (RepeatingStreamConstraintForVideoRecordingQuirk) C1434e.m7711b(RepeatingStreamConstraintForVideoRecordingQuirk.class);

    /* JADX INFO: renamed from: a */
    public Size[] m18601a(Size[] sizeArr) {
        if (this.f15166a == null || !RepeatingStreamConstraintForVideoRecordingQuirk.m1389g()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (f15165c.compare(size, f15164b) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
