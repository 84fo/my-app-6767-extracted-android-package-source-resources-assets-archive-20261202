package p584y6;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.p637lifecycle.AbstractC0702l;
import com.github.luben.zstd.BuildConfig;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC0965d2;
import p043c7.InterfaceC1493c;
import p043c7.InterfaceC1494d;
import p124f7.C4945b;
import p124f7.C4951e;
import p124f7.C4960i0;
import p124f7.C4967p;
import p124f7.InterfaceC4950d0;
import p124f7.InterfaceC4966o;
import p124f7.InterfaceC4972u;
import p265l6.BitmapImage;
import p265l6.Extras;
import p265l6.InterfaceC7463n;
import p265l6.InterfaceC7468s;
import p453t6.InterfaceC11185d;
import p614z6.C13742l;
import p614z6.EnumC13733c;
import p614z6.EnumC13736f;
import p614z6.InterfaceC13739i;
import p614z6.InterfaceC13741k;
import p614z6.Size;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y6.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u0004\u0018\u00010!*\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\u00020$*\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020'*\u00020\nH\u0002¢\u0006\u0004\b(\u0010)J\u001b\u0010,\u001a\u00020+*\u00020\n2\u0006\u0010*\u001a\u00020$H\u0002¢\u0006\u0004\b,\u0010-J\u001b\u0010/\u001a\u00020.*\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010:R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010;R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010=¨\u0006?"}, m29992d2 = {"Ly6/a;", "Ly6/r;", "Ll6/s;", "imageLoader", "Lf7/d0;", "systemCallbacks", "Lf7/u;", "logger", "<init>", "(Ll6/s;Lf7/d0;Lf7/u;)V", "Ly6/g;", "request", "Lav/d2;", "job", BuildConfig.FLAVOR, "findLifecycle", "Ly6/q;", "b", "(Ly6/g;Lav/d2;Z)Ly6/q;", "d", "(Ly6/g;)Ly6/g;", "Lz6/g;", "size", "Ly6/p;", "c", "(Ly6/g;Lz6/g;)Ly6/p;", "options", "a", "(Ly6/p;)Ly6/p;", "Lt6/d$c;", "cacheValue", "e", "(Ly6/g;Lt6/d$c;)Z", "Landroidx/lifecycle/l;", "f", "(Ly6/g;)Landroidx/lifecycle/l;", "Lz6/i;", "m", "(Ly6/g;)Lz6/i;", "Lz6/f;", "l", "(Ly6/g;)Lz6/f;", "sizeResolver", "Lz6/c;", "k", "(Ly6/g;Lz6/i;)Lz6/c;", "Ll6/l;", "j", "(Ly6/g;Lz6/g;)Ll6/l;", "Landroid/graphics/Bitmap$Config;", "requestedConfig", "i", "(Ly6/g;Landroid/graphics/Bitmap$Config;)Z", "g", "(Ly6/g;Lz6/g;)Z", "h", "(Ly6/p;)Z", "Ll6/s;", "Lf7/d0;", "Lf7/u;", "Lf7/o;", "Lf7/o;", "hardwareBitmapService", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13142a implements InterfaceC13159r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7468s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4950d0 systemCallbacks;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC4972u logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4966o hardwareBitmapService;

    public C13142a(@NotNull InterfaceC7468s interfaceC7468s, @NotNull InterfaceC4950d0 interfaceC4950d0, @Nullable InterfaceC4972u interfaceC4972u) {
        this.imageLoader = interfaceC7468s;
        this.systemCallbacks = interfaceC4950d0;
        this.logger = interfaceC4972u;
        this.hardwareBitmapService = C4967p.m23779a(interfaceC4972u);
    }

    @Override // p584y6.InterfaceC13159r
    @NotNull
    /* JADX INFO: renamed from: a */
    public Options mo50209a(@NotNull Options options) {
        boolean z10;
        Extras extras = options.getExtras();
        if (m50216h(options)) {
            z10 = false;
        } else {
            extras = extras.m31115d().m31117b(C13151j.m50336k(Extras.c.INSTANCE), Bitmap.Config.ARGB_8888).m31116a();
            z10 = true;
        }
        return z10 ? Options.m50349b(options, null, null, null, null, null, null, null, null, null, extras, 511, null) : options;
    }

    @Override // p584y6.InterfaceC13159r
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC13158q mo50210b(@NotNull ImageRequest request, @NotNull InterfaceC0965d2 job, boolean findLifecycle) {
        InterfaceC1493c target = request.getTarget();
        if (target instanceof InterfaceC1494d) {
            AbstractC0702l abstractC0702lM50338m = C13151j.m50338m(request);
            if (abstractC0702lM50338m == null) {
                abstractC0702lM50338m = m50214f(request);
            }
            return new C13163v(this.imageLoader, request, (InterfaceC1494d) target, abstractC0702lM50338m, job);
        }
        AbstractC0702l abstractC0702lM50338m2 = C13151j.m50338m(request);
        if (abstractC0702lM50338m2 == null) {
            abstractC0702lM50338m2 = findLifecycle ? m50214f(request) : null;
        }
        return abstractC0702lM50338m2 != null ? new C13153l(abstractC0702lM50338m2, job) : C13143b.m50222d(C13143b.m50223f(job));
    }

    @Override // p584y6.InterfaceC13159r
    @NotNull
    /* JADX INFO: renamed from: c */
    public Options mo50211c(@NotNull ImageRequest request, @NotNull Size size) {
        return new Options(request.getContext(), size, request.getScale(), request.getPrecision(), request.getDiskCacheKey(), request.getFileSystem(), request.getMemoryCachePolicy(), request.getDiskCachePolicy(), request.getNetworkCachePolicy(), m50218j(request, size));
    }

    @Override // p584y6.InterfaceC13159r
    @NotNull
    /* JADX INFO: renamed from: d */
    public ImageRequest mo50212d(@NotNull ImageRequest request) {
        ImageRequest.a aVarM50269e = ImageRequest.m50236A(request, null, 1, null).m50269e(this.imageLoader.mo31123b());
        InterfaceC13739i sizeResolver = request.getDefined().getSizeResolver();
        if (sizeResolver == null) {
            sizeResolver = m50221m(request);
            aVarM50269e.m50284u(sizeResolver);
        }
        if (request.getDefined().getScale() == null) {
            aVarM50269e.m50281r(m50220l(request));
        }
        if (request.getDefined().getPrecision() == null) {
            aVarM50269e.m50280q(m50219k(request, sizeResolver));
        }
        return aVarM50269e.m50266b();
    }

    @Override // p584y6.InterfaceC13159r
    /* JADX INFO: renamed from: e */
    public boolean mo50213e(@NotNull ImageRequest request, @NotNull InterfaceC11185d.Value cacheValue) {
        InterfaceC7463n image = cacheValue.getImage();
        BitmapImage bitmapImage = image instanceof BitmapImage ? (BitmapImage) image : null;
        if (bitmapImage == null) {
            return true;
        }
        return m50217i(request, C4945b.m23713c(bitmapImage.getBitmap()));
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC0702l m50214f(ImageRequest imageRequest) {
        InterfaceC1493c target = imageRequest.getTarget();
        return C4951e.m23731e(target instanceof InterfaceC1494d ? ((InterfaceC1494d) target).getView().getContext() : imageRequest.getContext());
    }

    /* JADX INFO: renamed from: g */
    public final boolean m50215g(ImageRequest request, Size size) {
        return (C13150i.m50322h(request).isEmpty() || C7214m.m30161G(C4960i0.m23762f(), C13151j.m50334i(request))) && (!C4945b.m23714d(C13151j.m50334i(request)) || (m50217i(request, C13151j.m50334i(request)) && this.hardwareBitmapService.mo23777a(size)));
    }

    /* JADX INFO: renamed from: h */
    public final boolean m50216h(Options options) {
        return !C4945b.m23714d(C13151j.m50335j(options)) || this.hardwareBitmapService.getAllowHardware();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m50217i(ImageRequest request, Bitmap.Config requestedConfig) {
        if (!C4945b.m23714d(requestedConfig)) {
            return true;
        }
        if (!C13151j.m50330e(request)) {
            return false;
        }
        InterfaceC1493c target = request.getTarget();
        if (target instanceof InterfaceC1494d) {
            View view = ((InterfaceC1494d) target).getView();
            if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final Extras m50218j(ImageRequest imageRequest, Size size) {
        Bitmap.Config configM50334i = C13151j.m50334i(imageRequest);
        boolean zM50332g = C13151j.m50332g(imageRequest);
        if (!m50215g(imageRequest, size)) {
            configM50334i = Bitmap.Config.ARGB_8888;
        }
        boolean z10 = zM50332g && C13150i.m50322h(imageRequest).isEmpty() && configM50334i != Bitmap.Config.ALPHA_8;
        Extras.a aVar = new Extras.a((Map<Extras.c<?>, ? extends Object>) C7211k0.m30124q(imageRequest.getDefaults().getExtras().m31113b(), imageRequest.getExtras().m31113b()));
        if (configM50334i != C13151j.m50334i(imageRequest)) {
            aVar = aVar.m31117b(C13151j.m50336k(Extras.c.INSTANCE), configM50334i);
        }
        if (z10 != C13151j.m50332g(imageRequest)) {
            aVar = aVar.m31117b(C13151j.m50331f(Extras.c.INSTANCE), Boolean.valueOf(z10));
        }
        return aVar.m31116a();
    }

    /* JADX INFO: renamed from: k */
    public final EnumC13733c m50219k(ImageRequest imageRequest, InterfaceC13739i interfaceC13739i) {
        if (imageRequest.getDefined().getSizeResolver() == null && Intrinsics.m30301c(interfaceC13739i, InterfaceC13739i.f50133b)) {
            return EnumC13733c.INEXACT;
        }
        return ((imageRequest.getTarget() instanceof InterfaceC1494d) && (interfaceC13739i instanceof InterfaceC13741k) && (((InterfaceC1494d) imageRequest.getTarget()).getView() instanceof ImageView) && ((InterfaceC1494d) imageRequest.getTarget()).getView() == ((InterfaceC13741k) interfaceC13739i).getView()) ? EnumC13733c.INEXACT : EnumC13733c.EXACT;
    }

    /* JADX INFO: renamed from: l */
    public final EnumC13736f m50220l(ImageRequest imageRequest) {
        InterfaceC1493c target = imageRequest.getTarget();
        InterfaceC1494d interfaceC1494d = target instanceof InterfaceC1494d ? (InterfaceC1494d) target : null;
        View view = interfaceC1494d != null ? interfaceC1494d.getView() : null;
        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        return imageView != null ? C4960i0.m23761e(imageView) : imageRequest.getScale();
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC13739i m50221m(ImageRequest imageRequest) {
        ImageView.ScaleType scaleType;
        if (!(imageRequest.getTarget() instanceof InterfaceC1494d)) {
            return InterfaceC13739i.f50133b;
        }
        View view = ((InterfaceC1494d) imageRequest.getTarget()).getView();
        return ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? InterfaceC13739i.f50133b : C13742l.m52276b(view, false, 2, null);
    }
}
