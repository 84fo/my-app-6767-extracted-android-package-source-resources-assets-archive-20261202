package p104eh;

import android.content.Context;
import bh.C1250b1;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.RobloxApplication;
import com.roblox.client.datastructures.NameValuePair;
import com.roblox.client.p050db.RobloxDatabase;
import dj.C3861g;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.AbstractC1038t1;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C1025q0;
import p019av.C1046v1;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p294mi.C8068c;
import p294mi.C8075j;
import p340ok.C9704c;
import p478uh.InterfaceC11689a;
import p634zt.C13941i;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import th.C11381c;

/* JADX INFO: renamed from: eh.o */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010 \u001a\u0004\u0018\u00010\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020*8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010+R\u0014\u0010.\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010-¨\u0006/"}, m29992d2 = {"Leh/o;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "evt", "ctx", BuildConfig.FLAVOR, "Lcom/roblox/client/datastructures/NameValuePair;", "params", BuildConfig.FLAVOR, "waitForFullBatch", BuildConfig.FLAVOR, "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "j", "(Z)V", "Lav/l0;", "b", "Lav/l0;", "eventUploadDispatcher", "Lav/p0;", "Lav/p0;", "eventUploadScope", "Leh/q$c;", "d", "Leh/q$c;", "eventUploader", "Luh/a;", "e", "Lzt/h;", "()Luh/a;", "analyticEventDao", "Leh/q;", "f", "h", "()Leh/q;", "productionEventUploadWorker", "Leh/l;", "g", "Leh/l;", "testEventUploadWorker", "Leh/q$b;", "()Leh/q$b;", "eventUploaderConfig", "()Leh/l;", "eventUploadWorker", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4258o {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4258o f17475a = new C4258o();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC1003l0 eventUploadDispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC1021p0 eventUploadScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C4262q.c eventUploader;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h analyticEventDao;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h productionEventUploadWorker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public static volatile InterfaceC4252l testEventUploadWorker;

    /* JADX INFO: renamed from: eh.o$a */
    @Metadata(m29991d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"eh/o$a", "Leh/q$c;", BuildConfig.FLAVOR, "url", "body", "contentType", "Lmi/j;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "counterName", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "value", "b", "(Ljava/lang/String;J)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements C4262q.c {

        /* JADX INFO: renamed from: eh.o$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "com.roblox.client.analytics.EventUploadJob$eventUploader$1", m26366f = "EventUploadJob.kt", m26367l = {55}, m26368m = "upload", m26369v = 1)
        public static final class C14057a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public Object f17482t;

            /* JADX INFO: renamed from: u */
            public Object f17483u;

            /* JADX INFO: renamed from: v */
            public Object f17484v;

            /* JADX INFO: renamed from: w */
            public /* synthetic */ Object f17485w;

            /* JADX INFO: renamed from: y */
            public int f17487y;

            public C14057a(InterfaceC4681b<? super C14057a> interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f17485w = obj;
                this.f17487y |= Integer.MIN_VALUE;
                return a.this.mo20930c(null, null, null, this);
            }
        }

        /* JADX INFO: renamed from: eh.o$a$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lmi/j;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lav/p0;)Lmi/j;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.analytics.EventUploadJob$eventUploader$1$upload$2", m26366f = "EventUploadJob.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C8075j>, Object> {

            /* JADX INFO: renamed from: t */
            public int f17488t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ String f17489u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String f17490v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ String f17491w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, String str2, String str3, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f17489u = str;
                this.f17490v = str2;
                this.f17491w = str3;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f17489u, this.f17490v, this.f17491w, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C8075j> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f17488t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return C8068c.m32880l(this.f17489u, this.f17490v, null, this.f17491w, -1, -1);
            }
        }

        @Override // p104eh.C4262q.c
        /* JADX INFO: renamed from: a */
        public void mo20928a(String counterName) {
            Intrinsics.checkNotNullParameter(counterName, "counterName");
            C3861g.m19667b().m19717q(counterName);
        }

        @Override // p104eh.C4262q.c
        /* JADX INFO: renamed from: b */
        public void mo20929b(String counterName, long value) {
            Intrinsics.checkNotNullParameter(counterName, "counterName");
            C3861g.m19667b().m19718r(counterName, value);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p104eh.C4262q.c
        /* JADX INFO: renamed from: c */
        public Object mo20930c(String str, String str2, String str3, InterfaceC4681b<? super C8075j> interfaceC4681b) {
            C14057a c14057a;
            if (interfaceC4681b instanceof C14057a) {
                c14057a = (C14057a) interfaceC4681b;
                int i10 = c14057a.f17487y;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c14057a.f17487y = i10 - Integer.MIN_VALUE;
                } else {
                    c14057a = new C14057a(interfaceC4681b);
                }
            } else {
                c14057a = new C14057a(interfaceC4681b);
            }
            Object objM5707g = c14057a.f17485w;
            Object objM24843e = C5447c.m24843e();
            int i11 = c14057a.f17487y;
            if (i11 == 0) {
                C13947o.m52701b(objM5707g);
                AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
                b bVar = new b(str, str2, str3, null);
                c14057a.f17482t = C6015l.m26378a(str);
                c14057a.f17483u = C6015l.m26378a(str2);
                c14057a.f17484v = C6015l.m26378a(str3);
                c14057a.f17487y = 1;
                objM5707g = C0987i.m5707g(abstractC1003l0M5662b, bVar, c14057a);
                if (objM5707g == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(objM5707g);
            }
            Intrinsics.checkNotNullExpressionValue(objM5707g, "withContext(...)");
            return objM5707g;
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        AbstractC1038t1 abstractC1038t1M5952c = C1046v1.m5952c(executorServiceNewSingleThreadExecutor);
        eventUploadDispatcher = abstractC1038t1M5952c;
        eventUploadScope = C1025q0.m5911a(abstractC1038t1M5952c);
        eventUploader = new a();
        analyticEventDao = C13941i.m52686a(new Function0() { // from class: eh.m
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4258o.m20921d();
            }
        });
        productionEventUploadWorker = C13941i.m52686a(new Function0() { // from class: eh.n
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4258o.m20922i();
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static final void m20920c(@NotNull String evt, @NotNull String ctx, @NotNull List<? extends NameValuePair> params, boolean waitForFullBatch) {
        Intrinsics.checkNotNullParameter(evt, "evt");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(params, "params");
        f17475a.m20925f().mo20916a(evt, ctx, params, waitForFullBatch);
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC11689a m20921d() {
        C11381c c11381c = C11381c.f41815a;
        Context contextM15178f = RobloxApplication.m15178f();
        Intrinsics.checkNotNullExpressionValue(contextM15178f, "getAppContext(...)");
        RobloxDatabase robloxDatabaseM44497b = c11381c.m44497b(contextM15178f);
        if (robloxDatabaseM44497b != null) {
            return robloxDatabaseM44497b.mo15452X();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final C4262q m20922i() {
        InterfaceC1021p0 interfaceC1021p0 = eventUploadScope;
        C4258o c4258o = f17475a;
        return new C4262q(interfaceC1021p0, c4258o.m20924e(), eventUploader, c4258o.m20926g());
    }

    /* JADX INFO: renamed from: j */
    public static final void m20923j(boolean waitForFullBatch) {
        f17475a.m20925f().mo20917b(waitForFullBatch);
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC11689a m20924e() {
        return (InterfaceC11689a) analyticEventDao.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC4252l m20925f() {
        InterfaceC4252l interfaceC4252l = testEventUploadWorker;
        return interfaceC4252l == null ? m20927h() : interfaceC4252l;
    }

    /* JADX INFO: renamed from: g */
    public final C4262q.Config m20926g() {
        int iMo7399v = C1336h.m7066a().mo7399v();
        String strM6726D0 = C1250b1.m6726D0();
        Intrinsics.checkNotNullExpressionValue(strM6726D0, "rbxAnalyticsBatchUrl(...)");
        String strM6755S = C1250b1.m6755S();
        Intrinsics.checkNotNullExpressionValue(strM6755S, "getJsonContentType(...)");
        String mDeviceId = C1250b1.f5125t;
        Intrinsics.checkNotNullExpressionValue(mDeviceId, "mDeviceId");
        return new C4262q.Config(strM6726D0, iMo7399v, strM6755S, mDeviceId, C9704c.m38900d(), false, C1336h.m7066a().mo7234Y(), C1336h.m7066a().mo7149L4(), C1336h.m7066a().mo7119H2());
    }

    /* JADX INFO: renamed from: h */
    public final C4262q m20927h() {
        return (C4262q) productionEventUploadWorker.getValue();
    }
}
