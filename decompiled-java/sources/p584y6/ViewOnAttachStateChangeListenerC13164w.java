package p584y6;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1050w1;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1049w0;
import p124f7.C4960i0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: y6.w */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0019\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0016\u0010$\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m29992d2 = {"Ly6/w;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Ly6/u;", "disposable", BuildConfig.FLAVOR, "c", "(Ly6/u;)Z", "Lav/w0;", "Ly6/k;", "job", "b", "(Lav/w0;)Ly6/u;", BuildConfig.FLAVOR, "a", "()V", "Ly6/v;", "request", "d", "(Ly6/v;)V", "v", "onViewAttachedToWindow", "onViewDetachedFromWindow", "Landroid/view/View;", "Ly6/u;", "currentDisposable", "Lav/d2;", "Lav/d2;", "pendingClear", "Ly6/v;", "currentRequest", "e", "Z", "isRestart", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class ViewOnAttachStateChangeListenerC13164w implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public C13162u currentDisposable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public InterfaceC0965d2 pendingClear;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public C13163v currentRequest;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isRestart;

    /* JADX INFO: renamed from: y6.w$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "coil3.request.ViewTargetRequestManager$dispose$1", m26366f = "ViewTargetRequestManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f48324t;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return ViewOnAttachStateChangeListenerC13164w.this.new a(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f48324t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            ViewOnAttachStateChangeListenerC13164w.this.m50372d(null);
            return Unit.f28062a;
        }
    }

    public ViewOnAttachStateChangeListenerC13164w(@NotNull View view) {
        this.view = view;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m50369a() {
        try {
            InterfaceC0965d2 interfaceC0965d2 = this.pendingClear;
            if (interfaceC0965d2 != null) {
                InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
            }
            this.pendingClear = C0997k.m5804d(C1050w1.f4445a, C0979g1.m5663c().mo5873Y(), null, new a(null), 2, null);
            this.currentDisposable = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final synchronized C13162u m50370b(@NotNull InterfaceC1049w0<? extends InterfaceC13152k> job) {
        C13162u c13162u = this.currentDisposable;
        if (c13162u != null && C4960i0.m23765i() && this.isRestart) {
            this.isRestart = false;
            c13162u.m50366d(job);
            return c13162u;
        }
        InterfaceC0965d2 interfaceC0965d2 = this.pendingClear;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        this.pendingClear = null;
        C13162u c13162u2 = new C13162u(this.view, job);
        this.currentDisposable = c13162u2;
        return c13162u2;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m50371c(@NotNull C13162u disposable) {
        return disposable != this.currentDisposable;
    }

    /* JADX INFO: renamed from: d */
    public final void m50372d(@Nullable C13163v request) {
        C13163v c13163v = this.currentRequest;
        if (c13163v != null) {
            c13163v.m50367d();
        }
        this.currentRequest = request;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View v8) {
        C13163v c13163v = this.currentRequest;
        if (c13163v == null) {
            return;
        }
        this.isRestart = true;
        c13163v.m50368f();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View v8) {
        C13163v c13163v = this.currentRequest;
        if (c13163v != null) {
            c13163v.m50367d();
        }
    }
}
