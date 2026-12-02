package kotlin;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p182hv.C6365b;
import p369pu.InterfaceC10125n;
import p634zt.C13947o;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ev.o */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002$\b\u0001\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007\u001aM\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u000020\b\u0001\u0010\u0005\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\bH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"R", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, "block", "a", "(Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "Lkotlin/Function3;", "Ldv/i;", BuildConfig.FLAVOR, "Ldv/h;", "b", "(Lpu/n;)Ldv/h;", "kotlinx-coroutines-core"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4702o {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: ev.o$a */
    @p638kotlin.Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"ev/o$a", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<R> implements InterfaceC3920h<R> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC10125n f18957a;

        public a(InterfaceC10125n interfaceC10125n) {
            this.f18957a = interfaceC10125n;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super R> interfaceC3922i, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
            Object objM22276a = C4702o.m22276a(new b(this.f18957a, interfaceC3922i, null), interfaceC4681b);
            return objM22276a == C5447c.m24843e() ? objM22276a : p638kotlin.Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ev.o$b */
    @p638kotlin.Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", m26366f = "FlowCoroutine.kt", m26367l = {47}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18958t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f18959u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC10125n<InterfaceC1021p0, InterfaceC3922i<? super R>, InterfaceC4681b<? super p638kotlin.Unit>, Object> f18960v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC3922i<R> f18961w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC10125n<? super InterfaceC1021p0, ? super InterfaceC3922i<? super R>, ? super InterfaceC4681b<? super p638kotlin.Unit>, ? extends Object> interfaceC10125n, InterfaceC3922i<? super R> interfaceC3922i, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18960v = interfaceC10125n;
            this.f18961w = interfaceC3922i;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<p638kotlin.Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            b bVar = new b(this.f18960v, this.f18961w, interfaceC4681b);
            bVar.f18959u = obj;
            return bVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(p638kotlin.Unit.f28062a);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18958t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f18959u;
                InterfaceC10125n<InterfaceC1021p0, InterfaceC3922i<? super R>, InterfaceC4681b<? super p638kotlin.Unit>, Object> interfaceC10125n = this.f18960v;
                Object obj2 = this.f18961w;
                this.f18958t = 1;
                if (interfaceC10125n.invoke(interfaceC1021p0, obj2, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return p638kotlin.Unit.f28062a;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <R> Object m22276a(@NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super R>, ? extends Object> function2, @NotNull InterfaceC4681b<? super R> interfaceC4681b) {
        C4701n c4701n = new C4701n(interfaceC4681b.getContext(), interfaceC4681b);
        Object objM27386d = C6365b.m27386d(c4701n, c4701n, function2);
        if (objM27386d == C5447c.m24843e()) {
            C6011h.m26375c(interfaceC4681b);
        }
        return objM27386d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <R> InterfaceC3920h<R> m22277b(@NotNull InterfaceC10125n<? super InterfaceC1021p0, ? super InterfaceC3922i<? super R>, ? super InterfaceC4681b<? super p638kotlin.Unit>, ? extends Object> interfaceC10125n) {
        return new a(interfaceC10125n);
    }
}
