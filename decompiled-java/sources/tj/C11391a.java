package tj;

import bh.C1326z;
import cl.C1672g;
import com.github.luben.zstd.BuildConfig;
import com.roblox.platform.http.interfaces.NotificationsInterface;
import com.roblox.platform.util.DeviceUtils;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import mv.AbstractC8403i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p250kl.C7181d;
import p340ok.C9721q;
import p340ok.C9724t;
import p340ok.C9729y;
import p422rj.C10758r;
import p445sw.C11149p;
import p445sw.C11157x;
import p445sw.InterfaceC11137d;
import p480uj.PushNotificationMetadataResponse;
import p480uj.RegisterDeviceResponse;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tj.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\\\u0010\u001a\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00152\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJR\u0010\"\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00130\u00112\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u00130\u0011H\u0086@¢\u0006\u0004\b\"\u0010#JI\u0010$\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)JO\u0010*\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00130\u00112\u0014\u0010\u0016\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010!\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0004\b*\u0010+J/\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00100R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00101R\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00103¨\u00065"}, m29992d2 = {"Ltj/a;", BuildConfig.FLAVOR, "Lav/l0;", "ioDispatcher", "mainDispatcher", "Lcom/roblox/platform/http/interfaces/NotificationsInterface;", "notificationPlatform", "Lbh/z;", "implementations", BuildConfig.FLAVOR, "deviceName", "<init>", "(Lav/l0;Lav/l0;Lcom/roblox/platform/http/interfaces/NotificationsInterface;Lbh/z;Ljava/lang/String;)V", "token", "oldToken", BuildConfig.FLAVOR, "authorizeForPush", "Lkotlin/Function1;", "Luj/k0;", BuildConfig.FLAVOR, "onSuccess", "Lkotlin/Function0;", "onFailure", "Lsw/d;", "Lmv/i0;", "regCall", "g", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lsw/d;Leu/b;)Ljava/lang/Object;", "b", "(Lkotlin/jvm/functions/Function0;Leu/b;)Ljava/lang/Object;", "platform", "notificationId", "Luj/g0;", BuildConfig.FLAVOR, "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "f", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lrj/r$c;", "deregistrationListener", "a", "(Lrj/r$c;)V", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "c", "(Ljava/lang/String;ZLjava/lang/String;)Lsw/d;", "Lav/l0;", "Lcom/roblox/platform/http/interfaces/NotificationsInterface;", "Lbh/z;", "Ljava/lang/String;", "Lav/p0;", "Lav/p0;", "serviceScope", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11391a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 mainDispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final NotificationsInterface notificationPlatform;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C1326z implementations;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String deviceName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 serviceScope;

    /* JADX INFO: renamed from: tj.a$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService$deregisterCurrentDevice$1", m26366f = "PushNotificationService.kt", m26367l = {161}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41846t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C10758r.c f41848v;

        /* JADX INFO: renamed from: tj.a$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14225a extends C7265k implements Function0<Unit> {
            public C14225a(Object obj) {
                super(0, obj, C10758r.c.class, "onSuccessfullyDeregistered", "onSuccessfullyDeregistered()V", 0);
            }

            /* JADX INFO: renamed from: d */
            public final void m44525d() {
                ((C10758r.c) this.receiver).mo42303a();
            }

            @Override // p638kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                m44525d();
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C10758r.c cVar, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41848v = cVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11391a.this.new a(this.f41848v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f41846t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11391a c11391a = C11391a.this;
                C14225a c14225a = new C14225a(this.f41848v);
                this.f41846t = 1;
                if (c11391a.m44519b(c14225a, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: tj.a$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService", m26366f = "PushNotificationService.kt", m26367l = {84, 86}, m26368m = "deregisterCurrentDeviceSuspend", m26369v = 1)
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f41849t;

        /* JADX INFO: renamed from: u */
        public Object f41850u;

        /* JADX INFO: renamed from: v */
        public int f41851v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f41852w;

        /* JADX INFO: renamed from: y */
        public int f41854y;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f41852w = obj;
            this.f41854y |= Integer.MIN_VALUE;
            return C11391a.this.m44519b(null, this);
        }
    }

    /* JADX INFO: renamed from: tj.a$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService$deregisterCurrentDeviceSuspend$3$1", m26366f = "PushNotificationService.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41855t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function0<Unit> f41856u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function0<Unit> function0, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41856u = function0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f41856u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f41855t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            this.f41856u.invoke();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: tj.a$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService$makeNotificationMetadataApiCall$1", m26366f = "PushNotificationService.kt", m26367l = {181}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41857t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f41859v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f41860w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f41861x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ Function1<PushNotificationMetadataResponse, Unit> f41862y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ Function1<Integer, Unit> f41863z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, String str2, String str3, Function1<? super PushNotificationMetadataResponse, Unit> function1, Function1<? super Integer, Unit> function2, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41859v = str;
            this.f41860w = str2;
            this.f41861x = str3;
            this.f41862y = function1;
            this.f41863z = function2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11391a.this.new d(this.f41859v, this.f41860w, this.f41861x, this.f41862y, this.f41863z, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f41857t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11391a c11391a = C11391a.this;
                String str = this.f41859v;
                String str2 = this.f41860w;
                String str3 = this.f41861x;
                Function1<PushNotificationMetadataResponse, Unit> function1 = this.f41862y;
                Function1<Integer, Unit> function2 = this.f41863z;
                this.f41857t = 1;
                if (c11391a.m44522e(str, str2, str3, function1, function2, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: tj.a$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService", m26366f = "PushNotificationService.kt", m26367l = {108, 116, 123}, m26368m = "makeNotificationMetadataApiCallSuspend", m26369v = 1)
    public static final class e extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public Object f41864A;

        /* JADX INFO: renamed from: B */
        public int f41865B;

        /* JADX INFO: renamed from: C */
        public /* synthetic */ Object f41866C;

        /* JADX INFO: renamed from: E */
        public int f41868E;

        /* JADX INFO: renamed from: t */
        public Object f41869t;

        /* JADX INFO: renamed from: u */
        public Object f41870u;

        /* JADX INFO: renamed from: v */
        public Object f41871v;

        /* JADX INFO: renamed from: w */
        public Object f41872w;

        /* JADX INFO: renamed from: x */
        public Object f41873x;

        /* JADX INFO: renamed from: y */
        public Object f41874y;

        /* JADX INFO: renamed from: z */
        public Object f41875z;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f41866C = obj;
            this.f41868E |= Integer.MIN_VALUE;
            return C11391a.this.m44522e(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: tj.a$f */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService$makeNotificationMetadataApiCallSuspend$3$1", m26366f = "PushNotificationService.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41876t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function1<PushNotificationMetadataResponse, Unit> f41877u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ PushNotificationMetadataResponse f41878v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super PushNotificationMetadataResponse, Unit> function1, PushNotificationMetadataResponse pushNotificationMetadataResponse, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41877u = function1;
            this.f41878v = pushNotificationMetadataResponse;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new f(this.f41877u, this.f41878v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f41876t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            this.f41877u.invoke(this.f41878v);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: tj.a$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService$makeNotificationMetadataApiCallSuspend$4$1", m26366f = "PushNotificationService.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41879t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function1<Integer, Unit> f41880u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super Integer, Unit> function1, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41880u = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new g(this.f41880u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f41879t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            this.f41880u.invoke(null);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: tj.a$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService$sendNotificationTokenToRbx$1", m26366f = "PushNotificationService.kt", m26367l = {145}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41881t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f41883v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f41884w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ boolean f41885x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ Function1<RegisterDeviceResponse, Unit> f41886y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ Function0<Unit> f41887z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(String str, String str2, boolean z10, Function1<? super RegisterDeviceResponse, Unit> function1, Function0<Unit> function0, InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41883v = str;
            this.f41884w = str2;
            this.f41885x = z10;
            this.f41886y = function1;
            this.f41887z = function0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11391a.this.new h(this.f41883v, this.f41884w, this.f41885x, this.f41886y, this.f41887z, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f41881t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11391a c11391a = C11391a.this;
                String str = this.f41883v;
                String str2 = this.f41884w;
                boolean z10 = this.f41885x;
                Function1<RegisterDeviceResponse, Unit> function1 = this.f41886y;
                Function0<Unit> function0 = this.f41887z;
                this.f41881t = 1;
                if (C11391a.m44517h(c11391a, str, str2, z10, function1, function0, null, this, 32, null) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: tj.a$i */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService", m26366f = "PushNotificationService.kt", m26367l = {60, 68, 71, 75}, m26368m = "sendNotificationTokenToRbxSuspend", m26369v = 1)
    public static final class i extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public Object f41888A;

        /* JADX INFO: renamed from: B */
        public boolean f41889B;

        /* JADX INFO: renamed from: C */
        public int f41890C;

        /* JADX INFO: renamed from: D */
        public /* synthetic */ Object f41891D;

        /* JADX INFO: renamed from: F */
        public int f41893F;

        /* JADX INFO: renamed from: t */
        public Object f41894t;

        /* JADX INFO: renamed from: u */
        public Object f41895u;

        /* JADX INFO: renamed from: v */
        public Object f41896v;

        /* JADX INFO: renamed from: w */
        public Object f41897w;

        /* JADX INFO: renamed from: x */
        public Object f41898x;

        /* JADX INFO: renamed from: y */
        public Object f41899y;

        /* JADX INFO: renamed from: z */
        public Object f41900z;

        public i(InterfaceC4681b<? super i> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f41891D = obj;
            this.f41893F |= Integer.MIN_VALUE;
            return C11391a.this.m44524g(null, null, false, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: tj.a$j */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService$sendNotificationTokenToRbxSuspend$3$1", m26366f = "PushNotificationService.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class j extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41901t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function1<RegisterDeviceResponse, Unit> f41902u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ RegisterDeviceResponse f41903v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super RegisterDeviceResponse, Unit> function1, RegisterDeviceResponse registerDeviceResponse, InterfaceC4681b<? super j> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41902u = function1;
            this.f41903v = registerDeviceResponse;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new j(this.f41902u, this.f41903v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((j) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f41901t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            this.f41902u.invoke(this.f41903v);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: tj.a$k */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService$sendNotificationTokenToRbxSuspend$3$2", m26366f = "PushNotificationService.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class k extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41904t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function0<Unit> f41905u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Function0<Unit> function0, InterfaceC4681b<? super k> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41905u = function0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new k(this.f41905u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((k) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f41904t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            this.f41905u.invoke();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: tj.a$l */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.http.PushNotificationService$sendNotificationTokenToRbxSuspend$4$1", m26366f = "PushNotificationService.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class l extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41906t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Function0<Unit> f41907u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Function0<Unit> function0, InterfaceC4681b<? super l> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f41907u = function0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new l(this.f41907u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((l) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f41906t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            this.f41907u.invoke();
            return Unit.f28062a;
        }
    }

    public C11391a() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m44517h(C11391a c11391a, String str, String str2, boolean z10, Function1 function1, Function0 function0, InterfaceC11137d interfaceC11137d, InterfaceC4681b interfaceC4681b, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            interfaceC11137d = c11391a.m44520c(str, z10, str2);
        }
        return c11391a.m44524g(str, str2, z10, function1, function0, interfaceC11137d, interfaceC4681b);
    }

    /* JADX INFO: renamed from: a */
    public final void m44518a(@NotNull C10758r.c deregistrationListener) {
        Intrinsics.checkNotNullParameter(deregistrationListener, "deregistrationListener");
        C0997k.m5804d(this.serviceScope, null, null, new a(deregistrationListener, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        if (p019av.C0987i.m5707g(r2, r5, r0) == r1) goto L35;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00c0, please report this as an issue */
    @Nullable
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m44519b(@NotNull Function0<Unit> function0, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        b bVar;
        Object objM52691b;
        Object objM52691b2;
        Throwable thM52694e;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f41854y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f41854y = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objM43868c = bVar.f41852w;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f41854y;
        try {
            try {
                if (i11 == 0) {
                    C13947o.m52701b(objM43868c);
                    InterfaceC11137d<AbstractC8403i0> interfaceC11137dDeregisterCurrentDevice = this.notificationPlatform.deregisterCurrentDevice();
                    C13946n.Companion companion = C13946n.INSTANCE;
                    bVar.f41849t = function0;
                    bVar.f41850u = C6015l.m26378a(interfaceC11137dDeregisterCurrentDevice);
                    bVar.f41851v = 0;
                    bVar.f41854y = 1;
                    objM43868c = C11149p.m43868c(interfaceC11137dDeregisterCurrentDevice, bVar);
                    if (objM43868c == objM24843e) {
                    }
                    return objM24843e;
                }
                if (i11 == 1) {
                    function0 = (Function0) bVar.f41849t;
                    C13947o.m52701b(objM43868c);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(objM43868c);
                }
                objM52691b2 = C13946n.m52691b(Unit.f28062a);
                thM52694e = C13946n.m52694e(objM52691b2);
                if (thM52694e != null) {
                    C9721q.m38946f("rbx.push", "deregisterCurrentDevice failed: " + thM52694e.getMessage(), thM52694e);
                }
                return Unit.f28062a;
                objM52691b = C13946n.m52691b((C11157x) objM43868c);
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b2 = C13946n.m52691b(C13947o.m52700a(th2));
            }
        } catch (Throwable th3) {
            C13946n.Companion companion3 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th3));
        }
        if (C13946n.m52697h(objM52691b)) {
            AbstractC1003l0 abstractC1003l0 = this.mainDispatcher;
            c cVar = new c(function0, null);
            bVar.f41849t = C6015l.m26378a(function0);
            bVar.f41850u = C6015l.m26378a((C11157x) objM52691b);
            bVar.f41851v = 0;
            bVar.f41854y = 2;
        } else {
            objM52691b2 = C13946n.m52691b(objM52691b);
        }
        thM52694e = C13946n.m52694e(objM52691b2);
        if (thM52694e != null) {
            C9721q.m38946f("rbx.push", "deregisterCurrentDevice failed: " + thM52694e.getMessage(), thM52694e);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC11137d<AbstractC8403i0> m44520c(String token, boolean authorizeForPush, String oldToken) {
        C7181d c7181d = new C7181d(token, authorizeForPush, oldToken, this.deviceName);
        InterfaceC11137d<AbstractC8403i0> interfaceC11137dM6958n = this.implementations.m6958n(c7181d);
        if (interfaceC11137dM6958n == null) {
            return C9724t.m38976g() ? this.notificationPlatform.registerPushAmazon(c7181d) : this.notificationPlatform.registerPushAndroid(c7181d);
        }
        return interfaceC11137dM6958n;
    }

    /* JADX INFO: renamed from: d */
    public final void m44521d(@NotNull String platform, @NotNull String token, @NotNull String notificationId, @NotNull Function1<? super PushNotificationMetadataResponse, Unit> onSuccess, @NotNull Function1<? super Integer, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        C0997k.m5804d(this.serviceScope, null, null, new d(platform, token, notificationId, onSuccess, onFailure, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x011a A[Catch: all -> 0x016c, TryCatch #5 {all -> 0x016c, blocks: (B:50:0x0110, B:52:0x011a, B:57:0x016f), top: B:80:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x016a  */
    /* JADX WARN: Code duplicated, block: B:57:0x016f A[Catch: all -> 0x016c, TRY_LEAVE, TryCatch #5 {all -> 0x016c, blocks: (B:50:0x0110, B:52:0x011a, B:57:0x016f), top: B:80:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x018e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0198  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01ea, code lost:
    
        if (p019av.C0987i.m5707g(r5, r7, r2) == r3) goto L67;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0198, please report this as an issue */
    @Nullable
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m44522e(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super PushNotificationMetadataResponse, Unit> function1, @NotNull Function1<? super Integer, Unit> function2, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        e eVar;
        String str4;
        String str5;
        String str6;
        Function1<? super PushNotificationMetadataResponse, Unit> function3;
        Function1<? super Integer, Unit> function4;
        Function1<? super PushNotificationMetadataResponse, Unit> function5;
        String str7;
        Object objM52691b;
        String str8;
        String str9;
        Function1<? super Integer, Unit> function6;
        Function1<? super PushNotificationMetadataResponse, Unit> function7;
        C11157x c11157x;
        AbstractC1003l0 abstractC1003l0;
        f fVar;
        Object objM52691b2;
        Throwable thM52694e;
        if (interfaceC4681b instanceof e) {
            eVar = (e) interfaceC4681b;
            int i10 = eVar.f41868E;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f41868E = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC4681b);
            }
        } else {
            eVar = new e(interfaceC4681b);
        }
        Object objM43868c = eVar.f41866C;
        Object objM24843e = C5447c.m24843e();
        int i11 = eVar.f41868E;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objM43868c);
                str4 = str;
                str5 = str2;
                str6 = str3;
                InterfaceC11137d<AbstractC8403i0> pushMetadata = this.notificationPlatform.getPushMetadata(str4, str5, str6);
                try {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    eVar.f41869t = C6015l.m26378a(str4);
                    eVar.f41870u = C6015l.m26378a(str5);
                    eVar.f41871v = C6015l.m26378a(str6);
                    function3 = function1;
                    try {
                        eVar.f41872w = function3;
                        function4 = function2;
                        try {
                            eVar.f41873x = function4;
                            eVar.f41874y = C6015l.m26378a(pushMetadata);
                            eVar.f41865B = 0;
                            eVar.f41868E = 1;
                            objM43868c = C11149p.m43868c(pushMetadata, eVar);
                            if (objM43868c != objM24843e) {
                                function5 = function3;
                                str7 = str4;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            C13946n.Companion companion2 = C13946n.INSTANCE;
                            objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        function4 = function2;
                        C13946n.Companion companion3 = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                        str8 = str6;
                        str9 = str4;
                        function6 = function4;
                        if (!C13946n.m52697h(objM52691b)) {
                            objM52691b2 = C13946n.m52691b(objM52691b);
                            thM52694e = C13946n.m52694e(objM52691b2);
                            if (thM52694e != null) {
                                C9721q.m38946f("rbx.push", "RGLS.onMessageReceived() Exception msg: " + thM52694e.getMessage(), thM52694e);
                                AbstractC1003l0 abstractC1003l1 = this.mainDispatcher;
                                g gVar = new g(function6, null);
                                eVar.f41869t = C6015l.m26378a(str9);
                                eVar.f41870u = C6015l.m26378a(str5);
                                eVar.f41871v = C6015l.m26378a(str8);
                                eVar.f41872w = C6015l.m26378a(function3);
                                eVar.f41873x = C6015l.m26378a(function6);
                                eVar.f41874y = objM52691b2;
                                eVar.f41875z = C6015l.m26378a(thM52694e);
                                eVar.f41864A = null;
                                eVar.f41865B = 0;
                                eVar.f41868E = 3;
                            }
                            return Unit.f28062a;
                        }
                        c11157x = (C11157x) objM52691b;
                        if (c11157x.m43924b() == 200) {
                            String strM38989a = C9729y.m38989a(c11157x);
                            C9721q.m38948h("rbx.push", strM38989a);
                            PushNotificationMetadataResponse pushNotificationMetadataResponseM45400a = PushNotificationMetadataResponse.INSTANCE.m45400a(new JSONObject(strM38989a));
                            abstractC1003l0 = this.mainDispatcher;
                            fVar = new f(function3, pushNotificationMetadataResponseM45400a, null);
                            eVar.f41869t = C6015l.m26378a(str9);
                            eVar.f41870u = C6015l.m26378a(str5);
                            eVar.f41871v = C6015l.m26378a(str8);
                            eVar.f41872w = C6015l.m26378a(function3);
                            eVar.f41873x = function6;
                            eVar.f41874y = C6015l.m26378a(c11157x);
                            eVar.f41875z = C6015l.m26378a(strM38989a);
                            eVar.f41864A = C6015l.m26378a(pushNotificationMetadataResponseM45400a);
                            eVar.f41865B = 0;
                            eVar.f41868E = 2;
                            if (C0987i.m5707g(abstractC1003l0, fVar, eVar) == objM24843e) {
                            }
                        } else {
                            function6.invoke(C6005b.m26363c(c11157x.m43924b()));
                        }
                        function7 = function3;
                        objM52691b2 = C13946n.m52691b(Unit.f28062a);
                        function3 = function7;
                        thM52694e = C13946n.m52694e(objM52691b2);
                        if (thM52694e != null) {
                            C9721q.m38946f("rbx.push", "RGLS.onMessageReceived() Exception msg: " + thM52694e.getMessage(), thM52694e);
                            AbstractC1003l0 abstractC1003l2 = this.mainDispatcher;
                            g gVar2 = new g(function6, null);
                            eVar.f41869t = C6015l.m26378a(str9);
                            eVar.f41870u = C6015l.m26378a(str5);
                            eVar.f41871v = C6015l.m26378a(str8);
                            eVar.f41872w = C6015l.m26378a(function3);
                            eVar.f41873x = C6015l.m26378a(function6);
                            eVar.f41874y = objM52691b2;
                            eVar.f41875z = C6015l.m26378a(thM52694e);
                            eVar.f41864A = null;
                            eVar.f41865B = 0;
                            eVar.f41868E = 3;
                        }
                        return Unit.f28062a;
                        return objM24843e;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    function3 = function1;
                }
                return objM24843e;
            }
            if (i11 == 1) {
                Function1<? super Integer, Unit> function8 = (Function1) eVar.f41873x;
                function5 = (Function1) eVar.f41872w;
                String str10 = (String) eVar.f41871v;
                String str11 = (String) eVar.f41870u;
                str7 = (String) eVar.f41869t;
                try {
                    C13947o.m52701b(objM43868c);
                    str6 = str10;
                    str5 = str11;
                    function4 = function8;
                } catch (Throwable th5) {
                    th = th5;
                    str6 = str10;
                    str5 = str11;
                    function4 = function8;
                    str4 = str7;
                    function3 = function5;
                    C13946n.Companion companion4 = C13946n.INSTANCE;
                    objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                    str8 = str6;
                    str9 = str4;
                    function6 = function4;
                    if (!C13946n.m52697h(objM52691b)) {
                        objM52691b2 = C13946n.m52691b(objM52691b);
                        thM52694e = C13946n.m52694e(objM52691b2);
                        if (thM52694e != null) {
                            C9721q.m38946f("rbx.push", "RGLS.onMessageReceived() Exception msg: " + thM52694e.getMessage(), thM52694e);
                            AbstractC1003l0 abstractC1003l3 = this.mainDispatcher;
                            g gVar3 = new g(function6, null);
                            eVar.f41869t = C6015l.m26378a(str9);
                            eVar.f41870u = C6015l.m26378a(str5);
                            eVar.f41871v = C6015l.m26378a(str8);
                            eVar.f41872w = C6015l.m26378a(function3);
                            eVar.f41873x = C6015l.m26378a(function6);
                            eVar.f41874y = objM52691b2;
                            eVar.f41875z = C6015l.m26378a(thM52694e);
                            eVar.f41864A = null;
                            eVar.f41865B = 0;
                            eVar.f41868E = 3;
                        }
                        return Unit.f28062a;
                    }
                    try {
                        c11157x = (C11157x) objM52691b;
                        if (c11157x.m43924b() == 200) {
                            String strM38989a2 = C9729y.m38989a(c11157x);
                            C9721q.m38948h("rbx.push", strM38989a2);
                            PushNotificationMetadataResponse pushNotificationMetadataResponseM45400a2 = PushNotificationMetadataResponse.INSTANCE.m45400a(new JSONObject(strM38989a2));
                            abstractC1003l0 = this.mainDispatcher;
                            fVar = new f(function3, pushNotificationMetadataResponseM45400a2, null);
                            eVar.f41869t = C6015l.m26378a(str9);
                            eVar.f41870u = C6015l.m26378a(str5);
                            eVar.f41871v = C6015l.m26378a(str8);
                            eVar.f41872w = C6015l.m26378a(function3);
                            eVar.f41873x = function6;
                            eVar.f41874y = C6015l.m26378a(c11157x);
                            eVar.f41875z = C6015l.m26378a(strM38989a2);
                            eVar.f41864A = C6015l.m26378a(pushNotificationMetadataResponseM45400a2);
                            eVar.f41865B = 0;
                            eVar.f41868E = 2;
                            if (C0987i.m5707g(abstractC1003l0, fVar, eVar) == objM24843e) {
                            }
                        } else {
                            function6.invoke(C6005b.m26363c(c11157x.m43924b()));
                        }
                        function7 = function3;
                        objM52691b2 = C13946n.m52691b(Unit.f28062a);
                    } catch (Throwable th6) {
                        th = th6;
                        function7 = function3;
                        C13946n.Companion companion5 = C13946n.INSTANCE;
                        objM52691b2 = C13946n.m52691b(C13947o.m52700a(th));
                    }
                    function3 = function7;
                    thM52694e = C13946n.m52694e(objM52691b2);
                    if (thM52694e != null) {
                        C9721q.m38946f("rbx.push", "RGLS.onMessageReceived() Exception msg: " + thM52694e.getMessage(), thM52694e);
                        AbstractC1003l0 abstractC1003l4 = this.mainDispatcher;
                        g gVar4 = new g(function6, null);
                        eVar.f41869t = C6015l.m26378a(str9);
                        eVar.f41870u = C6015l.m26378a(str5);
                        eVar.f41871v = C6015l.m26378a(str8);
                        eVar.f41872w = C6015l.m26378a(function3);
                        eVar.f41873x = C6015l.m26378a(function6);
                        eVar.f41874y = objM52691b2;
                        eVar.f41875z = C6015l.m26378a(thM52694e);
                        eVar.f41864A = null;
                        eVar.f41865B = 0;
                        eVar.f41868E = 3;
                    }
                    return Unit.f28062a;
                    return objM24843e;
                }
            } else if (i11 == 2) {
                function6 = (Function1) eVar.f41873x;
                function7 = (Function1) eVar.f41872w;
                str8 = (String) eVar.f41871v;
                str5 = (String) eVar.f41870u;
                str9 = (String) eVar.f41869t;
                try {
                    C13947o.m52701b(objM43868c);
                    objM52691b2 = C13946n.m52691b(Unit.f28062a);
                } catch (Throwable th7) {
                    th = th7;
                    C13946n.Companion companion6 = C13946n.INSTANCE;
                    objM52691b2 = C13946n.m52691b(C13947o.m52700a(th));
                }
                function3 = function7;
                thM52694e = C13946n.m52694e(objM52691b2);
                if (thM52694e != null) {
                    C9721q.m38946f("rbx.push", "RGLS.onMessageReceived() Exception msg: " + thM52694e.getMessage(), thM52694e);
                    AbstractC1003l0 abstractC1003l5 = this.mainDispatcher;
                    g gVar5 = new g(function6, null);
                    eVar.f41869t = C6015l.m26378a(str9);
                    eVar.f41870u = C6015l.m26378a(str5);
                    eVar.f41871v = C6015l.m26378a(str8);
                    eVar.f41872w = C6015l.m26378a(function3);
                    eVar.f41873x = C6015l.m26378a(function6);
                    eVar.f41874y = objM52691b2;
                    eVar.f41875z = C6015l.m26378a(thM52694e);
                    eVar.f41864A = null;
                    eVar.f41865B = 0;
                    eVar.f41868E = 3;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objM43868c);
            }
            return Unit.f28062a;
            objM52691b = C13946n.m52691b((C11157x) objM43868c);
            str4 = str7;
            function3 = function5;
        } catch (Throwable th8) {
            th = th8;
            str4 = str7;
            function3 = function5;
            C13946n.Companion companion7 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th));
        }
        str8 = str6;
        str9 = str4;
        function6 = function4;
        if (!C13946n.m52697h(objM52691b)) {
            objM52691b2 = C13946n.m52691b(objM52691b);
            thM52694e = C13946n.m52694e(objM52691b2);
            if (thM52694e != null) {
                C9721q.m38946f("rbx.push", "RGLS.onMessageReceived() Exception msg: " + thM52694e.getMessage(), thM52694e);
                AbstractC1003l0 abstractC1003l6 = this.mainDispatcher;
                g gVar6 = new g(function6, null);
                eVar.f41869t = C6015l.m26378a(str9);
                eVar.f41870u = C6015l.m26378a(str5);
                eVar.f41871v = C6015l.m26378a(str8);
                eVar.f41872w = C6015l.m26378a(function3);
                eVar.f41873x = C6015l.m26378a(function6);
                eVar.f41874y = objM52691b2;
                eVar.f41875z = C6015l.m26378a(thM52694e);
                eVar.f41864A = null;
                eVar.f41865B = 0;
                eVar.f41868E = 3;
            }
            return Unit.f28062a;
        }
        c11157x = (C11157x) objM52691b;
        if (c11157x.m43924b() == 200) {
            String strM38989a3 = C9729y.m38989a(c11157x);
            C9721q.m38948h("rbx.push", strM38989a3);
            PushNotificationMetadataResponse pushNotificationMetadataResponseM45400a3 = PushNotificationMetadataResponse.INSTANCE.m45400a(new JSONObject(strM38989a3));
            abstractC1003l0 = this.mainDispatcher;
            fVar = new f(function3, pushNotificationMetadataResponseM45400a3, null);
            eVar.f41869t = C6015l.m26378a(str9);
            eVar.f41870u = C6015l.m26378a(str5);
            eVar.f41871v = C6015l.m26378a(str8);
            eVar.f41872w = C6015l.m26378a(function3);
            eVar.f41873x = function6;
            eVar.f41874y = C6015l.m26378a(c11157x);
            eVar.f41875z = C6015l.m26378a(strM38989a3);
            eVar.f41864A = C6015l.m26378a(pushNotificationMetadataResponseM45400a3);
            eVar.f41865B = 0;
            eVar.f41868E = 2;
            if (C0987i.m5707g(abstractC1003l0, fVar, eVar) == objM24843e) {
            }
        } else {
            function6.invoke(C6005b.m26363c(c11157x.m43924b()));
        }
        function7 = function3;
        objM52691b2 = C13946n.m52691b(Unit.f28062a);
        function3 = function7;
        thM52694e = C13946n.m52694e(objM52691b2);
        if (thM52694e != null) {
            C9721q.m38946f("rbx.push", "RGLS.onMessageReceived() Exception msg: " + thM52694e.getMessage(), thM52694e);
            AbstractC1003l0 abstractC1003l7 = this.mainDispatcher;
            g gVar7 = new g(function6, null);
            eVar.f41869t = C6015l.m26378a(str9);
            eVar.f41870u = C6015l.m26378a(str5);
            eVar.f41871v = C6015l.m26378a(str8);
            eVar.f41872w = C6015l.m26378a(function3);
            eVar.f41873x = C6015l.m26378a(function6);
            eVar.f41874y = objM52691b2;
            eVar.f41875z = C6015l.m26378a(thM52694e);
            eVar.f41864A = null;
            eVar.f41865B = 0;
            eVar.f41868E = 3;
        }
        return Unit.f28062a;
        return objM24843e;
    }

    /* JADX INFO: renamed from: f */
    public final void m44523f(@NotNull String token, @Nullable String oldToken, boolean authorizeForPush, @NotNull Function1<? super RegisterDeviceResponse, Unit> onSuccess, @NotNull Function0<Unit> onFailure) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        C0997k.m5804d(this.serviceScope, null, null, new h(token, oldToken, authorizeForPush, onSuccess, onFailure, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0131 A[Catch: all -> 0x018c, TryCatch #8 {all -> 0x018c, blocks: (B:60:0x0127, B:62:0x0131, B:68:0x0193), top: B:99:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0184  */
    /* JADX WARN: Code duplicated, block: B:65:0x0186  */
    /* JADX WARN: Code duplicated, block: B:68:0x0193 A[Catch: all -> 0x018c, TRY_LEAVE, TryCatch #8 {all -> 0x018c, blocks: (B:60:0x0127, B:62:0x0131, B:68:0x0193), top: B:99:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:98:0x022f A[ExcSplitCross -> B:79:0x022f, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x022d, code lost:
    
        if (p019av.C0987i.m5707g(r5, r7, r2) == r3) goto L79;
     */
    @Nullable
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m44524g(@NotNull String str, @Nullable String str2, boolean z10, @NotNull Function1<? super RegisterDeviceResponse, Unit> function1, @NotNull Function0<Unit> function0, @NotNull InterfaceC11137d<AbstractC8403i0> interfaceC11137d, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        i iVar;
        Function1<? super RegisterDeviceResponse, Unit> function2;
        Function0<Unit> function3;
        InterfaceC11137d<AbstractC8403i0> interfaceC11137d2;
        String str3;
        String str4;
        Object objM52691b;
        Function1<? super RegisterDeviceResponse, Unit> function4;
        boolean z11;
        InterfaceC11137d<AbstractC8403i0> interfaceC11137d3;
        Function0<Unit> function5;
        Function1<? super RegisterDeviceResponse, Unit> function6;
        String str5;
        String str6;
        C11157x c11157x;
        AbstractC1003l0 abstractC1003l0;
        k kVar;
        AbstractC1003l0 abstractC1003l1;
        j jVar;
        Object objM52691b2;
        Throwable thM52694e;
        if (interfaceC4681b instanceof i) {
            iVar = (i) interfaceC4681b;
            int i10 = iVar.f41893F;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f41893F = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(interfaceC4681b);
            }
        } else {
            iVar = new i(interfaceC4681b);
        }
        Object objM43868c = iVar.f41891D;
        Object objM24843e = C5447c.m24843e();
        int i11 = iVar.f41893F;
        if (i11 != 0) {
            if (i11 == 1) {
                boolean z12 = iVar.f41889B;
                interfaceC11137d2 = (InterfaceC11137d) iVar.f41898x;
                function3 = (Function0) iVar.f41897w;
                Function1<? super RegisterDeviceResponse, Unit> function7 = (Function1) iVar.f41896v;
                str4 = (String) iVar.f41895u;
                str3 = (String) iVar.f41894t;
                try {
                    C13947o.m52701b(objM43868c);
                    z10 = z12;
                    function2 = function7;
                    try {
                        objM52691b = C13946n.m52691b((C11157x) objM43868c);
                    } catch (Throwable th2) {
                        th = th2;
                        C13946n.Companion companion = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z10 = z12;
                    function2 = function7;
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                    boolean z13 = z10;
                    function4 = function2;
                    z11 = z13;
                    if (!C13946n.m52697h(objM52691b)) {
                        objM52691b2 = C13946n.m52691b(objM52691b);
                        thM52694e = C13946n.m52694e(objM52691b2);
                        if (thM52694e != null) {
                            C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                            AbstractC1003l0 abstractC1003l2 = this.mainDispatcher;
                            l lVar = new l(function3, null);
                            iVar.f41894t = C6015l.m26378a(str3);
                            iVar.f41895u = C6015l.m26378a(str4);
                            iVar.f41896v = C6015l.m26378a(function4);
                            iVar.f41897w = C6015l.m26378a(function3);
                            iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                            iVar.f41899y = objM52691b2;
                            iVar.f41900z = C6015l.m26378a(thM52694e);
                            iVar.f41888A = null;
                            iVar.f41889B = z11;
                            iVar.f41890C = 0;
                            iVar.f41893F = 4;
                        }
                        return Unit.f28062a;
                    }
                    try {
                        c11157x = (C11157x) objM52691b;
                        if (c11157x.m43924b() == 200) {
                            String strM38989a = C9729y.m38989a(c11157x);
                            C9721q.m38949i("rbx.push", strM38989a);
                            RegisterDeviceResponse registerDeviceResponseM45405a = RegisterDeviceResponse.INSTANCE.m45405a(new JSONObject(strM38989a));
                            abstractC1003l1 = this.mainDispatcher;
                            jVar = new j(function4, registerDeviceResponseM45405a, null);
                            iVar.f41894t = C6015l.m26378a(str3);
                            iVar.f41895u = C6015l.m26378a(str4);
                            iVar.f41896v = C6015l.m26378a(function4);
                            iVar.f41897w = function3;
                            iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                            iVar.f41899y = C6015l.m26378a(c11157x);
                            iVar.f41900z = C6015l.m26378a(strM38989a);
                            iVar.f41888A = C6015l.m26378a(registerDeviceResponseM45405a);
                            iVar.f41889B = z11;
                            iVar.f41890C = 0;
                            iVar.f41893F = 2;
                            if (C0987i.m5707g(abstractC1003l1, jVar, iVar) == objM24843e) {
                            }
                            interfaceC11137d3 = interfaceC11137d2;
                            function5 = function3;
                            function6 = function4;
                            str5 = str4;
                            str6 = str3;
                            objM52691b2 = C13946n.m52691b(Unit.f28062a);
                        } else {
                            abstractC1003l0 = this.mainDispatcher;
                            kVar = new k(function3, null);
                            iVar.f41894t = C6015l.m26378a(str3);
                            iVar.f41895u = C6015l.m26378a(str4);
                            iVar.f41896v = C6015l.m26378a(function4);
                            iVar.f41897w = function3;
                            iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                            iVar.f41899y = C6015l.m26378a(c11157x);
                            iVar.f41889B = z11;
                            iVar.f41890C = 0;
                            iVar.f41893F = 3;
                            if (C0987i.m5707g(abstractC1003l0, kVar, iVar) == objM24843e) {
                                interfaceC11137d3 = interfaceC11137d2;
                                function5 = function3;
                                function6 = function4;
                                str5 = str4;
                                str6 = str3;
                                objM52691b2 = C13946n.m52691b(Unit.f28062a);
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        interfaceC11137d3 = interfaceC11137d2;
                        function5 = function3;
                        function6 = function4;
                        str5 = str4;
                        str6 = str3;
                        C13946n.Companion companion3 = C13946n.INSTANCE;
                        objM52691b2 = C13946n.m52691b(C13947o.m52700a(th));
                    }
                    str4 = str5;
                    str3 = str6;
                    function3 = function5;
                    function4 = function6;
                    interfaceC11137d2 = interfaceC11137d3;
                    thM52694e = C13946n.m52694e(objM52691b2);
                    if (thM52694e != null) {
                        C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                        AbstractC1003l0 abstractC1003l3 = this.mainDispatcher;
                        l lVar2 = new l(function3, null);
                        iVar.f41894t = C6015l.m26378a(str3);
                        iVar.f41895u = C6015l.m26378a(str4);
                        iVar.f41896v = C6015l.m26378a(function4);
                        iVar.f41897w = C6015l.m26378a(function3);
                        iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                        iVar.f41899y = objM52691b2;
                        iVar.f41900z = C6015l.m26378a(thM52694e);
                        iVar.f41888A = null;
                        iVar.f41889B = z11;
                        iVar.f41890C = 0;
                        iVar.f41893F = 4;
                    }
                    return Unit.f28062a;
                    return objM24843e;
                }
                boolean z14 = z10;
                function4 = function2;
                z11 = z14;
                if (!C13946n.m52697h(objM52691b)) {
                    c11157x = (C11157x) objM52691b;
                    if (c11157x.m43924b() == 200) {
                        String strM38989a2 = C9729y.m38989a(c11157x);
                        C9721q.m38949i("rbx.push", strM38989a2);
                        RegisterDeviceResponse registerDeviceResponseM45405a2 = RegisterDeviceResponse.INSTANCE.m45405a(new JSONObject(strM38989a2));
                        abstractC1003l1 = this.mainDispatcher;
                        jVar = new j(function4, registerDeviceResponseM45405a2, null);
                        iVar.f41894t = C6015l.m26378a(str3);
                        iVar.f41895u = C6015l.m26378a(str4);
                        iVar.f41896v = C6015l.m26378a(function4);
                        iVar.f41897w = function3;
                        iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                        iVar.f41899y = C6015l.m26378a(c11157x);
                        iVar.f41900z = C6015l.m26378a(strM38989a2);
                        iVar.f41888A = C6015l.m26378a(registerDeviceResponseM45405a2);
                        iVar.f41889B = z11;
                        iVar.f41890C = 0;
                        iVar.f41893F = 2;
                        if (C0987i.m5707g(abstractC1003l1, jVar, iVar) == objM24843e) {
                        }
                        interfaceC11137d3 = interfaceC11137d2;
                        function5 = function3;
                        function6 = function4;
                        str5 = str4;
                        str6 = str3;
                        objM52691b2 = C13946n.m52691b(Unit.f28062a);
                    } else {
                        abstractC1003l0 = this.mainDispatcher;
                        kVar = new k(function3, null);
                        iVar.f41894t = C6015l.m26378a(str3);
                        iVar.f41895u = C6015l.m26378a(str4);
                        iVar.f41896v = C6015l.m26378a(function4);
                        iVar.f41897w = function3;
                        iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                        iVar.f41899y = C6015l.m26378a(c11157x);
                        iVar.f41889B = z11;
                        iVar.f41890C = 0;
                        iVar.f41893F = 3;
                        if (C0987i.m5707g(abstractC1003l0, kVar, iVar) == objM24843e) {
                            interfaceC11137d3 = interfaceC11137d2;
                            function5 = function3;
                            function6 = function4;
                            str5 = str4;
                            str6 = str3;
                            objM52691b2 = C13946n.m52691b(Unit.f28062a);
                        }
                    }
                    str4 = str5;
                    str3 = str6;
                    function3 = function5;
                    function4 = function6;
                    interfaceC11137d2 = interfaceC11137d3;
                    thM52694e = C13946n.m52694e(objM52691b2);
                    if (thM52694e != null) {
                        C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                        AbstractC1003l0 abstractC1003l4 = this.mainDispatcher;
                        l lVar3 = new l(function3, null);
                        iVar.f41894t = C6015l.m26378a(str3);
                        iVar.f41895u = C6015l.m26378a(str4);
                        iVar.f41896v = C6015l.m26378a(function4);
                        iVar.f41897w = C6015l.m26378a(function3);
                        iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                        iVar.f41899y = objM52691b2;
                        iVar.f41900z = C6015l.m26378a(thM52694e);
                        iVar.f41888A = null;
                        iVar.f41889B = z11;
                        iVar.f41890C = 0;
                        iVar.f41893F = 4;
                    }
                } else {
                    objM52691b2 = C13946n.m52691b(objM52691b);
                    thM52694e = C13946n.m52694e(objM52691b2);
                    if (thM52694e != null) {
                        C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                        AbstractC1003l0 abstractC1003l5 = this.mainDispatcher;
                        l lVar4 = new l(function3, null);
                        iVar.f41894t = C6015l.m26378a(str3);
                        iVar.f41895u = C6015l.m26378a(str4);
                        iVar.f41896v = C6015l.m26378a(function4);
                        iVar.f41897w = C6015l.m26378a(function3);
                        iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                        iVar.f41899y = objM52691b2;
                        iVar.f41900z = C6015l.m26378a(thM52694e);
                        iVar.f41888A = null;
                        iVar.f41889B = z11;
                        iVar.f41890C = 0;
                        iVar.f41893F = 4;
                    }
                }
                return objM24843e;
            }
            if (i11 == 2) {
                z11 = iVar.f41889B;
            } else if (i11 == 3) {
                z11 = iVar.f41889B;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objM43868c);
            }
            interfaceC11137d3 = (InterfaceC11137d) iVar.f41898x;
            function5 = (Function0) iVar.f41897w;
            function6 = (Function1) iVar.f41896v;
            str5 = (String) iVar.f41895u;
            str6 = (String) iVar.f41894t;
            try {
                C13947o.m52701b(objM43868c);
                objM52691b2 = C13946n.m52691b(Unit.f28062a);
            } catch (Throwable th5) {
                th = th5;
                C13946n.Companion companion4 = C13946n.INSTANCE;
                objM52691b2 = C13946n.m52691b(C13947o.m52700a(th));
            }
            str4 = str5;
            str3 = str6;
            function3 = function5;
            function4 = function6;
            interfaceC11137d2 = interfaceC11137d3;
            thM52694e = C13946n.m52694e(objM52691b2);
            if (thM52694e != null) {
                C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                AbstractC1003l0 abstractC1003l6 = this.mainDispatcher;
                l lVar5 = new l(function3, null);
                iVar.f41894t = C6015l.m26378a(str3);
                iVar.f41895u = C6015l.m26378a(str4);
                iVar.f41896v = C6015l.m26378a(function4);
                iVar.f41897w = C6015l.m26378a(function3);
                iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                iVar.f41899y = objM52691b2;
                iVar.f41900z = C6015l.m26378a(thM52694e);
                iVar.f41888A = null;
                iVar.f41889B = z11;
                iVar.f41890C = 0;
                iVar.f41893F = 4;
            }
            return Unit.f28062a;
        }
        C13947o.m52701b(objM43868c);
        try {
            C13946n.Companion companion5 = C13946n.INSTANCE;
            iVar.f41894t = C6015l.m26378a(str);
            iVar.f41895u = C6015l.m26378a(str2);
            function2 = function1;
            try {
                iVar.f41896v = function2;
                function3 = function0;
                try {
                    iVar.f41897w = function3;
                    iVar.f41898x = C6015l.m26378a(interfaceC11137d);
                    iVar.f41899y = C6015l.m26378a(interfaceC11137d);
                    z10 = z10;
                    try {
                        iVar.f41889B = z10;
                        iVar.f41890C = 0;
                        iVar.f41893F = 1;
                        interfaceC11137d2 = interfaceC11137d;
                        try {
                            objM43868c = C11149p.m43868c(interfaceC11137d2, iVar);
                            if (objM43868c != objM24843e) {
                                str3 = str;
                                str4 = str2;
                                objM52691b = C13946n.m52691b((C11157x) objM43868c);
                                boolean z15 = z10;
                                function4 = function2;
                                z11 = z15;
                                if (!C13946n.m52697h(objM52691b)) {
                                    objM52691b2 = C13946n.m52691b(objM52691b);
                                    thM52694e = C13946n.m52694e(objM52691b2);
                                    if (thM52694e != null) {
                                        C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                                        AbstractC1003l0 abstractC1003l7 = this.mainDispatcher;
                                        l lVar6 = new l(function3, null);
                                        iVar.f41894t = C6015l.m26378a(str3);
                                        iVar.f41895u = C6015l.m26378a(str4);
                                        iVar.f41896v = C6015l.m26378a(function4);
                                        iVar.f41897w = C6015l.m26378a(function3);
                                        iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                                        iVar.f41899y = objM52691b2;
                                        iVar.f41900z = C6015l.m26378a(thM52694e);
                                        iVar.f41888A = null;
                                        iVar.f41889B = z11;
                                        iVar.f41890C = 0;
                                        iVar.f41893F = 4;
                                    }
                                    return Unit.f28062a;
                                }
                                c11157x = (C11157x) objM52691b;
                                if (c11157x.m43924b() == 200) {
                                    String strM38989a3 = C9729y.m38989a(c11157x);
                                    C9721q.m38949i("rbx.push", strM38989a3);
                                    RegisterDeviceResponse registerDeviceResponseM45405a3 = RegisterDeviceResponse.INSTANCE.m45405a(new JSONObject(strM38989a3));
                                    abstractC1003l1 = this.mainDispatcher;
                                    jVar = new j(function4, registerDeviceResponseM45405a3, null);
                                    iVar.f41894t = C6015l.m26378a(str3);
                                    iVar.f41895u = C6015l.m26378a(str4);
                                    iVar.f41896v = C6015l.m26378a(function4);
                                    iVar.f41897w = function3;
                                    iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                                    iVar.f41899y = C6015l.m26378a(c11157x);
                                    iVar.f41900z = C6015l.m26378a(strM38989a3);
                                    iVar.f41888A = C6015l.m26378a(registerDeviceResponseM45405a3);
                                    iVar.f41889B = z11;
                                    iVar.f41890C = 0;
                                    iVar.f41893F = 2;
                                    if (C0987i.m5707g(abstractC1003l1, jVar, iVar) == objM24843e) {
                                    }
                                    interfaceC11137d3 = interfaceC11137d2;
                                    function5 = function3;
                                    function6 = function4;
                                    str5 = str4;
                                    str6 = str3;
                                    objM52691b2 = C13946n.m52691b(Unit.f28062a);
                                } else {
                                    abstractC1003l0 = this.mainDispatcher;
                                    kVar = new k(function3, null);
                                    iVar.f41894t = C6015l.m26378a(str3);
                                    iVar.f41895u = C6015l.m26378a(str4);
                                    iVar.f41896v = C6015l.m26378a(function4);
                                    iVar.f41897w = function3;
                                    iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                                    iVar.f41899y = C6015l.m26378a(c11157x);
                                    iVar.f41889B = z11;
                                    iVar.f41890C = 0;
                                    iVar.f41893F = 3;
                                    if (C0987i.m5707g(abstractC1003l0, kVar, iVar) == objM24843e) {
                                        interfaceC11137d3 = interfaceC11137d2;
                                        function5 = function3;
                                        function6 = function4;
                                        str5 = str4;
                                        str6 = str3;
                                        objM52691b2 = C13946n.m52691b(Unit.f28062a);
                                    }
                                }
                                str4 = str5;
                                str3 = str6;
                                function3 = function5;
                                function4 = function6;
                                interfaceC11137d2 = interfaceC11137d3;
                                thM52694e = C13946n.m52694e(objM52691b2);
                                if (thM52694e != null) {
                                    C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                                    AbstractC1003l0 abstractC1003l8 = this.mainDispatcher;
                                    l lVar7 = new l(function3, null);
                                    iVar.f41894t = C6015l.m26378a(str3);
                                    iVar.f41895u = C6015l.m26378a(str4);
                                    iVar.f41896v = C6015l.m26378a(function4);
                                    iVar.f41897w = C6015l.m26378a(function3);
                                    iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                                    iVar.f41899y = objM52691b2;
                                    iVar.f41900z = C6015l.m26378a(thM52694e);
                                    iVar.f41888A = null;
                                    iVar.f41889B = z11;
                                    iVar.f41890C = 0;
                                    iVar.f41893F = 4;
                                }
                                return Unit.f28062a;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            str3 = str;
                            str4 = str2;
                            C13946n.Companion companion6 = C13946n.INSTANCE;
                            objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                            boolean z16 = z10;
                            function4 = function2;
                            z11 = z16;
                            if (!C13946n.m52697h(objM52691b)) {
                                objM52691b2 = C13946n.m52691b(objM52691b);
                                thM52694e = C13946n.m52694e(objM52691b2);
                                if (thM52694e != null) {
                                    C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                                    AbstractC1003l0 abstractC1003l9 = this.mainDispatcher;
                                    l lVar8 = new l(function3, null);
                                    iVar.f41894t = C6015l.m26378a(str3);
                                    iVar.f41895u = C6015l.m26378a(str4);
                                    iVar.f41896v = C6015l.m26378a(function4);
                                    iVar.f41897w = C6015l.m26378a(function3);
                                    iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                                    iVar.f41899y = objM52691b2;
                                    iVar.f41900z = C6015l.m26378a(thM52694e);
                                    iVar.f41888A = null;
                                    iVar.f41889B = z11;
                                    iVar.f41890C = 0;
                                    iVar.f41893F = 4;
                                }
                                return Unit.f28062a;
                            }
                            c11157x = (C11157x) objM52691b;
                            if (c11157x.m43924b() == 200) {
                                String strM38989a4 = C9729y.m38989a(c11157x);
                                C9721q.m38949i("rbx.push", strM38989a4);
                                RegisterDeviceResponse registerDeviceResponseM45405a4 = RegisterDeviceResponse.INSTANCE.m45405a(new JSONObject(strM38989a4));
                                abstractC1003l1 = this.mainDispatcher;
                                jVar = new j(function4, registerDeviceResponseM45405a4, null);
                                iVar.f41894t = C6015l.m26378a(str3);
                                iVar.f41895u = C6015l.m26378a(str4);
                                iVar.f41896v = C6015l.m26378a(function4);
                                iVar.f41897w = function3;
                                iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                                iVar.f41899y = C6015l.m26378a(c11157x);
                                iVar.f41900z = C6015l.m26378a(strM38989a4);
                                iVar.f41888A = C6015l.m26378a(registerDeviceResponseM45405a4);
                                iVar.f41889B = z11;
                                iVar.f41890C = 0;
                                iVar.f41893F = 2;
                                if (C0987i.m5707g(abstractC1003l1, jVar, iVar) == objM24843e) {
                                }
                                interfaceC11137d3 = interfaceC11137d2;
                                function5 = function3;
                                function6 = function4;
                                str5 = str4;
                                str6 = str3;
                                objM52691b2 = C13946n.m52691b(Unit.f28062a);
                            } else {
                                abstractC1003l0 = this.mainDispatcher;
                                kVar = new k(function3, null);
                                iVar.f41894t = C6015l.m26378a(str3);
                                iVar.f41895u = C6015l.m26378a(str4);
                                iVar.f41896v = C6015l.m26378a(function4);
                                iVar.f41897w = function3;
                                iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                                iVar.f41899y = C6015l.m26378a(c11157x);
                                iVar.f41889B = z11;
                                iVar.f41890C = 0;
                                iVar.f41893F = 3;
                                if (C0987i.m5707g(abstractC1003l0, kVar, iVar) == objM24843e) {
                                    interfaceC11137d3 = interfaceC11137d2;
                                    function5 = function3;
                                    function6 = function4;
                                    str5 = str4;
                                    str6 = str3;
                                    objM52691b2 = C13946n.m52691b(Unit.f28062a);
                                }
                            }
                            str4 = str5;
                            str3 = str6;
                            function3 = function5;
                            function4 = function6;
                            interfaceC11137d2 = interfaceC11137d3;
                            thM52694e = C13946n.m52694e(objM52691b2);
                            if (thM52694e != null) {
                                C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                                AbstractC1003l0 abstractC1003l10 = this.mainDispatcher;
                                l lVar9 = new l(function3, null);
                                iVar.f41894t = C6015l.m26378a(str3);
                                iVar.f41895u = C6015l.m26378a(str4);
                                iVar.f41896v = C6015l.m26378a(function4);
                                iVar.f41897w = C6015l.m26378a(function3);
                                iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                                iVar.f41899y = objM52691b2;
                                iVar.f41900z = C6015l.m26378a(thM52694e);
                                iVar.f41888A = null;
                                iVar.f41889B = z11;
                                iVar.f41890C = 0;
                                iVar.f41893F = 4;
                            }
                            return Unit.f28062a;
                            return objM24843e;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        interfaceC11137d2 = interfaceC11137d;
                        str3 = str;
                        str4 = str2;
                        C13946n.Companion companion7 = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                        boolean z17 = z10;
                        function4 = function2;
                        z11 = z17;
                        if (!C13946n.m52697h(objM52691b)) {
                            objM52691b2 = C13946n.m52691b(objM52691b);
                            thM52694e = C13946n.m52694e(objM52691b2);
                            if (thM52694e != null) {
                                C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                                AbstractC1003l0 abstractC1003l11 = this.mainDispatcher;
                                l lVar10 = new l(function3, null);
                                iVar.f41894t = C6015l.m26378a(str3);
                                iVar.f41895u = C6015l.m26378a(str4);
                                iVar.f41896v = C6015l.m26378a(function4);
                                iVar.f41897w = C6015l.m26378a(function3);
                                iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                                iVar.f41899y = objM52691b2;
                                iVar.f41900z = C6015l.m26378a(thM52694e);
                                iVar.f41888A = null;
                                iVar.f41889B = z11;
                                iVar.f41890C = 0;
                                iVar.f41893F = 4;
                            }
                            return Unit.f28062a;
                        }
                        c11157x = (C11157x) objM52691b;
                        if (c11157x.m43924b() == 200) {
                            String strM38989a5 = C9729y.m38989a(c11157x);
                            C9721q.m38949i("rbx.push", strM38989a5);
                            RegisterDeviceResponse registerDeviceResponseM45405a5 = RegisterDeviceResponse.INSTANCE.m45405a(new JSONObject(strM38989a5));
                            abstractC1003l1 = this.mainDispatcher;
                            jVar = new j(function4, registerDeviceResponseM45405a5, null);
                            iVar.f41894t = C6015l.m26378a(str3);
                            iVar.f41895u = C6015l.m26378a(str4);
                            iVar.f41896v = C6015l.m26378a(function4);
                            iVar.f41897w = function3;
                            iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                            iVar.f41899y = C6015l.m26378a(c11157x);
                            iVar.f41900z = C6015l.m26378a(strM38989a5);
                            iVar.f41888A = C6015l.m26378a(registerDeviceResponseM45405a5);
                            iVar.f41889B = z11;
                            iVar.f41890C = 0;
                            iVar.f41893F = 2;
                            if (C0987i.m5707g(abstractC1003l1, jVar, iVar) == objM24843e) {
                            }
                            interfaceC11137d3 = interfaceC11137d2;
                            function5 = function3;
                            function6 = function4;
                            str5 = str4;
                            str6 = str3;
                            objM52691b2 = C13946n.m52691b(Unit.f28062a);
                        } else {
                            abstractC1003l0 = this.mainDispatcher;
                            kVar = new k(function3, null);
                            iVar.f41894t = C6015l.m26378a(str3);
                            iVar.f41895u = C6015l.m26378a(str4);
                            iVar.f41896v = C6015l.m26378a(function4);
                            iVar.f41897w = function3;
                            iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                            iVar.f41899y = C6015l.m26378a(c11157x);
                            iVar.f41889B = z11;
                            iVar.f41890C = 0;
                            iVar.f41893F = 3;
                            if (C0987i.m5707g(abstractC1003l0, kVar, iVar) == objM24843e) {
                                interfaceC11137d3 = interfaceC11137d2;
                                function5 = function3;
                                function6 = function4;
                                str5 = str4;
                                str6 = str3;
                                objM52691b2 = C13946n.m52691b(Unit.f28062a);
                            }
                        }
                        str4 = str5;
                        str3 = str6;
                        function3 = function5;
                        function4 = function6;
                        interfaceC11137d2 = interfaceC11137d3;
                        thM52694e = C13946n.m52694e(objM52691b2);
                        if (thM52694e != null) {
                            C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                            AbstractC1003l0 abstractC1003l12 = this.mainDispatcher;
                            l lVar11 = new l(function3, null);
                            iVar.f41894t = C6015l.m26378a(str3);
                            iVar.f41895u = C6015l.m26378a(str4);
                            iVar.f41896v = C6015l.m26378a(function4);
                            iVar.f41897w = C6015l.m26378a(function3);
                            iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                            iVar.f41899y = objM52691b2;
                            iVar.f41900z = C6015l.m26378a(thM52694e);
                            iVar.f41888A = null;
                            iVar.f41889B = z11;
                            iVar.f41890C = 0;
                            iVar.f41893F = 4;
                        }
                        return Unit.f28062a;
                        return objM24843e;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    z10 = z10;
                }
            } catch (Throwable th9) {
                th = th9;
                function3 = function0;
                interfaceC11137d2 = interfaceC11137d;
                str3 = str;
                str4 = str2;
                C13946n.Companion companion8 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                boolean z18 = z10;
                function4 = function2;
                z11 = z18;
                if (!C13946n.m52697h(objM52691b)) {
                    objM52691b2 = C13946n.m52691b(objM52691b);
                    thM52694e = C13946n.m52694e(objM52691b2);
                    if (thM52694e != null) {
                        C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                        AbstractC1003l0 abstractC1003l13 = this.mainDispatcher;
                        l lVar12 = new l(function3, null);
                        iVar.f41894t = C6015l.m26378a(str3);
                        iVar.f41895u = C6015l.m26378a(str4);
                        iVar.f41896v = C6015l.m26378a(function4);
                        iVar.f41897w = C6015l.m26378a(function3);
                        iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                        iVar.f41899y = objM52691b2;
                        iVar.f41900z = C6015l.m26378a(thM52694e);
                        iVar.f41888A = null;
                        iVar.f41889B = z11;
                        iVar.f41890C = 0;
                        iVar.f41893F = 4;
                    }
                    return Unit.f28062a;
                }
                c11157x = (C11157x) objM52691b;
                if (c11157x.m43924b() == 200) {
                    String strM38989a6 = C9729y.m38989a(c11157x);
                    C9721q.m38949i("rbx.push", strM38989a6);
                    RegisterDeviceResponse registerDeviceResponseM45405a6 = RegisterDeviceResponse.INSTANCE.m45405a(new JSONObject(strM38989a6));
                    abstractC1003l1 = this.mainDispatcher;
                    jVar = new j(function4, registerDeviceResponseM45405a6, null);
                    iVar.f41894t = C6015l.m26378a(str3);
                    iVar.f41895u = C6015l.m26378a(str4);
                    iVar.f41896v = C6015l.m26378a(function4);
                    iVar.f41897w = function3;
                    iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                    iVar.f41899y = C6015l.m26378a(c11157x);
                    iVar.f41900z = C6015l.m26378a(strM38989a6);
                    iVar.f41888A = C6015l.m26378a(registerDeviceResponseM45405a6);
                    iVar.f41889B = z11;
                    iVar.f41890C = 0;
                    iVar.f41893F = 2;
                    if (C0987i.m5707g(abstractC1003l1, jVar, iVar) == objM24843e) {
                    }
                    interfaceC11137d3 = interfaceC11137d2;
                    function5 = function3;
                    function6 = function4;
                    str5 = str4;
                    str6 = str3;
                    objM52691b2 = C13946n.m52691b(Unit.f28062a);
                } else {
                    abstractC1003l0 = this.mainDispatcher;
                    kVar = new k(function3, null);
                    iVar.f41894t = C6015l.m26378a(str3);
                    iVar.f41895u = C6015l.m26378a(str4);
                    iVar.f41896v = C6015l.m26378a(function4);
                    iVar.f41897w = function3;
                    iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                    iVar.f41899y = C6015l.m26378a(c11157x);
                    iVar.f41889B = z11;
                    iVar.f41890C = 0;
                    iVar.f41893F = 3;
                    if (C0987i.m5707g(abstractC1003l0, kVar, iVar) == objM24843e) {
                        interfaceC11137d3 = interfaceC11137d2;
                        function5 = function3;
                        function6 = function4;
                        str5 = str4;
                        str6 = str3;
                        objM52691b2 = C13946n.m52691b(Unit.f28062a);
                    }
                }
                str4 = str5;
                str3 = str6;
                function3 = function5;
                function4 = function6;
                interfaceC11137d2 = interfaceC11137d3;
                thM52694e = C13946n.m52694e(objM52691b2);
                if (thM52694e != null) {
                    C9721q.m38946f("rbx.push", "Error trying to register notification token", thM52694e);
                    AbstractC1003l0 abstractC1003l14 = this.mainDispatcher;
                    l lVar13 = new l(function3, null);
                    iVar.f41894t = C6015l.m26378a(str3);
                    iVar.f41895u = C6015l.m26378a(str4);
                    iVar.f41896v = C6015l.m26378a(function4);
                    iVar.f41897w = C6015l.m26378a(function3);
                    iVar.f41898x = C6015l.m26378a(interfaceC11137d2);
                    iVar.f41899y = objM52691b2;
                    iVar.f41900z = C6015l.m26378a(thM52694e);
                    iVar.f41888A = null;
                    iVar.f41889B = z11;
                    iVar.f41890C = 0;
                    iVar.f41893F = 4;
                }
                return Unit.f28062a;
                return objM24843e;
            }
        } catch (Throwable th10) {
            th = th10;
            function2 = function1;
        }
        return objM24843e;
    }

    public C11391a(@NotNull AbstractC1003l0 ioDispatcher, @NotNull AbstractC1003l0 mainDispatcher, @NotNull NotificationsInterface notificationPlatform, @NotNull C1326z implementations, @NotNull String deviceName) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(notificationPlatform, "notificationPlatform");
        Intrinsics.checkNotNullParameter(implementations, "implementations");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.mainDispatcher = mainDispatcher;
        this.notificationPlatform = notificationPlatform;
        this.implementations = implementations;
        this.deviceName = deviceName;
        this.serviceScope = C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(ioDispatcher));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C11391a(AbstractC1003l0 abstractC1003l0, AbstractC1003l0 abstractC1003l1, NotificationsInterface notificationsInterface, C1326z c1326z, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        abstractC1003l0 = (i10 & 1) != 0 ? C0979g1.m5662b() : abstractC1003l0;
        abstractC1003l1 = (i10 & 2) != 0 ? C0979g1.m5663c() : abstractC1003l1;
        if ((i10 & 4) != 0) {
            notificationsInterface = C1672g.m9085d().mo9080g();
            Intrinsics.checkNotNullExpressionValue(notificationsInterface, "notifications(...)");
        }
        if ((i10 & 8) != 0) {
            c1326z = C1326z.m6945h();
            Intrinsics.checkNotNullExpressionValue(c1326z, "getInstance(...)");
        }
        if ((i10 & 16) != 0) {
            str = DeviceUtils.getDeviceName(false);
            Intrinsics.checkNotNullExpressionValue(str, "getDeviceName(...)");
        }
        String str2 = str;
        this(abstractC1003l0, abstractC1003l1, notificationsInterface, c1326z, str2);
    }
}
