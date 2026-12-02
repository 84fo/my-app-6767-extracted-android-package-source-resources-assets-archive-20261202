package p310nj;

import com.github.luben.zstd.BuildConfig;
import com.roblox.client.purchase.IAPPurchaseManager;
import com.roblox.engine.jni.autovalue.ProcessPaymentParams;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0950a2;
import p019av.C0971e3;
import p019av.C0979g1;
import p019av.C0981g3;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p340ok.C9721q;
import p340ok.C9724t;
import p524w7.C12462k;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nj.f0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m29992d2 = {"Lnj/f0;", BuildConfig.FLAVOR, "<init>", "()V", "Lw7/k;", "purchase", BuildConfig.FLAVOR, "orderId", "productId", BuildConfig.FLAVOR, "isInAppPurchase", "Lnj/f0$b;", "timeoutCallback", BuildConfig.FLAVOR, "a", "(Lw7/k;Ljava/lang/String;Ljava/lang/String;ZLnj/f0$b;)V", "b", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8739f0 {

    /* JADX INFO: renamed from: nj.f0$b */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, m29992d2 = {"Lnj/f0$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "orderId", "purchaseToken", BuildConfig.FLAVOR, "a", "(Ljava/lang/String;Ljava/lang/String;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo35876a(@NotNull String orderId, @NotNull String purchaseToken);
    }

    /* JADX INFO: renamed from: nj.f0$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.purchase.google.IAPPurchaseManagerV2$launchVerifyPurchaseReceipt$1", m26366f = "IAPPurchaseManagerV2.kt", m26367l = {65}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f33338t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ String f33339u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f33340v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ boolean f33341w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ b f33342x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C12462k f33343y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ ProcessPaymentParams f33344z;

        /* JADX INFO: renamed from: nj.f0$c$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.roblox.client.purchase.google.IAPPurchaseManagerV2$launchVerifyPurchaseReceipt$1$1", m26366f = "IAPPurchaseManagerV2.kt", m26367l = {66}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f33345t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ ProcessPaymentParams f33346u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ProcessPaymentParams processPaymentParams, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f33346u = processPaymentParams;
            }

            /* JADX INFO: renamed from: p */
            public static final Unit m35878p(ProcessPaymentParams processPaymentParams) {
                IAPPurchaseManager.nativeFinishPaymentsProtocolPurchaseV2(processPaymentParams);
                return Unit.f28062a;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f33346u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f33345t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    final ProcessPaymentParams processPaymentParams = this.f33346u;
                    Function0 function0 = new Function0() { // from class: nj.g0
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C8739f0.c.a.m35878p(processPaymentParams);
                        }
                    };
                    this.f33345t = 1;
                    if (C0950a2.m5581c(null, function0, this, 1, null) == objM24843e) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, boolean z10, b bVar, C12462k c12462k, ProcessPaymentParams processPaymentParams, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f33339u = str;
            this.f33340v = str2;
            this.f33341w = z10;
            this.f33342x = bVar;
            this.f33343y = c12462k;
            this.f33344z = processPaymentParams;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f33339u, this.f33340v, this.f33341w, this.f33342x, this.f33343y, this.f33344z, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f33338t;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    a aVar = new a(this.f33344z, null);
                    this.f33338t = 1;
                    if (C0981g3.m5680c(30000L, aVar, this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
            } catch (C0971e3 unused) {
                C9721q.m38951k("rbx.purchaseflow", "nativeFinishPaymentsProtocolPurchaseV2 timed out. orderId=" + this.f33339u + ", productId=" + this.f33340v + ", isInAppPurchase=" + this.f33341w);
                b bVar = this.f33342x;
                if (bVar != null) {
                    String str = this.f33339u;
                    String strM48022g = this.f33343y.m48022g();
                    Intrinsics.checkNotNullExpressionValue(strM48022g, "getPurchaseToken(...)");
                    bVar.mo35876a(str, strM48022g);
                }
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m35875a(@NotNull C12462k purchase, @NotNull String orderId, @NotNull String productId, boolean isInAppPurchase, @Nullable b timeoutCallback) {
        Intrinsics.checkNotNullParameter(purchase, "purchase");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Long lM35833j = C8730b.m35833j(purchase);
        C0997k.m5804d(C1025q0.m5911a(C0979g1.m5662b()), null, null, new c(orderId, productId, isInAppPurchase, timeoutCallback, purchase, ProcessPaymentParams.builder().mo16235b(lM35833j != null ? String.valueOf(lM35833j.longValue()) : null).mo16239f(C9724t.m38981l() ? "VngGooglePlayStore" : "GooglePlayStore").mo16240g(productId).mo16238e(purchase.m48019d()).mo16237d(orderId).mo16241h(purchase.m48022g()).mo16236c(isInAppPurchase).mo16234a(), null), 3, null);
    }
}
