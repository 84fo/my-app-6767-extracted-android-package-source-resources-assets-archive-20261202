package com.roblox.client.ads;

import ai.C0192h;
import android.content.Context;
import androidx.work.AbstractC0839c;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p340ok.C9721q;
import p340ok.C9727w;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m29992d2 = {"Lcom/roblox/client/ads/GmaSdkBackgroundInstallWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c$a;", "doWork", "(Leu/b;)Ljava/lang/Object;", "a", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class GmaSdkBackgroundInstallWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: com.roblox.client.ads.GmaSdkBackgroundInstallWorker$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.GmaSdkBackgroundInstallWorker", m26366f = "GmaSdkBackgroundInstallWorker.kt", m26367l = {27}, m26368m = "doWork", m26369v = 1)
    public static final class C2933b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f11532t;

        /* JADX INFO: renamed from: v */
        public int f11534v;

        public C2933b(InterfaceC4681b<? super C2933b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11532t = obj;
            this.f11534v |= Integer.MIN_VALUE;
            return GmaSdkBackgroundInstallWorker.this.doWork(this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.ads.GmaSdkBackgroundInstallWorker$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Landroidx/work/c$a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lav/p0;)Landroidx/work/c$a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.GmaSdkBackgroundInstallWorker$doWork$2", m26366f = "GmaSdkBackgroundInstallWorker.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C2934c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a>, Object> {

        /* JADX INFO: renamed from: t */
        public int f11535t;

        public C2934c(InterfaceC4681b<? super C2934c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return GmaSdkBackgroundInstallWorker.this.new C2934c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
            return ((C2934c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f11535t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            if (C0192h.m625k("gmasdk")) {
                return AbstractC0839c.a.m5060d();
            }
            if (Intrinsics.m30301c(C9727w.m38985a(GmaSdkBackgroundInstallWorker.this.getApplicationContext()), "foreground")) {
                C9721q.m38948h("GmaSdkBgInstallWorker", "App returned to foreground before delay elapsed; skipping background install");
                return AbstractC0839c.a.m5060d();
            }
            C9721q.m38948h("GmaSdkBgInstallWorker", "Installing GMA SDK in background");
            C0192h.m627m("gmasdk");
            return AbstractC0839c.a.m5060d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GmaSdkBackgroundInstallWorker(@NotNull Context context, @NotNull WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    @Nullable
    public Object doWork(@NotNull InterfaceC4681b<? super AbstractC0839c.a> interfaceC4681b) {
        C2933b c2933b;
        if (interfaceC4681b instanceof C2933b) {
            c2933b = (C2933b) interfaceC4681b;
            int i10 = c2933b.f11534v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2933b.f11534v = i10 - Integer.MIN_VALUE;
            } else {
                c2933b = new C2933b(interfaceC4681b);
            }
        } else {
            c2933b = new C2933b(interfaceC4681b);
        }
        Object objM5707g = c2933b.f11532t;
        Object objM24843e = C5447c.m24843e();
        int i11 = c2933b.f11534v;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            C2934c c2934c = new C2934c(null);
            c2933b.f11534v = 1;
            objM5707g = C0987i.m5707g(abstractC1003l0M5662b, c2934c, c2933b);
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
