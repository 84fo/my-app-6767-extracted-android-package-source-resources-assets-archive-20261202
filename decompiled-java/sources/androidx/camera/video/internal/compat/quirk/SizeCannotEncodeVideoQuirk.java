package androidx.camera.video.internal.compat.quirk;

import android.graphics.Rect;
import android.os.Build;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p283m1.InterfaceC7845r1;
import p297n0.InterfaceC8479g3;
import p353p0.C9819a0;

/* JADX INFO: loaded from: classes.dex */
public class SizeCannotEncodeVideoQuirk implements InterfaceC8479g3 {
    /* JADX INFO: renamed from: h */
    public static Set<Size> m1576h() {
        return m1577i() ? new HashSet(Collections.singletonList(new Size(720, 1280))) : Collections.EMPTY_SET;
    }

    /* JADX INFO: renamed from: i */
    private static boolean m1577i() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1578k() {
        return m1577i();
    }

    /* JADX INFO: renamed from: g */
    public Rect m1579g(Rect rect, int i10, InterfaceC7845r1 interfaceC7845r1) {
        Size sizeM39254q = C9819a0.m39254q(C9819a0.m39250m(rect), i10);
        if (!m1580j(sizeM39254q)) {
            return rect;
        }
        int iMo32290c = interfaceC7845r1 != null ? interfaceC7845r1.mo32290c() / 2 : 8;
        Rect rect2 = new Rect(rect);
        if (rect.width() == sizeM39254q.getHeight()) {
            rect2.left += iMo32290c;
            rect2.right -= iMo32290c;
            return rect2;
        }
        rect2.top += iMo32290c;
        rect2.bottom -= iMo32290c;
        return rect2;
    }

    /* JADX INFO: renamed from: j */
    public boolean m1580j(Size size) {
        return m1576h().contains(size);
    }
}
