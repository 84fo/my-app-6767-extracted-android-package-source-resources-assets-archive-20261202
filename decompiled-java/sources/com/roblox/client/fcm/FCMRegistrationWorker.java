package com.roblox.client.fcm;

import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.C0838b;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import bn.C1364r;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import dj.C3856b;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import lv.C7726b;
import mw.C8426c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p294mi.C8068c;
import p340ok.C9721q;
import p422rj.C10758r;
import p480uj.PushNotificationTokenRetrieved;
import p567xm.C12880a;
import p583y5.AbstractC13121p0;
import p583y5.C13140z;
import p583y5.EnumC13108j;
import p593yh.C13269h;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m29992d2 = {"Lcom/roblox/client/fcm/FCMRegistrationWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class FCMRegistrationWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.roblox.client.fcm.FCMRegistrationWorker$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m29992d2 = {"Lcom/roblox/client/fcm/FCMRegistrationWorker$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "authorizePushForUser", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Z)V", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "AUTHORIZE_PUSH_NOTIFICATIONS_FOR_USER", "PUSH_NOTIFICATION_WORK_NAME", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m15460c(Companion companion, Context context, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            companion.m15462b(context, z10);
        }

        /* JADX INFO: renamed from: a */
        public final void m15461a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            m15460c(this, context, false, 2, null);
        }

        /* JADX INFO: renamed from: b */
        public final void m15462b(@NotNull Context context, boolean authorizePushForUser) {
            Intrinsics.checkNotNullParameter(context, "context");
            Pair[] pairArr = {C13951s.m52708a("AuthorizePushNotificationsForUser", Boolean.valueOf(authorizePushForUser))};
            C0838b.a aVar = new C0838b.a();
            Pair pair = pairArr[0];
            aVar.m5041b((String) pair.m30000c(), pair.m30001d());
            C13140z c13140zM50151b = new C13140z.a(FCMRegistrationWorker.class).m50162o(aVar.m5040a()).m50151b();
            AbstractC13121p0.Companion companion = AbstractC13121p0.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            companion.m50143a(applicationContext).m50142g("PushNotificationWork", EnumC13108j.REPLACE, c13140zM50151b);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.fcm.FCMRegistrationWorker$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.fcm.FCMRegistrationWorker", m26366f = "FCMRegistrationWorker.kt", m26367l = {68}, m26368m = "doWork", m26369v = 1)
    public static final class C2958b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f11680t;

        /* JADX INFO: renamed from: u */
        public Object f11681u;

        /* JADX INFO: renamed from: v */
        public int f11682v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f11683w;

        /* JADX INFO: renamed from: y */
        public int f11685y;

        public C2958b(InterfaceC4681b<? super C2958b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11683w = obj;
            this.f11685y |= Integer.MIN_VALUE;
            return FCMRegistrationWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.fcm.FCMRegistrationWorker$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "<anonymous>", "(Lav/p0;)Ljava/lang/String;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.fcm.FCMRegistrationWorker$doWork$2$1", m26366f = "FCMRegistrationWorker.kt", m26367l = {69}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C2959c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super String>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11686t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ FirebaseMessaging f11687u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2959c(FirebaseMessaging firebaseMessaging, InterfaceC4681b<? super C2959c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f11687u = firebaseMessaging;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C2959c(this.f11687u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super String> interfaceC4681b) {
            return ((C2959c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f11686t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            Task<String> taskM14789q = this.f11687u.m14789q();
            Intrinsics.checkNotNullExpressionValue(taskM14789q, "getToken(...)");
            this.f11686t = 1;
            Object objM31892a = C7726b.m31892a(taskM14789q, this);
            return objM31892a == objM24843e ? objM24843e : objM31892a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FCMRegistrationWorker(@NotNull Context appContext, @NotNull WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
        C2958b c2958b;
        Context context;
        Throwable th2;
        Object objM52691b;
        AbstractC0839c.a aVarM5057a;
        if (interfaceC4681b instanceof C2958b) {
            c2958b = (C2958b) interfaceC4681b;
            int i10 = c2958b.f11685y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2958b.f11685y = i10 - Integer.MIN_VALUE;
            } else {
                c2958b = new C2958b(interfaceC4681b);
            }
        } else {
            c2958b = new C2958b(interfaceC4681b);
        }
        Object obj = c2958b.f11683w;
        Object objM24843e = C5447c.m24843e();
        int i11 = c2958b.f11685y;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C3856b.m19640f().m19649k(applicationContext);
            C12880a.m49322c(applicationContext);
            C8068c.m32873e(applicationContext);
            FirebaseMessaging firebaseMessagingM14778n = FirebaseMessaging.m14778n();
            try {
                C13946n.Companion companion = C13946n.INSTANCE;
                AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
                C2959c c2959c = new C2959c(firebaseMessagingM14778n, null);
                c2958b.f11680t = applicationContext;
                c2958b.f11681u = C6015l.m26378a(firebaseMessagingM14778n);
                c2958b.f11682v = 0;
                c2958b.f11685y = 1;
                Object objM5707g = C0987i.m5707g(abstractC1003l0M5662b, c2959c, c2958b);
                if (objM5707g == objM24843e) {
                    return objM24843e;
                }
                context = applicationContext;
                obj = objM5707g;
            } catch (Throwable th3) {
                context = applicationContext;
                th2 = th3;
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = (Context) c2958b.f11680t;
            try {
                C13947o.m52701b(obj);
            } catch (Throwable th4) {
                th2 = th4;
                C13946n.Companion companion3 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
        }
        objM52691b = C13946n.m52691b((String) obj);
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e == null) {
            String str = (String) objM52691b;
            C9721q.m38948h("rbx.push", "RegistrationIntentService.onHandleIntent() Token: " + str);
            boolean zM5032c = getInputData().m5032c("AuthorizePushNotificationsForUser", false);
            C1364r.m7547g("fcm");
            C10758r c10758rM42311k = C10758r.m42311k();
            Intrinsics.checkNotNull(str);
            c10758rM42311k.m42336y(context, new PushNotificationTokenRetrieved(str, zM5032c));
            aVarM5057a = AbstractC0839c.a.m5060d();
        } else {
            C9721q.m38946f("rbx.push", "Unable to retrieve push notification token", thM52694e);
            String message = thM52694e.getMessage();
            if (message == null) {
                message = BuildConfig.FLAVOR;
            }
            C1364r.m7546f("fcm", message);
            C8426c.m34652d().m34659j(new C13269h("PushNotificationRegistrationFailed"));
            aVarM5057a = AbstractC0839c.a.m5057a();
        }
        Intrinsics.checkNotNullExpressionValue(aVarM5057a, "fold(...)");
        return aVarM5057a;
    }
}
