package p303n6;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Size;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p124f7.C4945b;
import p124f7.C4969r;
import p140fu.C5447c;
import p257kv.InterfaceC7390h;
import p265l6.C7471v;
import p265l6.InterfaceC7468s;
import p359p6.SourceFetchResult;
import p584y6.C13150i;
import p584y6.C13151j;
import p584y6.Options;
import p614z6.EnumC13733c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7279y;
import su.C11119b;

/* JADX INFO: renamed from: n6.x */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Ln6/x;", "Ln6/i;", "Landroid/graphics/ImageDecoder$Source;", Payload.SOURCE, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Ly6/p;", "options", "Lkv/h;", "parallelismLock", "<init>", "(Landroid/graphics/ImageDecoder$Source;Ljava/lang/AutoCloseable;Ly6/p;Lkv/h;)V", "Ln6/g;", "a", "(Leu/b;)Ljava/lang/Object;", "Landroid/graphics/ImageDecoder;", BuildConfig.FLAVOR, "e", "(Landroid/graphics/ImageDecoder;)V", "Landroid/graphics/ImageDecoder$Source;", "b", "Ljava/lang/AutoCloseable;", "c", "Ly6/p;", "d", "Lkv/h;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8631x implements InterfaceC8616i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ImageDecoder.Source source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AutoCloseable closeable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Options options;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7390h parallelismLock;

    /* JADX INFO: renamed from: n6.x$a */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Ln6/x$a;", "Ln6/i$a;", "Lkv/h;", "parallelismLock", "<init>", "(Lkv/h;)V", "Lp6/o;", "result", "Ly6/p;", "options", "Ll6/s;", "imageLoader", "Ln6/i;", "a", "(Lp6/o;Ly6/p;Ll6/s;)Ln6/i;", BuildConfig.FLAVOR, "b", "(Ly6/p;)Z", "Lkv/h;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC8616i.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC7390h parallelismLock;

        public a(@NotNull InterfaceC7390h interfaceC7390h) {
            this.parallelismLock = interfaceC7390h;
        }

        @Override // p303n6.InterfaceC8616i.a
        @Nullable
        /* JADX INFO: renamed from: a */
        public InterfaceC8616i mo307a(@NotNull SourceFetchResult result, @NotNull Options options, @NotNull InterfaceC7468s imageLoader) {
            ImageDecoder.Source sourceM35560b;
            if (m35558b(options) && (sourceM35560b = C8633z.m35560b(result.getSource(), options, false)) != null) {
                return new C8631x(sourceM35560b, result.getSource(), options, this.parallelismLock);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m35558b(Options options) {
            Bitmap.Config configM50335j = C13151j.m50335j(options);
            return configM50335j == Bitmap.Config.ARGB_8888 || configM50335j == Bitmap.Config.HARDWARE;
        }
    }

    /* JADX INFO: renamed from: n6.x$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.decode.StaticImageDecoder", m26366f = "StaticImageDecoder.kt", m26367l = {168}, m26368m = "decode")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f33054t;

        /* JADX INFO: renamed from: u */
        public int f33055u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f33056v;

        /* JADX INFO: renamed from: x */
        public int f33058x;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33056v = obj;
            this.f33058x |= Integer.MIN_VALUE;
            return C8631x.this.mo306a(this);
        }
    }

    /* JADX INFO: renamed from: n6.x$c */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m29992d2 = {"Landroid/graphics/ImageDecoder;", "decoder", "Landroid/graphics/ImageDecoder$ImageInfo;", "info", "Landroid/graphics/ImageDecoder$Source;", Payload.SOURCE, BuildConfig.FLAVOR, "onHeaderDecoded", "(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$ImageInfo;Landroid/graphics/ImageDecoder$Source;)V", "<anonymous>"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class c implements ImageDecoder$OnHeaderDecodedListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7279y f33060b;

        public c(C7279y c7279y) {
            this.f33060b = c7279y;
        }

        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            long jM35522b = C8615h.m35522b(width, height, C8631x.this.options.getSize(), C8631x.this.options.getScale(), C13150i.m50321g(C8631x.this.options));
            int iM23782c = C4969r.m23782c(jM35522b);
            int iM23783d = C4969r.m23783d(jM35522b);
            if (width > 0 && height > 0 && (width != iM23782c || height != iM23783d)) {
                double dM35524d = C8615h.m35524d(width, height, iM23782c, iM23783d, C8631x.this.options.getScale());
                C7279y c7279y = this.f33060b;
                boolean z10 = dM35524d < 1.0d;
                c7279y.f28176a = z10;
                if (z10 || C8631x.this.options.getPrecision() == EnumC13733c.EXACT) {
                    imageDecoder.setTargetSize(C11119b.m43760c(((double) width) * dM35524d), C11119b.m43760c(dM35524d * ((double) height)));
                }
            }
            C8631x.this.m35557e(imageDecoder);
        }
    }

    public C8631x(@NotNull ImageDecoder.Source source, @NotNull AutoCloseable autoCloseable, @NotNull Options options, @NotNull InterfaceC7390h interfaceC7390h) {
        this.source = source;
        this.closeable = autoCloseable;
        this.options = options;
        this.parallelismLock = interfaceC7390h;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m35556f(ImageDecoder.DecodeException decodeException) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p303n6.InterfaceC8616i
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo306a(@NotNull InterfaceC4681b<? super DecodeResult> interfaceC4681b) {
        b bVar;
        InterfaceC7390h interfaceC7390h;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f33058x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f33058x = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object obj = bVar.f33056v;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f33058x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC7390h interfaceC7390h2 = this.parallelismLock;
            bVar.f33054t = interfaceC7390h2;
            bVar.f33055u = 0;
            bVar.f33058x = 1;
            if (interfaceC7390h2.m30895c(bVar) == objM24843e) {
                return objM24843e;
            }
            interfaceC7390h = interfaceC7390h2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7390h = (InterfaceC7390h) bVar.f33054t;
            C13947o.m52701b(obj);
        }
        try {
            AutoCloseable autoCloseable = this.closeable;
            try {
                C7279y c7279y = new C7279y();
                DecodeResult decodeResult = new DecodeResult(C7471v.m31146d(ImageDecoder.decodeBitmap(this.source, new c(c7279y)), false, 1, null), c7279y.f28176a);
                C9042a.m36932a(autoCloseable, null);
                interfaceC7390h.m30893a();
                return decodeResult;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C9042a.m36932a(autoCloseable, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            interfaceC7390h.m30893a();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m35557e(ImageDecoder imageDecoder) {
        imageDecoder.setOnPartialImageListener(new ImageDecoder.OnPartialImageListener() { // from class: n6.w
            @Override // android.graphics.ImageDecoder.OnPartialImageListener
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return C8631x.m35556f(decodeException);
            }
        });
        imageDecoder.setAllocator(C4945b.m23714d(C13151j.m50335j(this.options)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!C13151j.m50333h(this.options) ? 1 : 0);
        if (C13151j.m50337l(this.options) != null) {
            imageDecoder.setTargetColorSpace(C13151j.m50337l(this.options));
        }
        imageDecoder.setUnpremultipliedRequired(!C13151j.m50339n(this.options));
    }
}
