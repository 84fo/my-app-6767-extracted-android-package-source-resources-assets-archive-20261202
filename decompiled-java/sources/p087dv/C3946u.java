package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.lang.reflect.InvocationTargetException;
import kotlin.C4709v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p634zt.C13927a;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7266l;

/* JADX INFO: renamed from: dv.u */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\b\u001aM\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012(\u0010\u0007\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\b\u0010\t\u001aU\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000120\u0010\u0007\u001a,\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\\\u0010\u0011\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000320\u0010\u0007\u001a,\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"T", "Ldv/h;", "Lkotlin/Function2;", "Ldv/i;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "action", "e", "(Ldv/h;Lkotlin/jvm/functions/Function2;)Ldv/h;", "Lkotlin/Function3;", BuildConfig.FLAVOR, "d", "(Ldv/h;Lpu/n;)Ldv/h;", "b", "(Ldv/i;)V", "cause", "c", "(Ldv/i;Lpu/n;Ljava/lang/Throwable;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3946u {

    /* JADX INFO: renamed from: dv.u$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", m26366f = "Emitters.kt", m26367l = {212}, m26368m = "invokeSafely$FlowKt__EmittersKt")
    public static final class a<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16642t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f16643u;

        /* JADX INFO: renamed from: v */
        public int f16644v;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16643u = obj;
            this.f16644v |= Integer.MIN_VALUE;
            return C3946u.m20094c(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.u$b */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"dv/u$b", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b<T> implements InterfaceC3920h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f16645a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC10125n f16646b;

        /* JADX INFO: renamed from: dv.u$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", m26366f = "Emitters.kt", m26367l = {110, 117, 124}, m26368m = "collect")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public /* synthetic */ Object f16647t;

            /* JADX INFO: renamed from: u */
            public int f16648u;

            /* JADX INFO: renamed from: w */
            public Object f16650w;

            /* JADX INFO: renamed from: x */
            public Object f16651x;

            public a(InterfaceC4681b interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16647t = obj;
                this.f16648u |= Integer.MIN_VALUE;
                return b.this.collect(null, this);
            }
        }

        public b(InterfaceC3920h interfaceC3920h, InterfaceC10125n interfaceC10125n) {
            this.f16645a = interfaceC3920h;
            this.f16646b = interfaceC10125n;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0088  */
        /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
            a aVar;
            b<T> bVar;
            C3947u0 c3947u0;
            InterfaceC10125n interfaceC10125n;
            C4709v c4709v;
            Throwable th2;
            C4709v c4709v2;
            Object objInvoke;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16648u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16648u = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC4681b);
                }
            } else {
                aVar = new a(interfaceC4681b);
            }
            Object obj = aVar.f16647t;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16648u;
            if (i11 == 0) {
                C13947o.m52701b(obj);
                try {
                    InterfaceC3920h interfaceC3920h = this.f16645a;
                    aVar.f16650w = this;
                    aVar.f16651x = interfaceC3922i;
                    aVar.f16648u = 1;
                    if (interfaceC3920h.collect(interfaceC3922i, aVar) != objM24843e) {
                        bVar = this;
                        c4709v = new C4709v(interfaceC3922i, aVar.getContext());
                        InterfaceC10125n interfaceC10125n2 = bVar.f16646b;
                        aVar.f16650w = c4709v;
                        aVar.f16651x = null;
                        aVar.f16648u = 3;
                        C7266l.m30386c(6);
                        objInvoke = interfaceC10125n2.invoke(c4709v, null, aVar);
                        C7266l.m30386c(7);
                        if (objInvoke != objM24843e) {
                            c4709v2 = c4709v;
                            c4709v2.releaseIntercepted();
                            return Unit.f28062a;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bVar = this;
                    c3947u0 = new C3947u0(th);
                    interfaceC10125n = bVar.f16646b;
                    aVar.f16650w = th;
                    aVar.f16651x = null;
                    aVar.f16648u = 2;
                    if (C3946u.m20094c(c3947u0, interfaceC10125n, th, aVar) == objM24843e) {
                        throw th;
                    }
                }
                return objM24843e;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    Throwable th4 = (Throwable) aVar.f16650w;
                    C13947o.m52701b(obj);
                    throw th4;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4709v2 = (C4709v) aVar.f16650w;
                try {
                    C13947o.m52701b(obj);
                    c4709v2.releaseIntercepted();
                    return Unit.f28062a;
                } catch (Throwable th5) {
                    th2 = th5;
                    c4709v2.releaseIntercepted();
                    throw th2;
                }
            }
            interfaceC3922i = (InterfaceC3922i) aVar.f16651x;
            bVar = (b) aVar.f16650w;
            try {
                C13947o.m52701b(obj);
                c4709v = new C4709v(interfaceC3922i, aVar.getContext());
                try {
                    InterfaceC10125n interfaceC10125n3 = bVar.f16646b;
                    aVar.f16650w = c4709v;
                    aVar.f16651x = null;
                    aVar.f16648u = 3;
                    C7266l.m30386c(6);
                    objInvoke = interfaceC10125n3.invoke(c4709v, null, aVar);
                    C7266l.m30386c(7);
                    if (objInvoke != objM24843e) {
                        c4709v2 = c4709v;
                        c4709v2.releaseIntercepted();
                        return Unit.f28062a;
                    }
                    return objM24843e;
                } catch (Throwable th6) {
                    th2 = th6;
                    c4709v2 = c4709v;
                    c4709v2.releaseIntercepted();
                    throw th2;
                }
            } catch (Throwable th7) {
                th = th7;
                c3947u0 = new C3947u0(th);
                interfaceC10125n = bVar.f16646b;
                aVar.f16650w = th;
                aVar.f16651x = null;
                aVar.f16648u = 2;
                if (C3946u.m20094c(c3947u0, interfaceC10125n, th, aVar) == objM24843e) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: dv.u$c */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"dv/u$c", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c<T> implements InterfaceC3920h<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function2 f16652a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC3920h f16653b;

        /* JADX INFO: renamed from: dv.u$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", m26366f = "Emitters.kt", m26367l = {112, 116}, m26368m = "collect")
        public static final class a extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public /* synthetic */ Object f16654t;

            /* JADX INFO: renamed from: u */
            public int f16655u;

            /* JADX INFO: renamed from: w */
            public Object f16657w;

            /* JADX INFO: renamed from: x */
            public Object f16658x;

            /* JADX INFO: renamed from: y */
            public Object f16659y;

            public a(InterfaceC4681b interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                this.f16654t = obj;
                this.f16655u |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(Function2 function2, InterfaceC3920h interfaceC3920h) {
            this.f16652a = function2;
            this.f16653b = interfaceC3920h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            if (r7.collect(r2, r0) == r1) goto L27;
         */
        @Override // p087dv.InterfaceC3920h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
            a aVar;
            Throwable th2;
            C4709v c4709v;
            c<T> cVar;
            InterfaceC3922i<? super T> interfaceC3922i2;
            if (interfaceC4681b instanceof a) {
                aVar = (a) interfaceC4681b;
                int i10 = aVar.f16655u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16655u = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC4681b);
                }
            } else {
                aVar = new a(interfaceC4681b);
            }
            Object obj = aVar.f16654t;
            Object objM24843e = C5447c.m24843e();
            int i11 = aVar.f16655u;
            if (i11 != 0) {
                if (i11 == 1) {
                    c4709v = (C4709v) aVar.f16659y;
                    interfaceC3922i2 = (InterfaceC3922i) aVar.f16658x;
                    cVar = (c) aVar.f16657w;
                    try {
                        C13947o.m52701b(obj);
                        c4709v.releaseIntercepted();
                        InterfaceC3920h interfaceC3920h = cVar.f16653b;
                        aVar.f16657w = null;
                        aVar.f16658x = null;
                        aVar.f16659y = null;
                        aVar.f16655u = 2;
                    } catch (Throwable th3) {
                        th2 = th3;
                        c4709v.releaseIntercepted();
                        throw th2;
                    }
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            C4709v c4709v2 = new C4709v(interfaceC3922i, aVar.getContext());
            try {
                Function2 function2 = this.f16652a;
                aVar.f16657w = this;
                aVar.f16658x = interfaceC3922i;
                aVar.f16659y = c4709v2;
                aVar.f16655u = 1;
                C7266l.m30386c(6);
                Object objInvoke = function2.invoke(c4709v2, aVar);
                C7266l.m30386c(7);
                if (objInvoke != objM24843e) {
                    cVar = this;
                    interfaceC3922i2 = interfaceC3922i;
                    c4709v = c4709v2;
                    c4709v.releaseIntercepted();
                    InterfaceC3920h interfaceC3920h2 = cVar.f16653b;
                    aVar.f16657w = null;
                    aVar.f16658x = null;
                    aVar.f16659y = null;
                    aVar.f16655u = 2;
                }
                return objM24843e;
            } catch (Throwable th4) {
                th2 = th4;
                c4709v = c4709v2;
                c4709v.releaseIntercepted();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m20093b(@NotNull InterfaceC3922i<?> interfaceC3922i) {
        if (interfaceC3922i instanceof C3947u0) {
            throw ((C3947u0) interfaceC3922i).e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final <T> Object m20094c(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC10125n<? super InterfaceC3922i<? super T>, ? super Throwable, ? super InterfaceC4681b<? super Unit>, ? extends Object> interfaceC10125n, Throwable th2, InterfaceC4681b<? super Unit> interfaceC4681b) throws IllegalAccessException, InvocationTargetException {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f16644v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16644v = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f16643u;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f16644v;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                aVar.f16642t = th2;
                aVar.f16644v = 1;
                if (interfaceC10125n.invoke(interfaceC3922i, th2, aVar) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = (Throwable) aVar.f16642t;
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        } catch (Throwable th3) {
            if (th2 != null && th2 != th3) {
                C13927a.m52660a(th3, th2);
            }
            throw th3;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC3920h<T> m20095d(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC10125n<? super InterfaceC3922i<? super T>, ? super Throwable, ? super InterfaceC4681b<? super Unit>, ? extends Object> interfaceC10125n) {
        return new b(interfaceC3920h, interfaceC10125n);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC3920h<T> m20096e(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull Function2<? super InterfaceC3922i<? super T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
        return new c(function2, interfaceC3920h);
    }
}
