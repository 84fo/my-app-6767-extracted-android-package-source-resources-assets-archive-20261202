package p282m0;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.InterfaceC0298d;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;
import p144g0.C5515h1;
import p297n0.C8503k3;
import p353p0.C9819a0;
import p353p0.C9825g;
import p493v0.C11956d;
import p518w0.C12391b;
import p547x0.AbstractC12719b0;
import p547x0.InterfaceC12717a0;

/* JADX INFO: renamed from: m0.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7732b0 implements InterfaceC12717a0<a, AbstractC12719b0<byte[]>> {

    /* JADX INFO: renamed from: a */
    public final C11956d f29391a;

    /* JADX INFO: renamed from: m0.b0$a */
    public static abstract class a {
        /* JADX INFO: renamed from: c */
        public static a m31919c(AbstractC12719b0<InterfaceC0298d> abstractC12719b0, int i10) {
            return new C7737d(abstractC12719b0, i10);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo31920a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC12719b0<InterfaceC0298d> mo31921b();
    }

    public C7732b0(C8503k3 c8503k3) {
        this.f29391a = new C11956d(c8503k3);
    }

    /* JADX INFO: renamed from: b */
    public static C9825g m31915b(byte[] bArr) throws C5515h1 {
        try {
            return C9825g.m39289k(new ByteArrayInputStream(bArr));
        } catch (IOException e10) {
            throw new C5515h1(0, "Failed to extract Exif from YUV-generated JPEG", e10);
        }
    }

    @Override // p547x0.InterfaceC12717a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC12719b0<byte[]> apply(a aVar) {
        AbstractC12719b0<byte[]> abstractC12719b0M31918d;
        try {
            int iMo48443e = aVar.mo31921b().mo48443e();
            if (iMo48443e != 35) {
                if (iMo48443e != 256 && iMo48443e != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + iMo48443e);
                }
                abstractC12719b0M31918d = m31917c(aVar, iMo48443e);
            } else {
                abstractC12719b0M31918d = m31918d(aVar);
            }
            aVar.mo31921b().mo48441c().close();
            return abstractC12719b0M31918d;
        } catch (Throwable th2) {
            aVar.mo31921b().mo48441c().close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC12719b0<byte[]> m31917c(a aVar, int i10) {
        AbstractC12719b0<InterfaceC0298d> abstractC12719b0Mo31921b = aVar.mo31921b();
        byte[] bArrM46360a = this.f29391a.m46360a(abstractC12719b0Mo31921b.mo48441c());
        C9825g c9825gMo48442d = abstractC12719b0Mo31921b.mo48442d();
        Objects.requireNonNull(c9825gMo48442d);
        return AbstractC12719b0.m48450m(bArrM46360a, c9825gMo48442d, i10, abstractC12719b0Mo31921b.mo48446h(), abstractC12719b0Mo31921b.mo48440b(), abstractC12719b0Mo31921b.mo48444f(), abstractC12719b0Mo31921b.mo48445g(), abstractC12719b0Mo31921b.mo48439a());
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC12719b0<byte[]> m31918d(a aVar) throws C5515h1 {
        AbstractC12719b0<InterfaceC0298d> abstractC12719b0Mo31921b = aVar.mo31921b();
        InterfaceC0298d interfaceC0298dMo48441c = abstractC12719b0Mo31921b.mo48441c();
        Rect rectMo48440b = abstractC12719b0Mo31921b.mo48440b();
        try {
            byte[] bArrM47845n = C12391b.m47845n(interfaceC0298dMo48441c, rectMo48440b, aVar.mo31920a(), abstractC12719b0Mo31921b.mo48444f());
            return AbstractC12719b0.m48450m(bArrM47845n, m31915b(bArrM47845n), Barcode.FORMAT_QR_CODE, new Size(rectMo48440b.width(), rectMo48440b.height()), new Rect(0, 0, rectMo48440b.width(), rectMo48440b.height()), abstractC12719b0Mo31921b.mo48444f(), C9819a0.m39259v(abstractC12719b0Mo31921b.mo48445g(), rectMo48440b), abstractC12719b0Mo31921b.mo48439a());
        } catch (C12391b.a e10) {
            throw new C5515h1(1, "Failed to encode the image to JPEG.", e10);
        }
    }
}
