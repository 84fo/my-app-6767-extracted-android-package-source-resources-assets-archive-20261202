package p006a5;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p019av.C0987i;
import p019av.C0992j;
import p019av.C1050w1;
import p019av.C1060z;
import p019av.EnumC1029r0;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1052x;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.coroutines.InterfaceC7241d;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a5.r */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a9\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"T", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, "block", "a", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "room-runtime"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0094r {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: a5.r$a */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"T", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1", m26366f = "RunBlockingUninterruptible.android.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a<T> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> {

        /* JADX INFO: renamed from: t */
        public int f307t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f308u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> f309v;

        /* JADX INFO: renamed from: a5.r$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$1", m26366f = "RunBlockingUninterruptible.android.kt", m26367l = {52}, m26368m = "invokeSuspend")
        public static final class C13973a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f310t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f311u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ InterfaceC1052x<T> f312v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> f313w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C13973a(InterfaceC1052x<T> interfaceC1052x, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2, InterfaceC4681b<? super C13973a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f312v = interfaceC1052x;
                this.f313w = function2;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                C13973a c13973a = new C13973a(this.f312v, this.f313w, interfaceC4681b);
                c13973a.f311u = obj;
                return c13973a;
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C13973a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                InterfaceC1052x<T> interfaceC1052x;
                Object objM52691b;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f310t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f311u;
                    InterfaceC1052x<T> interfaceC1052x2 = this.f312v;
                    Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> function2 = this.f313w;
                    try {
                        C13946n.Companion companion = C13946n.INSTANCE;
                        this.f311u = interfaceC1052x2;
                        this.f310t = 1;
                        obj = function2.invoke(interfaceC1021p0, this);
                        if (obj == objM24843e) {
                            return objM24843e;
                        }
                        interfaceC1052x = interfaceC1052x2;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC1052x = interfaceC1052x2;
                        C13946n.Companion companion2 = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1052x = (InterfaceC1052x) this.f311u;
                    try {
                        C13947o.m52701b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        C13946n.Companion companion3 = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(th));
                    }
                }
                objM52691b = C13946n.m52691b(obj);
                C1060z.m5962d(interfaceC1052x, objM52691b);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: a5.r$a$b */
        @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"T", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "androidx.room.coroutines.RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1$2", m26366f = "RunBlockingUninterruptible.android.kt", m26367l = {58}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> {

            /* JADX INFO: renamed from: t */
            public int f314t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ InterfaceC1052x<T> f315u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC1052x<T> interfaceC1052x, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f315u = interfaceC1052x;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f315u, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super T> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f314t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                InterfaceC1052x<T> interfaceC1052x = this.f315u;
                this.f314t = 1;
                Object objMo5954y = interfaceC1052x.mo5954y(this);
                return objMo5954y == objM24843e ? objM24843e : objMo5954y;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> function2, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f309v = function2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f309v, interfaceC4681b);
            aVar.f308u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super T> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f307t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            CoroutineContext.Element element = ((InterfaceC1021p0) this.f308u).getCoroutineContext().get(InterfaceC7241d.INSTANCE);
            Intrinsics.checkNotNull(element);
            InterfaceC7241d interfaceC7241d = (InterfaceC7241d) element;
            InterfaceC1052x interfaceC1052xM5961c = C1060z.m5961c(null, 1, null);
            C0987i.m5703c(C1050w1.f4445a, interfaceC7241d, EnumC1029r0.UNDISPATCHED, new C13973a(interfaceC1052xM5961c, this.f309v, null));
            while (!interfaceC1052xM5961c.mo5616d()) {
                try {
                    return C0987i.m5705e(interfaceC7241d, new b(interfaceC1052xM5961c, null));
                } catch (InterruptedException unused) {
                }
            }
            return interfaceC1052xM5961c.mo5953f();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> T m270a(@NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super T>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Thread.interrupted();
        return (T) C0992j.m5717b(null, new a(block, null), 1, null);
    }
}
