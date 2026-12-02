package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.InterfaceC3482v;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p140fu.C5447c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: dv.k */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0004\b\u000e\u0010\t\u001aE\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002*\b\u0001\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0004\b\u000f\u0010\t¨\u0006\u0010"}, m29992d2 = {"T", "Lkotlin/Function2;", "Ldv/i;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", "Ldv/h;", "c", "(Lkotlin/jvm/functions/Function2;)Ldv/h;", "value", "d", "(Ljava/lang/Object;)Ldv/h;", "Lcv/v;", "b", "a", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3926k {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.k$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"dv/k$a", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<T> implements InterfaceC3920h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f16559a;

        public a(Object obj) {
            this.f16559a = obj;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            Object objEmit = interfaceC3922i.emit((Object) this.f16559a, interfaceC4681b);
            return objEmit == C5447c.m24843e() ? objEmit : Unit.f28062a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC3920h<T> m20030a(@NotNull Function2<? super InterfaceC3482v<? super T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
        return new C3908b(function2, null, 0, null, 14, null);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC3920h<T> m20031b(@NotNull Function2<? super InterfaceC3482v<? super T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
        return new C3916f(function2, null, 0, null, 14, null);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final <T> InterfaceC3920h<T> m20032c(@NotNull Function2<? super InterfaceC3922i<? super T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
        return new C3917f0(function2);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC3920h<T> m20033d(T t8) {
        return new a(t8);
    }
}
