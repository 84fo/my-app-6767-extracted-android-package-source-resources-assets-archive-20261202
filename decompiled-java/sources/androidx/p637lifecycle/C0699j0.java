package androidx.p637lifecycle;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.C1020p;
import p019av.C1025q0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1021p0;
import p140fu.C5446b;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.j0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a@\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@¢\u0006\u0004\b\t\u0010\n\u001a@\u0010\f\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Landroidx/lifecycle/l;", "Landroidx/lifecycle/l$b;", "state", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", "a", "(Landroidx/lifecycle/l;Landroidx/lifecycle/l$b;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "Landroidx/lifecycle/s;", "b", "(Landroidx/lifecycle/s;Landroidx/lifecycle/l$b;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "lifecycle-runtime"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C0699j0 {

    /* JADX INFO: renamed from: androidx.lifecycle.j0$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 0, 0})
    @InterfaceC6009f(m26365c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", m26366f = "RepeatOnLifecycle.kt", m26367l = {83}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f2999t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f3000u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC0702l f3001v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC0702l.b f3002w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> f3003x;

        /* JADX INFO: renamed from: androidx.lifecycle.j0$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 0, 0})
        @InterfaceC6009f(m26365c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", m26366f = "RepeatOnLifecycle.kt", m26367l = {161}, m26368m = "invokeSuspend", m26369v = 1)
        public static final class C13982a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: A */
            public final /* synthetic */ AbstractC0702l f3004A;

            /* JADX INFO: renamed from: B */
            public final /* synthetic */ AbstractC0702l.b f3005B;

            /* JADX INFO: renamed from: C */
            public final /* synthetic */ InterfaceC1021p0 f3006C;

            /* JADX INFO: renamed from: D */
            public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> f3007D;

            /* JADX INFO: renamed from: t */
            public Object f3008t;

            /* JADX INFO: renamed from: u */
            public Object f3009u;

            /* JADX INFO: renamed from: v */
            public Object f3010v;

            /* JADX INFO: renamed from: w */
            public Object f3011w;

            /* JADX INFO: renamed from: x */
            public Object f3012x;

            /* JADX INFO: renamed from: y */
            public Object f3013y;

            /* JADX INFO: renamed from: z */
            public int f3014z;

            /* JADX INFO: renamed from: androidx.lifecycle.j0$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
            public static final class C13983a implements InterfaceC0710p {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AbstractC0702l.a f3015a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C7250c0<InterfaceC0965d2> f3016b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC1021p0 f3017c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ AbstractC0702l.a f3018d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC1012n<Unit> f3019e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC7383a f3020f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> f3021g;

                /* JADX INFO: renamed from: androidx.lifecycle.j0$a$a$a$a, reason: collision with other inner class name */
                @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 0, 0})
                @InterfaceC6009f(m26365c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", m26366f = "RepeatOnLifecycle.kt", m26367l = {166, 110}, m26368m = "invokeSuspend", m26369v = 1)
                public static final class C13984a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                    /* JADX INFO: renamed from: t */
                    public Object f3022t;

                    /* JADX INFO: renamed from: u */
                    public Object f3023u;

                    /* JADX INFO: renamed from: v */
                    public int f3024v;

                    /* JADX INFO: renamed from: w */
                    public final /* synthetic */ InterfaceC7383a f3025w;

                    /* JADX INFO: renamed from: x */
                    public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> f3026x;

                    /* JADX INFO: renamed from: androidx.lifecycle.j0$a$a$a$a$a, reason: collision with other inner class name */
                    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 0, 0})
                    @InterfaceC6009f(m26365c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", m26366f = "RepeatOnLifecycle.kt", m26367l = {110}, m26368m = "invokeSuspend", m26369v = 1)
                    public static final class C13985a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                        /* JADX INFO: renamed from: t */
                        public int f3027t;

                        /* JADX INFO: renamed from: u */
                        public /* synthetic */ Object f3028u;

                        /* JADX INFO: renamed from: v */
                        public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> f3029v;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C13985a(Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, InterfaceC4681b<? super C13985a> interfaceC4681b) {
                            super(2, interfaceC4681b);
                            this.f3029v = function2;
                        }

                        @Override // gu.AbstractC6004a
                        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                            C13985a c13985a = new C13985a(this.f3029v, interfaceC4681b);
                            c13985a.f3028u = obj;
                            return c13985a;
                        }

                        @Override // p638kotlin.jvm.functions.Function2
                        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                            return ((C13985a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                        }

                        @Override // gu.AbstractC6004a
                        public final Object invokeSuspend(Object obj) {
                            Object objM24843e = C5447c.m24843e();
                            int i10 = this.f3027t;
                            if (i10 == 0) {
                                C13947o.m52701b(obj);
                                InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f3028u;
                                Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> function2 = this.f3029v;
                                this.f3027t = 1;
                                if (function2.invoke(interfaceC1021p0, this) == objM24843e) {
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

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C13984a(InterfaceC7383a interfaceC7383a, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, InterfaceC4681b<? super C13984a> interfaceC4681b) {
                        super(2, interfaceC4681b);
                        this.f3025w = interfaceC7383a;
                        this.f3026x = function2;
                    }

                    @Override // gu.AbstractC6004a
                    public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                        return new C13984a(this.f3025w, this.f3026x, interfaceC4681b);
                    }

                    @Override // p638kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                        return ((C13984a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                    }

                    @Override // gu.AbstractC6004a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        InterfaceC7383a interfaceC7383a;
                        Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> function2;
                        InterfaceC7383a interfaceC7383a2;
                        Throwable th2;
                        Object objM24843e = C5447c.m24843e();
                        int i10 = this.f3024v;
                        try {
                            if (i10 == 0) {
                                C13947o.m52701b(obj);
                                interfaceC7383a = this.f3025w;
                                function2 = this.f3026x;
                                this.f3022t = interfaceC7383a;
                                this.f3023u = function2;
                                this.f3024v = 1;
                                if (interfaceC7383a.mo221d(null, this) != objM24843e) {
                                }
                                return objM24843e;
                            }
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC7383a2 = (InterfaceC7383a) this.f3022t;
                                try {
                                    C13947o.m52701b(obj);
                                    Unit unit = Unit.f28062a;
                                    interfaceC7383a2.mo223f(null);
                                    return Unit.f28062a;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    interfaceC7383a2.mo223f(null);
                                    throw th2;
                                }
                            }
                            function2 = (Function2) this.f3023u;
                            InterfaceC7383a interfaceC7383a3 = (InterfaceC7383a) this.f3022t;
                            C13947o.m52701b(obj);
                            interfaceC7383a = interfaceC7383a3;
                            C13985a c13985a = new C13985a(function2, null);
                            this.f3022t = interfaceC7383a;
                            this.f3023u = null;
                            this.f3024v = 2;
                            if (C1025q0.m5917g(c13985a, this) != objM24843e) {
                                interfaceC7383a2 = interfaceC7383a;
                                Unit unit2 = Unit.f28062a;
                                interfaceC7383a2.mo223f(null);
                                return Unit.f28062a;
                            }
                            return objM24843e;
                        } catch (Throwable th4) {
                            interfaceC7383a2 = interfaceC7383a;
                            th2 = th4;
                            interfaceC7383a2.mo223f(null);
                            throw th2;
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public C13983a(AbstractC0702l.a aVar, C7250c0<InterfaceC0965d2> c7250c0, InterfaceC1021p0 interfaceC1021p0, AbstractC0702l.a aVar2, InterfaceC1012n<? super Unit> interfaceC1012n, InterfaceC7383a interfaceC7383a, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
                    this.f3015a = aVar;
                    this.f3016b = c7250c0;
                    this.f3017c = interfaceC1021p0;
                    this.f3018d = aVar2;
                    this.f3019e = interfaceC1012n;
                    this.f3020f = interfaceC7383a;
                    this.f3021g = function2;
                }

                /* JADX WARN: Type inference failed for: r9v5, types: [T, av.d2] */
                @Override // androidx.p637lifecycle.InterfaceC0710p
                /* JADX INFO: renamed from: g */
                public final void mo3605g(InterfaceC0716s interfaceC0716s, AbstractC0702l.a event) {
                    Intrinsics.checkNotNullParameter(interfaceC0716s, "<unused var>");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == this.f3015a) {
                        this.f3016b.f28156a = C0997k.m5804d(this.f3017c, null, null, new C13984a(this.f3020f, this.f3021g, null), 3, null);
                        return;
                    }
                    if (event == this.f3018d) {
                        InterfaceC0965d2 interfaceC0965d2 = this.f3016b.f28156a;
                        if (interfaceC0965d2 != null) {
                            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
                        }
                        this.f3016b.f28156a = null;
                    }
                    if (event == AbstractC0702l.a.ON_DESTROY) {
                        InterfaceC1012n<Unit> interfaceC1012n = this.f3019e;
                        C13946n.Companion companion = C13946n.INSTANCE;
                        interfaceC1012n.resumeWith(C13946n.m52691b(Unit.f28062a));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C13982a(AbstractC0702l abstractC0702l, AbstractC0702l.b bVar, InterfaceC1021p0 interfaceC1021p0, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, InterfaceC4681b<? super C13982a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f3004A = abstractC0702l;
                this.f3005B = bVar;
                this.f3006C = interfaceC1021p0;
                this.f3007D = function2;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new C13982a(this.f3004A, this.f3005B, this.f3006C, this.f3007D, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C13982a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x00af  */
            /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
            /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
            /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r4v3, types: [T, androidx.lifecycle.j0$a$a$a, java.lang.Object] */
            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C7250c0 c7250c0;
                Throwable th2;
                C7250c0 c7250c1;
                InterfaceC0965d2 interfaceC0965d2;
                InterfaceC0710p interfaceC0710p;
                InterfaceC0965d2 interfaceC0965d3;
                InterfaceC0710p interfaceC0710p2;
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f3014z;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c7250c0 = (C7250c0) this.f3009u;
                    c7250c1 = (C7250c0) this.f3008t;
                    try {
                        C13947o.m52701b(obj);
                        interfaceC0965d3 = (InterfaceC0965d2) c7250c1.f28156a;
                        if (interfaceC0965d3 != null) {
                            InterfaceC0965d2.a.m5621a(interfaceC0965d3, null, 1, null);
                        }
                        interfaceC0710p2 = (InterfaceC0710p) c7250c0.f28156a;
                        if (interfaceC0710p2 != null) {
                            this.f3004A.mo3681d(interfaceC0710p2);
                        }
                        return Unit.f28062a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        interfaceC0965d2 = (InterfaceC0965d2) c7250c1.f28156a;
                        if (interfaceC0965d2 != null) {
                            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
                        }
                        interfaceC0710p = (InterfaceC0710p) c7250c0.f28156a;
                        if (interfaceC0710p != null) {
                            throw th2;
                        }
                        this.f3004A.mo3681d(interfaceC0710p);
                        throw th2;
                    }
                }
                C13947o.m52701b(obj);
                if (this.f3004A.getState() == AbstractC0702l.b.DESTROYED) {
                    return Unit.f28062a;
                }
                C7250c0 c7250c2 = new C7250c0();
                c7250c0 = new C7250c0();
                try {
                    AbstractC0702l.b bVar = this.f3005B;
                    AbstractC0702l abstractC0702l = this.f3004A;
                    InterfaceC1021p0 interfaceC1021p0 = this.f3006C;
                    Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> function2 = this.f3007D;
                    this.f3008t = c7250c2;
                    this.f3009u = c7250c0;
                    this.f3010v = bVar;
                    this.f3011w = abstractC0702l;
                    this.f3012x = interfaceC1021p0;
                    this.f3013y = function2;
                    this.f3014z = 1;
                    C1020p c1020p = new C1020p(C5446b.m24841c(this), 1);
                    c1020p.m5884G();
                    AbstractC0702l.a.Companion companion = AbstractC0702l.a.INSTANCE;
                    ?? c13983a = new C13983a(companion.m3686c(bVar), c7250c2, interfaceC1021p0, companion.m3684a(bVar), c1020p, C7389g.m30891b(false, 1, null), function2);
                    c7250c0.f28156a = c13983a;
                    Intrinsics.m30302d(c13983a, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                    abstractC0702l.mo3678a((InterfaceC0710p) c13983a);
                    Object objM5908y = c1020p.m5908y();
                    if (objM5908y == C5447c.m24843e()) {
                        C6011h.m26375c(this);
                    }
                    if (objM5908y == objM24843e) {
                        return objM24843e;
                    }
                    c7250c1 = c7250c2;
                    interfaceC0965d3 = (InterfaceC0965d2) c7250c1.f28156a;
                    if (interfaceC0965d3 != null) {
                        InterfaceC0965d2.a.m5621a(interfaceC0965d3, null, 1, null);
                    }
                    interfaceC0710p2 = (InterfaceC0710p) c7250c0.f28156a;
                    if (interfaceC0710p2 != null) {
                        this.f3004A.mo3681d(interfaceC0710p2);
                    }
                    return Unit.f28062a;
                } catch (Throwable th4) {
                    th2 = th4;
                    c7250c1 = c7250c2;
                    interfaceC0965d2 = (InterfaceC0965d2) c7250c1.f28156a;
                    if (interfaceC0965d2 != null) {
                        InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
                    }
                    interfaceC0710p = (InterfaceC0710p) c7250c0.f28156a;
                    if (interfaceC0710p != null) {
                        throw th2;
                    }
                    this.f3004A.mo3681d(interfaceC0710p);
                    throw th2;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC0702l abstractC0702l, AbstractC0702l.b bVar, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f3001v = abstractC0702l;
            this.f3002w = bVar;
            this.f3003x = function2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f3001v, this.f3002w, this.f3003x, interfaceC4681b);
            aVar.f3000u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f2999t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f3000u;
                AbstractC1015n2 immediate = C0979g1.m5663c().getImmediate();
                C13982a c13982a = new C13982a(this.f3001v, this.f3002w, interfaceC1021p0, this.f3003x, null);
                this.f2999t = 1;
                if (C0987i.m5707g(immediate, c13982a, this) == objM24843e) {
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

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m3663a(@NotNull AbstractC0702l abstractC0702l, @NotNull AbstractC0702l.b bVar, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5917g;
        if (bVar != AbstractC0702l.b.INITIALIZED) {
            return (abstractC0702l.getState() != AbstractC0702l.b.DESTROYED && (objM5917g = C1025q0.m5917g(new a(abstractC0702l, bVar, function2, null), interfaceC4681b)) == C5447c.m24843e()) ? objM5917g : Unit.f28062a;
        }
        throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final Object m3664b(@NotNull InterfaceC0716s interfaceC0716s, @NotNull AbstractC0702l.b bVar, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM3663a = m3663a(interfaceC0716s.mo3649a(), bVar, function2, interfaceC4681b);
        return objM3663a == C5447c.m24843e() ? objM3663a : Unit.f28062a;
    }
}
