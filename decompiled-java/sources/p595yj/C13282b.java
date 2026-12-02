package p595yj;

import android.content.Context;
import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.roblox.client.pushnotification.p051v2.richpushnotifications.PushNotificationImageConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0981g3;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1049w0;
import p069d7.C3583a;
import p140fu.C5447c;
import p265l6.C7447d0;
import p265l6.C7471v;
import p265l6.InterfaceC7468s;
import p340ok.C9721q;
import p423rk.C10767a;
import p423rk.C10768b;
import p423rk.C10769c;
import p584y6.C13150i;
import p584y6.ErrorResult;
import p584y6.ImageRequest;
import p584y6.InterfaceC13152k;
import p584y6.SuccessResult;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;

/* JADX INFO: renamed from: yj.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013*\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001a¨\u0006\u001c"}, m29992d2 = {"Lyj/b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/roblox/client/pushnotification/v2/richpushnotifications/PushNotificationImageConfig;", "largeIconConfig", "bigPictureConfig", BuildConfig.FLAVOR, "timeoutMs", "Lkotlin/Function1;", "Lyj/a;", BuildConfig.FLAVOR, "onComplete", "c", "(Landroid/content/Context;Lcom/roblox/client/pushnotification/v2/richpushnotifications/PushNotificationImageConfig;Lcom/roblox/client/pushnotification/v2/richpushnotifications/PushNotificationImageConfig;JLkotlin/jvm/functions/Function1;)V", "Lkotlin/time/a;", "timeout", "Lzt/n;", "Landroid/graphics/Bitmap;", "b", "(Lcom/roblox/client/pushnotification/v2/richpushnotifications/PushNotificationImageConfig;Landroid/content/Context;JLeu/b;)Ljava/lang/Object;", "J", "DEFAULT_TIMEOUT", "Lav/p0;", "Lav/p0;", "scope", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13282b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13282b f48598a = new C13282b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final long DEFAULT_TIMEOUT;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: yj.b$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f48601a;

        static {
            int[] iArr = new int[EnumC13283c.values().length];
            try {
                iArr[EnumC13283c.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13283c.SQUARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13283c.RECTANGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f48601a = iArr;
        }
    }

    /* JADX INFO: renamed from: yj.b$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.v2.richpushnotifications.PushNotificationImageFetcher", m26366f = "PushNotificationImageFetcher.kt", m26367l = {MlKitException.NOT_ENOUGH_SPACE}, m26368m = "load-E0qYoyE", m26369v = 1)
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f48602A;

        /* JADX INFO: renamed from: C */
        public int f48604C;

        /* JADX INFO: renamed from: t */
        public Object f48605t;

        /* JADX INFO: renamed from: u */
        public Object f48606u;

        /* JADX INFO: renamed from: v */
        public Object f48607v;

        /* JADX INFO: renamed from: w */
        public Object f48608w;

        /* JADX INFO: renamed from: x */
        public long f48609x;

        /* JADX INFO: renamed from: y */
        public int f48610y;

        /* JADX INFO: renamed from: z */
        public int f48611z;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48602A = obj;
            this.f48604C |= Integer.MIN_VALUE;
            Object objM50753b = C13282b.this.m50753b(null, null, 0L, this);
            return objM50753b == C5447c.m24843e() ? objM50753b : C13946n.m52690a(objM50753b);
        }
    }

    /* JADX INFO: renamed from: yj.b$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ly6/k;", "<anonymous>", "(Lav/p0;)Ly6/k;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.v2.richpushnotifications.PushNotificationImageFetcher$load$3$1$1", m26366f = "PushNotificationImageFetcher.kt", m26367l = {MlKitException.NOT_ENOUGH_SPACE}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super InterfaceC13152k>, Object> {

        /* JADX INFO: renamed from: t */
        public int f48612t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC7468s f48613u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ ImageRequest.a f48614v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC7468s interfaceC7468s, ImageRequest.a aVar, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f48613u = interfaceC7468s;
            this.f48614v = aVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f48613u, this.f48614v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super InterfaceC13152k> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f48612t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC7468s interfaceC7468s = this.f48613u;
            ImageRequest imageRequestM50266b = this.f48614v.m50266b();
            this.f48612t = 1;
            Object objMo31122a = interfaceC7468s.mo31122a(imageRequestM50266b, this);
            return objMo31122a == objM24843e ? objM24843e : objMo31122a;
        }
    }

    /* JADX INFO: renamed from: yj.b$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.v2.richpushnotifications.PushNotificationImageFetcher$loadImagesForBigPictureNotification$1", m26366f = "PushNotificationImageFetcher.kt", m26367l = {61, 62}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ PushNotificationImageConfig f48615A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ Context f48616B;

        /* JADX INFO: renamed from: C */
        public final /* synthetic */ long f48617C;

        /* JADX INFO: renamed from: D */
        public final /* synthetic */ PushNotificationImageConfig f48618D;

        /* JADX INFO: renamed from: t */
        public Object f48619t;

        /* JADX INFO: renamed from: u */
        public Object f48620u;

        /* JADX INFO: renamed from: v */
        public Object f48621v;

        /* JADX INFO: renamed from: w */
        public Object f48622w;

        /* JADX INFO: renamed from: x */
        public int f48623x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f48624y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ Function1<C13281a, Unit> f48625z;

        /* JADX INFO: renamed from: yj.b$d$a */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.v2.richpushnotifications.PushNotificationImageFetcher$loadImagesForBigPictureNotification$1$bigPicture$1", m26366f = "PushNotificationImageFetcher.kt", m26367l = {58}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends Bitmap>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f48626t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ PushNotificationImageConfig f48627u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Context f48628v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ long f48629w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PushNotificationImageConfig pushNotificationImageConfig, Context context, long j10, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f48627u = pushNotificationImageConfig;
                this.f48628v = context;
                this.f48629w = j10;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f48627u, this.f48628v, this.f48629w, interfaceC4681b);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<Bitmap>> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM50753b;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f48626t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C13282b c13282b = C13282b.f48598a;
                    PushNotificationImageConfig pushNotificationImageConfig = this.f48627u;
                    Context context = this.f48628v;
                    C7321a.Companion companion = C7321a.INSTANCE;
                    long jM30700q = C7322b.m30700q(this.f48629w, EnumC13960b.MILLISECONDS);
                    this.f48626t = 1;
                    objM50753b = c13282b.m50753b(pushNotificationImageConfig, context, jM30700q, this);
                    if (objM50753b == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    objM50753b = ((C13946n) obj).getValue();
                }
                return C13946n.m52690a(objM50753b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends Bitmap>> interfaceC4681b) {
                return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<Bitmap>>) interfaceC4681b);
            }
        }

        /* JADX INFO: renamed from: yj.b$d$b */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.v2.richpushnotifications.PushNotificationImageFetcher$loadImagesForBigPictureNotification$1$largeIcon$1", m26366f = "PushNotificationImageFetcher.kt", m26367l = {57}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends Bitmap>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f48630t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ PushNotificationImageConfig f48631u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Context f48632v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ long f48633w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PushNotificationImageConfig pushNotificationImageConfig, Context context, long j10, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f48631u = pushNotificationImageConfig;
                this.f48632v = context;
                this.f48633w = j10;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f48631u, this.f48632v, this.f48633w, interfaceC4681b);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<Bitmap>> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM50753b;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f48630t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    C13282b c13282b = C13282b.f48598a;
                    PushNotificationImageConfig pushNotificationImageConfig = this.f48631u;
                    Context context = this.f48632v;
                    C7321a.Companion companion = C7321a.INSTANCE;
                    long jM30700q = C7322b.m30700q(this.f48633w, EnumC13960b.MILLISECONDS);
                    this.f48630t = 1;
                    objM50753b = c13282b.m50753b(pushNotificationImageConfig, context, jM30700q, this);
                    if (objM50753b == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    objM50753b = ((C13946n) obj).getValue();
                }
                return C13946n.m52690a(objM50753b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends Bitmap>> interfaceC4681b) {
                return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<Bitmap>>) interfaceC4681b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super C13281a, Unit> function1, PushNotificationImageConfig pushNotificationImageConfig, Context context, long j10, PushNotificationImageConfig pushNotificationImageConfig2, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f48625z = function1;
            this.f48615A = pushNotificationImageConfig;
            this.f48616B = context;
            this.f48617C = j10;
            this.f48618D = pushNotificationImageConfig2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            d dVar = new d(this.f48625z, this.f48615A, this.f48616B, this.f48617C, this.f48618D, interfaceC4681b);
            dVar.f48624y = obj;
            return dVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC1049w0 interfaceC1049w0M5802b;
            InterfaceC1049w0 interfaceC1049w0M5802b2;
            Function1<C13281a, Unit> function1;
            Object objMo5954y;
            Object objMo5954y2;
            Object obj2;
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f48624y;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f48623x;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                interfaceC1049w0M5802b = C0997k.m5802b(interfaceC1021p0, null, null, new b(this.f48615A, this.f48616B, this.f48617C, null), 3, null);
                interfaceC1049w0M5802b2 = C0997k.m5802b(interfaceC1021p0, null, null, new a(this.f48618D, this.f48616B, this.f48617C, null), 3, null);
                function1 = this.f48625z;
                this.f48624y = C6015l.m26378a(interfaceC1021p0);
                this.f48619t = C6015l.m26378a(interfaceC1049w0M5802b);
                this.f48620u = interfaceC1049w0M5802b2;
                this.f48621v = function1;
                this.f48623x = 1;
                objMo5954y = interfaceC1049w0M5802b.mo5954y(this);
                if (objMo5954y != objM24843e) {
                }
                return objM24843e;
            }
            if (i10 == 1) {
                function1 = (Function1) this.f48621v;
                interfaceC1049w0M5802b2 = (InterfaceC1049w0) this.f48620u;
                InterfaceC1049w0 interfaceC1049w0 = (InterfaceC1049w0) this.f48619t;
                C13947o.m52701b(obj);
                interfaceC1049w0M5802b = interfaceC1049w0;
                objMo5954y = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f48622w;
                Function1<C13281a, Unit> function2 = (Function1) this.f48621v;
                C13947o.m52701b(obj);
                function1 = function2;
                objMo5954y2 = obj;
            }
            function1.invoke(new C13281a(obj2, ((C13946n) objMo5954y2).getValue()));
            return Unit.f28062a;
            Object value = ((C13946n) objMo5954y).getValue();
            this.f48624y = C6015l.m26378a(interfaceC1021p0);
            this.f48619t = C6015l.m26378a(interfaceC1049w0M5802b);
            this.f48620u = C6015l.m26378a(interfaceC1049w0M5802b2);
            this.f48621v = function1;
            this.f48622w = value;
            this.f48623x = 2;
            objMo5954y2 = interfaceC1049w0M5802b2.mo5954y(this);
            if (objMo5954y2 != objM24843e) {
                obj2 = value;
                function1.invoke(new C13281a(obj2, ((C13946n) objMo5954y2).getValue()));
                return Unit.f28062a;
            }
            return objM24843e;
        }
    }

    static {
        C7321a.Companion companion = C7321a.INSTANCE;
        DEFAULT_TIMEOUT = C7322b.m30699p(5, EnumC13960b.SECONDS);
        scope = C1025q0.m5911a(C0979g1.m5662b().plus(C1063z2.m5969b(null, 1, null)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: b */
    public final Object m50753b(PushNotificationImageConfig pushNotificationImageConfig, Context context, long j10, InterfaceC4681b<? super C13946n<Bitmap>> interfaceC4681b) {
        b bVar;
        Object objM52691b;
        Object objM52691b2;
        Object objM52691b3;
        Object objM26361a;
        PushNotificationImageConfig pushNotificationImageConfig2 = pushNotificationImageConfig;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f48604C;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f48604C = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object objM5681d = bVar.f48602A;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f48604C;
        try {
            if (i11 == 0) {
                C13947o.m52701b(objM5681d);
                if (pushNotificationImageConfig2 == null) {
                    return C13946n.m52691b(null);
                }
                ImageRequest.a aVarM50267c = new ImageRequest.a(context).m50267c(pushNotificationImageConfig2.getUrl());
                List listM30200c = C7218o.m30200c();
                if (pushNotificationImageConfig2.getAddBackgroundColor()) {
                    listM30200c.add(new C10767a(context, 0, 2, null));
                }
                try {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    int i12 = a.f48601a[pushNotificationImageConfig2.getShape().ordinal()];
                    if (i12 == 1) {
                        objM26361a = C6005b.m26361a(listM30200c.add(new C3583a()));
                    } else if (i12 != 2) {
                        objM26361a = i12 != 3 ? Unit.f28062a : C6005b.m26361a(listM30200c.add(new C10768b(0.0f, 1, null)));
                    } else {
                        objM26361a = C6005b.m26361a(listM30200c.add(new C10769c()));
                    }
                    objM52691b3 = C13946n.m52691b(objM26361a);
                } catch (Throwable th2) {
                    C13946n.Companion companion2 = C13946n.INSTANCE;
                    objM52691b3 = C13946n.m52691b(C13947o.m52700a(th2));
                }
                Throwable thM52694e = C13946n.m52694e(objM52691b3);
                if (thM52694e != null) {
                    C9721q.m38946f("PushNotificationImageFetcher", "Error occurred while getting image shape.", thM52694e);
                }
                ImageRequest.a aVarM50323i = C13150i.m50323i(aVarM50267c, C7218o.m30198a(listM30200c));
                InterfaceC7468s interfaceC7468sM31035a = C7447d0.m31035a(context);
                c cVar = new c(interfaceC7468sM31035a, aVarM50323i, null);
                bVar.f48605t = pushNotificationImageConfig2;
                bVar.f48606u = C6015l.m26378a(context);
                bVar.f48607v = C6015l.m26378a(aVarM50323i);
                bVar.f48608w = C6015l.m26378a(interfaceC7468sM31035a);
                bVar.f48609x = j10;
                bVar.f48610y = 0;
                bVar.f48611z = 0;
                bVar.f48604C = 1;
                objM5681d = C0981g3.m5681d(j10, cVar, bVar);
                if (objM5681d == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pushNotificationImageConfig2 = (PushNotificationImageConfig) bVar.f48605t;
                C13947o.m52701b(objM5681d);
            }
            objM52691b = C13946n.m52691b((InterfaceC13152k) objM5681d);
        } catch (Throwable th3) {
            C13946n.Companion companion3 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th3));
        }
        if (C13946n.m52697h(objM52691b)) {
            try {
                InterfaceC13152k interfaceC13152k = (InterfaceC13152k) objM52691b;
                if (!(interfaceC13152k instanceof SuccessResult)) {
                    if (interfaceC13152k instanceof ErrorResult) {
                        throw ((ErrorResult) interfaceC13152k).getThrowable();
                    }
                    throw new C13944l();
                }
                objM52691b2 = C13946n.m52691b(C7471v.m31149g(((SuccessResult) interfaceC13152k).getImage(), 0, 0, 3, null));
            } catch (Throwable th4) {
                C13946n.Companion companion4 = C13946n.INSTANCE;
                objM52691b = C13947o.m52700a(th4);
                objM52691b2 = C13946n.m52691b(objM52691b);
            }
        } else {
            objM52691b2 = C13946n.m52691b(objM52691b);
        }
        Throwable thM52694e2 = C13946n.m52694e(objM52691b2);
        if (thM52694e2 != null) {
            C9721q.m38946f("PushNotificationImageFetcher", "Error loading image. " + pushNotificationImageConfig2, thM52694e2);
        }
        return objM52691b2;
    }

    /* JADX INFO: renamed from: c */
    public final void m50754c(@NotNull Context context, @Nullable PushNotificationImageConfig largeIconConfig, @Nullable PushNotificationImageConfig bigPictureConfig, long timeoutMs, @NotNull Function1<? super C13281a, Unit> onComplete) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        C0997k.m5804d(scope, null, null, new d(onComplete, largeIconConfig, context, timeoutMs, bigPictureConfig, null), 3, null);
    }
}
