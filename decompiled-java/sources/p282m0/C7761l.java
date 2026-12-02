package p282m0;

import android.graphics.Bitmap;
import androidx.camera.core.InterfaceC0298d;
import java.util.Objects;
import p353p0.C9825g;
import p518w0.C12391b;
import p547x0.AbstractC12719b0;
import p547x0.C12758v;
import p547x0.C12764y;
import p547x0.InterfaceC12717a0;

/* JADX INFO: renamed from: m0.l */
/* JADX INFO: loaded from: classes.dex */
public class C7761l implements InterfaceC12717a0<AbstractC12719b0<Bitmap>, AbstractC12719b0<Bitmap>> {

    /* JADX INFO: renamed from: a */
    public final C12764y f29454a;

    public C7761l(C12764y c12764y) {
        this.f29454a = c12764y;
    }

    @Override // p547x0.InterfaceC12717a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC12719b0<Bitmap> apply(AbstractC12719b0<Bitmap> abstractC12719b0) {
        InterfaceC0298d interfaceC0298dM25251a = this.f29454a.m48532c(new C12758v(new C7791z0(abstractC12719b0), 1)).m25251a();
        Objects.requireNonNull(interfaceC0298dM25251a);
        Bitmap bitmapM47835d = C12391b.m47835d(interfaceC0298dM25251a.mo1432H1(), interfaceC0298dM25251a.getWidth(), interfaceC0298dM25251a.getHeight());
        C9825g c9825gMo48442d = abstractC12719b0.mo48442d();
        Objects.requireNonNull(c9825gMo48442d);
        return AbstractC12719b0.m48447j(bitmapM47835d, c9825gMo48442d, abstractC12719b0.mo48440b(), abstractC12719b0.mo48444f(), abstractC12719b0.mo48445g(), abstractC12719b0.mo48439a());
    }
}
