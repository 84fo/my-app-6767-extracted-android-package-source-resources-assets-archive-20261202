package cv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p019av.C0992j;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: cv.o */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"E", "Lcv/y;", "element", "Lcv/k;", BuildConfig.FLAVOR, "a", "(Lcv/y;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/channels/ChannelsKt")
public final /* synthetic */ class C3475o {

    /* JADX INFO: renamed from: cv.o$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lcv/k;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Lcv/k;"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", m26366f = "Channels.kt", m26367l = {39}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C3471k<? extends Unit>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f15118t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f15119u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC3485y<E> f15120v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ E f15121w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3485y<? super E> interfaceC3485y, E e10, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f15120v = interfaceC3485y;
            this.f15121w = e10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f15120v, this.f15121w, interfaceC4681b);
            aVar.f15119u = obj;
            return aVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C3471k<Unit>> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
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
            Object objM52691b;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f15118t;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC3485y<E> interfaceC3485y = this.f15120v;
                    E e10 = this.f15121w;
                    C13946n.Companion companion = C13946n.INSTANCE;
                    this.f15118t = 1;
                    if (interfaceC3485y.mo18425m(e10, this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                objM52691b = C13946n.m52691b(Unit.f28062a);
            } catch (Throwable th2) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            return C3471k.m18502b(C13946n.m52697h(objM52691b) ? C3471k.INSTANCE.m18514c(Unit.f28062a) : C3471k.INSTANCE.m18512a(C13946n.m52694e(objM52691b)));
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C3471k<? extends Unit>> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C3471k<Unit>>) interfaceC4681b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <E> Object m18532a(@NotNull InterfaceC3485y<? super E> interfaceC3485y, E e10) {
        Object objMo18441v = interfaceC3485y.mo18441v(e10);
        if (objMo18441v instanceof C3471k.c) {
            return ((C3471k) C0992j.m5717b(null, new a(interfaceC3485y, e10, null), 1, null)).getHolder();
        }
        return C3471k.INSTANCE.m18514c(Unit.f28062a);
    }
}
