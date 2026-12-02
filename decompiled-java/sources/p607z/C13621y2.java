package p607z;

import android.hardware.camera2.CameraCharacteristics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p001a0.C0013f;
import p001a0.C0034p0;
import p144g0.C5547p1;
import p144g0.C5569v;
import p144g0.C5577x;
import p144g0.InterfaceC5561t;
import p297n0.InterfaceC8520o0;

/* JADX INFO: renamed from: z.y2 */
/* JADX INFO: loaded from: classes.dex */
public class C13621y2 {
    /* JADX INFO: renamed from: a */
    public static String m51817a(C0034p0 c0034p0, Integer num, List<String> list) {
        if (num != null && list.contains("0") && list.contains("1")) {
            if (num.intValue() == 1) {
                if (((Integer) c0034p0.m64c("0").m9a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return "1";
                }
            } else if (num.intValue() == 0 && ((Integer) c0034p0.m64c("1").m9a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return "0";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m51818b(C13436a0 c13436a0, C5569v c5569v, List<String> list) throws C5547p1 {
        String strM51817a;
        try {
            ArrayList arrayList = new ArrayList();
            if (c5569v == null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            } else {
                try {
                    strM51817a = m51817a(c13436a0.mo34996a(), c5569v.m25357d(), list);
                } catch (IllegalStateException unused) {
                    strM51817a = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str : list) {
                    if (!str.equals(strM51817a)) {
                        arrayList2.add(c13436a0.m51169h(str));
                    }
                }
                Iterator<InterfaceC5561t> it2 = c5569v.m25355b(arrayList2).iterator();
                while (it2.hasNext()) {
                    arrayList.add(((InterfaceC8520o0) it2.next()).mo6202e());
                }
            }
            return arrayList;
        } catch (C0013f e10) {
            throw new C5547p1(C13439a3.m51174a(e10));
        } catch (C5577x e11) {
            throw new C5547p1(e11);
        }
    }
}
