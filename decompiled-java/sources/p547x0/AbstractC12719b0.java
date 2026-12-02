package p547x0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.InterfaceC0298d;
import p297n0.InterfaceC8464e0;
import p353p0.C9819a0;
import p353p0.C9825g;
import p518w0.C12391b;
import p549x2.C12778g;

/* JADX INFO: renamed from: x0.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12719b0<T> {
    /* JADX INFO: renamed from: j */
    public static AbstractC12719b0<Bitmap> m48447j(Bitmap bitmap, C9825g c9825g, Rect rect, int i10, Matrix matrix, InterfaceC8464e0 interfaceC8464e0) {
        return new C12718b(bitmap, c9825g, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i10, matrix, interfaceC8464e0);
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC12719b0<InterfaceC0298d> m48448k(InterfaceC0298d interfaceC0298d, C9825g c9825g, Rect rect, int i10, Matrix matrix, InterfaceC8464e0 interfaceC8464e0) {
        return m48449l(interfaceC0298d, c9825g, new Size(interfaceC0298d.getWidth(), interfaceC0298d.getHeight()), rect, i10, matrix, interfaceC8464e0);
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC12719b0<InterfaceC0298d> m48449l(InterfaceC0298d interfaceC0298d, C9825g c9825g, Size size, Rect rect, int i10, Matrix matrix, InterfaceC8464e0 interfaceC8464e0) {
        if (C12391b.m47841j(interfaceC0298d.getFormat())) {
            C12778g.m48588h(c9825g, "JPEG image must have Exif.");
        }
        return new C12718b(interfaceC0298d, c9825g, interfaceC0298d.getFormat(), size, rect, i10, matrix, interfaceC8464e0);
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC12719b0<byte[]> m48450m(byte[] bArr, C9825g c9825g, int i10, Size size, Rect rect, int i11, Matrix matrix, InterfaceC8464e0 interfaceC8464e0) {
        return new C12718b(bArr, c9825g, i10, size, rect, i11, matrix, interfaceC8464e0);
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC8464e0 mo48439a();

    /* JADX INFO: renamed from: b */
    public abstract Rect mo48440b();

    /* JADX INFO: renamed from: c */
    public abstract T mo48441c();

    /* JADX INFO: renamed from: d */
    public abstract C9825g mo48442d();

    /* JADX INFO: renamed from: e */
    public abstract int mo48443e();

    /* JADX INFO: renamed from: f */
    public abstract int mo48444f();

    /* JADX INFO: renamed from: g */
    public abstract Matrix mo48445g();

    /* JADX INFO: renamed from: h */
    public abstract Size mo48446h();

    /* JADX INFO: renamed from: i */
    public boolean m48451i() {
        return C9819a0.m39245h(mo48440b(), mo48446h());
    }
}
