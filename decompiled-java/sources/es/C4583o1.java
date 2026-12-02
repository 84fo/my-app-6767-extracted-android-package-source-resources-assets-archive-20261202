package es;

import aq.C0894c;
import aq.C0904h;
import aq.InterfaceC0892b;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import com.withpersona.sdk2.inquiry.p056ui.network.OneTimeLinkCodeResponse;
import eu.InterfaceC4681b;
import gs.InterfaceC5999c;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import ls.InterfaceC7689j;
import mo.InterfaceC8127a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.C3932n;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p143g.AbstractC5477d;
import p277ln.InterfaceC7633o;
import p445sw.C11157x;
import p517w.C12387d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: es.o1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002\u0015 BQ\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c¨\u0006!"}, m29992d2 = {"Les/o1;", "Lln/o;", "Les/o1$b;", "Lls/j;", "Lgs/c;", "uiService", "Lmo/a;", "deviceIdProvider", "Lg/d;", "Laq/b;", "customTabsLauncher", BuildConfig.FLAVOR, "sessionToken", "inquiryId", "url", "componentName", "<init>", "(Lgs/c;Lmo/a;Lg/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ldv/h;", "run", "()Ldv/h;", "b", "Lgs/c;", "c", "Lmo/a;", "d", "Lg/d;", "e", "Ljava/lang/String;", "f", "g", "h", "a", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4583o1 implements InterfaceC7633o<b>, InterfaceC7689j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5999c uiService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8127a deviceIdProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC5477d<InterfaceC0892b> customTabsLauncher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String sessionToken;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String inquiryId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final String componentName;

    /* JADX INFO: renamed from: es.o1$a */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J7\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, m29992d2 = {"Les/o1$a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", "inquiryId", "url", "componentName", "Les/o1;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Les/o1;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        C4583o1 mo22004a(@NotNull String sessionToken, @NotNull String inquiryId, @NotNull String url, @NotNull String componentName);
    }

    /* JADX INFO: renamed from: es.o1$b */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m29992d2 = {"Les/o1$b;", BuildConfig.FLAVOR, "a", "b", "Les/o1$b$a;", "Les/o1$b$b;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface b {

        /* JADX INFO: renamed from: es.o1$b$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Les/o1$b$a;", "Les/o1$b;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a implements b {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f18507a = new a();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1705280535;
            }

            @NotNull
            public String toString() {
                return "Complete";
            }
        }

        /* JADX INFO: renamed from: es.o1$b$b, reason: collision with other inner class name and from toString */
        @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Les/o1$b$b;", "Les/o1$b;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "errorInfo", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Error implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final InternalErrorInfo errorInfo;

            public Error(@NotNull InternalErrorInfo errorInfo) {
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                this.errorInfo = errorInfo;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InternalErrorInfo getErrorInfo() {
                return this.errorInfo;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m30301c(this.errorInfo, ((Error) other).errorInfo);
            }

            public int hashCode() {
                return this.errorInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(errorInfo=" + this.errorInfo + ")";
            }
        }
    }

    /* JADX INFO: renamed from: es.o1$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Les/o1$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.CreateReusablePersonaWorker$run$1", m26366f = "CreateReusablePersonaWorker.kt", m26367l = {37, 42, 47, 54, Barcode.FORMAT_EAN_8, 73, 75}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f18509t;

        /* JADX INFO: renamed from: u */
        public Object f18510u;

        /* JADX INFO: renamed from: v */
        public int f18511v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f18512w;

        /* JADX INFO: renamed from: es.o1$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.CreateReusablePersonaWorker$run$1$1", m26366f = "CreateReusablePersonaWorker.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f18514t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C4583o1 f18515u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String f18516v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C4583o1 c4583o1, String str, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f18515u = c4583o1;
                this.f18516v = str;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f18515u, this.f18516v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f18514t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                AbstractC5477d abstractC5477d = this.f18515u.customTabsLauncher;
                C12387d c12387dM47812a = new C12387d.e().m47812a();
                Intrinsics.checkNotNullExpressionValue(c12387dM47812a, "build(...)");
                abstractC5477d.m24957b(new C0894c(c12387dM47812a, C4663y1.m22230a(this.f18515u.url, this.f18516v, this.f18515u.componentName), null, 4, null));
                return Unit.f28062a;
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C4583o1.this.new c(interfaceC4681b);
            cVar.f18512w = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x008d  */
        /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:40:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:43:0x0115 A[PHI: r2 r9
          0x0115: PHI (r2v12 java.lang.String) = (r2v8 java.lang.String), (r2v14 java.lang.String) binds: [B:41:0x0112, B:8:0x0031] A[DONT_GENERATE, DONT_INLINE]
          0x0115: PHI (r9v20 sw.x) = (r9v10 sw.x), (r9v21 sw.x) binds: [B:41:0x0112, B:8:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:46:0x0136  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00a9, code lost:
        
            if (r0.emit(r2, r8) == r1) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00eb, code lost:
        
            if (r0.emit(r3, r8) == r1) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0152, code lost:
        
            if (r0.emit(r9, r8) == r1) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0177, code lost:
        
            if (r0.emit(r2, r8) == r1) goto L54;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C11157x c11157x;
            OneTimeLinkCodeResponse oneTimeLinkCodeResponse;
            String oneTimeLinkCode;
            AbstractC1015n2 abstractC1015n2M5663c;
            a aVar;
            com.withpersona.sdk2.inquiry.p056ui.network.Metadata meta;
            InterfaceC3920h interfaceC3920hM19992N;
            C11157x c11157x2;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f18512w;
            Object objM24843e = C5447c.m24843e();
            try {
                switch (this.f18511v) {
                    case 0:
                        C13947o.m52701b(obj);
                        InterfaceC5999c interfaceC5999c = C4583o1.this.uiService;
                        String str = C4583o1.this.inquiryId;
                        String str2 = C4583o1.this.sessionToken;
                        this.f18512w = interfaceC3922i;
                        this.f18511v = 1;
                        obj = interfaceC5999c.m26347a(str, str2, this);
                        if (obj != objM24843e) {
                            c11157x = (C11157x) obj;
                            if (!c11157x.m43927g()) {
                                b.Error error = new b.Error(NetworkUtilsKt.toErrorInfo(c11157x));
                                this.f18512w = C6015l.m26378a(interfaceC3922i);
                                this.f18509t = C6015l.m26378a(c11157x);
                                this.f18511v = 3;
                            } else {
                                oneTimeLinkCodeResponse = (OneTimeLinkCodeResponse) c11157x.m43923a();
                                if (oneTimeLinkCodeResponse != null || (meta = oneTimeLinkCodeResponse.getMeta()) == null) {
                                    oneTimeLinkCode = null;
                                } else {
                                    oneTimeLinkCode = meta.getOneTimeLinkCode();
                                }
                                if (oneTimeLinkCode == null) {
                                    abstractC1015n2M5663c = C0979g1.m5663c();
                                    aVar = new a(C4583o1.this, oneTimeLinkCode, null);
                                    this.f18512w = interfaceC3922i;
                                    this.f18509t = C6015l.m26378a(c11157x);
                                    this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                                    this.f18511v = 5;
                                    if (C0987i.m5707g(abstractC1015n2M5663c, aVar, this) != objM24843e) {
                                        interfaceC3920hM19992N = C3924j.m19992N(new C0904h(), 1);
                                        this.f18512w = interfaceC3922i;
                                        this.f18509t = C6015l.m26378a(c11157x);
                                        this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                                        this.f18511v = 6;
                                        if (C3932n.m20049c(interfaceC3920hM19992N, null, this, 1, null) != objM24843e) {
                                            c11157x2 = c11157x;
                                            b.a aVar2 = b.a.f18507a;
                                            this.f18512w = C6015l.m26378a(interfaceC3922i);
                                            this.f18509t = C6015l.m26378a(c11157x2);
                                            this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                                            this.f18511v = 7;
                                        }
                                    }
                                } else {
                                    b.Error error2 = new b.Error(new InternalErrorInfo.UnknownErrorInfo("Expected oneTimeLinkCode but got null."));
                                    this.f18512w = C6015l.m26378a(interfaceC3922i);
                                    this.f18509t = C6015l.m26378a(c11157x);
                                    this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                                    this.f18511v = 4;
                                }
                            }
                            break;
                        }
                        return objM24843e;
                    case 1:
                        C13947o.m52701b(obj);
                        c11157x = (C11157x) obj;
                        if (!c11157x.m43927g()) {
                            b.Error error3 = new b.Error(NetworkUtilsKt.toErrorInfo(c11157x));
                            this.f18512w = C6015l.m26378a(interfaceC3922i);
                            this.f18509t = C6015l.m26378a(c11157x);
                            this.f18511v = 3;
                            break;
                        } else {
                            oneTimeLinkCodeResponse = (OneTimeLinkCodeResponse) c11157x.m43923a();
                            if (oneTimeLinkCodeResponse != null) {
                                oneTimeLinkCode = null;
                            } else {
                                oneTimeLinkCode = null;
                            }
                            if (oneTimeLinkCode == null) {
                                abstractC1015n2M5663c = C0979g1.m5663c();
                                aVar = new a(C4583o1.this, oneTimeLinkCode, null);
                                this.f18512w = interfaceC3922i;
                                this.f18509t = C6015l.m26378a(c11157x);
                                this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                                this.f18511v = 5;
                                if (C0987i.m5707g(abstractC1015n2M5663c, aVar, this) != objM24843e) {
                                    interfaceC3920hM19992N = C3924j.m19992N(new C0904h(), 1);
                                    this.f18512w = interfaceC3922i;
                                    this.f18509t = C6015l.m26378a(c11157x);
                                    this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                                    this.f18511v = 6;
                                    if (C3932n.m20049c(interfaceC3920hM19992N, null, this, 1, null) != objM24843e) {
                                        c11157x2 = c11157x;
                                        b.a aVar3 = b.a.f18507a;
                                        this.f18512w = C6015l.m26378a(interfaceC3922i);
                                        this.f18509t = C6015l.m26378a(c11157x2);
                                        this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                                        this.f18511v = 7;
                                    }
                                }
                            } else {
                                b.Error error4 = new b.Error(new InternalErrorInfo.UnknownErrorInfo("Expected oneTimeLinkCode but got null."));
                                this.f18512w = C6015l.m26378a(interfaceC3922i);
                                this.f18509t = C6015l.m26378a(c11157x);
                                this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                                this.f18511v = 4;
                            }
                            break;
                        }
                        return objM24843e;
                    case 2:
                        C13947o.m52701b(obj);
                        return Unit.f28062a;
                    case 3:
                        C13947o.m52701b(obj);
                        return Unit.f28062a;
                    case 4:
                        C13947o.m52701b(obj);
                        return Unit.f28062a;
                    case 5:
                        oneTimeLinkCode = (String) this.f18510u;
                        C11157x c11157x3 = (C11157x) this.f18509t;
                        C13947o.m52701b(obj);
                        c11157x = c11157x3;
                        interfaceC3920hM19992N = C3924j.m19992N(new C0904h(), 1);
                        this.f18512w = interfaceC3922i;
                        this.f18509t = C6015l.m26378a(c11157x);
                        this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                        this.f18511v = 6;
                        if (C3932n.m20049c(interfaceC3920hM19992N, null, this, 1, null) != objM24843e) {
                            c11157x2 = c11157x;
                            b.a aVar4 = b.a.f18507a;
                            this.f18512w = C6015l.m26378a(interfaceC3922i);
                            this.f18509t = C6015l.m26378a(c11157x2);
                            this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                            this.f18511v = 7;
                            break;
                        }
                        return objM24843e;
                    case 6:
                        oneTimeLinkCode = (String) this.f18510u;
                        c11157x2 = (C11157x) this.f18509t;
                        C13947o.m52701b(obj);
                        b.a aVar5 = b.a.f18507a;
                        this.f18512w = C6015l.m26378a(interfaceC3922i);
                        this.f18509t = C6015l.m26378a(c11157x2);
                        this.f18510u = C6015l.m26378a(oneTimeLinkCode);
                        this.f18511v = 7;
                        break;
                    case 7:
                        C13947o.m52701b(obj);
                        return Unit.f28062a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e10) {
                b.Error error5 = new b.Error(new InternalErrorInfo.UnknownErrorInfo("API response has unexpected shape."));
                this.f18512w = C6015l.m26378a(interfaceC3922i);
                this.f18509t = C6015l.m26378a(e10);
                this.f18511v = 2;
            }
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C4583o1(@NotNull InterfaceC5999c uiService, @NotNull InterfaceC8127a deviceIdProvider, @NotNull AbstractC5477d<InterfaceC0892b> customTabsLauncher, @NotNull String sessionToken, @NotNull String inquiryId, @NotNull String url, @NotNull String componentName) {
        Intrinsics.checkNotNullParameter(uiService, "uiService");
        Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        Intrinsics.checkNotNullParameter(customTabsLauncher, "customTabsLauncher");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.uiService = uiService;
        this.deviceIdProvider = deviceIdProvider;
        this.customTabsLauncher = customTabsLauncher;
        this.sessionToken = sessionToken;
        this.inquiryId = inquiryId;
        this.url = url;
        this.componentName = componentName;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> interfaceC7633o) {
        return InterfaceC7633o.b.m31579a(this, interfaceC7633o);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16664c(interfaceC7689j);
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<b> run() {
        return C3924j.m20022w(new c(null));
    }
}
