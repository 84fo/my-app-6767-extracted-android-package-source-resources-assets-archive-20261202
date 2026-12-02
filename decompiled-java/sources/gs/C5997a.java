package gs;

import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.NetworkCallResult;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import com.withpersona.sdk2.inquiry.p056ui.network.AddressDetailsResponse;
import com.withpersona.sdk2.inquiry.p056ui.network.LocationData;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import ls.InterfaceC7689j;
import org.jetbrains.annotations.NotNull;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p277ln.InterfaceC7633o;
import p445sw.C11157x;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gs.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002\u0012\u0010B!\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Lgs/a;", "Lln/o;", "Lgs/a$b;", "Lls/j;", BuildConfig.FLAVOR, "sessionToken", "addressId", "Lgs/c;", "uiService", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lgs/c;)V", "Ldv/h;", "run", "()Ldv/h;", "otherWorker", BuildConfig.FLAVOR, "a", "(Lln/o;)Z", "b", "Ljava/lang/String;", "c", "d", "Lgs/c;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5997a implements InterfaceC7633o<b>, InterfaceC7689j<b> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String sessionToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String addressId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5999c uiService;

    /* JADX INFO: renamed from: gs.a$a */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m29992d2 = {"Lgs/a$a;", BuildConfig.FLAVOR, "Lgs/c;", "uiService", "<init>", "(Lgs/c;)V", BuildConfig.FLAVOR, "sessionToken", "addressId", "Lgs/a;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lgs/a;", "Lgs/c;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC5999c uiService;

        public a(@NotNull InterfaceC5999c uiService) {
            Intrinsics.checkNotNullParameter(uiService, "uiService");
            this.uiService = uiService;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C5997a m26339a(@NotNull String sessionToken, @NotNull String addressId) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(addressId, "addressId");
            return new C5997a(sessionToken, addressId, this.uiService, null);
        }
    }

    /* JADX INFO: renamed from: gs.a$b */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m29992d2 = {"Lgs/a$b;", BuildConfig.FLAVOR, "<init>", "()V", "b", "a", "Lgs/a$b$a;", "Lgs/a$b$b;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: gs.a$b$a */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lgs/a$b$a;", "Lgs/a$b;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull InternalErrorInfo cause) {
                super(null);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InternalErrorInfo getCause() {
                return this.cause;
            }
        }

        /* JADX INFO: renamed from: gs.a$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lgs/a$b$b;", "Lgs/a$b;", "Lcom/withpersona/sdk2/inquiry/ui/network/LocationData;", "result", "<init>", "(Lcom/withpersona/sdk2/inquiry/ui/network/LocationData;)V", "a", "Lcom/withpersona/sdk2/inquiry/ui/network/LocationData;", "()Lcom/withpersona/sdk2/inquiry/ui/network/LocationData;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14104b extends b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final LocationData result;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14104b(@NotNull LocationData result) {
                super(null);
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final LocationData getResult() {
                return this.result;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: gs.a$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lgs/a$b;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.network.UiAddressDetailsWorker$run$1", m26366f = "UiAddressDetailsWorker.kt", m26367l = {20, 28, BacktraceMetrics.defaultTimeIntervalInMin, RequestError.NO_DEV_KEY}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC3922i<? super b>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f23240t;

        /* JADX INFO: renamed from: u */
        public Object f23241u;

        /* JADX INFO: renamed from: v */
        public Object f23242v;

        /* JADX INFO: renamed from: w */
        public int f23243w;

        /* JADX INFO: renamed from: x */
        public int f23244x;

        /* JADX INFO: renamed from: y */
        public int f23245y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f23246z;

        /* JADX INFO: renamed from: gs.a$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/ui/network/AddressDetailsResponse;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.network.UiAddressDetailsWorker$run$1$1", m26366f = "UiAddressDetailsWorker.kt", m26367l = {21}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<AddressDetailsResponse>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f23247t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C5997a f23248u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C5997a c5997a, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f23248u = c5997a;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f23248u, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f23247t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                InterfaceC5999c interfaceC5999c = this.f23248u.uiService;
                String str = this.f23248u.sessionToken;
                String str2 = this.f23248u.addressId;
                this.f23247t = 1;
                Object objM26349c = interfaceC5999c.m26349c(str, str2, this);
                return objM26349c == objM24843e ? objM24843e : objM26349c;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super C11157x<AddressDetailsResponse>> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            c cVar = C5997a.this.new c(interfaceC4681b);
            cVar.f23246z = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00cd  */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00f3, code lost:
        
            if (r1.emit(r6, r18) == r2) goto L33;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objEnqueueRetriableRequestWithRetry;
            NetworkCallResult networkCallResult;
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f23246z;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f23245y;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                a aVar = new a(C5997a.this, null);
                this.f23246z = interfaceC3922i;
                this.f23245y = 1;
                objEnqueueRetriableRequestWithRetry = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
                if (objEnqueueRetriableRequestWithRetry != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 == 1) {
                C13947o.m52701b(obj);
                objEnqueueRetriableRequestWithRetry = obj;
            } else if (i10 == 2 || i10 == 3) {
                networkCallResult = (NetworkCallResult) this.f23240t;
                C13947o.m52701b(obj);
                if (networkCallResult instanceof NetworkCallResult.Failure) {
                    InternalErrorInfo.NetworkErrorInfo networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                    b.a aVar2 = new b.a(networkErrorInfo);
                    this.f23246z = C6015l.m26378a(interfaceC3922i);
                    this.f23240t = networkCallResult;
                    this.f23241u = C6015l.m26378a(networkErrorInfo);
                    this.f23242v = null;
                    this.f23243w = 0;
                    this.f23244x = 0;
                    this.f23245y = 4;
                }
            } else {
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
            networkCallResult = (NetworkCallResult) objEnqueueRetriableRequestWithRetry;
            if (networkCallResult instanceof NetworkCallResult.Success) {
                AddressDetailsResponse addressDetailsResponse = (AddressDetailsResponse) ((NetworkCallResult.Success) networkCallResult).getResponse();
                LocationData attributes = addressDetailsResponse != null ? addressDetailsResponse.getAttributes() : null;
                if (attributes != null) {
                    b.C14104b c14104b = new b.C14104b(attributes);
                    this.f23246z = interfaceC3922i;
                    this.f23240t = networkCallResult;
                    this.f23241u = C6015l.m26378a(addressDetailsResponse);
                    this.f23242v = C6015l.m26378a(attributes);
                    this.f23243w = 0;
                    this.f23244x = 0;
                    this.f23245y = 2;
                    if (interfaceC3922i.emit(c14104b, this) != objM24843e) {
                    }
                } else {
                    b.a aVar3 = new b.a(new InternalErrorInfo.NetworkErrorInfo(0, "Expected body attributes to be non-null.", false, null, 8, null));
                    this.f23246z = interfaceC3922i;
                    this.f23240t = networkCallResult;
                    this.f23241u = C6015l.m26378a(addressDetailsResponse);
                    this.f23242v = C6015l.m26378a(attributes);
                    this.f23243w = 0;
                    this.f23244x = 0;
                    this.f23245y = 3;
                    if (interfaceC3922i.emit(aVar3, this) != objM24843e) {
                    }
                }
                return objM24843e;
            }
            if (networkCallResult instanceof NetworkCallResult.Failure) {
                InternalErrorInfo.NetworkErrorInfo networkErrorInfo2 = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                b.a aVar4 = new b.a(networkErrorInfo2);
                this.f23246z = C6015l.m26378a(interfaceC3922i);
                this.f23240t = networkCallResult;
                this.f23241u = C6015l.m26378a(networkErrorInfo2);
                this.f23242v = null;
                this.f23243w = 0;
                this.f23244x = 0;
                this.f23245y = 4;
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super b> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public /* synthetic */ C5997a(String str, String str2, InterfaceC5999c interfaceC5999c, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, interfaceC5999c);
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return (otherWorker instanceof C5997a) && Intrinsics.m30301c(this.addressId, ((C5997a) otherWorker).addressId);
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

    public C5997a(String str, String str2, InterfaceC5999c interfaceC5999c) {
        this.sessionToken = str;
        this.addressId = str2;
        this.uiService = interfaceC5999c;
    }
}
