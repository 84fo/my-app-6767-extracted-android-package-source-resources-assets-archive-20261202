package ch;

import ai.C0192h;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0695h0;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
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
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ch.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000'\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u000f\u0018\u0000 \u00072\u00020\u0001:\u0001\tB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lch/c;", BuildConfig.FLAVOR, "Lav/l0;", "mainDispatcher", "<init>", "(Lav/l0;)V", BuildConfig.FLAVOR, "d", "(Leu/b;)Ljava/lang/Object;", "a", "Lav/l0;", BuildConfig.FLAVOR, "b", "Z", "registered", "ch/c$c", "c", "Lch/c$c;", "observer", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1646c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 mainDispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public volatile boolean registered;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final c observer;

    /* JADX INFO: renamed from: ch.c$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.ads.GmaSdkBackgroundInstallScheduler$ensureScheduledOnBackground$2", m26366f = "GmaSdkBackgroundInstallScheduler.kt", m26367l = {}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f6648t;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C1646c.this.new b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f6648t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            AbstractC0702l abstractC0702lMo3649a = C0695h0.INSTANCE.m3658a().mo3649a();
            if (!abstractC0702lMo3649a.getState().m3688b(AbstractC0702l.b.STARTED)) {
                C9721q.m38948h("gmaads", "The App is already in background, trigger the gmasdk install worker");
                C1647d.m9007b();
            }
            if (!C1646c.this.registered) {
                C1646c.this.registered = true;
                C9721q.m38948h("gmaads", "Register the App lifecycle observer");
                abstractC0702lMo3649a.mo3678a(C1646c.this.observer);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ch.c$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"ch/c$c", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onStop", "(Landroidx/lifecycle/s;)V", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements InterfaceC0690f {
        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onCreate(InterfaceC0716s interfaceC0716s) {
            super.onCreate(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onDestroy(InterfaceC0716s interfaceC0716s) {
            super.onDestroy(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onPause(InterfaceC0716s interfaceC0716s) {
            super.onPause(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onResume(InterfaceC0716s interfaceC0716s) {
            super.onResume(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public /* bridge */ void onStart(InterfaceC0716s interfaceC0716s) {
            super.onStart(interfaceC0716s);
        }

        @Override // androidx.p637lifecycle.InterfaceC0690f
        public void onStop(InterfaceC0716s owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (C0192h.m625k("gmasdk")) {
                C9721q.m38948h("gmaads", "gmasdk installed, remove the App lifecycle observer");
                C0695h0.INSTANCE.m3658a().mo3649a().mo3681d(this);
            } else {
                C9721q.m38948h("gmaads", "The App moved to background, trigger the gmasdk install worker");
                C1647d.m9007b();
            }
        }
    }

    public C1646c(@NotNull AbstractC1003l0 mainDispatcher) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.mainDispatcher = mainDispatcher;
        this.observer = new c();
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Object m9005d(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(this.mainDispatcher, new b(null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    public /* synthetic */ C1646c(AbstractC1003l0 abstractC1003l0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? C0979g1.m5663c().getImmediate() : abstractC1003l0);
    }
}
