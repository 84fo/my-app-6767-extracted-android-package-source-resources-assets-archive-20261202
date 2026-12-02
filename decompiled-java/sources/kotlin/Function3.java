package kotlin;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p087dv.InterfaceC3922i;
import p369pu.InterfaceC10125n;
import p638kotlin.jvm.internal.C7260h0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ev.w, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\"D\u0010\t\u001a,\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\b¨\u0006\n"}, m29992d2 = {"Lkotlin/Function3;", "Ldv/i;", BuildConfig.FLAVOR, "Leu/b;", BuildConfig.FLAVOR, "a", "Lpu/n;", "getEmitFun$annotations", "()V", "emitFun", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class Function3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final InterfaceC10125n<InterfaceC3922i<Object>, Object, InterfaceC4681b<? super p638kotlin.Unit>, Object> f18973a;

    /* JADX INFO: renamed from: ev.w$a */
    @p638kotlin.Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public /* synthetic */ class a extends C7265k implements InterfaceC10125n<InterfaceC3922i<? super Object>, Object, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public static final a f18974a = new a();

        public a() {
            super(3, InterfaceC3922i.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<Object> interfaceC3922i, Object obj, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
            return interfaceC3922i.emit(obj, interfaceC4681b);
        }
    }

    static {
        a aVar = a.f18974a;
        Intrinsics.m30302d(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f18973a = (InterfaceC10125n) C7260h0.m30364e(aVar, 3);
    }
}
