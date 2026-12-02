package p165h6;

import android.content.Context;
import android.os.Build;
import androidx.work.AbstractC0839c;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0987i;
import p019av.C1046v1;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p150g6.C5670j0;
import p190i6.InterfaceC6426b;
import p579y1.C13020e;
import p583y5.AbstractC13134w;
import p583y5.C13110k;
import p583y5.InterfaceC13112l;
import p613z5.C13716s1;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: h6.c0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a8\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Landroid/content/Context;", "context", "Lg6/j0;", "spec", "Landroidx/work/c;", "worker", "Ly5/l;", "foregroundUpdater", "Li6/b;", "taskExecutor", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Lg6/j0;Landroidx/work/c;Ly5/l;Li6/b;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "a", "Ljava/lang/String;", "TAG", "work-runtime_release"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C6109c0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final String f23434a;

    /* JADX INFO: renamed from: h6.c0$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lav/p0;)Ljava/lang/Void;"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2", m26366f = "WorkForeground.kt", m26367l = {42, RequestError.RESPONSE_CODE_FAILURE}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Void>, Object> {

        /* JADX INFO: renamed from: t */
        public int f23435t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC0839c f23436u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C5670j0 f23437v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC13112l f23438w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Context f23439x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC0839c abstractC0839c, C5670j0 c5670j0, InterfaceC13112l interfaceC13112l, Context context, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f23436u = abstractC0839c;
            this.f23437v = c5670j0;
            this.f23438w = interfaceC13112l;
            this.f23439x = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f23436u, this.f23437v, this.f23438w, this.f23439x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Void> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f23435t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceFutureC10017x<C13110k> foregroundInfoAsync = this.f23436u.getForegroundInfoAsync();
                Intrinsics.checkNotNullExpressionValue(foregroundInfoAsync, "getForegroundInfoAsync(...)");
                AbstractC0839c abstractC0839c = this.f23436u;
                this.f23435t = 1;
                obj = C13716s1.m52233d(foregroundInfoAsync, abstractC0839c, this);
                if (obj != objM24843e) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            C13110k c13110k = (C13110k) obj;
            if (c13110k == null) {
                throw new IllegalStateException("Worker was marked important (" + this.f23437v.workerClassName + ") but did not provide ForegroundInfo");
            }
            String str = C6109c0.f23434a;
            C5670j0 c5670j0 = this.f23437v;
            AbstractC13134w.m50183e().mo50186a(str, "Updating notification for " + c5670j0.workerClassName);
            InterfaceFutureC10017x<Void> interfaceFutureC10017xMo26642a = this.f23438w.mo26642a(this.f23439x, this.f23436u.getId(), c13110k);
            Intrinsics.checkNotNullExpressionValue(interfaceFutureC10017xMo26642a, "setForegroundAsync(...)");
            this.f23435t = 2;
            Object objM49688b = C13020e.m49688b(interfaceFutureC10017xMo26642a, this);
            return objM49688b == objM24843e ? objM24843e : objM49688b;
        }
    }

    static {
        String strM50185i = AbstractC13134w.m50185i("WorkForegroundRunnable");
        Intrinsics.checkNotNullExpressionValue(strM50185i, "tagWithPrefix(...)");
        f23434a = strM50185i;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Object m26640b(@NotNull Context context, @NotNull C5670j0 c5670j0, @NotNull AbstractC0839c abstractC0839c, @NotNull InterfaceC13112l interfaceC13112l, @NotNull InterfaceC6426b interfaceC6426b, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        if (!c5670j0.expedited || Build.VERSION.SDK_INT >= 31) {
            return Unit.f28062a;
        }
        Executor executorMo27541a = interfaceC6426b.mo27541a();
        Intrinsics.checkNotNullExpressionValue(executorMo27541a, "getMainThreadExecutor(...)");
        Object objM5707g = C0987i.m5707g(C1046v1.m5951b(executorMo27541a), new a(abstractC0839c, c5670j0, interfaceC13112l, context, null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }
}
