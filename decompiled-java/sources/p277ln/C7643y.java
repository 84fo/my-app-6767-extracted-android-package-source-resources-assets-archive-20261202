package p277ln;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.C6011h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p019av.InterfaceC1012n;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13946n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ln.y */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a{\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00042\u001e\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00060\u00052$\u0010\t\u001a \u0012\u0004\u0012\u00028\u0000\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00060\bH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u000e\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u0003*\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0006H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, m29992d2 = {"T", "PropsT", "StateT", "OutputT", "Ldv/h;", "Lln/h;", "Lln/r;", "actionSink", "Lkotlin/Function1;", "handler", BuildConfig.FLAVOR, "a", "(Ldv/h;Lln/h;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "action", "b", "(Lln/h;Lln/r;Leu/b;)Ljava/lang/Object;", "wf1-workflow-core"}, m29993k = 5, m29994mv = {1, 6, 0}, m29996xi = 48, m29997xs = "com/squareup/workflow1/Workflows")
public final /* synthetic */ class C7643y {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: ln.y$a */
    @Metadata(m29991d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, m29992d2 = {"ln/y$a", "Ldv/i;", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class a<T> implements InterfaceC3922i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC7626h f29127a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1 f29128b;

        public a(InterfaceC7626h interfaceC7626h, Function1 function1) {
            this.f29127a = interfaceC7626h;
            this.f29128b = function1;
        }

        @Override // p087dv.InterfaceC3922i
        @Nullable
        public Object emit(T t8, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
            Object objM31624m = C7641w.m31624m(this.f29127a, (AbstractC7636r) this.f29128b.invoke(t8), interfaceC4681b);
            return objM31624m == C5447c.m24843e() ? objM31624m : Unit.f28062a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [StateT, OutputT, PropsT] */
    /* JADX INFO: renamed from: ln.y$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u0007\u001a\u00020\u0006*\u00180\u0005R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0001H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"ln/y$b", "Lln/r;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "Lln/r$c;", BuildConfig.FLAVOR, "a", "(Lln/r$c;)V", "wf1-workflow-core"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class sendAndAwaitApplication<OutputT, PropsT, StateT> extends AbstractC7636r<PropsT, StateT, OutputT> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC7636r<PropsT, StateT, OutputT> f29129c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC1012n<Unit> f29130d;

        /* JADX WARN: Multi-variable type inference failed */
        public sendAndAwaitApplication(AbstractC7636r<? super PropsT, StateT, ? extends OutputT> abstractC7636r, InterfaceC1012n<? super Unit> interfaceC1012n) {
            this.f29129c = abstractC7636r;
            this.f29130d = interfaceC1012n;
        }

        @Override // p277ln.AbstractC7636r
        /* JADX INFO: renamed from: a */
        public void mo31530a(@NotNull AbstractC7636r<? super PropsT, StateT, ? extends OutputT>.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "<this>");
            if (this.f29130d.mo5839b()) {
                this.f29129c.mo31530a(cVar);
                InterfaceC1012n<Unit> interfaceC1012n = this.f29130d;
                C13946n.Companion companion = C13946n.INSTANCE;
                interfaceC1012n.resumeWith(C13946n.m52691b(Unit.f28062a));
            }
        }

        @NotNull
        public String toString() {
            return "sendAndAwaitApplication(" + this.f29129c + ')';
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <T, PropsT, StateT, OutputT> Object m31627a(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC7626h<? super AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> interfaceC7626h, @NotNull Function1<? super T, ? extends AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> function1, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objCollect = interfaceC3920h.collect(new a(interfaceC7626h, function1), interfaceC4681b);
        return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <PropsT, StateT, OutputT> Object m31628b(@NotNull InterfaceC7626h<? super AbstractC7636r<? super PropsT, StateT, ? extends OutputT>> interfaceC7626h, @NotNull AbstractC7636r<? super PropsT, StateT, ? extends OutputT> abstractC7636r, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        C1020p c1020p = new C1020p(C5446b.m24841c(interfaceC4681b), 1);
        c1020p.m5884G();
        interfaceC7626h.mo21498a(new sendAndAwaitApplication(abstractC7636r, c1020p));
        Object objM5908y = c1020p.m5908y();
        if (objM5908y == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM5908y == C5447c.m24843e() ? objM5908y : Unit.f28062a;
    }
}
