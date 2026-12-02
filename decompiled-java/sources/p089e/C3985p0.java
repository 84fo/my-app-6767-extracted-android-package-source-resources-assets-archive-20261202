package p089e;

import android.window.OnBackInvokedDispatcher;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p357p4.AbstractC9895e;
import p357p4.AbstractC9898h;
import p357p4.C9893c;
import p357p4.C9903m;
import p357p4.C9906p;
import p357p4.InterfaceC9902l;
import p549x2.InterfaceC12772a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.p0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001bB!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB\u0015\b\u0017\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010)\u001a\u00060'R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010(¨\u0006*"}, m29992d2 = {"Le/p0;", BuildConfig.FLAVOR, "Ljava/lang/Runnable;", "fallbackOnBackPressed", "Lx2/a;", BuildConfig.FLAVOR, "onHasEnabledCallbacksChanged", "<init>", "(Ljava/lang/Runnable;Lx2/a;)V", "(Ljava/lang/Runnable;)V", "Landroid/window/OnBackInvokedDispatcher;", "invoker", BuildConfig.FLAVOR, "j", "(Landroid/window/OnBackInvokedDispatcher;)V", "Le/m0;", "onBackPressedCallback", "e", "(Le/m0;)V", "Landroidx/lifecycle/s;", "owner", "d", "(Landroidx/lifecycle/s;Le/m0;)V", "h", "()Z", "i", "()V", "a", "Ljava/lang/Runnable;", "b", "Lx2/a;", "c", "Z", "hasEnabledCallbacks", "Lp4/c;", "Lp4/c;", "g", "()Lp4/c;", "eventDispatcher", "Le/p0$a;", "Le/p0$a;", "eventInput", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C3985p0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final Runnable fallbackOnBackPressed;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC12772a<Boolean> onHasEnabledCallbacksChanged;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean hasEnabledCallbacks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C9893c eventDispatcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final a eventInput;

    /* JADX INFO: renamed from: e.p0$a */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Le/p0$a;", "Lp4/h;", "<init>", "(Le/p0;)V", BuildConfig.FLAVOR, "hasEnabledHandlers", BuildConfig.FLAVOR, "j", "(Z)V", "m", "()V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public final class a extends AbstractC9898h {
        public a() {
        }

        @Override // p357p4.AbstractC9898h
        /* JADX INFO: renamed from: j */
        public void mo20222j(boolean hasEnabledHandlers) {
            C3985p0.this.hasEnabledCallbacks = hasEnabledHandlers;
            InterfaceC12772a interfaceC12772a = C3985p0.this.onHasEnabledCallbacksChanged;
            if (interfaceC12772a != null) {
                interfaceC12772a.accept(Boolean.valueOf(hasEnabledHandlers));
            }
        }

        /* JADX INFO: renamed from: m */
        public final void m20223m() {
            m39510b();
        }
    }

    /* JADX INFO: renamed from: e.p0$b */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"e/p0$b", "Landroidx/lifecycle/p;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Landroidx/lifecycle/s;", Payload.SOURCE, "Landroidx/lifecycle/l$a;", "event", BuildConfig.FLAVOR, "g", "(Landroidx/lifecycle/s;Landroidx/lifecycle/l$a;)V", "close", "()V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class b implements InterfaceC0710p, AutoCloseable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9895e<?> f16865a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC3979m0 f16866b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C3985p0 f16867c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC0702l f16868d;

        public b(AbstractC9895e<?> abstractC9895e, AbstractC3979m0 abstractC3979m0, C3985p0 c3985p0, AbstractC0702l abstractC0702l) {
            this.f16865a = abstractC9895e;
            this.f16866b = abstractC3979m0;
            this.f16867c = c3985p0;
            this.f16868d = abstractC0702l;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            this.f16868d.mo3681d(this);
        }

        @Override // androidx.p637lifecycle.InterfaceC0710p
        /* JADX INFO: renamed from: g */
        public void mo3605g(InterfaceC0716s source, AbstractC0702l.a event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            boolean z10 = false;
            if (C3954a.isOnBackPressedLifecycleOrderMaintained) {
                AbstractC9895e<?> abstractC9895e = this.f16865a;
                if (event.m3683b().m3688b(AbstractC0702l.b.STARTED) && this.f16866b.getIsEnabled()) {
                    z10 = true;
                }
                abstractC9895e.m39507x(z10);
            } else if (event == AbstractC0702l.a.ON_START) {
                C9893c.m39475b(this.f16867c.getEventDispatcher(), this.f16865a, 0, 2, null);
            } else if (event == AbstractC0702l.a.ON_STOP) {
                this.f16865a.m39506w();
            }
            if (event == AbstractC0702l.a.ON_DESTROY) {
                this.f16865a.m39506w();
                this.f16868d.mo3681d(this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3985p0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: f */
    public static final void m20215f(C3985p0 c3985p0) {
        Runnable runnable = c3985p0.fallbackOnBackPressed;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m20216d(@NotNull InterfaceC0716s owner, @NotNull AbstractC3979m0 onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        AbstractC0702l abstractC0702lMo3649a = owner.mo3649a();
        if (abstractC0702lMo3649a.getState() == AbstractC0702l.b.DESTROYED) {
            return;
        }
        AbstractC9895e<?> abstractC9895eCreateNavigationEventHandler$activity = onBackPressedCallback.createNavigationEventHandler$activity(new OnBackPressedCallbackInfo(onBackPressedCallback, owner));
        if (C3954a.isOnBackPressedLifecycleOrderMaintained) {
            abstractC9895eCreateNavigationEventHandler$activity.m39507x(false);
            C9893c.m39475b(this.eventDispatcher, abstractC9895eCreateNavigationEventHandler$activity, 0, 2, null);
        }
        b bVar = new b(abstractC9895eCreateNavigationEventHandler$activity, onBackPressedCallback, this, abstractC0702lMo3649a);
        abstractC0702lMo3649a.mo3678a(bVar);
        onBackPressedCallback.addCloseable$activity(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final void m20217e(@NotNull AbstractC3979m0 onBackPressedCallback) {
        Intrinsics.checkNotNullParameter(onBackPressedCallback, "onBackPressedCallback");
        C9893c.m39475b(this.eventDispatcher, onBackPressedCallback.createNavigationEventHandler$activity(new OnBackPressedCallbackInfo(onBackPressedCallback, null, 2, 0 == true ? 1 : 0)), 0, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final C9893c getEventDispatcher() {
        return this.eventDispatcher;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getHasEnabledCallbacks() {
        return this.hasEnabledCallbacks;
    }

    /* JADX INFO: renamed from: i */
    public final void m20220i() {
        this.eventInput.m20223m();
    }

    /* JADX INFO: renamed from: j */
    public final void m20221j(@NotNull OnBackInvokedDispatcher invoker) {
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        this.eventDispatcher.m39478d(new C9903m(invoker), 1);
        this.eventDispatcher.m39478d(new C9906p(invoker), 0);
    }

    public C3985p0(@Nullable Runnable runnable, @Nullable InterfaceC12772a<Boolean> interfaceC12772a) {
        this.fallbackOnBackPressed = runnable;
        this.onHasEnabledCallbacksChanged = interfaceC12772a;
        C9893c c9893c = new C9893c(new InterfaceC9902l() { // from class: e.o0
            @Override // p357p4.InterfaceC9902l
            /* JADX INFO: renamed from: a */
            public final void mo20148a() {
                C3985p0.m20215f(this.f16829a);
            }
        });
        this.eventDispatcher = c9893c;
        a aVar = new a();
        this.eventInput = aVar;
        c9893c.m39477c(aVar);
    }

    public C3985p0(@Nullable Runnable runnable) {
        this(runnable, null);
    }

    public /* synthetic */ C3985p0(Runnable runnable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : runnable);
    }
}
