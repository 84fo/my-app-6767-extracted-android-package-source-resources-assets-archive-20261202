package p277ln;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0987i;
import p019av.CoroutineName;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3920h;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: ln.a0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aU\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0004\u001a\u00020\u00032$\u0010\b\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u00060\u0005H\u0080@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0011\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m29992d2 = {"OutputT", "Lln/o;", "worker", BuildConfig.FLAVOR, "renderKey", "Lln/h;", "Lln/r;", BuildConfig.FLAVOR, "actionSink", BuildConfig.FLAVOR, "d", "(Lln/o;Ljava/lang/String;Lln/h;Leu/b;)Ljava/lang/Object;", "T", "Ldv/h;", "c", "(Lln/o;)Ldv/h;", "key", "b", "(Lln/o;Ljava/lang/String;)Ljava/lang/String;", "wf1-workflow-core"}, m29993k = 5, m29994mv = {1, 6, 0}, m29996xi = 48, m29997xs = "com/squareup/workflow1/Workflows")
public final /* synthetic */ class C7617a0 {

    /* JADX INFO: renamed from: ln.a0$a */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"OutputT", "Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
    @InterfaceC6009f(m26365c = "com.squareup.workflow1.Workflows__WorkerWorkflowKt$runWorker$2", m26366f = "WorkerWorkflow.kt", m26367l = {78}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f29045t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC7633o<OutputT> f29046u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC7626h<AbstractC7636r<? super InterfaceC7633o<? extends OutputT>, Integer, ? extends OutputT>> f29047v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f29048w;

        /* JADX INFO: Add missing generic type declarations: [OutputT] */
        /* JADX INFO: renamed from: ln.a0$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"OutputT", "output", "Lln/r;", "Lln/o;", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;)Lln/r;"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class C14133a<OutputT> extends AbstractC7267m implements Function1<OutputT, AbstractC7636r<? super InterfaceC7633o<? extends OutputT>, Integer, ? extends OutputT>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC7633o<OutputT> f29049i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f29050j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14133a(InterfaceC7633o<? extends OutputT> interfaceC7633o, String str) {
                super(1);
                this.f29049i = interfaceC7633o;
                this.f29050j = str;
            }

            @Override // p638kotlin.jvm.functions.Function1
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC7636r<InterfaceC7633o<? extends OutputT>, Integer, OutputT> invoke(OutputT outputt) {
                return new C7618b(this.f29049i, this.f29050j, outputt);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC7633o<? extends OutputT> interfaceC7633o, InterfaceC7626h<? super AbstractC7636r<? super InterfaceC7633o<? extends OutputT>, Integer, ? extends OutputT>> interfaceC7626h, String str, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f29046u = interfaceC7633o;
            this.f29047v = interfaceC7626h;
            this.f29048w = str;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f29046u, this.f29047v, this.f29048w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f29045t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM31527c = C7617a0.m31527c(this.f29046u);
                InterfaceC7626h<AbstractC7636r<? super InterfaceC7633o<? extends OutputT>, Integer, ? extends OutputT>> interfaceC7626h = this.f29047v;
                C14133a c14133a = new C14133a(this.f29046u, this.f29048w);
                this.f29045t = 1;
                if (C7641w.m31620i(interfaceC3920hM31527c, interfaceC7626h, c14133a, this) == objM24843e) {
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

    /* JADX INFO: renamed from: b */
    public static final String m31526b(InterfaceC7633o<?> interfaceC7633o, String str) {
        String string = interfaceC7633o.toString();
        if (StringsKt.m30512p0(str)) {
            return string;
        }
        return string + ':' + str;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> InterfaceC3920h<T> m31527c(InterfaceC7633o<? extends T> interfaceC7633o) {
        InterfaceC3920h<? extends T> interfaceC3920hRun = interfaceC7633o.run();
        if (interfaceC3920hRun != null) {
            return interfaceC3920hRun;
        }
        throw new NullPointerException("Worker " + interfaceC7633o + " returned a null Flow. If this is a test mock, make sure you mock the run() method!");
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static final <OutputT> Object m31528d(@NotNull InterfaceC7633o<? extends OutputT> interfaceC7633o, @NotNull String str, @NotNull InterfaceC7626h<? super AbstractC7636r<? super InterfaceC7633o<? extends OutputT>, Integer, ? extends OutputT>> interfaceC7626h, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(new CoroutineName(m31526b(interfaceC7633o, str)), new a(interfaceC7633o, interfaceC7626h, str, null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }
}
