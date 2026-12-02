package p282m0;

import android.graphics.Bitmap;
import android.os.Build;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.ByteArrayOutputStream;
import java.util.Objects;
import p353p0.C9825g;
import p547x0.AbstractC12719b0;
import p547x0.InterfaceC12717a0;

/* JADX INFO: renamed from: m0.k */
/* JADX INFO: loaded from: classes.dex */
public class C7758k implements InterfaceC12717a0<b, AbstractC12719b0<byte[]>> {

    /* JADX INFO: renamed from: m0.k$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m31989a(Bitmap bitmap) {
            return bitmap.hasGainmap();
        }
    }

    /* JADX INFO: renamed from: m0.k$b */
    public static abstract class b {
        /* JADX INFO: renamed from: c */
        public static b m31990c(AbstractC12719b0<Bitmap> abstractC12719b0, int i10) {
            return new C7728a(abstractC12719b0, i10);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo31895a();

        /* JADX INFO: renamed from: b */
        public abstract AbstractC12719b0<Bitmap> mo31896b();
    }

    /* JADX INFO: renamed from: b */
    public static int m31987b(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT < 34 || !a.m31989a(bitmap)) {
            return Barcode.FORMAT_QR_CODE;
        }
        return 4101;
    }

    @Override // p547x0.InterfaceC12717a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC12719b0<byte[]> apply(b bVar) {
        AbstractC12719b0<Bitmap> abstractC12719b0Mo31896b = bVar.mo31896b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        abstractC12719b0Mo31896b.mo48441c().compress(Bitmap.CompressFormat.JPEG, bVar.mo31895a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C9825g c9825gMo48442d = abstractC12719b0Mo31896b.mo48442d();
        Objects.requireNonNull(c9825gMo48442d);
        return AbstractC12719b0.m48450m(byteArray, c9825gMo48442d, m31987b(abstractC12719b0Mo31896b.mo48441c()), abstractC12719b0Mo31896b.mo48446h(), abstractC12719b0Mo31896b.mo48440b(), abstractC12719b0Mo31896b.mo48444f(), abstractC12719b0Mo31896b.mo48445g(), abstractC12719b0Mo31896b.mo48439a());
    }
}
