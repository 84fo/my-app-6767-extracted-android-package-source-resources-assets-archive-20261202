package p265l6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p019av.InterfaceC1049w0;
import p043c7.InterfaceC1494d;
import p257kv.C7394l;
import p257kv.InterfaceC7390h;
import p303n6.C8610c;
import p303n6.C8631x;
import p303n6.InterfaceC8622o;
import p359p6.C9951a;
import p359p6.C9952b;
import p359p6.C9956f;
import p359p6.C9958h;
import p359p6.C9964n;
import p410r6.C10590a;
import p439s6.C10882a;
import p439s6.C10886e;
import p584y6.C13151j;
import p584y6.C13156o;
import p584y6.C13165x;
import p584y6.ImageRequest;
import p584y6.InterfaceC13145d;
import p584y6.InterfaceC13152k;
import p614z6.InterfaceC13741k;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l6.a0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0002*\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Ly6/g;", "request", BuildConfig.FLAVOR, "d", "(Ly6/g;)Z", "Lav/w0;", "Ly6/k;", "job", "Ly6/d;", "c", "(Ly6/g;Lav/w0;)Ly6/d;", "Ll6/h$a;", "Ll6/w$a;", "options", "a", "(Ll6/h$a;Ll6/w$a;)Ll6/h$a;", "b", "(Ll6/w$a;)Z", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7441a0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C7454h.a m31029a(@NotNull C7454h.a aVar, @NotNull C7472w.Options options) {
        aVar.m31067k(new C10882a(), C7252d0.m30323b(Uri.class));
        aVar.m31067k(new C10886e(), C7252d0.m30323b(Integer.class));
        aVar.m31066j(new C10590a(), C7252d0.m30323b(C7455h0.class));
        aVar.m31064h(new C9951a.a(), C7252d0.m30323b(C7455h0.class));
        aVar.m31064h(new C9956f.a(), C7252d0.m30323b(C7455h0.class));
        aVar.m31064h(new C9964n.a(), C7252d0.m30323b(C7455h0.class));
        aVar.m31064h(new C9958h.a(), C7252d0.m30323b(Drawable.class));
        aVar.m31064h(new C9952b.a(), C7252d0.m30323b(Bitmap.class));
        InterfaceC7390h interfaceC7390hM30918b = C7394l.m30918b(C7470u.m31140b(options), 0, 2, null);
        if (m31030b(options)) {
            aVar.m31063g(new C8631x.a(interfaceC7390hM30918b));
        }
        aVar.m31063g(new C8610c.c(interfaceC7390hM30918b, C7470u.m31139a(options)));
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m31030b(C7472w.Options options) {
        return Build.VERSION.SDK_INT >= 29 && C7470u.m31141c(options) && Intrinsics.m30301c(C7470u.m31139a(options), InterfaceC8622o.f33027c);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final InterfaceC13145d m31031c(@NotNull ImageRequest imageRequest, @NotNull InterfaceC1049w0<? extends InterfaceC13152k> interfaceC1049w0) {
        return imageRequest.getTarget() instanceof InterfaceC1494d ? C13165x.m50373a(((InterfaceC1494d) imageRequest.getTarget()).getView()).m50370b(interfaceC1049w0) : new C13156o(interfaceC1049w0);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m31032d(@NotNull ImageRequest imageRequest) {
        return (imageRequest.getTarget() instanceof InterfaceC1494d) || (imageRequest.getSizeResolver() instanceof InterfaceC13741k) || C13151j.m50338m(imageRequest) != null;
    }
}
