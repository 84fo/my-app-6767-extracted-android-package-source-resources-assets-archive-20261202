package p008a7;

import android.content.Context;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0950a2;
import p027b7.C1125d;
import p115ew.InterfaceC4726g;
import p124f7.C4969r;
import p265l6.C7471v;
import p265l6.InterfaceC7463n;
import p265l6.InterfaceC7468s;
import p303n6.C8615h;
import p303n6.DecodeResult;
import p303n6.InterfaceC8616i;
import p303n6.InterfaceC8626s;
import p359p6.SourceFetchResult;
import p584y6.C13150i;
import p584y6.Options;
import p614z6.C13738h;
import p634zt.C13927a;
import p638kotlin.Metadata;
import p638kotlin.coroutines.C7242e;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import su.C11119b;

/* JADX INFO: renamed from: a7.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 (2\u00020\u0001:\u0002\u0018\u0015BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011B7\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR'\u0010\f\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%¨\u0006)"}, m29992d2 = {"La7/g;", "Ln6/i;", "Ln6/s;", Payload.SOURCE, "Ly6/p;", "options", "La7/c$a;", "parser", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", BuildConfig.FLAVOR, "density", BuildConfig.FLAVOR, "useViewBoundsAsIntrinsicSize", "renderToBitmap", "<init>", "(Ln6/s;Ly6/p;La7/c$a;Lkotlin/jvm/functions/Function1;ZZ)V", "scaleToDensity", "(Ln6/s;Ly6/p;ZZZ)V", "Ln6/g;", "a", "(Leu/b;)Ljava/lang/Object;", "Ln6/s;", "b", "Ly6/p;", "c", "La7/c$a;", "getParser", "()La7/c$a;", "d", "Lkotlin/jvm/functions/Function1;", "getDensity", "()Lkotlin/jvm/functions/Function1;", "e", "Z", "getUseViewBoundsAsIntrinsicSize", "()Z", "f", "getRenderToBitmap", "g", "coil-svg_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0105g implements InterfaceC8616i {

    /* JADX INFO: renamed from: h */
    @NotNull
    public static final Function1<Context, Float> f360h = new Function1() { // from class: a7.d
        @Override // p638kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Float.valueOf(C0105g.m303e((Context) obj));
        }
    };

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final Function1<Context, Float> f361i = new Function1() { // from class: a7.e
        @Override // p638kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Float.valueOf(C0105g.m304f((Context) obj));
        }
    };

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8626s source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Options options;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0101c.a parser;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Context, Float> density;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean useViewBoundsAsIntrinsicSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final boolean renderToBitmap;

    /* JADX WARN: Multi-variable type inference failed */
    public C0105g(@NotNull InterfaceC8626s interfaceC8626s, @NotNull Options options, @NotNull InterfaceC0101c.a aVar, @NotNull Function1<? super Context, Float> function1, boolean z10, boolean z11) {
        this.source = interfaceC8626s;
        this.options = options;
        this.parser = aVar;
        this.density = function1;
        this.useViewBoundsAsIntrinsicSize = z10;
        this.renderToBitmap = z11;
    }

    /* JADX INFO: renamed from: e */
    public static final float m303e(Context context) {
        return 1.0f;
    }

    /* JADX INFO: renamed from: f */
    public static final float m304f(Context context) {
        return C1125d.m6329a(context);
    }

    /* JADX INFO: renamed from: g */
    public static final DecodeResult m305g(C0105g c0105g) throws Throwable {
        Throwable th2;
        InterfaceC0101c interfaceC0101cMo294a;
        float width;
        float height;
        InterfaceC4726g interfaceC4726gMo35545l3 = c0105g.source.mo35545l3();
        try {
            interfaceC0101cMo294a = c0105g.parser.mo294a(interfaceC4726gMo35545l3);
            if (interfaceC4726gMo35545l3 != null) {
                try {
                    interfaceC4726gMo35545l3.close();
                } catch (Throwable th3) {
                    th2 = th3;
                }
            }
            th2 = null;
        } catch (Throwable th4) {
            if (interfaceC4726gMo35545l3 != null) {
                try {
                    interfaceC4726gMo35545l3.close();
                } catch (Throwable th5) {
                    C13927a.m52660a(th4, th5);
                }
            }
            th2 = th4;
            interfaceC0101cMo294a = null;
        }
        if (th2 != null) {
            throw th2;
        }
        InterfaceC0101c.ViewBox viewBoxMo291d = interfaceC0101cMo294a.mo291d();
        if (!c0105g.useViewBoundsAsIntrinsicSize || viewBoxMo291d == null) {
            width = interfaceC0101cMo294a.getWidth();
            height = interfaceC0101cMo294a.getHeight();
        } else {
            width = C0107i.m313b(viewBoxMo291d);
            height = C0107i.m312a(viewBoxMo291d);
        }
        if (C13738h.m52266b(c0105g.options.getSize())) {
            float fFloatValue = c0105g.density.invoke(c0105g.options.getContext()).floatValue();
            if (width > 0.0f) {
                width *= fFloatValue;
            }
            if (height > 0.0f) {
                height *= fFloatValue;
            }
        }
        int iM43761d = Barcode.FORMAT_UPC_A;
        int iM43761d2 = width > 0.0f ? C11119b.m43761d(width) : 512;
        if (height > 0.0f) {
            iM43761d = C11119b.m43761d(height);
        }
        long jM35522b = C8615h.m35522b(iM43761d2, iM43761d, c0105g.options.getSize(), c0105g.options.getScale(), C13150i.m50321g(c0105g.options));
        int iM23782c = C4969r.m23782c(jM35522b);
        int iM23783d = C4969r.m23783d(jM35522b);
        if (width > 0.0f && height > 0.0f) {
            float fM35525e = C8615h.m35525e(width, height, iM23782c, iM23783d, c0105g.options.getScale());
            iM23782c = (int) (fM35525e * width);
            iM23783d = (int) (fM35525e * height);
            if (viewBoxMo291d == null) {
                interfaceC0101cMo294a.mo288a(new InterfaceC0101c.ViewBox(0.0f, 0.0f, width, height));
            }
        }
        interfaceC0101cMo294a.mo289b("100%");
        interfaceC0101cMo294a.mo290c("100%");
        interfaceC0101cMo294a.mo292e(c0105g.options);
        InterfaceC7463n interfaceC7463nMo293f = interfaceC0101cMo294a.mo293f(iM23782c, iM23783d);
        if (c0105g.renderToBitmap) {
            interfaceC7463nMo293f = C7471v.m31146d(C7471v.m31149g(interfaceC7463nMo293f, 0, 0, 3, null), false, 1, null);
        }
        return new DecodeResult(interfaceC7463nMo293f, c0105g.renderToBitmap);
    }

    @Override // p303n6.InterfaceC8616i
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo306a(@NotNull InterfaceC4681b<? super DecodeResult> interfaceC4681b) {
        return C0950a2.m5580b(C7242e.f28124a, new Function0() { // from class: a7.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0105g.m305g(this.f358a);
            }
        }, interfaceC4681b);
    }

    /* JADX INFO: renamed from: a7.g$b */
    @Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rB'\b\u0016\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000fJ)\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR'\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$¨\u0006'"}, m29992d2 = {"La7/g$b;", "Ln6/i$a;", "La7/c$a;", "parser", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", BuildConfig.FLAVOR, "density", BuildConfig.FLAVOR, "useViewBoundsAsIntrinsicSize", "renderToBitmap", "<init>", "(La7/c$a;Lkotlin/jvm/functions/Function1;ZZ)V", "scaleToDensity", "(ZZZ)V", "Lp6/o;", "result", "Ly6/p;", "options", "Ll6/s;", "imageLoader", "Ln6/i;", "a", "(Lp6/o;Ly6/p;Ll6/s;)Ln6/i;", "b", "(Lp6/o;)Z", "La7/c$a;", "getParser", "()La7/c$a;", "Lkotlin/jvm/functions/Function1;", "getDensity", "()Lkotlin/jvm/functions/Function1;", "c", "Z", "getUseViewBoundsAsIntrinsicSize", "()Z", "d", "getRenderToBitmap", "coil-svg_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements InterfaceC8616i.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC0101c.a parser;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Function1<Context, Float> density;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean useViewBoundsAsIntrinsicSize;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean renderToBitmap;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull InterfaceC0101c.a aVar, @NotNull Function1<? super Context, Float> function1, boolean z10, boolean z11) {
            this.parser = aVar;
            this.density = function1;
            this.useViewBoundsAsIntrinsicSize = z10;
            this.renderToBitmap = z11;
        }

        @Override // p303n6.InterfaceC8616i.a
        @Nullable
        /* JADX INFO: renamed from: a */
        public InterfaceC8616i mo307a(@NotNull SourceFetchResult result, @NotNull Options options, @NotNull InterfaceC7468s imageLoader) {
            if (m308b(result)) {
                return new C0105g(result.getSource(), options, this.parser, this.density, this.useViewBoundsAsIntrinsicSize, this.renderToBitmap);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m308b(SourceFetchResult result) {
            return Intrinsics.m30301c(result.getMimeType(), "image/svg+xml") || C0099a.m286a(C8615h.f33017a, result.getSource().mo35545l3());
        }

        public /* synthetic */ b(boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? false : z12);
        }

        public b(boolean z10, boolean z11, boolean z12) {
            this(InterfaceC0101c.a.f351yo, z12 ? C0105g.f361i : C0105g.f360h, z10, z11);
        }
    }

    public /* synthetic */ C0105g(InterfaceC8626s interfaceC8626s, Options options, boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC8626s, options, (i10 & 4) != 0 ? true : z10, (i10 & 8) != 0 ? true : z11, (i10 & 16) != 0 ? false : z12);
    }

    public C0105g(@NotNull InterfaceC8626s interfaceC8626s, @NotNull Options options, boolean z10, boolean z11, boolean z12) {
        this(interfaceC8626s, options, InterfaceC0101c.a.f351yo, z12 ? f361i : f360h, z10, z11);
    }
}
