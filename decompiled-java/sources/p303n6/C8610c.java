package p303n6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import com.appsflyer.sdk_base.referrer.Payload;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0950a2;
import p115ew.AbstractC4740n;
import p115ew.C4722e;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4737l0;
import p124f7.C4945b;
import p124f7.C4969r;
import p140fu.C5447c;
import p257kv.InterfaceC7390h;
import p265l6.C7471v;
import p265l6.InterfaceC7463n;
import p265l6.InterfaceC7468s;
import p359p6.SourceFetchResult;
import p584y6.C13150i;
import p584y6.C13151j;
import p584y6.Options;
import p614z6.EnumC13733c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import su.C11119b;

/* JADX INFO: renamed from: n6.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00102\u00020\u0001:\u0003\u0015\u0019\rB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u0014*\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m29992d2 = {"Ln6/c;", "Ln6/i;", "Ln6/s;", Payload.SOURCE, "Ly6/p;", "options", "Lkv/h;", "parallelismLock", "Ln6/o;", "exifOrientationStrategy", "<init>", "(Ln6/s;Ly6/p;Lkv/h;Ln6/o;)V", "Ln6/g;", "a", "(Leu/b;)Ljava/lang/Object;", "Landroid/graphics/BitmapFactory$Options;", "e", "(Landroid/graphics/BitmapFactory$Options;)Ln6/g;", "Ln6/j;", "exifData", BuildConfig.FLAVOR, "c", "(Landroid/graphics/BitmapFactory$Options;Ln6/j;)V", "d", "Ln6/s;", "b", "Ly6/p;", "Lkv/h;", "Ln6/o;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8610c implements InterfaceC8616i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8626s source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Options options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7390h parallelismLock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8622o exifOrientationStrategy;

    /* JADX INFO: renamed from: n6.c$b */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR4\u0010\u0012\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Ln6/c$b;", "Lew/n;", "Lew/l0;", "delegate", "<init>", "(Lew/l0;)V", "Lew/e;", "sink", BuildConfig.FLAVOR, "byteCount", "f3", "(Lew/e;J)J", "Ljava/lang/Exception;", "Lkotlin/Exception;", "value", "b", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "exception", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends AbstractC4740n {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public Exception exception;

        public b(@NotNull InterfaceC4737l0 interfaceC4737l0) {
            super(interfaceC4737l0);
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Exception getException() {
            return this.exception;
        }

        @Override // p115ew.AbstractC4740n, p115ew.InterfaceC4737l0
        /* JADX INFO: renamed from: f3 */
        public long mo22351f3(@NotNull C4722e sink, long byteCount) throws Exception {
            try {
                return super.mo22351f3(sink, byteCount);
            } catch (Exception e10) {
                this.exception = e10;
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: n6.c$c */
    @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Ln6/c$c;", "Ln6/i$a;", "Lkv/h;", "parallelismLock", "Ln6/o;", "exifOrientationStrategy", "<init>", "(Lkv/h;Ln6/o;)V", "Lp6/o;", "result", "Ly6/p;", "options", "Ll6/s;", "imageLoader", "Ln6/i;", "a", "(Lp6/o;Ly6/p;Ll6/s;)Ln6/i;", "Lkv/h;", "b", "Ln6/o;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements InterfaceC8616i.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC7390h parallelismLock;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC8622o exifOrientationStrategy;

        public c(@NotNull InterfaceC7390h interfaceC7390h, @NotNull InterfaceC8622o interfaceC8622o) {
            this.parallelismLock = interfaceC7390h;
            this.exifOrientationStrategy = interfaceC8622o;
        }

        @Override // p303n6.InterfaceC8616i.a
        @NotNull
        /* JADX INFO: renamed from: a */
        public InterfaceC8616i mo307a(@NotNull SourceFetchResult result, @NotNull Options options, @NotNull InterfaceC7468s imageLoader) {
            return new C8610c(result.getSource(), options, this.parallelismLock, this.exifOrientationStrategy);
        }
    }

    /* JADX INFO: renamed from: n6.c$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "coil3.decode.BitmapFactoryDecoder", m26366f = "BitmapFactoryDecoder.kt", m26367l = {212, RequestError.NETWORK_FAILURE}, m26368m = "decode")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f33000t;

        /* JADX INFO: renamed from: u */
        public int f33001u;

        /* JADX INFO: renamed from: v */
        public int f33002v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f33003w;

        /* JADX INFO: renamed from: y */
        public int f33005y;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33003w = obj;
            this.f33005y |= Integer.MIN_VALUE;
            return C8610c.this.mo306a(this);
        }
    }

    public C8610c(@NotNull InterfaceC8626s interfaceC8626s, @NotNull Options options, @NotNull InterfaceC7390h interfaceC7390h, @NotNull InterfaceC8622o interfaceC8622o) {
        this.source = interfaceC8626s;
        this.options = options;
        this.parallelismLock = interfaceC7390h;
        this.exifOrientationStrategy = interfaceC8622o;
    }

    /* JADX INFO: renamed from: f */
    public static final DecodeResult m35511f(C8610c c8610c) {
        return c8610c.m35514e(new BitmapFactory.Options());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p303n6.InterfaceC8616i
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo306a(@NotNull InterfaceC4681b<? super DecodeResult> interfaceC4681b) throws Throwable {
        d dVar;
        InterfaceC7390h interfaceC7390h;
        int i10;
        InterfaceC7390h interfaceC7390h2;
        Throwable th2;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i11 = dVar.f33005y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                dVar.f33005y = i11 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object obj = dVar.f33003w;
        Object objM24843e = C5447c.m24843e();
        int i12 = dVar.f33005y;
        try {
            if (i12 == 0) {
                C13947o.m52701b(obj);
                interfaceC7390h = this.parallelismLock;
                dVar.f33000t = interfaceC7390h;
                dVar.f33001u = 0;
                dVar.f33005y = 1;
                if (interfaceC7390h.m30895c(dVar) != objM24843e) {
                    i10 = 0;
                }
                return objM24843e;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC7390h2 = (InterfaceC7390h) dVar.f33000t;
                try {
                    C13947o.m52701b(obj);
                    DecodeResult decodeResult = (DecodeResult) obj;
                    interfaceC7390h2.m30893a();
                    return decodeResult;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC7390h2.m30893a();
                    throw th2;
                }
            }
            i10 = dVar.f33001u;
            InterfaceC7390h interfaceC7390h3 = (InterfaceC7390h) dVar.f33000t;
            C13947o.m52701b(obj);
            interfaceC7390h = interfaceC7390h3;
            Function0 function0 = new Function0() { // from class: n6.b
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C8610c.m35511f(this.f32991a);
                }
            };
            dVar.f33000t = interfaceC7390h;
            dVar.f33001u = i10;
            dVar.f33002v = 0;
            dVar.f33005y = 2;
            Object objM5581c = C0950a2.m5581c(null, function0, dVar, 1, null);
            if (objM5581c != objM24843e) {
                interfaceC7390h2 = interfaceC7390h;
                obj = objM5581c;
                DecodeResult decodeResult2 = (DecodeResult) obj;
                interfaceC7390h2.m30893a();
                return decodeResult2;
            }
            return objM24843e;
        } catch (Throwable th4) {
            interfaceC7390h2 = interfaceC7390h;
            th2 = th4;
            interfaceC7390h2.m30893a();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m35512c(BitmapFactory.Options options, C8617j c8617j) {
        Bitmap.Config configM50335j = C13151j.m50335j(this.options);
        if (c8617j.getIsFlipped() || C8624q.m35539a(c8617j)) {
            configM50335j = C4945b.m23715e(configM50335j);
        }
        if (C13151j.m50333h(this.options) && configM50335j == Bitmap.Config.ARGB_8888 && Intrinsics.m30301c(options.outMimeType, "image/jpeg")) {
            configM50335j = Bitmap.Config.RGB_565;
        }
        Bitmap.Config config = options.outConfig;
        Bitmap.Config config2 = Bitmap.Config.RGBA_F16;
        if (config == config2 && configM50335j != Bitmap.Config.HARDWARE) {
            configM50335j = config2;
        }
        options.inPreferredConfig = configM50335j;
    }

    /* JADX INFO: renamed from: d */
    public final void m35513d(BitmapFactory.Options options, C8617j c8617j) {
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i10 = C8624q.m35540b(c8617j) ? options.outHeight : options.outWidth;
        int i11 = C8624q.m35540b(c8617j) ? options.outWidth : options.outHeight;
        long jM35522b = C8615h.m35522b(i10, i11, this.options.getSize(), this.options.getScale(), C13150i.m50321g(this.options));
        int iM23782c = C4969r.m23782c(jM35522b);
        int iM23783d = C4969r.m23783d(jM35522b);
        int iM35521a = C8615h.m35521a(i10, i11, iM23782c, iM23783d, this.options.getScale());
        options.inSampleSize = iM35521a;
        double dM35523c = C8615h.m35523c(((double) i10) / ((double) iM35521a), ((double) i11) / ((double) iM35521a), iM23782c, iM23783d, this.options.getScale());
        if (this.options.getPrecision() == EnumC13733c.INEXACT) {
            dM35523c = C7285d.m30410e(dM35523c, 1.0d);
        }
        boolean z10 = dM35523c == 1.0d;
        options.inScaled = !z10;
        if (z10) {
            return;
        }
        if (dM35523c > 1.0d) {
            options.inDensity = C11119b.m43760c(((double) Integer.MAX_VALUE) / dM35523c);
            options.inTargetDensity = Integer.MAX_VALUE;
        } else {
            options.inDensity = Integer.MAX_VALUE;
            options.inTargetDensity = C11119b.m43760c(((double) Integer.MAX_VALUE) * dM35523c);
        }
    }

    /* JADX INFO: renamed from: e */
    public final DecodeResult m35514e(BitmapFactory.Options options) throws Exception {
        b bVar = new b(this.source.mo35545l3());
        InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(bVar);
        boolean z10 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(interfaceC4726gM22556c.peek().mo22421x3(), null, options);
        Exception exception = bVar.getException();
        if (exception != null) {
            throw exception;
        }
        options.inJustDecodeBounds = false;
        C8623p c8623p = C8623p.f33030a;
        C8617j c8617jM35537a = c8623p.m35537a(options.outMimeType, interfaceC4726gM22556c, this.exifOrientationStrategy);
        Exception exception2 = bVar.getException();
        if (exception2 != null) {
            throw exception2;
        }
        options.inMutable = false;
        if (C13151j.m50337l(this.options) != null) {
            options.inPreferredColorSpace = C13151j.m50337l(this.options);
        }
        options.inPremultiplied = C13151j.m50339n(this.options);
        m35512c(options, c8617jM35537a);
        m35513d(options, c8617jM35537a);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(interfaceC4726gM22556c.mo22421x3(), null, options);
            C7713c.m31849a(interfaceC4726gM22556c, null);
            Exception exception3 = bVar.getException();
            if (exception3 != null) {
                throw exception3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.options.getContext().getResources().getDisplayMetrics().densityDpi);
            InterfaceC7463n interfaceC7463nM31145c = C7471v.m31145c(new BitmapDrawable(this.options.getContext().getResources(), c8623p.m35538b(bitmapDecodeStream, c8617jM35537a)));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z10 = false;
            }
            return new DecodeResult(interfaceC7463nM31145c, z10);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C7713c.m31849a(interfaceC4726gM22556c, th2);
                throw th3;
            }
        }
    }
}
