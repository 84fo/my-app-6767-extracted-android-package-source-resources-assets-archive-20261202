package p282m0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import java.io.IOException;
import java.util.Objects;
import p144g0.C5515h1;
import p353p0.C9819a0;
import p353p0.C9825g;
import p547x0.AbstractC12719b0;
import p547x0.InterfaceC12717a0;

/* JADX INFO: renamed from: m0.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7741e0 implements InterfaceC12717a0<AbstractC12719b0<byte[]>, AbstractC12719b0<Bitmap>> {
    @Override // p547x0.InterfaceC12717a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC12719b0<Bitmap> apply(AbstractC12719b0<byte[]> abstractC12719b0) throws C5515h1 {
        Rect rectMo48440b = abstractC12719b0.mo48440b();
        Bitmap bitmapM31949b = m31949b(abstractC12719b0.mo48441c(), rectMo48440b);
        C9825g c9825gMo48442d = abstractC12719b0.mo48442d();
        Objects.requireNonNull(c9825gMo48442d);
        return AbstractC12719b0.m48447j(bitmapM31949b, c9825gMo48442d, new Rect(0, 0, bitmapM31949b.getWidth(), bitmapM31949b.getHeight()), abstractC12719b0.mo48444f(), C9819a0.m39259v(abstractC12719b0.mo48445g(), rectMo48440b), abstractC12719b0.mo48439a());
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m31949b(byte[] bArr, Rect rect) throws C5515h1 {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e10) {
            throw new C5515h1(1, "Failed to decode JPEG.", e10);
        }
    }
}
