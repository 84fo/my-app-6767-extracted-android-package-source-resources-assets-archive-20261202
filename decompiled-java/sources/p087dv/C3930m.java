package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import kotlin.C4706s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: dv.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001aD\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00002\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f\u001a.\u0010\u0012\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Ldv/h;", BuildConfig.FLAVOR, "a", "(Ldv/h;Leu/b;)Ljava/lang/Object;", "T", "Lav/p0;", "scope", "Lav/d2;", "d", "(Ldv/h;Lav/p0;)Lav/d2;", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "action", "b", "(Ldv/h;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "Ldv/i;", "flow", "c", "(Ldv/i;Ldv/h;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3930m {

    /* JADX INFO: renamed from: dv.m$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", m26366f = "Collect.kt", m26367l = {46}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f16575t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC3920h<T> f16576u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3920h<? extends T> interfaceC3920h, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f16576u = interfaceC3920h;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f16576u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f16575t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h<T> interfaceC3920h = this.f16576u;
                this.f16575t = 1;
                if (C3924j.m20008i(interfaceC3920h, this) == objM24843e) {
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

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m20040a(@NotNull InterfaceC3920h<?> interfaceC3920h, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objCollect = interfaceC3920h.collect(C4706s.f18964a, interfaceC4681b);
        return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <T> Object m20041b(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull Function2<? super T, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM20008i = C3924j.m20008i(C3934o.m20051b(C3924j.m19979A(interfaceC3920h, function2), 0, null, 2, null), interfaceC4681b);
        return objM20008i == C5447c.m24843e() ? objM20008i : Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final <T> Object m20042c(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        C3924j.m20017r(interfaceC3922i);
        Object objCollect = interfaceC3920h.collect(interfaceC3922i, interfaceC4681b);
        return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC0965d2 m20043d(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC1021p0 interfaceC1021p0) {
        return C0997k.m5804d(interfaceC1021p0, null, null, new a(interfaceC3920h, null), 3, null);
    }
}
