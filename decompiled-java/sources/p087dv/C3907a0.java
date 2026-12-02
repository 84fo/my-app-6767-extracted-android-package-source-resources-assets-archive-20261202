package p087dv;

import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.C7266l;

/* JADX INFO: renamed from: dv.a0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001aG\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0005¢\u0006\u0004\b\t\u0010\n\u001a]\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u000b*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\f\u001a\u00028\u00012*\b\u0001\u0010\u000e\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00000\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {BuildConfig.FLAVOR, "T", "Ldv/h;", "a", "(Ldv/h;)Ldv/h;", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, "action", "b", "(Ldv/h;Lkotlin/jvm/functions/Function2;)Ldv/h;", "R", "initial", "Lkotlin/Function3;", "operation", "c", "(Ldv/h;Ljava/lang/Object;Lpu/n;)Ldv/h;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3907a0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.a0$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<T> implements InterfaceC3920h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f16477a;

        /* JADX INFO: renamed from: dv.a0$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class C14040a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f16478a;

            /* JADX INFO: renamed from: dv.a0$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", m26366f = "Transform.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE}, m26368m = "emit")
            public static final class C14041a extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f16479t;

                /* JADX INFO: renamed from: u */
                public int f16480u;

                public C14041a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f16479t = obj;
                    this.f16480u |= Integer.MIN_VALUE;
                    return C14040a.this.emit(null, this);
                }
            }

            public C14040a(InterfaceC3922i interfaceC3922i) {
                this.f16478a = interfaceC3922i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p087dv.InterfaceC3922i
            public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C14041a c14041a;
                if (interfaceC4681b instanceof C14041a) {
                    c14041a = (C14041a) interfaceC4681b;
                    int i10 = c14041a.f16480u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14041a.f16480u = i10 - Integer.MIN_VALUE;
                    } else {
                        c14041a = new C14041a(interfaceC4681b);
                    }
                } else {
                    c14041a = new C14041a(interfaceC4681b);
                }
                Object obj = c14041a.f16479t;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14041a.f16480u;
                if (i11 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC3922i interfaceC3922i = this.f16478a;
                    if (t8 != null) {
                        c14041a.f16480u = 1;
                        if (interfaceC3922i.emit(t8, c14041a) == objM24843e) {
                            return objM24843e;
                        }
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

        public a(InterfaceC3920h interfaceC3920h) {
            this.f16477a = interfaceC3920h;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i interfaceC3922i, InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f16477a.collect(new C14040a(interfaceC3922i), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.a0$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b<T> implements InterfaceC3920h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f16482a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function2 f16483b;

        /* JADX INFO: renamed from: dv.a0$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f16484a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Function2 f16485b;

            /* JADX INFO: renamed from: dv.a0$b$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", m26366f = "Transform.kt", m26367l = {RequestError.RESPONSE_CODE_FAILURE, 51}, m26368m = "emit")
            public static final class C14042a extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f16486t;

                /* JADX INFO: renamed from: u */
                public int f16487u;

                /* JADX INFO: renamed from: w */
                public Object f16489w;

                /* JADX INFO: renamed from: x */
                public Object f16490x;

                public C14042a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f16486t = obj;
                    this.f16487u |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3922i interfaceC3922i, Function2 function2) {
                this.f16484a = interfaceC3922i;
                this.f16485b = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
            
                if (r6.emit(r2, r0) == r1) goto L22;
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p087dv.InterfaceC3922i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C14042a c14042a;
                Object obj;
                InterfaceC3922i interfaceC3922i;
                if (interfaceC4681b instanceof C14042a) {
                    c14042a = (C14042a) interfaceC4681b;
                    int i10 = c14042a.f16487u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14042a.f16487u = i10 - Integer.MIN_VALUE;
                    } else {
                        c14042a = new C14042a(interfaceC4681b);
                    }
                } else {
                    c14042a = new C14042a(interfaceC4681b);
                }
                Object obj2 = c14042a.f16486t;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14042a.f16487u;
                if (i11 != 0) {
                    if (i11 == 1) {
                        InterfaceC3922i interfaceC3922i2 = (InterfaceC3922i) c14042a.f16490x;
                        obj = c14042a.f16489w;
                        C13947o.m52701b(obj2);
                        interfaceC3922i = interfaceC3922i2;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj2);
                    }
                    return Unit.f28062a;
                }
                C13947o.m52701b(obj2);
                InterfaceC3922i interfaceC3922i3 = this.f16484a;
                Function2 function2 = this.f16485b;
                c14042a.f16489w = t8;
                c14042a.f16490x = interfaceC3922i3;
                c14042a.f16487u = 1;
                C7266l.m30386c(6);
                Object objInvoke = function2.invoke(t8, c14042a);
                C7266l.m30386c(7);
                if (objInvoke != objM24843e) {
                    obj = t8;
                    interfaceC3922i = interfaceC3922i3;
                }
                return objM24843e;
                c14042a.f16489w = null;
                c14042a.f16490x = null;
                c14042a.f16487u = 2;
            }
        }

        public b(InterfaceC3920h interfaceC3920h, Function2 function2) {
            this.f16482a = interfaceC3920h;
            this.f16483b = function2;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i interfaceC3922i, InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f16482a.collect(new a(interfaceC3922i, this.f16483b), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: dv.a0$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"dv/a0$c", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c<R> implements InterfaceC3920h<R> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f16491a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC3920h f16492b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC10125n f16493c;

        /* JADX INFO: renamed from: dv.a0$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", m26366f = "Transform.kt", m26367l = {110, 111}, m26368m = "collect")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public /* synthetic */ Object f16494t;

            /* JADX INFO: renamed from: u */
            public int f16495u;

            /* JADX INFO: renamed from: w */
            public Object f16497w;

            /* JADX INFO: renamed from: x */
            public Object f16498x;

            /* JADX INFO: renamed from: y */
            public Object f16499y;

            public a(InterfaceC4681b interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16494t = obj;
                this.f16495u |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(Object obj, InterfaceC3920h interfaceC3920h, InterfaceC10125n interfaceC10125n) {
            this.f16491a = obj;
            this.f16492b = interfaceC3920h;
            this.f16493c = interfaceC10125n;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
        
            if (r8.collect(r5, r0) == r1) goto L22;
         */
        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // p087dv.InterfaceC3920h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(InterfaceC3922i<? super R> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar;
            c<R> cVar;
            InterfaceC3922i interfaceC3922i2;
            C7250c0 c7250c0;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16495u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16495u = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC4681b);
                }
            } else {
                aVar = new a(interfaceC4681b);
            }
            Object obj = aVar.f16494t;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16495u;
            if (i11 != 0) {
                if (i11 == 1) {
                    c7250c0 = (C7250c0) aVar.f16499y;
                    InterfaceC3922i interfaceC3922i3 = (InterfaceC3922i) aVar.f16498x;
                    cVar = (c) aVar.f16497w;
                    C13947o.m52701b(obj);
                    interfaceC3922i2 = interfaceC3922i3;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            C7250c0 c7250c1 = new C7250c0();
            ?? r10 = this.f16491a;
            c7250c1.f28156a = r10;
            aVar.f16497w = this;
            aVar.f16498x = interfaceC3922i;
            aVar.f16499y = c7250c1;
            aVar.f16495u = 1;
            if (interfaceC3922i.emit(r10, aVar) != objM24843e) {
                cVar = this;
                interfaceC3922i2 = interfaceC3922i;
                c7250c0 = c7250c1;
            }
            return objM24843e;
            InterfaceC3920h interfaceC3920h = cVar.f16492b;
            d dVar = new d(c7250c0, cVar.f16493c, interfaceC3922i2);
            aVar.f16497w = null;
            aVar.f16498x = null;
            aVar.f16499y = null;
            aVar.f16495u = 2;
        }
    }

    /* JADX INFO: renamed from: dv.a0$d */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class d<T> implements InterfaceC3922i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7250c0<R> f16500a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC10125n<R, T, InterfaceC4681b<? super R>, Object> f16501b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC3922i<R> f16502c;

        /* JADX INFO: renamed from: dv.a0$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", m26366f = "Transform.kt", m26367l = {105, 106}, m26368m = "emit")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public Object f16503t;

            /* JADX INFO: renamed from: u */
            public Object f16504u;

            /* JADX INFO: renamed from: v */
            public /* synthetic */ Object f16505v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ d<T> f16506w;

            /* JADX INFO: renamed from: x */
            public int f16507x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, InterfaceC4681b<? super a> interfaceC4681b) {
                super(interfaceC4681b);
                this.f16506w = dVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16505v = obj;
                this.f16507x |= Integer.MIN_VALUE;
                return this.f16506w.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(C7250c0<R> c7250c0, InterfaceC10125n<? super R, ? super T, ? super InterfaceC4681b<? super R>, ? extends Object> interfaceC10125n, InterfaceC3922i<? super R> interfaceC3922i) {
            this.f16500a = c7250c0;
            this.f16501b = interfaceC10125n;
            this.f16502c = interfaceC3922i;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
        
            if (r7.emit((R) r8, r0) == r1) goto L22;
         */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p087dv.InterfaceC3922i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar;
            C7250c0 c7250c0;
            d<T> dVar;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16507x;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16507x = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC4681b);
                }
            } else {
                aVar = new a(this, interfaceC4681b);
            }
            Object obj = aVar.f16505v;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16507x;
            if (i11 != 0) {
                if (i11 == 1) {
                    c7250c0 = (C7250c0) aVar.f16504u;
                    dVar = (d) aVar.f16503t;
                    C13947o.m52701b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            C7250c0 c7250c1 = this.f16500a;
            InterfaceC10125n<R, T, InterfaceC4681b<? super R>, Object> interfaceC10125n = this.f16501b;
            T t10 = c7250c1.f28156a;
            aVar.f16503t = this;
            aVar.f16504u = c7250c1;
            aVar.f16507x = 1;
            Object objInvoke = interfaceC10125n.invoke((R) t10, t8, aVar);
            if (objInvoke != objM24843e) {
                obj = (T) objInvoke;
                c7250c0 = c7250c1;
                dVar = this;
            }
            return objM24843e;
            c7250c0.f28156a = (T) obj;
            InterfaceC3922i<R> interfaceC3922i = dVar.f16502c;
            T t11 = dVar.f16500a.f28156a;
            aVar.f16503t = null;
            aVar.f16504u = null;
            aVar.f16507x = 2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC3920h<T> m19917a(@NotNull InterfaceC3920h<? extends T> interfaceC3920h) {
        return new a(interfaceC3920h);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC3920h<T> m19918b(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull Function2<? super T, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
        return new b(interfaceC3920h, function2);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final <T, R> InterfaceC3920h<R> m19919c(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, R r10, @NotNull InterfaceC10125n<? super R, ? super T, ? super InterfaceC4681b<? super R>, ? extends Object> interfaceC10125n) {
        return new c(r10, interfaceC3920h, interfaceC10125n);
    }
}
