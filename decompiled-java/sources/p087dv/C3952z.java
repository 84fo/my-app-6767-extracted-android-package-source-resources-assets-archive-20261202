package p087dv;

import com.github.luben.zstd.BuildConfig;
import cv.EnumC3461a;
import cv.InterfaceC3467g;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import kotlin.AbstractC4692e;
import org.jetbrains.annotations.NotNull;
import p019av.C0987i;
import p019av.EnumC1029r0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: dv.z */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a;\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m29992d2 = {"T", "Ldv/h;", "Lav/p0;", "scope", "Ldv/m0;", "started", BuildConfig.FLAVOR, "replay", "Ldv/g0;", "d", "(Ldv/h;Lav/p0;Ldv/m0;I)Ldv/g0;", "Ldv/l0;", "b", "(Ldv/h;I)Ldv/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "upstream", "Ldv/b0;", "shared", "initialValue", "Lav/d2;", "c", "(Lav/p0;Lkotlin/coroutines/CoroutineContext;Ldv/h;Ldv/b0;Ldv/m0;Ljava/lang/Object;)Lav/d2;", "Ldv/p0;", "f", "(Ldv/h;Lav/p0;Ldv/m0;Ljava/lang/Object;)Ldv/p0;", "Ldv/c0;", "a", "(Ldv/c0;)Ldv/p0;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3952z {

    /* JADX INFO: renamed from: dv.z$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", m26366f = "Share.kt", m26367l = {210, 214, 215, 221}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f16770t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC3931m0 f16771u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC3920h<T> f16772v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC3909b0<T> f16773w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ T f16774x;

        /* JADX INFO: renamed from: dv.z$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", m26366f = "Share.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class C14053a extends AbstractC6016m implements Function2<Integer, InterfaceC4681b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: t */
            public int f16775t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ int f16776u;

            public C14053a(InterfaceC4681b<? super C14053a> interfaceC4681b) {
                super(2, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                C14053a c14053a = new C14053a(interfaceC4681b);
                c14053a.f16776u = ((Number) obj).intValue();
                return c14053a;
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Integer num, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                return m20124m(num.intValue(), interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f16775t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return C6005b.m26361a(this.f16776u > 0);
            }

            /* JADX INFO: renamed from: m */
            public final Object m20124m(int i10, InterfaceC4681b<? super Boolean> interfaceC4681b) {
                return ((C14053a) create(Integer.valueOf(i10), interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: dv.z$a$b */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/k0;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/k0;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", m26366f = "Share.kt", m26367l = {223}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<EnumC3927k0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f16777t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f16778u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ InterfaceC3920h<T> f16779v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ InterfaceC3909b0<T> f16780w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ T f16781x;

            /* JADX INFO: renamed from: dv.z$a$b$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            public /* synthetic */ class C14054a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f16782a;

                static {
                    int[] iArr = new int[EnumC3927k0.values().length];
                    try {
                        iArr[EnumC3927k0.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC3927k0.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC3927k0.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f16782a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC3920h<? extends T> interfaceC3920h, InterfaceC3909b0<T> interfaceC3909b0, T t8, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f16779v = interfaceC3920h;
                this.f16780w = interfaceC3909b0;
                this.f16781x = t8;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                b bVar = new b(this.f16779v, this.f16780w, this.f16781x, interfaceC4681b);
                bVar.f16778u = obj;
                return bVar;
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
                int i10 = this.f16777t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    int i11 = C14054a.f16782a[((EnumC3927k0) this.f16778u).ordinal()];
                    if (i11 == 1) {
                        InterfaceC3920h<T> interfaceC3920h = this.f16779v;
                        InterfaceC3922i interfaceC3922i = this.f16780w;
                        this.f16777t = 1;
                        if (interfaceC3920h.collect(interfaceC3922i, this) == objM24843e) {
                            return objM24843e;
                        }
                    } else if (i11 != 2) {
                        if (i11 != 3) {
                            throw new C13944l();
                        }
                        T t8 = this.f16781x;
                        if (t8 == C3923i0.f16556a) {
                            this.f16780w.mo19924k();
                        } else {
                            C6005b.m26361a(this.f16780w.mo19922a(t8));
                        }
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
            public final Object invoke(EnumC3927k0 enumC3927k0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(enumC3927k0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3931m0 interfaceC3931m0, InterfaceC3920h<? extends T> interfaceC3920h, InterfaceC3909b0<T> interfaceC3909b0, T t8, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f16771u = interfaceC3931m0;
            this.f16772v = interfaceC3920h;
            this.f16773w = interfaceC3909b0;
            this.f16774x = t8;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f16771u, this.f16772v, this.f16773w, this.f16774x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (p087dv.C3924j.m20009j(r8, r1, r7) == r0) goto L28;
         */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f16770t;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        C13947o.m52701b(obj);
                        InterfaceC3920h<T> interfaceC3920h = this.f16772v;
                        InterfaceC3922i interfaceC3922i = this.f16773w;
                        this.f16770t = 3;
                    } else if (i10 != 3 && i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                C13947o.m52701b(obj);
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            InterfaceC3931m0 interfaceC3931m0 = this.f16771u;
            InterfaceC3931m0.Companion aVar = InterfaceC3931m0.INSTANCE;
            if (interfaceC3931m0 != aVar.m20045a()) {
                if (this.f16771u == aVar.m20046b()) {
                    InterfaceC3937p0<Integer> interfaceC3937p0M19923f = this.f16773w.m19923f();
                    C14053a c14053a = new C14053a(null);
                    this.f16770t = 2;
                    if (C3924j.m20020u(interfaceC3937p0M19923f, c14053a, this) != objM24843e) {
                        InterfaceC3920h<T> interfaceC3920h2 = this.f16772v;
                        InterfaceC3922i interfaceC3922i2 = this.f16773w;
                        this.f16770t = 3;
                    }
                } else {
                    InterfaceC3920h interfaceC3920hM20012m = C3924j.m20012m(this.f16771u.mo20044a(this.f16773w.m19923f()));
                    b bVar = new b(this.f16772v, this.f16773w, this.f16774x, null);
                    this.f16770t = 4;
                }
                return objM24843e;
            }
            InterfaceC3920h<T> interfaceC3920h3 = this.f16772v;
            InterfaceC3922i interfaceC3922i3 = this.f16773w;
            this.f16770t = 1;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC3937p0<T> m20118a(@NotNull InterfaceC3911c0<T> interfaceC3911c0) {
        return new C3915e0(interfaceC3911c0, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX INFO: renamed from: b */
    public static final <T> C3929l0<T> m20119b(InterfaceC3920h<? extends T> interfaceC3920h, int i10) {
        AbstractC4692e abstractC4692e;
        InterfaceC3920h<T> interfaceC3920hMo19929i;
        int iM30408c = C7285d.m30408c(i10, InterfaceC3467g.INSTANCE.m18496a()) - i10;
        if (!(interfaceC3920h instanceof AbstractC4692e) || (interfaceC3920hMo19929i = (abstractC4692e = (AbstractC4692e) interfaceC3920h).mo19929i()) == null) {
            return new C3929l0<>(interfaceC3920h, iM30408c, EnumC3461a.SUSPEND, C7242e.f28124a);
        }
        int i11 = abstractC4692e.capacity;
        if (i11 != -3 && i11 != -2 && i11 != 0) {
            iM30408c = i11;
        } else if (abstractC4692e.onBufferOverflow == EnumC3461a.SUSPEND) {
            if (i11 == 0) {
                iM30408c = 0;
            }
        } else if (i10 == 0) {
            iM30408c = 1;
        } else {
            iM30408c = 0;
        }
        return new C3929l0<>(interfaceC3920hMo19929i, iM30408c, abstractC4692e.onBufferOverflow, abstractC4692e.context);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> InterfaceC0965d2 m20120c(InterfaceC1021p0 interfaceC1021p0, CoroutineContext coroutineContext, InterfaceC3920h<? extends T> interfaceC3920h, InterfaceC3909b0<T> interfaceC3909b0, InterfaceC3931m0 interfaceC3931m0, T t8) {
        return C0987i.m5703c(interfaceC1021p0, coroutineContext, Intrinsics.m30301c(interfaceC3931m0, InterfaceC3931m0.INSTANCE.m20045a()) ? EnumC1029r0.DEFAULT : EnumC1029r0.UNDISPATCHED, new a(interfaceC3931m0, interfaceC3920h, interfaceC3909b0, t8, null));
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC3919g0<T> m20121d(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull InterfaceC3931m0 interfaceC3931m0, int i10) {
        C3929l0 c3929l0M20119b = m20119b(interfaceC3920h, i10);
        InterfaceC3909b0 interfaceC3909b0M19972a = C3923i0.m19972a(i10, c3929l0M20119b.extraBufferCapacity, c3929l0M20119b.onBufferOverflow);
        return new C3913d0(interfaceC3909b0M19972a, m20120c(interfaceC1021p0, c3929l0M20119b.context, c3929l0M20119b.upstream, interfaceC3909b0M19972a, interfaceC3931m0, C3923i0.f16556a));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ InterfaceC3919g0 m20122e(InterfaceC3920h interfaceC3920h, InterfaceC1021p0 interfaceC1021p0, InterfaceC3931m0 interfaceC3931m0, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return C3924j.m19989K(interfaceC3920h, interfaceC1021p0, interfaceC3931m0, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final <T> InterfaceC3937p0<T> m20123f(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC1021p0 interfaceC1021p0, @NotNull InterfaceC3931m0 interfaceC3931m0, T t8) {
        C3929l0 c3929l0M20119b = m20119b(interfaceC3920h, 1);
        InterfaceC3911c0 interfaceC3911c0M20075a = C3941r0.m20075a(t8);
        return new C3915e0(interfaceC3911c0M20075a, m20120c(interfaceC1021p0, c3929l0M20119b.context, c3929l0M20119b.upstream, interfaceC3911c0M20075a, interfaceC3931m0, t8));
    }
}
