package p509vo;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.governmentid.RawExtraction;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.IOException;
import java.util.List;
import ls.InterfaceC7689j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p081dp.AutocaptureState;
import p081dp.C3878b;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p277ln.InterfaceC7633o;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.internal.Intrinsics;
import sn.AbstractC11025g;
import sn.C11029h0;
import sn.ExtractedTexts;
import sn.ImageIdMetadata;
import sn.InterfaceC11063w0;

/* JADX INFO: renamed from: vo.o, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0004:\u0001\u0013B5\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u00122\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00122\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00104¨\u00066"}, m29992d2 = {"Lvo/o;", "Lln/o;", "Lzt/n;", "Lvo/n$b;", "Lls/j;", "Landroid/content/Context;", "context", "Lsn/h0;", "governmentIdFeed", "Ler/c;", "sdkFilesManager", "Lvo/d3$e;", "side", BuildConfig.FLAVOR, "idClassKey", "<init>", "(Landroid/content/Context;Lsn/h0;Ler/c;Lvo/d3$e;Ljava/lang/String;)V", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "c", "(Lls/j;)Z", "Ldv/h;", "run", "()Ldv/h;", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "Lsn/w0$b;", "parsedIdSide", "g", "(Lsn/w0$b;)Ljava/lang/Object;", "Lvo/r;", "h", "(Lsn/w0$b;)Lvo/r;", "b", "Landroid/content/Context;", "Lsn/h0;", "d", "Ler/c;", "e", "Lvo/d3$e;", "f", "Ljava/lang/String;", "Ldp/a;", "Ldp/a;", "autocaptureState", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* data */ class GovernmentIdAnalyzeWorker implements InterfaceC7633o<C13946n<? extends InterfaceC12208n.GovernmentIdImage>>, InterfaceC7689j<C13946n<? extends InterfaceC12208n.GovernmentIdImage>> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final C11029h0 governmentIdFeed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final IdConfig.e side;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String idClassKey;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public AutocaptureState autocaptureState;

    /* JADX INFO: renamed from: vo.o$a */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lvo/o$a;", BuildConfig.FLAVOR, "Lvo/d3$e;", "side", BuildConfig.FLAVOR, "idClassKey", "Lvo/o;", "a", "(Lvo/d3$e;Ljava/lang/String;)Lvo/o;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        GovernmentIdAnalyzeWorker mo47355a(@NotNull IdConfig.e side, @NotNull String idClassKey);
    }

    /* JADX INFO: renamed from: vo.o$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44861a;

        static {
            int[] iArr = new int[InterfaceC11063w0.c.values().length];
            try {
                iArr[InterfaceC11063w0.c.Front.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC11063w0.c.Back.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f44861a = iArr;
        }
    }

    /* JADX INFO: renamed from: vo.o$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements InterfaceC3920h<C13946n<? extends InterfaceC12208n.GovernmentIdImage>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f44862a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ GovernmentIdAnalyzeWorker f44863b;

        /* JADX INFO: renamed from: vo.o$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f44864a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ GovernmentIdAnalyzeWorker f44865b;

            /* JADX INFO: renamed from: vo.o$c$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.GovernmentIdAnalyzeWorker$run$$inlined$mapNotNull$1$2", m26366f = "GovernmentIdAnalyzeWorker.kt", m26367l = {72}, m26368m = "emit")
            public static final class C14258a extends AbstractC6007d {

                /* JADX INFO: renamed from: A */
                public Object f44866A;

                /* JADX INFO: renamed from: B */
                public int f44867B;

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f44868t;

                /* JADX INFO: renamed from: u */
                public int f44869u;

                /* JADX INFO: renamed from: v */
                public Object f44870v;

                /* JADX INFO: renamed from: x */
                public Object f44872x;

                /* JADX INFO: renamed from: y */
                public Object f44873y;

                /* JADX INFO: renamed from: z */
                public Object f44874z;

                public C14258a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f44868t = obj;
                    this.f44869u |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3922i interfaceC3922i, GovernmentIdAnalyzeWorker governmentIdAnalyzeWorker) {
                this.f44864a = interfaceC3922i;
                this.f44865b = governmentIdAnalyzeWorker;
            }

            /* JADX WARN: Code duplicated, block: B:24:0x008d  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p087dv.InterfaceC3922i
            public final Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                C14258a c14258a;
                C13946n c13946nM52690a;
                if (interfaceC4681b instanceof C14258a) {
                    c14258a = (C14258a) interfaceC4681b;
                    int i10 = c14258a.f44869u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14258a.f44869u = i10 - Integer.MIN_VALUE;
                    } else {
                        c14258a = new C14258a(interfaceC4681b);
                    }
                } else {
                    c14258a = new C14258a(interfaceC4681b);
                }
                Object obj2 = c14258a.f44868t;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14258a.f44869u;
                if (i11 == 0) {
                    C13947o.m52701b(obj2);
                    InterfaceC3922i interfaceC3922i = this.f44864a;
                    Object value = ((C13946n) obj).getValue();
                    Throwable thM52694e = C13946n.m52694e(value);
                    if (thM52694e == null) {
                        InterfaceC11063w0 interfaceC11063w0 = (InterfaceC11063w0) value;
                        if (interfaceC11063w0 instanceof InterfaceC11063w0.ParsedIdSide) {
                            InterfaceC11063w0.ParsedIdSide parsedIdSide = (InterfaceC11063w0.ParsedIdSide) interfaceC11063w0;
                            ImageIdMetadata metadata = parsedIdSide.getMetadata();
                            if (metadata != null) {
                                GovernmentIdAnalyzeWorker governmentIdAnalyzeWorker = this.f44865b;
                                governmentIdAnalyzeWorker.autocaptureState = C3878b.m19826b(governmentIdAnalyzeWorker.autocaptureState, metadata);
                                if (C3878b.m19825a(this.f44865b.autocaptureState)) {
                                    c13946nM52690a = C13946n.m52690a(this.f44865b.m47353g(parsedIdSide));
                                } else {
                                    c13946nM52690a = null;
                                }
                            } else {
                                c13946nM52690a = C13946n.m52690a(this.f44865b.m47353g(parsedIdSide));
                            }
                        } else {
                            c13946nM52690a = null;
                        }
                    } else {
                        c13946nM52690a = C13946n.m52690a(C13946n.m52691b(C13947o.m52700a(thM52694e)));
                    }
                    if (c13946nM52690a != null) {
                        c14258a.f44870v = C6015l.m26378a(obj);
                        c14258a.f44872x = C6015l.m26378a(c14258a);
                        c14258a.f44873y = C6015l.m26378a(obj);
                        c14258a.f44874z = C6015l.m26378a(interfaceC3922i);
                        c14258a.f44866A = C6015l.m26378a(c13946nM52690a);
                        c14258a.f44867B = 0;
                        c14258a.f44869u = 1;
                        if (interfaceC3922i.emit(c13946nM52690a, c14258a) == objM24843e) {
                            return objM24843e;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj2);
                }
                return Unit.f28062a;
            }
        }

        public c(InterfaceC3920h interfaceC3920h, GovernmentIdAnalyzeWorker governmentIdAnalyzeWorker) {
            this.f44862a = interfaceC3920h;
            this.f44863b = governmentIdAnalyzeWorker;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super C13946n<? extends InterfaceC12208n.GovernmentIdImage>> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f44862a.collect(new a(interfaceC3922i, this.f44863b), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    public GovernmentIdAnalyzeWorker(@NotNull Context context, @NotNull C11029h0 governmentIdFeed, @NotNull C4468c sdkFilesManager, @NotNull IdConfig.e side, @NotNull String idClassKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(governmentIdFeed, "governmentIdFeed");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(idClassKey, "idClassKey");
        this.context = context;
        this.governmentIdFeed = governmentIdFeed;
        this.sdkFilesManager = sdkFilesManager;
        this.side = side;
        this.idClassKey = idClassKey;
        this.autocaptureState = new AutocaptureState(null, 1, null);
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof GovernmentIdAnalyzeWorker) && ((GovernmentIdAnalyzeWorker) otherWorker).side == this.side;
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof GovernmentIdAnalyzeWorker) && ((GovernmentIdAnalyzeWorker) otherWorker).side == this.side;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GovernmentIdAnalyzeWorker)) {
            return false;
        }
        GovernmentIdAnalyzeWorker governmentIdAnalyzeWorker = (GovernmentIdAnalyzeWorker) other;
        return Intrinsics.m30301c(this.context, governmentIdAnalyzeWorker.context) && Intrinsics.m30301c(this.governmentIdFeed, governmentIdAnalyzeWorker.governmentIdFeed) && Intrinsics.m30301c(this.sdkFilesManager, governmentIdAnalyzeWorker.sdkFilesManager) && this.side == governmentIdAnalyzeWorker.side && Intrinsics.m30301c(this.idClassKey, governmentIdAnalyzeWorker.idClassKey);
    }

    /* JADX INFO: renamed from: g */
    public final Object m47353g(InterfaceC11063w0.ParsedIdSide parsedIdSide) {
        InterfaceC12208n.d dVar;
        try {
            String absolutePath = C12258x.m47390a(parsedIdSide.getBitmap(), this.sdkFilesManager).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            List listM30201d = C7218o.m30201d(new Frame(absolutePath, null, 2, null));
            int i10 = b.f44861a[parsedIdSide.getSide().ordinal()];
            if (i10 == 1) {
                dVar = InterfaceC12208n.d.FRONT;
            } else {
                if (i10 != 2) {
                    throw new C13944l();
                }
                dVar = InterfaceC12208n.d.BACK;
            }
            String str = this.idClassKey;
            RawExtraction rawExtractionM47372a = null;
            InterfaceC12208n.a aVar = InterfaceC12208n.a.f44737a;
            AbstractC11025g extractedBarcode = parsedIdSide.getExtractedBarcode();
            if (extractedBarcode != null) {
                rawExtractionM47372a = C12227q3.m47372a(extractedBarcode);
            }
            return C13946n.m52691b(new InterfaceC12208n.GovernmentIdImage(listM30201d, dVar, str, aVar, rawExtractionM47372a, m47354h(parsedIdSide)));
        } catch (IOException e10) {
            C13946n.Companion companion = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(e10));
        }
    }

    /* JADX INFO: renamed from: h */
    public final GovernmentIdDetails m47354h(InterfaceC11063w0.ParsedIdSide parsedIdSide) {
        GovernmentIdDetails governmentIdDetailsM47179l;
        AbstractC11025g extractedBarcode = parsedIdSide.getExtractedBarcode();
        if (extractedBarcode != null && (governmentIdDetailsM47179l = C12178h.m47179l(extractedBarcode)) != null) {
            return governmentIdDetailsM47179l;
        }
        ExtractedTexts extractedTexts = parsedIdSide.getExtractedTexts();
        if (extractedTexts != null) {
            return C12178h.m47180m(extractedTexts);
        }
        return null;
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.governmentIdFeed.hashCode()) * 31) + this.sdkFilesManager.hashCode()) * 31) + this.side.hashCode()) * 31) + this.idClassKey.hashCode();
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<C13946n<InterfaceC12208n.GovernmentIdImage>> run() {
        return new c(this.governmentIdFeed, this);
    }

    @NotNull
    public String toString() {
        return "GovernmentIdAnalyzeWorker(context=" + this.context + ", governmentIdFeed=" + this.governmentIdFeed + ", sdkFilesManager=" + this.sdkFilesManager + ", side=" + this.side + ", idClassKey=" + this.idClassKey + ")";
    }
}
