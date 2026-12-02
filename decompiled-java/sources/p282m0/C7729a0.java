package p282m0;

import android.graphics.Bitmap;
import androidx.camera.core.C0300f;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC0298d;
import java.nio.ByteBuffer;
import p144g0.C5515h1;
import p144g0.C5539n1;
import p518w0.C12391b;
import p547x0.AbstractC12719b0;
import p547x0.InterfaceC12717a0;

/* JADX INFO: renamed from: m0.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C7729a0 implements InterfaceC12717a0<AbstractC12719b0<InterfaceC0298d>, Bitmap> {
    @Override // p547x0.InterfaceC12717a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Bitmap apply(AbstractC12719b0<InterfaceC0298d> abstractC12719b0) throws Throwable {
        C0300f c0300f;
        Bitmap bitmapM47844m;
        C0300f c0300f2 = null;
        try {
            try {
                int iMo48443e = abstractC12719b0.mo48443e();
                if (iMo48443e == 35) {
                    InterfaceC0298d interfaceC0298dMo48441c = abstractC12719b0.mo48441c();
                    boolean z10 = abstractC12719b0.mo48444f() % 180 != 0;
                    c0300f = new C0300f(C5539n1.m25278a(z10 ? interfaceC0298dMo48441c.getHeight() : interfaceC0298dMo48441c.getWidth(), z10 ? interfaceC0298dMo48441c.getWidth() : interfaceC0298dMo48441c.getHeight(), 1, 2));
                    try {
                        InterfaceC0298d interfaceC0298dM1421g = ImageProcessingUtil.m1421g(interfaceC0298dMo48441c, c0300f, ByteBuffer.allocateDirect(interfaceC0298dMo48441c.getWidth() * interfaceC0298dMo48441c.getHeight() * 4), abstractC12719b0.mo48444f(), false);
                        interfaceC0298dMo48441c.close();
                        if (interfaceC0298dM1421g == null) {
                            throw new C5515h1(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapM47844m = C12391b.m47833b(interfaceC0298dM1421g);
                        interfaceC0298dM1421g.close();
                    } catch (UnsupportedOperationException e10) {
                        e = e10;
                        throw new C5515h1(0, "Can't convert " + (abstractC12719b0.mo48443e() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th2) {
                        th = th2;
                        c0300f2 = c0300f;
                        if (c0300f2 != null) {
                            c0300f2.close();
                        }
                        throw th;
                    }
                } else {
                    if (iMo48443e != 256 && iMo48443e != 4101) {
                        throw new IllegalArgumentException("Invalid postview image format : " + abstractC12719b0.mo48443e());
                    }
                    InterfaceC0298d interfaceC0298dMo48441c2 = abstractC12719b0.mo48441c();
                    Bitmap bitmapM47833b = C12391b.m47833b(interfaceC0298dMo48441c2);
                    interfaceC0298dMo48441c2.close();
                    c0300f = null;
                    bitmapM47844m = C12391b.m47844m(bitmapM47833b, abstractC12719b0.mo48444f());
                }
                if (c0300f != null) {
                    c0300f.close();
                }
                return bitmapM47844m;
            } catch (UnsupportedOperationException e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
