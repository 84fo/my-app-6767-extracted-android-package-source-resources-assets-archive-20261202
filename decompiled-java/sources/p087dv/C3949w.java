package p087dv;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.common.InputImage;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import kotlin.C4685a;
import kotlin.C4703p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0980g2;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7246a0;
import p638kotlin.jvm.internal.C7266l;
import p638kotlin.jvm.internal.C7279y;

/* JADX INFO: renamed from: dv.w */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0005\u001a0\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013\u001aG\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u0014\u0010\f\u001a[\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0015*\b\u0012\u0004\u0012\u00028\u00000\u000120\b\u0001\u0010\u0017\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000e\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"T", "Ldv/h;", BuildConfig.FLAVOR, "count", "b", "(Ldv/h;I)Ldv/h;", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "predicate", "c", "(Ldv/h;Lkotlin/jvm/functions/Function2;)Ldv/h;", "e", "Ldv/i;", "value", "ownershipMarker", BuildConfig.FLAVOR, "d", "(Ldv/i;Ljava/lang/Object;Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "f", "R", "Lkotlin/Function3;", "transform", "g", "(Ldv/h;Lpu/n;)Ldv/h;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3949w {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.w$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"dv/w$a", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<T> implements InterfaceC3920h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f16687a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f16688b;

        public a(InterfaceC3920h interfaceC3920h, int i10) {
            this.f16687a = interfaceC3920h;
            this.f16688b = i10;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            Object objCollect = this.f16687a.collect(new b(new C7246a0(), this.f16688b, interfaceC3922i), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: dv.w$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b<T> implements InterfaceC3922i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7246a0 f16689a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f16690b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC3922i<T> f16691c;

        /* JADX INFO: renamed from: dv.w$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", m26366f = "Limit.kt", m26367l = {22}, m26368m = "emit")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public /* synthetic */ Object f16692t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ b<T> f16693u;

            /* JADX INFO: renamed from: v */
            public int f16694v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, InterfaceC4681b<? super a> interfaceC4681b) {
                super(interfaceC4681b);
                this.f16693u = bVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16692t = obj;
                this.f16694v |= Integer.MIN_VALUE;
                return this.f16693u.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(C7246a0 c7246a0, int i10, InterfaceC3922i<? super T> interfaceC3922i) {
            this.f16689a = c7246a0;
            this.f16690b = i10;
            this.f16691c = interfaceC3922i;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p087dv.InterfaceC3922i
        public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16694v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16694v = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC4681b);
                }
            } else {
                aVar = new a(this, interfaceC4681b);
            }
            Object obj = aVar.f16692t;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16694v;
            if (i11 == 0) {
                C13947o.m52701b(obj);
                C7246a0 c7246a0 = this.f16689a;
                int i12 = c7246a0.f28152a;
                if (i12 < this.f16690b) {
                    c7246a0.f28152a = i12 + 1;
                    return Unit.f28062a;
                }
                InterfaceC3922i<T> interfaceC3922i = this.f16691c;
                aVar.f16694v = 1;
                if (interfaceC3922i.emit(t8, aVar) == objM24843e) {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.w$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"dv/w$c", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c<T> implements InterfaceC3920h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f16695a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function2 f16696b;

        public c(InterfaceC3920h interfaceC3920h, Function2 function2) {
            this.f16695a = interfaceC3920h;
            this.f16696b = function2;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            Object objCollect = this.f16695a.collect(new d(new C7279y(), interfaceC3922i, this.f16696b), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: dv.w$d */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class d<T> implements InterfaceC3922i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7279y f16697a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC3922i<T> f16698b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Function2<T, InterfaceC4681b<? super Boolean>, Object> f16699c;

        /* JADX INFO: renamed from: dv.w$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", m26366f = "Limit.kt", m26367l = {34, InputImage.IMAGE_FORMAT_YUV_420_888, 37}, m26368m = "emit")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public Object f16700t;

            /* JADX INFO: renamed from: u */
            public Object f16701u;

            /* JADX INFO: renamed from: v */
            public /* synthetic */ Object f16702v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ d<T> f16703w;

            /* JADX INFO: renamed from: x */
            public int f16704x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, InterfaceC4681b<? super a> interfaceC4681b) {
                super(interfaceC4681b);
                this.f16703w = dVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16702v = obj;
                this.f16704x |= Integer.MIN_VALUE;
                return this.f16703w.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(C7279y c7279y, InterfaceC3922i<? super T> interfaceC3922i, Function2<? super T, ? super InterfaceC4681b<? super Boolean>, ? extends Object> function2) {
            this.f16697a = c7279y;
            this.f16698b = interfaceC3922i;
            this.f16699c = function2;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        
            if (r8.emit(r7, r0) == r1) goto L33;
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
        @Override // p087dv.InterfaceC3922i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar;
            d<T> dVar;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16704x;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16704x = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC4681b);
                }
            } else {
                aVar = new a(this, interfaceC4681b);
            }
            Object objInvoke = aVar.f16702v;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16704x;
            if (i11 != 0) {
                if (i11 == 1) {
                    C13947o.m52701b(objInvoke);
                    return Unit.f28062a;
                }
                if (i11 == 2) {
                    t8 = (T) aVar.f16701u;
                    dVar = (d) aVar.f16700t;
                    C13947o.m52701b(objInvoke);
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return Unit.f28062a;
                    }
                    dVar.f16697a.f28176a = true;
                    InterfaceC3922i<T> interfaceC3922i = dVar.f16698b;
                    aVar.f16700t = null;
                    aVar.f16701u = null;
                    aVar.f16704x = 3;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(objInvoke);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(objInvoke);
            if (this.f16697a.f28176a) {
                InterfaceC3922i<T> interfaceC3922i2 = this.f16698b;
                aVar.f16704x = 1;
            } else {
                Function2<T, InterfaceC4681b<? super Boolean>, Object> function2 = this.f16699c;
                aVar.f16700t = this;
                aVar.f16701u = t8;
                aVar.f16704x = 2;
                objInvoke = function2.invoke(t8, aVar);
                if (objInvoke != objM24843e) {
                    dVar = this;
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return Unit.f28062a;
                    }
                    dVar.f16697a.f28176a = true;
                    InterfaceC3922i<T> interfaceC3922i3 = dVar.f16698b;
                    aVar.f16700t = null;
                    aVar.f16701u = null;
                    aVar.f16704x = 3;
                }
            }
            return objM24843e;
        }
    }

    /* JADX INFO: renamed from: dv.w$e */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__LimitKt", m26366f = "Limit.kt", m26367l = {71}, m26368m = "emitAbort$FlowKt__LimitKt")
    public static final class e<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16705t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f16706u;

        /* JADX INFO: renamed from: v */
        public int f16707v;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16706u = obj;
            this.f16707v |= Integer.MIN_VALUE;
            return C3949w.m20105d(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.w$f */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"dv/w$f", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class f<T> implements InterfaceC3920h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f16708a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f16709b;

        /* JADX INFO: renamed from: dv.w$f$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", m26366f = "Limit.kt", m26367l = {112}, m26368m = "collect")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public /* synthetic */ Object f16710t;

            /* JADX INFO: renamed from: u */
            public int f16711u;

            /* JADX INFO: renamed from: w */
            public Object f16713w;

            public a(InterfaceC4681b interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16710t = obj;
                this.f16711u |= Integer.MIN_VALUE;
                return f.this.collect(null, this);
            }
        }

        public f(InterfaceC3920h interfaceC3920h, int i10) {
            this.f16708a = interfaceC3920h;
            this.f16709b = i10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar;
            C4685a e10;
            Object obj;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16711u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16711u = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC4681b);
                }
            } else {
                aVar = new a(interfaceC4681b);
            }
            Object obj2 = aVar.f16710t;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16711u;
            if (i11 == 0) {
                C13947o.m52701b(obj2);
                Object obj3 = new Object();
                C7246a0 c7246a0 = new C7246a0();
                try {
                    InterfaceC3920h interfaceC3920h = this.f16708a;
                    g gVar = new g(c7246a0, this.f16709b, interfaceC3922i, obj3);
                    aVar.f16713w = obj3;
                    aVar.f16711u = 1;
                    if (interfaceC3920h.collect(gVar, aVar) == objM24843e) {
                        return objM24843e;
                    }
                } catch (C4685a e11) {
                    e10 = e11;
                    obj = obj3;
                    C4703p.m22278a(e10, obj);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = aVar.f16713w;
                try {
                    C13947o.m52701b(obj2);
                } catch (C4685a e12) {
                    e10 = e12;
                    C4703p.m22278a(e10, obj);
                }
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: dv.w$g */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class g<T> implements InterfaceC3922i {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7246a0 f16714a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f16715b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC3922i<T> f16716c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Object f16717d;

        /* JADX INFO: renamed from: dv.w$g$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", m26366f = "Limit.kt", m26367l = {59, 61}, m26368m = "emit")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public /* synthetic */ Object f16718t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ g<T> f16719u;

            /* JADX INFO: renamed from: v */
            public int f16720v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(g<? super T> gVar, InterfaceC4681b<? super a> interfaceC4681b) {
                super(interfaceC4681b);
                this.f16719u = gVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16718t = obj;
                this.f16720v |= Integer.MIN_VALUE;
                return this.f16719u.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(C7246a0 c7246a0, int i10, InterfaceC3922i<? super T> interfaceC3922i, Object obj) {
            this.f16714a = c7246a0;
            this.f16715b = i10;
            this.f16716c = interfaceC3922i;
            this.f16717d = obj;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            if (r7.emit(r6, r0) == r1) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        
            if (p087dv.C3949w.m20105d(r7, r6, r2, r0) == r1) goto L25;
         */
        @Override // p087dv.InterfaceC3922i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16720v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16720v = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, interfaceC4681b);
                }
            } else {
                aVar = new a(this, interfaceC4681b);
            }
            Object obj = aVar.f16718t;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16720v;
            if (i11 != 0) {
                if (i11 == 1) {
                    C13947o.m52701b(obj);
                    return Unit.f28062a;
                }
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            C7246a0 c7246a0 = this.f16714a;
            int i12 = c7246a0.f28152a + 1;
            c7246a0.f28152a = i12;
            if (i12 < this.f16715b) {
                InterfaceC3922i<T> interfaceC3922i = this.f16716c;
                aVar.f16720v = 1;
            } else {
                InterfaceC3922i<T> interfaceC3922i2 = this.f16716c;
                Object obj2 = this.f16717d;
                aVar.f16720v = 2;
            }
            return objM24843e;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.w$h */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"dv/w$h", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class h<T> implements InterfaceC3920h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f16721a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function2 f16722b;

        /* JADX INFO: renamed from: dv.w$h$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", m26366f = "Limit.kt", m26367l = {120}, m26368m = "collect")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public /* synthetic */ Object f16723t;

            /* JADX INFO: renamed from: u */
            public int f16724u;

            /* JADX INFO: renamed from: w */
            public Object f16726w;

            public a(InterfaceC4681b interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16723t = obj;
                this.f16724u |= Integer.MIN_VALUE;
                return h.this.collect(null, this);
            }
        }

        public h(InterfaceC3920h interfaceC3920h, Function2 function2) {
            this.f16721a = interfaceC3920h;
            this.f16722b = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar;
            i iVar;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16724u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16724u = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC4681b);
                }
            } else {
                aVar = new a(interfaceC4681b);
            }
            Object obj = aVar.f16723t;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16724u;
            if (i11 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920h = this.f16721a;
                i iVar2 = new i(this.f16722b, interfaceC3922i);
                try {
                    aVar.f16726w = iVar2;
                    aVar.f16724u = 1;
                    if (interfaceC3920h.collect(iVar2, aVar) == objM24843e) {
                        return objM24843e;
                    }
                } catch (C4685a e10) {
                    e = e10;
                    iVar = iVar2;
                    C4703p.m22278a(e, iVar);
                    C0980g2.m5673i(aVar.getContext());
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iVar = (i) aVar.f16726w;
                try {
                    C13947o.m52701b(obj);
                } catch (C4685a e11) {
                    e = e11;
                    C4703p.m22278a(e, iVar);
                    C0980g2.m5673i(aVar.getContext());
                }
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.w$i */
    @Metadata(m29991d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"dv/w$i", "Ldv/i;", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class i<T> implements InterfaceC3922i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function2 f16727a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC3922i f16728b;

        /* JADX INFO: renamed from: dv.w$i$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", m26366f = "Limit.kt", m26367l = {132, 133}, m26368m = "emit")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public Object f16729t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f16730u;

            /* JADX INFO: renamed from: v */
            public int f16731v;

            /* JADX INFO: renamed from: x */
            public Object f16733x;

            public a(InterfaceC4681b interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16730u = obj;
                this.f16731v |= Integer.MIN_VALUE;
                return i.this.emit(null, this);
            }
        }

        public i(Function2 function2, InterfaceC3922i interfaceC3922i) {
            this.f16727a = function2;
            this.f16728b = interfaceC3922i;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
        
            if (r2.emit(r9, r0) == r1) goto L24;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p087dv.InterfaceC3922i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar;
            Object obj;
            Object obj2;
            i<T> iVar;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16731v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16731v = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC4681b);
                }
            } else {
                aVar = new a(interfaceC4681b);
            }
            Object obj3 = aVar.f16730u;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16731v;
            boolean z10 = true;
            if (i11 == 0) {
                C13947o.m52701b(obj3);
                Function2 function2 = this.f16727a;
                aVar.f16729t = this;
                aVar.f16733x = t8;
                aVar.f16731v = 1;
                C7266l.m30386c(6);
                Object objInvoke = function2.invoke(t8, aVar);
                C7266l.m30386c(7);
                if (objInvoke != objM24843e) {
                    obj = objInvoke;
                    obj2 = t8;
                    iVar = this;
                }
                return objM24843e;
            }
            if (i11 == 1) {
                Object obj4 = aVar.f16733x;
                i<T> iVar2 = (i) aVar.f16729t;
                C13947o.m52701b(obj3);
                obj2 = obj4;
                iVar = iVar2;
                obj = obj3;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iVar = (i) aVar.f16729t;
                C13947o.m52701b(obj3);
            }
            if (z10) {
                return Unit.f28062a;
            }
            throw new C4685a(iVar);
            if (((Boolean) obj).booleanValue()) {
                InterfaceC3922i interfaceC3922i = iVar.f16728b;
                aVar.f16729t = iVar;
                aVar.f16733x = null;
                aVar.f16731v = 2;
            } else {
                z10 = false;
            }
            if (z10) {
                return Unit.f28062a;
            }
            throw new C4685a(iVar);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: dv.w$j */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"R", "Ldv/i;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", m26366f = "Limit.kt", m26367l = {152}, m26368m = "invokeSuspend")
    public static final class j<R> extends AbstractC6016m implements Function2<InterfaceC3922i<? super R>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f16734t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f16735u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC3920h<T> f16736v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC10125n<InterfaceC3922i<? super R>, T, InterfaceC4681b<? super Boolean>, Object> f16737w;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: dv.w$j$a */
        @Metadata(m29991d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"dv/w$j$a", "Ldv/i;", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i<T> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC10125n f16738a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC3922i f16739b;

            /* JADX INFO: renamed from: dv.w$j$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", m26366f = "Limit.kt", m26367l = {132}, m26368m = "emit")
            public static final class C14052a extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public Object f16740t;

                /* JADX INFO: renamed from: u */
                public /* synthetic */ Object f16741u;

                /* JADX INFO: renamed from: v */
                public int f16742v;

                public C14052a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f16741u = obj;
                    this.f16742v |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC10125n interfaceC10125n, InterfaceC3922i interfaceC3922i) {
                this.f16738a = interfaceC10125n;
                this.f16739b = interfaceC3922i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p087dv.InterfaceC3922i
            public Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C14052a c14052a;
                a<T> aVar;
                if (interfaceC4681b instanceof C14052a) {
                    c14052a = (C14052a) interfaceC4681b;
                    int i10 = c14052a.f16742v;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c14052a.f16742v = i10 - Integer.MIN_VALUE;
                    } else {
                        c14052a = new C14052a(interfaceC4681b);
                    }
                } else {
                    c14052a = new C14052a(interfaceC4681b);
                }
                Object objInvoke = c14052a.f16741u;
                Object objM24843e = C5447c.m24843e();
                int i11 = c14052a.f16742v;
                if (i11 == 0) {
                    C13947o.m52701b(objInvoke);
                    InterfaceC10125n interfaceC10125n = this.f16738a;
                    InterfaceC3922i interfaceC3922i = this.f16739b;
                    c14052a.f16740t = this;
                    c14052a.f16742v = 1;
                    C7266l.m30386c(6);
                    objInvoke = interfaceC10125n.invoke(interfaceC3922i, t8, c14052a);
                    C7266l.m30386c(7);
                    if (objInvoke == objM24843e) {
                        return objM24843e;
                    }
                    aVar = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (a) c14052a.f16740t;
                    C13947o.m52701b(objInvoke);
                }
                if (((Boolean) objInvoke).booleanValue()) {
                    return Unit.f28062a;
                }
                throw new C4685a(aVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(InterfaceC3920h<? extends T> interfaceC3920h, InterfaceC10125n<? super InterfaceC3922i<? super R>, ? super T, ? super InterfaceC4681b<? super Boolean>, ? extends Object> interfaceC10125n, InterfaceC4681b<? super j> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f16736v = interfaceC3920h;
            this.f16737w = interfaceC10125n;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            j jVar = new j(this.f16736v, this.f16737w, interfaceC4681b);
            jVar.f16735u = obj;
            return jVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type eu.b to dv.w$j<R> for r5v1 'this'  eu.b
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r5.f16734t
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r0 = r5.f16735u
                dv.w$j$a r0 = (p087dv.C3949w.j.a) r0
                p634zt.C13947o.m52701b(r6)     // Catch: kotlin.C4685a -> L13
                goto L44
            L13:
                r6 = move-exception
                goto L3a
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1d:
                p634zt.C13947o.m52701b(r6)
                java.lang.Object r6 = r5.f16735u
                dv.i r6 = (p087dv.InterfaceC3922i) r6
                dv.h<T> r1 = r5.f16736v
                pu.n<dv.i<? super R>, T, eu.b<? super java.lang.Boolean>, java.lang.Object> r3 = r5.f16737w
                dv.w$j$a r4 = new dv.w$j$a
                r4.<init>(r3, r6)
                r5.f16735u = r4     // Catch: kotlin.C4685a -> L38
                r5.f16734t = r2     // Catch: kotlin.C4685a -> L38
                java.lang.Object r6 = r1.collect(r4, r5)     // Catch: kotlin.C4685a -> L38
                if (r6 != r0) goto L44
                return r0
            L38:
                r6 = move-exception
                r0 = r4
            L3a:
                kotlin.C4703p.m22278a(r6, r0)
                kotlin.coroutines.CoroutineContext r6 = r5.getContext()
                p019av.C0980g2.m5673i(r6)
            L44:
                kotlin.Unit r6 = p638kotlin.Unit.f28062a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p087dv.C3949w.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super R> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((j) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC3920h<T> m20103b(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, int i10) {
        if (i10 >= 0) {
            return new a(interfaceC3920h, i10);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i10).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final <T> InterfaceC3920h<T> m20104c(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull Function2<? super T, ? super InterfaceC4681b<? super Boolean>, ? extends Object> function2) {
        return new c(interfaceC3920h, function2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final <T> Object m20105d(InterfaceC3922i<? super T> interfaceC3922i, T t8, Object obj, InterfaceC4681b<? super Unit> interfaceC4681b) {
        e eVar;
        if (interfaceC4681b instanceof e) {
            eVar = (e) interfaceC4681b;
            int i10 = eVar.f16707v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f16707v = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC4681b);
            }
        } else {
            eVar = new e(interfaceC4681b);
        }
        Object obj2 = eVar.f16706u;
        Object objM24843e = C5447c.m24843e();
        int i11 = eVar.f16707v;
        if (i11 == 0) {
            C13947o.m52701b(obj2);
            eVar.f16705t = obj;
            eVar.f16707v = 1;
            if (interfaceC3922i.emit(t8, eVar) == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = eVar.f16705t;
            C13947o.m52701b(obj2);
        }
        throw new C4685a(obj);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC3920h<T> m20106e(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, int i10) {
        if (i10 > 0) {
            return new f(interfaceC3920h, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " should be positive").toString());
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final <T> InterfaceC3920h<T> m20107f(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull Function2<? super T, ? super InterfaceC4681b<? super Boolean>, ? extends Object> function2) {
        return new h(interfaceC3920h, function2);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final <T, R> InterfaceC3920h<R> m20108g(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC10125n<? super InterfaceC3922i<? super R>, ? super T, ? super InterfaceC4681b<? super Boolean>, ? extends Object> interfaceC10125n) {
        return C3924j.m20022w(new j(interfaceC3920h, interfaceC10125n, null));
    }
}
