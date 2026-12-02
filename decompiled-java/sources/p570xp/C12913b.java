package p570xp;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.AbstractC0704m;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import cr.AbstractC3443a;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import np.C8931b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.C3941r0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p121f4.ComponentCallbacksC4919q;
import p140fu.C5447c;
import p227jr.C6913a;
import p227jr.C6914b;
import p313nn.C8781a;
import p313nn.C8796h0;
import p313nn.InterfaceC8788d0;
import p313nn.ViewEnvironment;
import p367pp.C10098d;
import p369pu.InterfaceC10125n;
import p510vp.InterfaceC12286e1;
import p601yp.C13354d;
import p601yp.C13359i;
import p634zt.C13933d;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7211k0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xp.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0011\u001a\u00020\t\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r\"\u0004\b\u0002\u0010\u000e2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0013\u001a\u00020\t\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r\"\u0004\b\u0002\u0010\u000e2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000fH\u0000¢\u0006\u0004\b\u0013\u0010\u0012R(\u0010\u001c\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R*\u0010,\u001a\u0016\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, m29992d2 = {"Lxp/b;", "Lcr/a;", "Lpp/d;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "PropsT", "StateT", "OutputT", "Lvp/e1;", "rendering", "k2", "(Lvp/e1;)V", "m2", "Lnn/d0;", "j0", "Lnn/d0;", "j2", "()Lnn/d0;", "setViewRegistry", "(Lnn/d0;)V", "getViewRegistry$annotations", "viewRegistry", "Ljr/a;", "k0", "Ljr/a;", "i2", "()Ljr/a;", "setSystemUiController", "(Ljr/a;)V", "systemUiController", "Ldv/c0;", BuildConfig.FLAVOR, "l0", "Ldv/c0;", "propsFlow", "m0", "Lvp/e1;", "lastRendering", "n0", "b", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12913b extends AbstractC3443a<C10098d> {

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    public InterfaceC8788d0 viewRegistry;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public C6913a systemUiController;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<Object> propsFlow;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    @Nullable
    public InterfaceC12286e1<Object, Object, Object> lastRendering;

    /* JADX INFO: renamed from: xp.b$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C10098d> {

        /* JADX INFO: renamed from: a */
        public static final a f47423a = new a();

        public a() {
            super(3, C10098d.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/internal/databinding/Pi2FragmentWorkflowStepBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C10098d m49445d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C10098d.m40285c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C10098d invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m49445d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: xp.b$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Lxp/b$b;", BuildConfig.FLAVOR, "<init>", "()V", "Lxp/b;", "a", "()Lxp/b;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C12913b m49446a() {
            return new C12913b();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: xp.b$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.workflow.WorkflowStepFragment$initialize$1", m26366f = "WorkflowStepFragment.kt", m26367l = {65}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47424t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC3911c0<PropsT> f47426v;

        /* JADX INFO: renamed from: xp.b$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3911c0<PropsT> f47427a;

            public a(InterfaceC3911c0<PropsT> interfaceC3911c0) {
                this.f47427a = interfaceC3911c0;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // p087dv.InterfaceC3922i
            public final Object emit(Object obj, InterfaceC4681b<? super Unit> interfaceC4681b) {
                Object objEmit;
                return (obj == null || (objEmit = this.f47427a.emit((PropsT) obj, interfaceC4681b)) != C5447c.m24843e()) ? Unit.f28062a : objEmit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC3911c0<PropsT> interfaceC3911c0, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47426v = interfaceC3911c0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C12913b.this.new c(this.f47426v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f47424t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0 interfaceC3911c0 = C12913b.this.propsFlow;
                a aVar = new a(this.f47426v);
                this.f47424t = 1;
                if (interfaceC3911c0.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            throw new C13933d();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [OutputT] */
    /* JADX INFO: renamed from: xp.b$d */
    @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "OutputT", "it"}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.workflow.WorkflowStepFragment$initialize$contentView$1$1", m26366f = "WorkflowStepFragment.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class d<OutputT> extends AbstractC6016m implements Function2<OutputT, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f47428t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f47429u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC12286e1<PropsT, StateT, OutputT> f47430v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC12286e1<PropsT, StateT, OutputT> interfaceC12286e1, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f47430v = interfaceC12286e1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            d dVar = new d(this.f47430v, interfaceC4681b);
            dVar.f47429u = obj;
            return dVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = this.f47429u;
            C5447c.m24843e();
            if (this.f47428t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            this.f47430v.getHandler().invoke(obj2);
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(OutputT outputt, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(outputt, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C12913b() {
        super(a.f47423a);
        this.propsFlow = C3941r0.m20075a(null);
    }

    /* JADX INFO: renamed from: l2 */
    public static final void m49440l2(C12913b c12913b) {
        c12913b.m23491a2();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        m23440E1();
        InterfaceC12286e1<Object, Object, Object> interfaceC12286e1 = this.lastRendering;
        if (interfaceC12286e1 != null) {
            m49443k2(interfaceC12286e1);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: i2 */
    public final C6913a m49441i2() {
        C6913a c6913a = this.systemUiController;
        if (c6913a != null) {
            return c6913a;
        }
        Intrinsics.m30319u("systemUiController");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: j2 */
    public final InterfaceC8788d0 m49442j2() {
        InterfaceC8788d0 interfaceC8788d0 = this.viewRegistry;
        if (interfaceC8788d0 != null) {
            return interfaceC8788d0;
        }
        Intrinsics.m30319u("viewRegistry");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k2 */
    public final <PropsT, StateT, OutputT> void m49443k2(@NotNull InterfaceC12286e1<PropsT, StateT, OutputT> rendering) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        if (!m50979d2()) {
            this.lastRendering = rendering;
            return;
        }
        InterfaceC3911c0 interfaceC3911c0M20075a = C3941r0.m20075a(rendering.mo47600a());
        InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
        AbstractC0704m abstractC0704mM3722a = C0718t.m3722a(interfaceC0716sM23504k0);
        AttributeSet attributeSet = null;
        Object[] objArr = 0;
        C0997k.m5804d(abstractC0704mM3722a, null, null, new c(interfaceC3911c0M20075a, null), 3, null);
        ComponentCallbacksC4919q componentCallbacksC4919qM23452J = m23452J();
        Intrinsics.m30302d(componentCallbacksC4919qM23452J, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.workflows.InquiryWorkflowFragment");
        C13359i c13359iM50937n2 = ((C13354d) componentCallbacksC4919qM23452J).m50937n2();
        if (!Intrinsics.m30301c(c13359iM50937n2.m50969e().mo3592f(), rendering.getName())) {
            c13359iM50937n2.m50971g();
        }
        c13359iM50937n2.m50969e().mo3601o(rendering.getName());
        Context contextM23451I1 = m23451I1();
        Intrinsics.checkNotNullExpressionValue(contextM23451I1, "requireContext(...)");
        C8796h0 c8796h0 = new C8796h0(contextM23451I1, attributeSet, 2, objArr == true ? 1 : 0);
        AbstractC0702l abstractC0702lMo3649a = mo3649a();
        Intrinsics.checkNotNullExpressionValue(abstractC0702lMo3649a, "<get-lifecycle>(...)");
        C8796h0.m36157b(c8796h0, abstractC0702lMo3649a, C8781a.m36119a(rendering.mo47601c(), C0718t.m3722a(this), interfaceC3911c0M20075a, c13359iM50937n2.getSavedStateHandle(), C8931b0.f34066a.m36621a(), new d(rendering, null)), null, new ViewEnvironment(C7211k0.m30120m(C13951s.m52708a(InterfaceC8788d0.INSTANCE, m49442j2()), C13951s.m52708a(C6914b.f27299b, m49441i2()))), 4, null);
        ((C10098d) m50977b2()).getRoot().removeAllViews();
        ((C10098d) m50977b2()).getRoot().addView(c8796h0);
        ((C10098d) m50977b2()).getRoot().post(new Runnable() { // from class: xp.a
            @Override // java.lang.Runnable
            public final void run() {
                C12913b.m49440l2(this.f47417a);
            }
        });
    }

    /* JADX INFO: renamed from: m2 */
    public final <PropsT, StateT, OutputT> void m49444m2(@NotNull InterfaceC12286e1<PropsT, StateT, OutputT> rendering) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        InterfaceC3911c0<Object> interfaceC3911c0 = this.propsFlow;
        PropsT propstMo47600a = rendering.mo47600a();
        Intrinsics.m30302d(propstMo47600a, "null cannot be cast to non-null type kotlin.Any");
        interfaceC3911c0.setValue(propstMo47600a);
    }
}
