package p087dv;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.network.core.HttpStatusCode;
import cv.C3471k;
import cv.C3480t;
import cv.InterfaceC3482v;
import cv.InterfaceC3484x;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import kotlin.C4702o;
import kotlin.C4707t;
import org.jetbrains.annotations.NotNull;
import p019av.C0971e3;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p157gv.C6026e0;
import p231jv.C6923c;
import p231jv.C6931k;
import p369pu.InterfaceC10125n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7248b0;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.time.C7321a;

/* JADX INFO: renamed from: dv.q */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a9\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\u0005\u001a-\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u0005¨\u0006\u000e"}, m29992d2 = {"T", "Ldv/h;", BuildConfig.FLAVOR, "timeoutMillis", "b", "(Ldv/h;J)Ldv/h;", "Lkotlin/Function1;", "timeoutMillisSelector", "d", "(Ldv/h;Lkotlin/jvm/functions/Function1;)Ldv/h;", "Lkotlin/time/a;", "timeout", "e", "f", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3938q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.q$a */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"T", "Lav/p0;", "Ldv/i;", "downstream", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", m26366f = "Delay.kt", m26367l = {215, 415}, m26368m = "invokeSuspend")
    public static final class a<T> extends AbstractC6016m implements InterfaceC10125n<InterfaceC1021p0, InterfaceC3922i<? super T>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f16594t;

        /* JADX INFO: renamed from: u */
        public Object f16595u;

        /* JADX INFO: renamed from: v */
        public int f16596v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f16597w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f16598x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ Function1<T, Long> f16599y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ InterfaceC3920h<T> f16600z;

        /* JADX INFO: renamed from: dv.q$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", m26366f = "Delay.kt", m26367l = {226}, m26368m = "invokeSuspend")
        public static final class C14047a extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f16601t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ InterfaceC3922i<T> f16602u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C7250c0<Object> f16603v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14047a(InterfaceC3922i<? super T> interfaceC3922i, C7250c0<Object> c7250c0, InterfaceC4681b<? super C14047a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f16602u = interfaceC3922i;
                this.f16603v = c7250c0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new C14047a(this.f16602u, this.f16603v, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f16601t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC3922i<T> interfaceC3922i = this.f16602u;
                    C6026e0 c6026e0 = C4707t.f18965a;
                    T t8 = this.f16603v.f28156a;
                    if (t8 == c6026e0) {
                        t8 = null;
                    }
                    this.f16601t = 1;
                    if (interfaceC3922i.emit(t8, this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                this.f16603v.f28156a = null;
                return Unit.f28062a;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C14047a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: dv.q$a$b */
        @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"Lcv/k;", BuildConfig.FLAVOR, "value", BuildConfig.FLAVOR, "<anonymous>", "(Lcv/k;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2", m26366f = "Delay.kt", m26367l = {236}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<C3471k<? extends Object>, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public Object f16604t;

            /* JADX INFO: renamed from: u */
            public int f16605u;

            /* JADX INFO: renamed from: v */
            public /* synthetic */ Object f16606v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ C7250c0<Object> f16607w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ InterfaceC3922i<T> f16608x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(C7250c0<Object> c7250c0, InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f16607w = c7250c0;
                this.f16608x = interfaceC3922i;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                b bVar = new b(this.f16607w, this.f16608x, interfaceC4681b);
                bVar.f16606v = obj;
                return bVar;
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(C3471k<? extends Object> c3471k, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return m20066m(c3471k.getHolder(), interfaceC4681b);
            }

            /* JADX WARN: Type inference failed for: r7v6, types: [T, gv.e0] */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to dv.q$a$b for r6v1 'this'  eu.b
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // gu.AbstractC6004a
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = p140fu.C5447c.m24843e()
                    int r1 = r6.f16605u
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r0 = r6.f16604t
                    kotlin.jvm.internal.c0 r0 = (p638kotlin.jvm.internal.C7250c0) r0
                    p634zt.C13947o.m52701b(r7)
                    goto L4f
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1b:
                    p634zt.C13947o.m52701b(r7)
                    java.lang.Object r7 = r6.f16606v
                    cv.k r7 = (cv.C3471k) r7
                    java.lang.Object r7 = r7.getHolder()
                    kotlin.jvm.internal.c0<java.lang.Object> r1 = r6.f16607w
                    boolean r3 = r7 instanceof cv.C3471k.c
                    if (r3 != 0) goto L2e
                    r1.f28156a = r7
                L2e:
                    dv.i<T> r4 = r6.f16608x
                    if (r3 == 0) goto L56
                    java.lang.Throwable r3 = cv.C3471k.m18505e(r7)
                    if (r3 != 0) goto L55
                    T r3 = r1.f28156a
                    if (r3 == 0) goto L50
                    gv.e0 r5 = kotlin.C4707t.f18965a
                    if (r3 != r5) goto L41
                    r3 = 0
                L41:
                    r6.f16606v = r7
                    r6.f16604t = r1
                    r6.f16605u = r2
                    java.lang.Object r7 = r4.emit(r3, r6)
                    if (r7 != r0) goto L4e
                    return r0
                L4e:
                    r0 = r1
                L4f:
                    r1 = r0
                L50:
                    gv.e0 r7 = kotlin.C4707t.f18967c
                    r1.f28156a = r7
                    goto L56
                L55:
                    throw r3
                L56:
                    kotlin.Unit r7 = p638kotlin.Unit.f28062a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: p087dv.C3938q.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: renamed from: m */
            public final Object m20066m(Object obj, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(C3471k.m18502b(obj), interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: dv.q$a$c */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lcv/v;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Lcv/v;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", m26366f = "Delay.kt", m26367l = {MlKitException.CODE_SCANNER_TASK_IN_PROGRESS}, m26368m = "invokeSuspend")
        public static final class c extends AbstractC6016m implements Function2<InterfaceC3482v<? super Object>, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f16609t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f16610u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ InterfaceC3920h<T> f16611v;

            /* JADX INFO: renamed from: dv.q$a$c$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            public static final class C14048a<T> implements InterfaceC3922i {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC3482v<Object> f16612a;

                /* JADX INFO: renamed from: dv.q$a$c$a$a, reason: collision with other inner class name */
                @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
                @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1", m26366f = "Delay.kt", m26367l = {MlKitException.CODE_SCANNER_TASK_IN_PROGRESS}, m26368m = "emit")
                public static final class C14049a extends AbstractC6007d {

                    /* JADX INFO: renamed from: t */
                    public /* synthetic */ Object f16613t;

                    /* JADX INFO: renamed from: u */
                    public final /* synthetic */ C14048a<T> f16614u;

                    /* JADX INFO: renamed from: v */
                    public int f16615v;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C14049a(C14048a<? super T> c14048a, InterfaceC4681b<? super C14049a> interfaceC4681b) {
                        super(interfaceC4681b);
                        this.f16614u = c14048a;
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) {
                        this.f16613t = obj;
                        this.f16615v |= Integer.MIN_VALUE;
                        return this.f16614u.emit(null, this);
                    }
                }

                public C14048a(InterfaceC3482v<Object> interfaceC3482v) {
                    this.f16612a = interfaceC3482v;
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
                    C14049a c14049a;
                    if (interfaceC4681b instanceof C14049a) {
                        c14049a = (C14049a) interfaceC4681b;
                        int i10 = c14049a.f16615v;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c14049a.f16615v = i10 - Integer.MIN_VALUE;
                        } else {
                            c14049a = new C14049a(this, interfaceC4681b);
                        }
                    } else {
                        c14049a = new C14049a(this, interfaceC4681b);
                    }
                    Object obj = c14049a.f16613t;
                    Object objM24843e = C5447c.m24843e();
                    int i11 = c14049a.f16615v;
                    if (i11 == 0) {
                        C13947o.m52701b(obj);
                        InterfaceC3482v<Object> interfaceC3482v = this.f16612a;
                        if (t8 == null) {
                            t8 = (T) C4707t.f18965a;
                        }
                        c14049a.f16615v = 1;
                        if (interfaceC3482v.mo18425m(t8, c14049a) == objM24843e) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(InterfaceC3920h<? extends T> interfaceC3920h, InterfaceC4681b<? super c> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f16611v = interfaceC3920h;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                c cVar = new c(this.f16611v, interfaceC4681b);
                cVar.f16610u = obj;
                return cVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f16609t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC3482v interfaceC3482v = (InterfaceC3482v) this.f16610u;
                    InterfaceC3920h<T> interfaceC3920h = this.f16611v;
                    C14048a c14048a = new C14048a(interfaceC3482v);
                    this.f16609t = 1;
                    if (interfaceC3920h.collect(c14048a, this) == objM24843e) {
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

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC3482v<Object> interfaceC3482v, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((c) create(interfaceC3482v, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super T, Long> function1, InterfaceC3920h<? extends T> interfaceC3920h, InterfaceC4681b<? super a> interfaceC4681b) {
            super(3, interfaceC4681b);
            this.f16599y = function1;
            this.f16600z = interfaceC3920h;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0066  */
        /* JADX WARN: Code duplicated, block: B:16:0x006f  */
        /* JADX WARN: Code duplicated, block: B:18:0x0075  */
        /* JADX WARN: Code duplicated, block: B:21:0x0088  */
        /* JADX WARN: Code duplicated, block: B:23:0x008c  */
        /* JADX WARN: Code duplicated, block: B:25:0x0090  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a4 A[PHI: r1 r5 r6 r7
          0x00a4: PHI (r1v3 kotlin.jvm.internal.b0) = (r1v5 kotlin.jvm.internal.b0), (r1v7 kotlin.jvm.internal.b0), (r1v7 kotlin.jvm.internal.b0) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
          0x00a4: PHI (r5v3 kotlin.jvm.internal.c0) = (r5v5 kotlin.jvm.internal.c0), (r5v6 kotlin.jvm.internal.c0), (r5v6 kotlin.jvm.internal.c0) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
          0x00a4: PHI (r6v2 cv.x) = (r6v4 cv.x), (r6v5 cv.x), (r6v5 cv.x) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]
          0x00a4: PHI (r7v2 dv.i) = (r7v4 dv.i), (r7v5 dv.i), (r7v5 dv.i) binds: [B:29:0x00a2, B:15:0x006d, B:22:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        /* JADX WARN: Code duplicated, block: B:39:0x00e5  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
        
            if (r7.emit(r15, r14) == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00e2, code lost:
        
            if (r7.m29065o(r14) == r0) goto L38;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e2 -> B:7:0x001e). Please report as a decompilation issue!!! */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C7250c0 c7250c0;
            InterfaceC3922i interfaceC3922i;
            InterfaceC3484x interfaceC3484x;
            C7248b0 c7248b0;
            C7248b0 c7248b1;
            C7250c0 c7250c1;
            InterfaceC3484x interfaceC3484x2;
            InterfaceC3922i interfaceC3922i2;
            C6931k c6931k;
            T t8;
            C6026e0 c6026e0;
            long jLongValue;
            T t10;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f16596v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f16597w;
                InterfaceC3922i interfaceC3922i3 = (InterfaceC3922i) this.f16598x;
                InterfaceC3484x interfaceC3484xM18541e = C3480t.m18541e(interfaceC1021p0, null, 0, new c(this.f16600z, null), 3, null);
                c7250c0 = new C7250c0();
                interfaceC3922i = interfaceC3922i3;
                interfaceC3484x = interfaceC3484xM18541e;
                if (c7250c0.f28156a != C4707t.f18967c) {
                    return Unit.f28062a;
                }
                c7248b0 = new C7248b0();
                t8 = c7250c0.f28156a;
                if (t8 != null) {
                    Function1<T, Long> function1 = this.f16599y;
                    c6026e0 = C4707t.f18965a;
                    if (t8 == c6026e0) {
                        t8 = null;
                    }
                    jLongValue = function1.invoke(t8).longValue();
                    c7248b0.f28155a = jLongValue;
                    if (jLongValue < 0) {
                        throw new IllegalArgumentException("Debounce timeout should not be negative");
                    }
                    if (jLongValue != 0) {
                        c7248b1 = c7248b0;
                        c7250c1 = c7250c0;
                        interfaceC3484x2 = interfaceC3484x;
                        interfaceC3922i2 = interfaceC3922i;
                        c6931k = new C6931k(getContext());
                        if (c7250c1.f28156a != null) {
                            C6923c.m29040a(c6931k, c7248b1.f28155a, new C14047a(interfaceC3922i2, c7250c1, null));
                        }
                        c6931k.mo29043b(interfaceC3484x2.mo18368B(), new b(c7250c1, interfaceC3922i2, null));
                        this.f16597w = interfaceC3922i2;
                        this.f16598x = interfaceC3484x2;
                        this.f16594t = c7250c1;
                        this.f16595u = null;
                        this.f16596v = 2;
                    } else {
                        t10 = c7250c0.f28156a;
                        if (t10 == c6026e0) {
                            t10 = null;
                        }
                        this.f16597w = interfaceC3922i;
                        this.f16598x = interfaceC3484x;
                        this.f16594t = c7250c0;
                        this.f16595u = c7248b0;
                        this.f16596v = 1;
                    }
                } else {
                    c7248b1 = c7248b0;
                    c7250c1 = c7250c0;
                    interfaceC3484x2 = interfaceC3484x;
                    interfaceC3922i2 = interfaceC3922i;
                    c6931k = new C6931k(getContext());
                    if (c7250c1.f28156a != null) {
                        C6923c.m29040a(c6931k, c7248b1.f28155a, new C14047a(interfaceC3922i2, c7250c1, null));
                    }
                    c6931k.mo29043b(interfaceC3484x2.mo18368B(), new b(c7250c1, interfaceC3922i2, null));
                    this.f16597w = interfaceC3922i2;
                    this.f16598x = interfaceC3484x2;
                    this.f16594t = c7250c1;
                    this.f16595u = null;
                    this.f16596v = 2;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                c7248b0 = (C7248b0) this.f16595u;
                c7250c0 = (C7250c0) this.f16594t;
                interfaceC3484x = (InterfaceC3484x) this.f16598x;
                interfaceC3922i = (InterfaceC3922i) this.f16597w;
                C13947o.m52701b(obj);
                c7250c0.f28156a = null;
                c7248b1 = c7248b0;
                c7250c1 = c7250c0;
                interfaceC3484x2 = interfaceC3484x;
                interfaceC3922i2 = interfaceC3922i;
                c6931k = new C6931k(getContext());
                if (c7250c1.f28156a != null) {
                    C6923c.m29040a(c6931k, c7248b1.f28155a, new C14047a(interfaceC3922i2, c7250c1, null));
                }
                c6931k.mo29043b(interfaceC3484x2.mo18368B(), new b(c7250c1, interfaceC3922i2, null));
                this.f16597w = interfaceC3922i2;
                this.f16598x = interfaceC3484x2;
                this.f16594t = c7250c1;
                this.f16595u = null;
                this.f16596v = 2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c7250c1 = (C7250c0) this.f16594t;
                interfaceC3484x2 = (InterfaceC3484x) this.f16598x;
                interfaceC3922i2 = (InterfaceC3922i) this.f16597w;
                C13947o.m52701b(obj);
            }
            interfaceC3922i = interfaceC3922i2;
            interfaceC3484x = interfaceC3484x2;
            c7250c0 = c7250c1;
            if (c7250c0.f28156a != C4707t.f18967c) {
                return Unit.f28062a;
            }
            c7248b0 = new C7248b0();
            t8 = c7250c0.f28156a;
            if (t8 != null) {
                Function1<T, Long> function2 = this.f16599y;
                c6026e0 = C4707t.f18965a;
                if (t8 == c6026e0) {
                    t8 = null;
                }
                jLongValue = function2.invoke(t8).longValue();
                c7248b0.f28155a = jLongValue;
                if (jLongValue < 0) {
                    throw new IllegalArgumentException("Debounce timeout should not be negative");
                }
                if (jLongValue != 0) {
                    c7248b1 = c7248b0;
                    c7250c1 = c7250c0;
                    interfaceC3484x2 = interfaceC3484x;
                    interfaceC3922i2 = interfaceC3922i;
                    c6931k = new C6931k(getContext());
                    if (c7250c1.f28156a != null) {
                        C6923c.m29040a(c6931k, c7248b1.f28155a, new C14047a(interfaceC3922i2, c7250c1, null));
                    }
                    c6931k.mo29043b(interfaceC3484x2.mo18368B(), new b(c7250c1, interfaceC3922i2, null));
                    this.f16597w = interfaceC3922i2;
                    this.f16598x = interfaceC3484x2;
                    this.f16594t = c7250c1;
                    this.f16595u = null;
                    this.f16596v = 2;
                } else {
                    t10 = c7250c0.f28156a;
                    if (t10 == c6026e0) {
                        t10 = null;
                    }
                    this.f16597w = interfaceC3922i;
                    this.f16598x = interfaceC3484x;
                    this.f16594t = c7250c0;
                    this.f16595u = c7248b0;
                    this.f16596v = 1;
                }
            } else {
                c7248b1 = c7248b0;
                c7250c1 = c7250c0;
                interfaceC3484x2 = interfaceC3484x;
                interfaceC3922i2 = interfaceC3922i;
                c6931k = new C6931k(getContext());
                if (c7250c1.f28156a != null) {
                    C6923c.m29040a(c6931k, c7248b1.f28155a, new C14047a(interfaceC3922i2, c7250c1, null));
                }
                c6931k.mo29043b(interfaceC3484x2.mo18368B(), new b(c7250c1, interfaceC3922i2, null));
                this.f16597w = interfaceC3922i2;
                this.f16598x = interfaceC3484x2;
                this.f16594t = c7250c1;
                this.f16595u = null;
                this.f16596v = 2;
            }
            return objM24843e;
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar = new a(this.f16599y, this.f16600z, interfaceC4681b);
            aVar.f16597w = interfaceC1021p0;
            aVar.f16598x = interfaceC3922i;
            return aVar.invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.q$b */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"T", "Lav/p0;", "Ldv/i;", "downStream", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1", m26366f = "Delay.kt", m26367l = {HttpStatusCode.PAYLOAD_TOO_LARGE_413}, m26368m = "invokeSuspend")
    public static final class b<T> extends AbstractC6016m implements InterfaceC10125n<InterfaceC1021p0, InterfaceC3922i<? super T>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public long f16616t;

        /* JADX INFO: renamed from: u */
        public int f16617u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f16618v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f16619w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ long f16620x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ InterfaceC3920h<T> f16621y;

        /* JADX INFO: renamed from: dv.q$b$a */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "Lcv/k;", "value", BuildConfig.FLAVOR, "<anonymous>", "(Lcv/k;)Z"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1", m26366f = "Delay.kt", m26367l = {395}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<C3471k<? extends T>, InterfaceC4681b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t */
            public int f16622t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f16623u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ InterfaceC3922i<T> f16624v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f16624v = interfaceC3922i;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(this.f16624v, interfaceC4681b);
                aVar.f16623u = obj;
                return aVar;
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                return m20069m(((C3471k) obj).getHolder(), interfaceC4681b);
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to dv.q$b$a for r4v1 'this'  eu.b
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // gu.AbstractC6004a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = p140fu.C5447c.m24843e()
                    int r1 = r4.f16622t
                    r2 = 1
                    if (r1 == 0) goto L19
                    if (r1 != r2) goto L11
                    java.lang.Object r0 = r4.f16623u
                    p634zt.C13947o.m52701b(r5)
                    goto L36
                L11:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L19:
                    p634zt.C13947o.m52701b(r5)
                    java.lang.Object r5 = r4.f16623u
                    cv.k r5 = (cv.C3471k) r5
                    java.lang.Object r5 = r5.getHolder()
                    dv.i<T> r1 = r4.f16624v
                    boolean r3 = r5 instanceof cv.C3471k.c
                    if (r3 != 0) goto L37
                    r4.f16623u = r5
                    r4.f16622t = r2
                    java.lang.Object r1 = r1.emit(r5, r4)
                    if (r1 != r0) goto L35
                    return r0
                L35:
                    r0 = r5
                L36:
                    r5 = r0
                L37:
                    boolean r0 = r5 instanceof cv.C3471k.Closed
                    if (r0 == 0) goto L49
                    java.lang.Throwable r5 = cv.C3471k.m18505e(r5)
                    if (r5 != 0) goto L48
                    r5 = 0
                    java.lang.Boolean r5 = gu.C6005b.m26361a(r5)
                    return r5
                L48:
                    throw r5
                L49:
                    java.lang.Boolean r5 = gu.C6005b.m26361a(r2)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: p087dv.C3938q.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: renamed from: m */
            public final Object m20069m(Object obj, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                return ((a) create(C3471k.m18502b(obj), interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: dv.q$b$b, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0001\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2", m26366f = "Delay.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class C14050b extends AbstractC6016m implements Function1<InterfaceC4681b<?>, Object> {

            /* JADX INFO: renamed from: t */
            public int f16625t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ long f16626u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14050b(long j10, InterfaceC4681b<? super C14050b> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f16626u = j10;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new C14050b(this.f16626u, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f16625t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                throw new C0971e3("Timed out waiting for " + ((Object) C7321a.m30660R(this.f16626u)));
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<?> interfaceC4681b) {
                return ((C14050b) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(long j10, InterfaceC3920h<? extends T> interfaceC3920h, InterfaceC4681b<? super b> interfaceC4681b) {
            super(3, interfaceC4681b);
            this.f16620x = j10;
            this.f16621y = interfaceC3920h;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0076 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x007f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0074 -> B:14:0x0077). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r9.f16617u
                r2 = 1
                r3 = 0
                if (r1 == 0) goto L22
                if (r1 != r2) goto L1a
                long r4 = r9.f16616t
                java.lang.Object r1 = r9.f16619w
                cv.x r1 = (cv.InterfaceC3484x) r1
                java.lang.Object r6 = r9.f16618v
                dv.i r6 = (p087dv.InterfaceC3922i) r6
                p634zt.C13947o.m52701b(r10)
                goto L77
            L1a:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L22:
                p634zt.C13947o.m52701b(r10)
                java.lang.Object r10 = r9.f16618v
                av.p0 r10 = (p019av.InterfaceC1021p0) r10
                java.lang.Object r1 = r9.f16619w
                dv.i r1 = (p087dv.InterfaceC3922i) r1
                long r4 = r9.f16620x
                kotlin.time.a$a r6 = p638kotlin.time.C7321a.INSTANCE
                long r6 = r6.m30683b()
                int r4 = p638kotlin.time.C7321a.m30667k(r4, r6)
                if (r4 <= 0) goto L82
                dv.h<T> r4 = r9.f16621y
                r5 = 0
                r6 = 2
                dv.h r4 = p087dv.C3924j.m20002c(r4, r5, r3, r6, r3)
                cv.x r10 = p087dv.C3924j.m19985G(r4, r10)
                long r4 = r9.f16620x
                r6 = r1
                r1 = r10
            L4b:
                jv.k r10 = new jv.k
                kotlin.coroutines.CoroutineContext r7 = r9.getContext()
                r10.<init>(r7)
                jv.h r7 = r1.mo18368B()
                dv.q$b$a r8 = new dv.q$b$a
                r8.<init>(r6, r3)
                r10.mo29043b(r7, r8)
                dv.q$b$b r7 = new dv.q$b$b
                r7.<init>(r4, r3)
                p231jv.C6923c.m29041b(r10, r4, r7)
                r9.f16618v = r6
                r9.f16619w = r1
                r9.f16616t = r4
                r9.f16617u = r2
                java.lang.Object r10 = r10.m29065o(r9)
                if (r10 != r0) goto L77
                return r0
            L77:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 != 0) goto L4b
                kotlin.Unit r10 = p638kotlin.Unit.f28062a
                return r10
            L82:
                av.e3 r10 = new av.e3
                java.lang.String r0 = "Timed out immediately"
                r10.<init>(r0)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: p087dv.C3938q.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            b bVar = new b(this.f16620x, this.f16621y, interfaceC4681b);
            bVar.f16618v = interfaceC1021p0;
            bVar.f16619w = interfaceC3922i;
            return bVar.invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC3920h<T> m20059b(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, final long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? interfaceC3920h : m20061d(interfaceC3920h, new Function1() { // from class: dv.p
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Long.valueOf(C3938q.m20060c(j10, obj));
                }
            });
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    /* JADX INFO: renamed from: c */
    public static final long m20060c(long j10, Object obj) {
        return j10;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC3920h<T> m20061d(InterfaceC3920h<? extends T> interfaceC3920h, Function1<? super T, Long> function1) {
        return C4702o.m22277b(new a(function1, interfaceC3920h, null));
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC3920h<T> m20062e(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, long j10) {
        return m20063f(interfaceC3920h, j10);
    }

    /* JADX INFO: renamed from: f */
    public static final <T> InterfaceC3920h<T> m20063f(InterfaceC3920h<? extends T> interfaceC3920h, long j10) {
        return C4702o.m22277b(new b(j10, interfaceC3920h, null));
    }
}
