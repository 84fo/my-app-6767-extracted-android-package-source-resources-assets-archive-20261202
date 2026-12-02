package p282m0;

import androidx.camera.core.C0300f;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC0298d;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Objects;
import p144g0.C5539n1;
import p353p0.C9825g;
import p547x0.AbstractC12719b0;
import p547x0.InterfaceC12717a0;

/* JADX INFO: renamed from: m0.g0 */
/* JADX INFO: loaded from: classes.dex */
public class C7747g0 implements InterfaceC12717a0<AbstractC12719b0<byte[]>, AbstractC12719b0<InterfaceC0298d>> {
    @Override // p547x0.InterfaceC12717a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC12719b0<InterfaceC0298d> apply(AbstractC12719b0<byte[]> abstractC12719b0) {
        C0300f c0300f = new C0300f(C5539n1.m25278a(abstractC12719b0.mo48446h().getWidth(), abstractC12719b0.mo48446h().getHeight(), Barcode.FORMAT_QR_CODE, 2));
        InterfaceC0298d interfaceC0298dM1419e = ImageProcessingUtil.m1419e(c0300f, abstractC12719b0.mo48441c());
        c0300f.m1471j();
        Objects.requireNonNull(interfaceC0298dM1419e);
        C9825g c9825gMo48442d = abstractC12719b0.mo48442d();
        Objects.requireNonNull(c9825gMo48442d);
        return AbstractC12719b0.m48448k(interfaceC0298dM1419e, c9825gMo48442d, abstractC12719b0.mo48440b(), abstractC12719b0.mo48444f(), abstractC12719b0.mo48445g(), abstractC12719b0.mo48439a());
    }
}
