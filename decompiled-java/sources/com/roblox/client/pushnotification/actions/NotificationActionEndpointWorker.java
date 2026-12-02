package com.roblox.client.pushnotification.actions;

import android.content.Context;
import android.net.Uri;
import androidx.work.AbstractC0839c;
import androidx.work.C0838b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bh.C1250b1;
import cl.C1672g;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.time.Duration;
import lu.C7713c;
import mv.AbstractC8399g0;
import mv.C8389b0;
import mv.C8397f0;
import mv.C8401h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p340ok.C9721q;
import p583y5.AbstractC13121p0;
import p583y5.C13096d;
import p583y5.C13140z;
import p583y5.EnumC13090a;
import p583y5.EnumC13108j;
import p583y5.EnumC13136x;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import sj.C10996a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m29992d2 = {"Lcom/roblox/client/pushnotification/actions/NotificationActionEndpointWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "a", "Landroidx/work/WorkerParameters;", "b", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class NotificationActionEndpointWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WorkerParameters params;

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.actions.NotificationActionEndpointWorker$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, m29992d2 = {"Lcom/roblox/client/pushnotification/actions/NotificationActionEndpointWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "actionId", "notificationId", "actionUrl", "actionBody", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "HTTPS_PROTOCOL", "Ljava/lang/String;", "DATA_ACTION_URL", "DATA_ACTION_BODY", "WORK_NAME_PREFIX", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m15771a(@NotNull Context context, @NotNull String actionId, @NotNull String notificationId, @NotNull String actionUrl, @NotNull String actionBody) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(notificationId, "notificationId");
            Intrinsics.checkNotNullParameter(actionUrl, "actionUrl");
            Intrinsics.checkNotNullParameter(actionBody, "actionBody");
            Pair[] pairArr = {C13951s.m52708a("action-url", actionUrl), C13951s.m52708a("action-body", actionBody)};
            C0838b.a aVar = new C0838b.a();
            for (int i10 = 0; i10 < 2; i10++) {
                Pair pair = pairArr[i10];
                aVar.m5041b((String) pair.m30000c(), pair.m30001d());
            }
            C0838b c0838bM5040a = aVar.m5040a();
            AbstractC13121p0 abstractC13121p0M50143a = AbstractC13121p0.INSTANCE.m50143a(context);
            String str = "notification-action-" + actionId + "-" + notificationId;
            EnumC13108j enumC13108j = EnumC13108j.KEEP;
            C13140z.a aVarM50158k = new C13140z.a(NotificationActionEndpointWorker.class).m50162o(c0838bM5040a).m50158k(new C13096d(EnumC13136x.CONNECTED, false, false, false, 14, null));
            EnumC13090a enumC13090a = EnumC13090a.EXPONENTIAL;
            Duration durationOfSeconds = Duration.ofSeconds(5L);
            Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(...)");
            abstractC13121p0M50143a.m50142g(str, enumC13108j, aVarM50158k.m50157j(enumC13090a, durationOfSeconds).m50151b());
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.actions.NotificationActionEndpointWorker$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.actions.NotificationActionEndpointWorker", m26366f = "NotificationActionEndpointWorker.kt", m26367l = {39}, m26368m = "doWork", m26369v = 1)
    public static final class C3001b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f11994t;

        /* JADX INFO: renamed from: v */
        public int f11996v;

        public C3001b(InterfaceC4681b<? super C3001b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11994t = obj;
            this.f11996v |= Integer.MIN_VALUE;
            return NotificationActionEndpointWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.pushnotification.actions.NotificationActionEndpointWorker$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Landroidx/work/c$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.pushnotification.actions.NotificationActionEndpointWorker$doWork$2", m26366f = "NotificationActionEndpointWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3002c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11997t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f11998u;

        public C3002c(InterfaceC4681b<? super C3002c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            C3002c c3002c = NotificationActionEndpointWorker.this.new C3002c(interfaceC4681b);
            c3002c.f11998u = obj;
            return c3002c;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
            return ((C3002c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            AbstractC0839c.a aVarM5057a;
            C5447c.m24843e();
            if (this.f11997t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            NotificationActionEndpointWorker notificationActionEndpointWorker = NotificationActionEndpointWorker.this;
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                C0838b c0838bM4976d = notificationActionEndpointWorker.params.m4976d();
                String strM5036g = c0838bM4976d.m5036g("action-url");
                if (strM5036g == null) {
                    return AbstractC0839c.a.m5057a();
                }
                String strM5036g2 = c0838bM4976d.m5036g("action-body");
                if (strM5036g2 == null) {
                    strM5036g2 = BuildConfig.FLAVOR;
                }
                Uri uri = Uri.parse(strM5036g);
                String strM6747O = C1250b1.m6747O();
                Intrinsics.checkNotNull(strM6747O);
                if (!C10996a.m43312a(uri, strM6747O)) {
                    C9721q.m38944d("NotificationActionEndpointWorker: URL rejected by domain check. host=" + uri.getHost() + " appDomain=" + strM6747O);
                    return AbstractC0839c.a.m5057a();
                }
                C9721q.m38941a("NotificationActionEndpointWorker: calling " + strM5036g);
                C8401h0 c8401h0Mo34365j = C1672g.m9083b().mo34289a(new C8397f0.a().m34402t(strM5036g).m34398p(AbstractC8399g0.INSTANCE.m34415c(strM5036g2, C8389b0.INSTANCE.m34189a("application/json"))).m34384b()).mo34365j();
                try {
                    C9721q.m38941a("NotificationActionEndpointWorker: response " + c8401h0Mo34365j.getCode() + " for " + strM5036g);
                    int code = c8401h0Mo34365j.getCode();
                    if (200 > code || code >= 300) {
                        aVarM5057a = (500 > code || code >= 600) ? AbstractC0839c.a.m5057a() : AbstractC0839c.a.m5059c();
                    } else {
                        aVarM5057a = AbstractC0839c.a.m5060d();
                    }
                    C7713c.m31849a(c8401h0Mo34365j, null);
                    objM52691b = C13946n.m52691b(aVarM5057a);
                    return C13946n.m52694e(objM52691b) == null ? (AbstractC0839c.a) objM52691b : AbstractC0839c.a.m5059c();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(c8401h0Mo34365j, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th4));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationActionEndpointWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
        C3001b c3001b;
        if (interfaceC4681b instanceof C3001b) {
            c3001b = (C3001b) interfaceC4681b;
            int i10 = c3001b.f11996v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3001b.f11996v = i10 - Integer.MIN_VALUE;
            } else {
                c3001b = new C3001b(interfaceC4681b);
            }
        } else {
            c3001b = new C3001b(interfaceC4681b);
        }
        Object objM5707g = c3001b.f11994t;
        Object objM24843e = C5447c.m24843e();
        int i11 = c3001b.f11996v;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            C3002c c3002c = new C3002c(null);
            c3001b.f11996v = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0M5662b, c3002c, c3001b);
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
