package p087dv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: dv.t */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u001a#\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001aY\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u001c\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\"$\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\"*\u0010\u0011\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m29992d2 = {"T", "Ldv/h;", "e", "(Ldv/h;)Ldv/h;", "Lkotlin/Function1;", BuildConfig.FLAVOR, "keySelector", "Lkotlin/Function2;", BuildConfig.FLAVOR, "areEquivalent", "f", "(Ldv/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Ldv/h;", "a", "Lkotlin/jvm/functions/Function1;", "defaultKeySelector", "b", "Lkotlin/jvm/functions/Function2;", "defaultAreEquivalent", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3944t {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final Function1<Object, Object> f16640a = new Function1() { // from class: dv.r
        @Override // p638kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C3944t.m20088d(obj);
        }
    };

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final Function2<Object, Object, Boolean> f16641b = new Function2() { // from class: dv.s
        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(C3944t.m20087c(obj, obj2));
        }
    };

    /* JADX INFO: renamed from: c */
    public static final boolean m20087c(Object obj, Object obj2) {
        return Intrinsics.m30301c(obj, obj2);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m20088d(Object obj) {
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC3920h<T> m20089e(@NotNull InterfaceC3920h<? extends T> interfaceC3920h) {
        return interfaceC3920h instanceof InterfaceC3937p0 ? interfaceC3920h : m20090f(interfaceC3920h, f16640a, f16641b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final <T> InterfaceC3920h<T> m20090f(InterfaceC3920h<? extends T> interfaceC3920h, Function1<? super T, ? extends Object> function1, Function2<Object, Object, Boolean> function2) {
        if (interfaceC3920h instanceof C3918g) {
            C3918g c3918g = (C3918g) interfaceC3920h;
            if (c3918g.keySelector == function1 && c3918g.areEquivalent == function2) {
                return interfaceC3920h;
            }
        }
        return new C3918g(interfaceC3920h, function1, function2);
    }
}
