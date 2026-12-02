package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import kotlin.C4707t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;

/* JADX INFO: renamed from: dv.g */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BI\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u001c\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\t\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Ldv/g;", "T", "Ldv/h;", "upstream", "Lkotlin/Function1;", BuildConfig.FLAVOR, "keySelector", "Lkotlin/Function2;", BuildConfig.FLAVOR, "areEquivalent", "<init>", "(Ldv/h;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "a", "Ldv/h;", "b", "Lkotlin/jvm/functions/Function1;", "c", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3918g<T> implements InterfaceC3920h<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<T> upstream;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<T, Object> keySelector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function2<Object, Object, Boolean> areEquivalent;

    /* JADX INFO: renamed from: dv.g$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<T> implements InterfaceC3922i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C3918g<T> f16530a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7250c0<Object> f16531b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC3922i<T> f16532c;

        /* JADX INFO: renamed from: dv.g$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", m26366f = "Distinct.kt", m26367l = {73}, m26368m = "emit")
        public static final class C14044a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public /* synthetic */ Object f16533t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ a<T> f16534u;

            /* JADX INFO: renamed from: v */
            public int f16535v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14044a(a<? super T> aVar, InterfaceC4681b<? super C14044a> interfaceC4681b) {
                super(interfaceC4681b);
                this.f16534u = aVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16533t = obj;
                this.f16535v |= Integer.MIN_VALUE;
                return this.f16534u.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C3918g<T> c3918g, C7250c0<Object> c7250c0, InterfaceC3922i<? super T> interfaceC3922i) {
            this.f16530a = c3918g;
            this.f16531b = c7250c0;
            this.f16532c = interfaceC3922i;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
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
        @Override // p087dv.InterfaceC3922i
        public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            C14044a c14044a;
            if (interfaceC4681b instanceof C14044a) {
                c14044a = (C14044a) interfaceC4681b;
                int i10 = c14044a.f16535v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c14044a.f16535v = i10 - Integer.MIN_VALUE;
                } else {
                    c14044a = new C14044a(this, interfaceC4681b);
                }
            } else {
                c14044a = new C14044a(this, interfaceC4681b);
            }
            Object obj = c14044a.f16533t;
            Object objM24843e = C5447c.m24843e();
            int i11 = c14044a.f16535v;
            if (i11 == 0) {
                C13947o.m52701b(obj);
                T t10 = (T) this.f16530a.keySelector.invoke(t8);
                Object obj2 = this.f16531b.f28156a;
                if (obj2 != C4707t.f18965a && this.f16530a.areEquivalent.invoke(obj2, t10).booleanValue()) {
                    return Unit.f28062a;
                }
                this.f16531b.f28156a = t10;
                InterfaceC3922i<T> interfaceC3922i = this.f16532c;
                c14044a.f16535v = 1;
                if (interfaceC3922i.emit(t8, c14044a) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3918g(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull Function1<? super T, ? extends Object> function1, @NotNull Function2<Object, Object, Boolean> function2) {
        this.upstream = interfaceC3920h;
        this.keySelector = function1;
        this.areEquivalent = function2;
    }

    @Override // p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        C7250c0 c7250c0 = new C7250c0();
        c7250c0.f28156a = (T) C4707t.f18965a;
        Object objCollect = this.upstream.collect(new a(this, c7250c0, interfaceC3922i), interfaceC4681b);
        return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
    }
}
