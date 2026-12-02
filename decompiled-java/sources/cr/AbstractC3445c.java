package cr;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0699j0;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3922i;
import p087dv.InterfaceC3937p0;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p438s5.InterfaceC10880a;
import p634zt.C13933d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cr.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B)\u0012 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00028\u0001H$¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m29992d2 = {"Lcr/c;", "Ls5/a;", "T", "Rendering", "Lcr/a;", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", BuildConfig.FLAVOR, "inflateFn", "<init>", "(Lpu/n;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ldv/p0;", "g2", "(Ldv/p0;)V", "rendering", "h2", "(Ljava/lang/Object;)V", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public abstract class AbstractC3445c<T extends InterfaceC10880a, Rendering> extends AbstractC3443a<T> {

    /* JADX INFO: renamed from: cr.c$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.shared.di.BaseWorkflowFragment$collectAndRender$1", m26366f = "BaseWorkflowFragment.kt", m26367l = {33}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f15034t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC3445c<T, Rendering> f15035u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC3937p0<Rendering> f15036v;

        /* JADX INFO: renamed from: cr.c$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.shared.di.BaseWorkflowFragment$collectAndRender$1$1", m26366f = "BaseWorkflowFragment.kt", m26367l = {34}, m26368m = "invokeSuspend")
        public static final class C14028a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f15037t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ InterfaceC3937p0<Rendering> f15038u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ AbstractC3445c<T, Rendering> f15039v;

            /* JADX INFO: renamed from: cr.c$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class C14029a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AbstractC3445c<T, Rendering> f15040a;

                public C14029a(AbstractC3445c<T, Rendering> abstractC3445c) {
                    this.f15040a = abstractC3445c;
                }

                @Override // p087dv.InterfaceC3922i
                public final Object emit(Rendering rendering, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    if (rendering == null) {
                        return Unit.f28062a;
                    }
                    this.f15040a.mo18300h2(rendering);
                    this.f15040a.m23491a2();
                    return Unit.f28062a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14028a(InterfaceC3937p0<? extends Rendering> interfaceC3937p0, AbstractC3445c<T, Rendering> abstractC3445c, InterfaceC4681b<? super C14028a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f15038u = interfaceC3937p0;
                this.f15039v = abstractC3445c;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new C14028a(this.f15038u, this.f15039v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C14028a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f15037t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC3937p0<Rendering> interfaceC3937p0 = this.f15038u;
                    C14029a c14029a = new C14029a(this.f15039v);
                    this.f15037t = 1;
                    if (interfaceC3937p0.collect(c14029a, this) == objM24843e) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC3445c<T, Rendering> abstractC3445c, InterfaceC3937p0<? extends Rendering> interfaceC3937p0, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f15035u = abstractC3445c;
            this.f15036v = interfaceC3937p0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f15035u, this.f15036v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15034t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                AbstractC3445c<T, Rendering> abstractC3445c = this.f15035u;
                AbstractC0702l.b bVar = AbstractC0702l.b.STARTED;
                C14028a c14028a = new C14028a(this.f15036v, abstractC3445c, null);
                this.f15034t = 1;
                if (C0699j0.m3664b(abstractC3445c, bVar, c14028a, this) == objM24843e) {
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
    public AbstractC3445c(@NotNull InterfaceC10125n<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends T> inflateFn) {
        super(inflateFn);
        Intrinsics.checkNotNullParameter(inflateFn, "inflateFn");
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        m23440E1();
    }

    /* JADX INFO: renamed from: g2 */
    public final void m18299g2(@NotNull InterfaceC3937p0<? extends Rendering> interfaceC3937p0) {
        Intrinsics.checkNotNullParameter(interfaceC3937p0, "<this>");
        InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
        C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k0), null, null, new a(this, interfaceC3937p0, null), 3, null);
    }

    /* JADX INFO: renamed from: h2 */
    public abstract void mo18300h2(Rendering rendering);
}
