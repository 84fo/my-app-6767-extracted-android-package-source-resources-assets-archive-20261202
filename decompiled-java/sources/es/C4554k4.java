package es;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import aq.C0919u;
import aq.C0920v;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.List;
import ls.InterfaceC7689j;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0981g3;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p143g.AbstractC5477d;
import p277ln.InterfaceC7633o;
import p397qr.SelectedFile;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: es.k4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002!\u0016Bo\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b\u0012$\u0010\u0011\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u00152\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\u00152\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010\u001f\u001a\u00020\t*\b\u0012\u0004\u0012\u00020\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R0\u0010\u0010\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R2\u0010\u0011\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'¨\u0006)"}, m29992d2 = {"Les/k4;", "Lln/o;", "Les/k4$b;", "Lls/j;", BuildConfig.FLAVOR, "key", "Landroid/content/Context;", "context", "Lkotlin/Function0;", BuildConfig.FLAVOR, "launchPicker", "Lkotlin/Function1;", "Leu/b;", BuildConfig.FLAVOR, "Landroid/net/Uri;", BuildConfig.FLAVOR, "collectResult", "checkPendingResult", "<init>", "(Ljava/lang/String;Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "c", "(Lls/j;)Z", "Ldv/h;", "run", "()Ldv/h;", "Ldv/i;", "uris", "h", "(Ldv/i;Ljava/util/List;Leu/b;)Ljava/lang/Object;", "b", "Ljava/lang/String;", "Landroid/content/Context;", "d", "Lkotlin/jvm/functions/Function0;", "e", "Lkotlin/jvm/functions/Function1;", "f", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4554k4 implements InterfaceC7633o<b>, InterfaceC7689j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String key;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> launchPicker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC4681b<? super List<? extends Uri>>, Object> collectResult;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC4681b<? super List<? extends Uri>>, Object> checkPendingResult;

    /* JADX INFO: renamed from: es.k4$a */
    @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Les/k4$a;", BuildConfig.FLAVOR, "Lg/d;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "openMultipleDocumentsLauncher", "openSingleDocumentLauncher", "Landroid/content/Context;", "context", "<init>", "(Lg/d;Lg/d;Landroid/content/Context;)V", "componentName", "allowedFileTypes", BuildConfig.FLAVOR, "fileUploadLimit", "Les/k4;", "b", "(Ljava/lang/String;[Ljava/lang/String;I)Les/k4;", "a", "Lg/d;", "c", "Landroid/content/Context;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final AbstractC5477d<String[]> openMultipleDocumentsLauncher;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final AbstractC5477d<String[]> openSingleDocumentLauncher;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Context context;

        /* JADX INFO: renamed from: es.k4$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "Landroid/net/Uri;"}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.UiStepFileSelectWorker$Factory$create$2", m26366f = "UiStepFileSelectWorker.kt", m26367l = {116, 119}, m26368m = "invokeSuspend")
        public static final class C14067a extends AbstractC6016m implements Function1<InterfaceC4681b<? super List<? extends Uri>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f18418t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ int f18419u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14067a(int i10, InterfaceC4681b<? super C14067a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f18419u = i10;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new C14067a(this.f18419u, interfaceC4681b);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
            
                if (r5 == r0) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
            
                if (r5 == r0) goto L23;
             */
            @Override // gu.AbstractC6004a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f18418t;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C13947o.m52701b(obj);
                        Uri uri = (Uri) obj;
                        return uri != null ? C7218o.m30201d(uri) : C7220p.m30215k();
                    }
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return (List) obj;
                }
                C13947o.m52701b(obj);
                if (this.f18419u == 1) {
                    C0919u c0919u = new C0919u();
                    this.f18418t = 1;
                    obj = C3924j.m20019t(c0919u, this);
                } else {
                    C0920v c0920v = new C0920v();
                    this.f18418t = 2;
                    obj = C3924j.m20019t(c0920v, this);
                }
                return objM24843e;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super List<? extends Uri>> interfaceC4681b) {
                return ((C14067a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: es.k4$a$b */
        @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "Landroid/net/Uri;"}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.UiStepFileSelectWorker$Factory$create$3", m26366f = "UiStepFileSelectWorker.kt", m26367l = {124, 127}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function1<InterfaceC4681b<? super List<? extends Uri>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f18420t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ int f18421u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10, InterfaceC4681b<? super b> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f18421u = i10;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f18421u, interfaceC4681b);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
            
                if (r5 == r0) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
            
                if (r5 == r0) goto L23;
             */
            @Override // gu.AbstractC6004a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f18420t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    if (this.f18421u == 1) {
                        C0919u c0919u = new C0919u();
                        this.f18420t = 1;
                        obj = C3924j.m20021v(c0919u, this);
                    } else {
                        C0920v c0920v = new C0920v();
                        this.f18420t = 2;
                        obj = C3924j.m20021v(c0920v, this);
                    }
                    return objM24843e;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return (List) obj;
                }
                C13947o.m52701b(obj);
                Uri uri = (Uri) obj;
                if (uri != null) {
                    return C7218o.m30201d(uri);
                }
                return null;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super List<? extends Uri>> interfaceC4681b) {
                return ((b) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        public a(@NotNull AbstractC5477d<String[]> openMultipleDocumentsLauncher, @NotNull AbstractC5477d<String[]> openSingleDocumentLauncher, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(openMultipleDocumentsLauncher, "openMultipleDocumentsLauncher");
            Intrinsics.checkNotNullParameter(openSingleDocumentLauncher, "openSingleDocumentLauncher");
            Intrinsics.checkNotNullParameter(context, "context");
            this.openMultipleDocumentsLauncher = openMultipleDocumentsLauncher;
            this.openSingleDocumentLauncher = openSingleDocumentLauncher;
            this.context = context;
        }

        /* JADX INFO: renamed from: c */
        public static final Unit m21980c(int i10, a aVar, String[] strArr) {
            if (i10 == 1) {
                aVar.openSingleDocumentLauncher.m24957b(strArr);
            } else {
                aVar.openMultipleDocumentsLauncher.m24957b(strArr);
            }
            return Unit.f28062a;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C4554k4 m21981b(@NotNull String componentName, @NotNull final String[] allowedFileTypes, final int fileUploadLimit) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(allowedFileTypes, "allowedFileTypes");
            return new C4554k4("FileUploadPicker-" + componentName, this.context, new Function0() { // from class: es.j4
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4554k4.a.m21980c(fileUploadLimit, this, allowedFileTypes);
                }
            }, new C14067a(fileUploadLimit, null), new b(fileUploadLimit, null));
        }
    }

    /* JADX INFO: renamed from: es.k4$b */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m29992d2 = {"Les/k4$b;", BuildConfig.FLAVOR, "<init>", "()V", "c", "a", "b", "Les/k4$b$a;", "Les/k4$b$b;", "Les/k4$b$c;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: es.k4$b$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Les/k4$b$a;", "Les/k4$b;", "<init>", "()V", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f18422a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: es.k4$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Les/k4$b$b;", "Les/k4$b;", "<init>", "()V", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14068b extends b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C14068b f18423a = new C14068b();

            public C14068b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: es.k4$b$c, reason: from toString */
        @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Les/k4$b$c;", "Les/k4$b;", BuildConfig.FLAVOR, "Lqr/f5;", "files", "<init>", "(Ljava/util/List;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Success extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<SelectedFile> files;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull List<SelectedFile> files) {
                super(null);
                Intrinsics.checkNotNullParameter(files, "files");
                this.files = files;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final List<SelectedFile> m21984a() {
                return this.files;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.m30301c(this.files, ((Success) other).files);
            }

            public int hashCode() {
                return this.files.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(files=" + this.files + ")";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: es.k4$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Les/k4$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.UiStepFileSelectWorker$run$1", m26366f = "UiStepFileSelectWorker.kt", m26367l = {42, 46, RequestError.RESPONSE_CODE_FAILURE, 54, 55}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f18425t;

        /* JADX INFO: renamed from: u */
        public Object f18426u;

        /* JADX INFO: renamed from: v */
        public int f18427v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f18428w;

        /* JADX INFO: renamed from: es.k4$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.UiStepFileSelectWorker$run$1$1", m26366f = "UiStepFileSelectWorker.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f18430t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C4554k4 f18431u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C4554k4 c4554k4, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f18431u = c4554k4;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f18431u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f18430t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                this.f18431u.launchPicker.invoke();
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: es.k4$c$b */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "Landroid/net/Uri;", "<anonymous>", "(Lav/p0;)Ljava/util/List;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.UiStepFileSelectWorker$run$1$pendingResult$1", m26366f = "UiStepFileSelectWorker.kt", m26367l = {43}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super List<? extends Uri>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f18432t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C4554k4 f18433u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C4554k4 c4554k4, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f18433u = c4554k4;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f18433u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super List<? extends Uri>> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f18432t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                Function1 function1 = this.f18433u.checkPendingResult;
                this.f18432t = 1;
                Object objInvoke = function1.invoke(this);
                return objInvoke == objM24843e ? objM24843e : objInvoke;
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C4554k4.this.new c(interfaceC4681b);
            cVar.f18428w = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00b8 A[PHI: r2 r11
          0x00b8: PHI (r2v7 java.util.List) = (r2v6 java.util.List), (r2v13 java.util.List) binds: [B:31:0x00b5, B:12:0x0031] A[DONT_GENERATE, DONT_INLINE]
          0x00b8: PHI (r11v10 java.lang.Object) = (r11v9 java.lang.Object), (r11v0 java.lang.Object) binds: [B:31:0x00b5, B:12:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
        
            if (r2.m21978h(r0, r11, r10) == r1) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00d4, code lost:
        
            if (r3.m21978h(r0, r11, r10) == r1) goto L35;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            List list;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f18428w;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18427v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                b bVar = new b(C4554k4.this, null);
                this.f18428w = interfaceC3922i;
                this.f18427v = 1;
                obj = C0981g3.m5682e(100L, bVar, this);
                if (obj != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                }
                if (i10 == 3) {
                    list = (List) this.f18425t;
                    C13947o.m52701b(obj);
                    Function1 function1 = C4554k4.this.collectResult;
                    this.f18428w = interfaceC3922i;
                    this.f18425t = C6015l.m26378a(list);
                    this.f18427v = 4;
                    obj = function1.invoke(this);
                    if (obj != objM24843e) {
                        List list2 = (List) obj;
                        C4554k4 c4554k4 = C4554k4.this;
                        this.f18428w = C6015l.m26378a(interfaceC3922i);
                        this.f18425t = C6015l.m26378a(list);
                        this.f18426u = C6015l.m26378a(list2);
                        this.f18427v = 5;
                    }
                    return objM24843e;
                }
                if (i10 == 4) {
                    list = (List) this.f18425t;
                    C13947o.m52701b(obj);
                    List list3 = (List) obj;
                    C4554k4 c4554k5 = C4554k4.this;
                    this.f18428w = C6015l.m26378a(interfaceC3922i);
                    this.f18425t = C6015l.m26378a(list);
                    this.f18426u = C6015l.m26378a(list3);
                    this.f18427v = 5;
                } else {
                    if (i10 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            List list4 = (List) obj;
            if (list4 != null) {
                C4554k4 c4554k6 = C4554k4.this;
                this.f18428w = C6015l.m26378a(interfaceC3922i);
                this.f18425t = C6015l.m26378a(list4);
                this.f18427v = 2;
            } else {
                AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                a aVar = new a(C4554k4.this, null);
                this.f18428w = interfaceC3922i;
                this.f18425t = C6015l.m26378a(list4);
                this.f18427v = 3;
                if (C0987i.m5707g(abstractC1015n2M5663c, aVar, this) != objM24843e) {
                    list = list4;
                    Function1 function2 = C4554k4.this.collectResult;
                    this.f18428w = interfaceC3922i;
                    this.f18425t = C6015l.m26378a(list);
                    this.f18427v = 4;
                    obj = function2.invoke(this);
                    if (obj != objM24843e) {
                        List list5 = (List) obj;
                        C4554k4 c4554k7 = C4554k4.this;
                        this.f18428w = C6015l.m26378a(interfaceC3922i);
                        this.f18425t = C6015l.m26378a(list);
                        this.f18426u = C6015l.m26378a(list5);
                        this.f18427v = 5;
                    }
                }
            }
            return objM24843e;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4554k4(@NotNull String key, @NotNull Context context, @NotNull Function0<Unit> launchPicker, @NotNull Function1<? super InterfaceC4681b<? super List<? extends Uri>>, ? extends Object> collectResult, @NotNull Function1<? super InterfaceC4681b<? super List<? extends Uri>>, ? extends Object> checkPendingResult) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(launchPicker, "launchPicker");
        Intrinsics.checkNotNullParameter(collectResult, "collectResult");
        Intrinsics.checkNotNullParameter(checkPendingResult, "checkPendingResult");
        this.key = key;
        this.context = context;
        this.launchPicker = launchPicker;
        this.collectResult = collectResult;
        this.checkPendingResult = checkPendingResult;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof C4554k4) && Intrinsics.m30301c(this.key, ((C4554k4) otherWorker).key);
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
        return (otherWorker instanceof C4554k4) && Intrinsics.m30301c(this.key, ((C4554k4) otherWorker).key);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:52:0x006b A[SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    public final Object m21978h(InterfaceC3922i<? super b> interfaceC3922i, List<? extends Uri> list, InterfaceC4681b<? super Unit> interfaceC4681b) {
        String string;
        int columnIndex;
        if (list.isEmpty()) {
            Object objEmit = interfaceC3922i.emit(b.a.f18422a, interfaceC4681b);
            return objEmit == C5447c.m24843e() ? objEmit : Unit.f28062a;
        }
        ArrayList arrayList = new ArrayList();
        for (Uri uri : list) {
            Cursor cursorQuery = this.context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("_display_name")) < 0) ? null : cursorQuery.getString(columnIndex);
                    C7713c.m31849a(cursorQuery, null);
                    if (string == null) {
                        string = uri.getLastPathSegment();
                        if (string == null) {
                            string = "file";
                        }
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(cursorQuery, th2);
                        throw th3;
                    }
                }
            } else {
                string = uri.getLastPathSegment();
                if (string == null) {
                    string = "file";
                }
            }
            arrayList.add(new SelectedFile(uri, string));
        }
        if (arrayList.isEmpty()) {
            Object objEmit2 = interfaceC3922i.emit(b.C14068b.f18423a, interfaceC4681b);
            return objEmit2 == C5447c.m24843e() ? objEmit2 : Unit.f28062a;
        }
        Object objEmit3 = interfaceC3922i.emit(new b.Success(arrayList), interfaceC4681b);
        return objEmit3 == C5447c.m24843e() ? objEmit3 : Unit.f28062a;
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<b> run() {
        return C3924j.m20024y(C3924j.m20022w(new c(null)), C0979g1.m5662b());
    }
}
