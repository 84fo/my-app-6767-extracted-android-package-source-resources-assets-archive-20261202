package com.roblox.universalapp.appratingprompt;

import android.util.Log;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.roblox.universalapp.appratingprompt.AppRatingPromptHandler;
import com.roblox.universalapp.logging.LoggingProtocol;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.lang.ref.WeakReference;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1061z0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p204j.ActivityC6690b;
import p340ok.C9701a0;
import p590yd.AbstractC13186b;
import p590yd.C13185a;
import p590yd.C13188d;
import p590yd.InterfaceC13187c;
import p634zt.C13947o;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;
import zm.C13874b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J-\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u001b\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m29992d2 = {"Lcom/roblox/universalapp/appratingprompt/AppRatingPromptHandler;", "Landroidx/lifecycle/f;", "<init>", "()V", BuildConfig.FLAVOR, "showAppRatingPrompt", "Lj/b;", "activity", BuildConfig.FLAVOR, "failureMessage", "k", "(Lj/b;Ljava/lang/String;)V", BuildConfig.FLAVOR, "isAppRatingPromptAvailable", "()Z", "Landroidx/lifecycle/s;", "owner", "onCreate", "(Landroidx/lifecycle/s;)V", "onDestroy", "d", "(Lj/b;Leu/b;)Ljava/lang/Object;", "j", BuildConfig.FLAVOR, "errorCode", "Ljava/lang/Exception;", "Lkotlin/Exception;", "except", "h", "(Ljava/lang/Integer;Ljava/lang/Exception;)V", "Ljava/lang/ref/WeakReference;", "b", "Ljava/lang/ref/WeakReference;", "activityRef", "Lkotlin/time/a;", "c", "J", "delay", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class AppRatingPromptHandler implements InterfaceC0690f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final AppRatingPromptHandler f12854a = new AppRatingPromptHandler();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile WeakReference<ActivityC6690b> activityRef;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final long delay;

    /* JADX INFO: renamed from: com.roblox.universalapp.appratingprompt.AppRatingPromptHandler$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.appratingprompt.AppRatingPromptHandler", m26366f = "AppRatingPromptHandler.kt", m26367l = {93}, m26368m = "displayRatingPrompt", m26369v = 1)
    public static final class C3169a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f12857t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f12858u;

        /* JADX INFO: renamed from: w */
        public int f12860w;

        public C3169a(InterfaceC4681b<? super C3169a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12858u = obj;
            this.f12860w |= Integer.MIN_VALUE;
            return AppRatingPromptHandler.this.m16500d(null, this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.universalapp.appratingprompt.AppRatingPromptHandler$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.appratingprompt.AppRatingPromptHandler$showAppRatingPrompt$1$1", m26366f = "AppRatingPromptHandler.kt", m26367l = {56}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3170b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12861t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ ActivityC6690b f12862u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3170b(ActivityC6690b activityC6690b, InterfaceC4681b<? super C3170b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12862u = activityC6690b;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3170b(this.f12862u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3170b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12861t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                Log.i("AppRatingPrompt", "Lifecycle-aware coroutine started, listening for rating prompt requests");
                AppRatingPromptHandler appRatingPromptHandler = AppRatingPromptHandler.f12854a;
                ActivityC6690b activityC6690b = this.f12862u;
                this.f12861t = 1;
                if (appRatingPromptHandler.m16500d(activityC6690b, this) == objM24843e) {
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

    /* JADX INFO: renamed from: com.roblox.universalapp.appratingprompt.AppRatingPromptHandler$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.universalapp.appratingprompt.AppRatingPromptHandler$triggerRatingExperience$1", m26366f = "AppRatingPromptHandler.kt", m26367l = {65}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3171c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12863t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ ActivityC6690b f12864u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3171c(ActivityC6690b activityC6690b, InterfaceC4681b<? super C3171c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12864u = activityC6690b;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3171c(this.f12864u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3171c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12863t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                AppRatingPromptHandler appRatingPromptHandler = AppRatingPromptHandler.f12854a;
                ActivityC6690b activityC6690b = this.f12864u;
                this.f12863t = 1;
                if (appRatingPromptHandler.m16500d(activityC6690b, this) == objM24843e) {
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

    static {
        C7321a.Companion companion = C7321a.INSTANCE;
        delay = C7322b.m30699p(1, EnumC13960b.SECONDS);
    }

    /* JADX INFO: renamed from: e */
    public static final void m16496e(InterfaceC13187c interfaceC13187c, ActivityC6690b activityC6690b, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            Task<Void> taskMo50389b = interfaceC13187c.mo50389b(activityC6690b, (AbstractC13186b) task.getResult());
            Intrinsics.checkNotNullExpressionValue(taskMo50389b, "launchReviewFlow(...)");
            taskMo50389b.mo12258b(activityC6690b, new OnCompleteListener() { // from class: km.b
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    AppRatingPromptHandler.m16497f(task2);
                }
            });
        } else {
            Exception exception = task.getException();
            C13185a c13185a = exception instanceof C13185a ? (C13185a) exception : null;
            m16498i(f12854a, c13185a != null ? Integer.valueOf(c13185a.m50386c()) : null, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m16497f(Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f12854a.m16502j();
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m16498i(AppRatingPromptHandler appRatingPromptHandler, Integer num, Exception exc, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            exc = null;
        }
        appRatingPromptHandler.m16501h(num, exc);
    }

    @Keep
    public static final boolean isAppRatingPromptAvailable() {
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static final void m16499k(@NotNull ActivityC6690b activity, @NotNull String failureMessage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(failureMessage, "failureMessage");
        if (C1336h.m7066a().mo7284e4()) {
            C0997k.m5804d(C0718t.m3722a(activity), C0979g1.m5663c(), null, new C3171c(activity, null), 2, null);
        } else {
            if (C9701a0.m38895c(activity)) {
                return;
            }
            Toast.makeText(activity, failureMessage, 0).show();
        }
    }

    @Keep
    public static final void showAppRatingPrompt() {
        ActivityC6690b activityC6690b;
        Log.i("AppRatingPrompt", "requestRatingPrompt called");
        WeakReference<ActivityC6690b> weakReference = activityRef;
        if (weakReference == null || (activityC6690b = weakReference.get()) == null) {
            return;
        }
        C0997k.m5804d(C0718t.m3722a(activityC6690b), C0979g1.m5663c(), null, new C3170b(activityC6690b, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m16500d(final ActivityC6690b activityC6690b, InterfaceC4681b<? super Unit> interfaceC4681b) {
        C3169a c3169a;
        if (interfaceC4681b instanceof C3169a) {
            c3169a = (C3169a) interfaceC4681b;
            int i10 = c3169a.f12860w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3169a.f12860w = i10 - Integer.MIN_VALUE;
            } else {
                c3169a = new C3169a(interfaceC4681b);
            }
        } else {
            c3169a = new C3169a(interfaceC4681b);
        }
        Object obj = c3169a.f12858u;
        Object objM24843e = C5447c.m24843e();
        int i11 = c3169a.f12860w;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                Log.i("AppRatingPrompt", "displayRatingPrompt");
                long j10 = delay;
                c3169a.f12857t = activityC6690b;
                c3169a.f12860w = 1;
                if (C1061z0.m5965c(j10, c3169a) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                activityC6690b = (ActivityC6690b) c3169a.f12857t;
                C13947o.m52701b(obj);
            }
            final InterfaceC13187c interfaceC13187cM50390a = C13188d.m50390a(activityC6690b);
            Intrinsics.checkNotNullExpressionValue(interfaceC13187cM50390a, "create(...)");
            Task<AbstractC13186b> taskMo50388a = interfaceC13187cM50390a.mo50388a();
            Intrinsics.checkNotNullExpressionValue(taskMo50388a, "requestReviewFlow(...)");
            Intrinsics.checkNotNull(taskMo50388a.mo12258b(activityC6690b, new OnCompleteListener() { // from class: km.a
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    AppRatingPromptHandler.m16496e(interfaceC13187cM50390a, activityC6690b, task);
                }
            }));
        } catch (Exception e10) {
            m16498i(this, null, e10, 1, null);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public final void m16501h(Integer errorCode, Exception except) {
        List listM30200c = C7218o.m30200c();
        if (except != null) {
            listM30200c.add(new Pair("errorInfo", except.toString()));
            Log.e("AppRatingPrompt", "Error in displayRatingPrompt", except);
        } else if (errorCode != null) {
            listM30200c.add(new Pair("errorInfo", String.valueOf(errorCode.intValue())));
            Log.e("AppRatingPrompt", "Error in displayRatingPrompt, errorCode: " + errorCode);
        } else {
            Log.e("AppRatingPrompt", "Error in displayRatingPrompt: unknown error");
        }
        LoggingProtocol.m16517j(C13874b.m52476a("AppRatingPromptError", C7218o.m30198a(listM30200c), C1336h.m7066a().mo7370q5()));
    }

    /* JADX INFO: renamed from: j */
    public final void m16502j() {
        Log.i("AppRatingPrompt", "onPromptFlowComplete");
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Log.i("AppRatingPrompt", "onCreate");
        activityRef = new WeakReference<>(owner instanceof ActivityC6690b ? (ActivityC6690b) owner : null);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        WeakReference<ActivityC6690b> weakReference = activityRef;
        if (weakReference != null) {
            weakReference.clear();
        }
        activityRef = null;
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onPause(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onPause(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onResume(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onResume(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStart(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStart(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStop(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStop(interfaceC0716s);
    }
}
