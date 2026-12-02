package com.roblox.client.appsflyer;

import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p583y5.AbstractC13121p0;
import p583y5.C13140z;
import p583y5.EnumC13108j;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m29992d2 = {"Lcom/roblox/client/appsflyer/ConsentBackstopWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "a", "RobloxApp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class ConsentBackstopWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.roblox.client.appsflyer.ConsentBackstopWorker$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lcom/roblox/client/appsflyer/ConsentBackstopWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "delayMs", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;J)V", "a", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "WORK_NAME", "Ljava/lang/String;", "RobloxApp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m15216a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).mo50137b("delayedAppsFlyerConsentBackstop");
        }

        /* JADX INFO: renamed from: b */
        public final void m15217b(@NotNull Context context, long delayMs) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).m50142g("delayedAppsFlyerConsentBackstop", EnumC13108j.KEEP, new C13140z.a(ConsentBackstopWorker.class).m50161n(delayMs, TimeUnit.MILLISECONDS).m50151b());
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.appsflyer.ConsentBackstopWorker$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.appsflyer.ConsentBackstopWorker", m26366f = "ConsentBackstopWorker.kt", m26367l = {19}, m26368m = "doWork", m26369v = 1)
    public static final class C2939b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f11556t;

        /* JADX INFO: renamed from: v */
        public int f11558v;

        public C2939b(InterfaceC4681b<? super C2939b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11556t = obj;
            this.f11558v |= Integer.MIN_VALUE;
            return ConsentBackstopWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.appsflyer.ConsentBackstopWorker$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.appsflyer.ConsentBackstopWorker$doWork$2", m26366f = "ConsentBackstopWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C2940c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11559t;

        public C2940c(InterfaceC4681b<? super C2940c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C2940c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C2940c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f11559t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C2941a.m15227P().m15266L();
            return Unit.f28062a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsentBackstopWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
        C2939b c2939b;
        if (interfaceC4681b instanceof C2939b) {
            c2939b = (C2939b) interfaceC4681b;
            int i10 = c2939b.f11558v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2939b.f11558v = i10 - Integer.MIN_VALUE;
            } else {
                c2939b = new C2939b(interfaceC4681b);
            }
        } else {
            c2939b = new C2939b(interfaceC4681b);
        }
        Object obj = c2939b.f11556t;
        Object objM24843e = C5447c.m24843e();
        int i11 = c2939b.f11558v;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            C2940c c2940c = new C2940c(null);
            c2939b.f11558v = 1;
            if (C0987i.m5707g(abstractC1003l0M5662b, c2940c, c2939b) == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
        }
        AbstractC0839c.a aVarM5060d = AbstractC0839c.a.m5060d();
        Intrinsics.checkNotNullExpressionValue(aVarM5060d, "success(...)");
        return aVarM5060d;
    }
}
