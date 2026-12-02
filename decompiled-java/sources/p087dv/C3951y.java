package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.util.NoSuchElementException;
import kotlin.C4685a;
import kotlin.C4703p;
import kotlin.C4707t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0980g2;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.C7266l;

/* JADX INFO: renamed from: dv.y */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001aD\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086@¢\u0006\u0004\b\t\u0010\n\u001a\"\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u000b\u0010\u0003¨\u0006\f"}, m29992d2 = {"T", "Ldv/h;", "a", "(Ldv/h;Leu/b;)Ljava/lang/Object;", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "predicate", "b", "(Ldv/h;Lkotlin/jvm/functions/Function2;Leu/b;)Ljava/lang/Object;", "c", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3951y {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.y$a */
    @Metadata(m29991d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"dv/y$a", "Ldv/i;", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<T> implements InterfaceC3922i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7250c0 f16749a;

        public a(C7250c0 c7250c0) {
            this.f16749a = c7250c0;
        }

        @Override // p087dv.InterfaceC3922i
        public Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            this.f16749a.f28156a = t8;
            throw new C4685a(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.y$b */
    @Metadata(m29991d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"dv/y$b", "Ldv/i;", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b<T> implements InterfaceC3922i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function2 f16750a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7250c0 f16751b;

        /* JADX INFO: renamed from: dv.y$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", m26366f = "Reduce.kt", m26367l = {132}, m26368m = "emit")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public Object f16752t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f16753u;

            /* JADX INFO: renamed from: v */
            public int f16754v;

            /* JADX INFO: renamed from: x */
            public Object f16756x;

            public a(InterfaceC4681b interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16753u = obj;
                this.f16754v |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        public b(Function2 function2, C7250c0 c7250c0) {
            this.f16750a = function2;
            this.f16751b = c7250c0;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p087dv.InterfaceC3922i
        public Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar;
            b<T> bVar;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16754v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16754v = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC4681b);
                }
            } else {
                aVar = new a(interfaceC4681b);
            }
            Object objInvoke = aVar.f16753u;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16754v;
            if (i11 == 0) {
                C13947o.m52701b(objInvoke);
                Function2 function2 = this.f16750a;
                aVar.f16752t = this;
                aVar.f16756x = t8;
                aVar.f16754v = 1;
                C7266l.m30386c(6);
                objInvoke = function2.invoke(t8, aVar);
                C7266l.m30386c(7);
                if (objInvoke == objM24843e) {
                    return objM24843e;
                }
                bVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t8 = (T) aVar.f16756x;
                bVar = (b) aVar.f16752t;
                C13947o.m52701b(objInvoke);
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return Unit.f28062a;
            }
            bVar.f16751b.f28156a = t8;
            throw new C4685a(bVar);
        }
    }

    /* JADX INFO: renamed from: dv.y$c */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m26366f = "Reduce.kt", m26367l = {179}, m26368m = "first")
    public static final class c<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16757t;

        /* JADX INFO: renamed from: u */
        public Object f16758u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f16759v;

        /* JADX INFO: renamed from: w */
        public int f16760w;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16759v = obj;
            this.f16760w |= Integer.MIN_VALUE;
            return C3924j.m20019t(null, this);
        }
    }

    /* JADX INFO: renamed from: dv.y$d */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m26366f = "Reduce.kt", m26367l = {179}, m26368m = "first")
    public static final class d<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16761t;

        /* JADX INFO: renamed from: u */
        public Object f16762u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f16763v;

        /* JADX INFO: renamed from: w */
        public int f16764w;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16763v = obj;
            this.f16764w |= Integer.MIN_VALUE;
            return C3924j.m20020u(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.y$e */
    @Metadata(m29991d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"dv/y$e", "Ldv/i;", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class e<T> implements InterfaceC3922i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7250c0 f16765a;

        public e(C7250c0 c7250c0) {
            this.f16765a = c7250c0;
        }

        @Override // p087dv.InterfaceC3922i
        public Object emit(T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            this.f16765a.f28156a = t8;
            throw new C4685a(this);
        }
    }

    /* JADX INFO: renamed from: dv.y$f */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m26366f = "Reduce.kt", m26367l = {179}, m26368m = "firstOrNull")
    public static final class f<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16766t;

        /* JADX INFO: renamed from: u */
        public Object f16767u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f16768v;

        /* JADX INFO: renamed from: w */
        public int f16769w;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16768v = obj;
            this.f16769w |= Integer.MIN_VALUE;
            return C3924j.m20021v(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <T> Object m20115a(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        c cVar;
        C7250c0 c7250c0;
        C4685a e10;
        InterfaceC3922i<? super Object> interfaceC3922i;
        if (interfaceC4681b instanceof c) {
            cVar = (c) interfaceC4681b;
            int i10 = cVar.f16760w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f16760w = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC4681b);
            }
        } else {
            cVar = new c(interfaceC4681b);
        }
        Object obj = cVar.f16759v;
        Object objM24843e = C5447c.m24843e();
        int i11 = cVar.f16760w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C7250c0 c7250c1 = new C7250c0();
            c7250c1.f28156a = (T) C4707t.f18965a;
            InterfaceC3922i<? super Object> aVar = new a<>(c7250c1);
            try {
                cVar.f16757t = c7250c1;
                cVar.f16758u = aVar;
                cVar.f16760w = 1;
                if (interfaceC3920h.collect(aVar, cVar) == objM24843e) {
                    return objM24843e;
                }
                c7250c0 = c7250c1;
            } catch (C4685a e11) {
                c7250c0 = c7250c1;
                e10 = e11;
                interfaceC3922i = aVar;
                C4703p.m22278a(e10, interfaceC3922i);
                C0980g2.m5673i(cVar.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC3922i = (a) cVar.f16758u;
            c7250c0 = (C7250c0) cVar.f16757t;
            try {
                C13947o.m52701b(obj);
            } catch (C4685a e12) {
                e10 = e12;
                C4703p.m22278a(e10, interfaceC3922i);
                C0980g2.m5673i(cVar.getContext());
            }
        }
        T t8 = c7250c0.f28156a;
        if (t8 != C4707t.f18965a) {
            return t8;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <T> Object m20116b(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull Function2<? super T, ? super InterfaceC4681b<? super Boolean>, ? extends Object> function2, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        d dVar;
        C7250c0 c7250c0;
        C4685a e10;
        InterfaceC3922i<? super Object> interfaceC3922i;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f16764w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f16764w = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object obj = dVar.f16763v;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f16764w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C7250c0 c7250c1 = new C7250c0();
            c7250c1.f28156a = (T) C4707t.f18965a;
            InterfaceC3922i<? super Object> bVar = new b<>(function2, c7250c1);
            try {
                dVar.f16761t = c7250c1;
                dVar.f16762u = bVar;
                dVar.f16764w = 1;
                if (interfaceC3920h.collect(bVar, dVar) == objM24843e) {
                    return objM24843e;
                }
                c7250c0 = c7250c1;
            } catch (C4685a e11) {
                c7250c0 = c7250c1;
                e10 = e11;
                interfaceC3922i = bVar;
                C4703p.m22278a(e10, interfaceC3922i);
                C0980g2.m5673i(dVar.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC3922i = (b) dVar.f16762u;
            c7250c0 = (C7250c0) dVar.f16761t;
            try {
                C13947o.m52701b(obj);
            } catch (C4685a e12) {
                e10 = e12;
                C4703p.m22278a(e10, interfaceC3922i);
                C0980g2.m5673i(dVar.getContext());
            }
        }
        T t8 = c7250c0.f28156a;
        if (t8 != C4707t.f18965a) {
            return t8;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: c */
    public static final <T> Object m20117c(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        f fVar;
        C7250c0 c7250c0;
        C4685a e10;
        InterfaceC3922i<? super Object> interfaceC3922i;
        if (interfaceC4681b instanceof f) {
            fVar = (f) interfaceC4681b;
            int i10 = fVar.f16769w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f16769w = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC4681b);
            }
        } else {
            fVar = new f(interfaceC4681b);
        }
        Object obj = fVar.f16768v;
        Object objM24843e = C5447c.m24843e();
        int i11 = fVar.f16769w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            C7250c0 c7250c1 = new C7250c0();
            InterfaceC3922i<? super Object> eVar = new e<>(c7250c1);
            try {
                fVar.f16766t = c7250c1;
                fVar.f16767u = eVar;
                fVar.f16769w = 1;
                if (interfaceC3920h.collect(eVar, fVar) == objM24843e) {
                    return objM24843e;
                }
                c7250c0 = c7250c1;
            } catch (C4685a e11) {
                c7250c0 = c7250c1;
                e10 = e11;
                interfaceC3922i = eVar;
                C4703p.m22278a(e10, interfaceC3922i);
                C0980g2.m5673i(fVar.getContext());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC3922i = (e) fVar.f16767u;
            c7250c0 = (C7250c0) fVar.f16766t;
            try {
                C13947o.m52701b(obj);
            } catch (C4685a e12) {
                e10 = e12;
                C4703p.m22278a(e10, interfaceC3922i);
                C0980g2.m5673i(fVar.getContext());
            }
        }
        return c7250c0.f28156a;
    }
}
