package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import kotlin.C4696i;
import kotlin.C4697j;
import org.jetbrains.annotations.NotNull;
import p157gv.C6028f0;
import p369pu.InterfaceC10125n;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7214m;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: dv.x */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001a)\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u001e\u0010\u0006\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0005\"\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a]\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\t*\b\u0012\u0004\u0012\u00028\u00000\u000220\b\u0001\u0010\u000f\u001a*\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aQ\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\t*\b\u0012\u0004\u0012\u00028\u00000\u00022$\b\u0001\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\" \u0010\u001b\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m29992d2 = {"T", BuildConfig.FLAVOR, "Ldv/h;", "b", "(Ljava/lang/Iterable;)Ldv/h;", BuildConfig.FLAVOR, "flows", "c", "([Ldv/h;)Ldv/h;", "R", "Lkotlin/Function3;", "Ldv/i;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "transform", "d", "(Ldv/h;Lpu/n;)Ldv/h;", "Lkotlin/Function2;", "a", "(Ldv/h;Lkotlin/jvm/functions/Function2;)Ldv/h;", BuildConfig.FLAVOR, "I", "getDEFAULT_CONCURRENCY", "()I", "getDEFAULT_CONCURRENCY$annotations", "()V", "DEFAULT_CONCURRENCY", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3950x {

    /* JADX INFO: renamed from: a */
    public static final int f16744a = C6028f0.m26410b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: dv.x$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n"}, m29992d2 = {"R", "T", "Ldv/i;", "it", BuildConfig.FLAVOR, "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", m26366f = "Merge.kt", m26367l = {213, 213}, m26368m = "invokeSuspend")
    public static final class a<R, T> extends AbstractC6016m implements InterfaceC10125n<InterfaceC3922i<? super R>, T, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f16745t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f16746u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f16747v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Function2<T, InterfaceC4681b<? super R>, Object> f16748w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super T, ? super InterfaceC4681b<? super R>, ? extends Object> function2, InterfaceC4681b<? super a> interfaceC4681b) {
            super(3, interfaceC4681b);
            this.f16748w = function2;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to dv.x$a<R, T> for r5v1 'this'  java.lang.Object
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
                int r1 = r5.f16745t
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p634zt.C13947o.m52701b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.f16746u
                dv.i r1 = (p087dv.InterfaceC3922i) r1
                p634zt.C13947o.m52701b(r6)
                goto L39
            L22:
                p634zt.C13947o.m52701b(r6)
                java.lang.Object r6 = r5.f16746u
                r1 = r6
                dv.i r1 = (p087dv.InterfaceC3922i) r1
                java.lang.Object r6 = r5.f16747v
                kotlin.jvm.functions.Function2<T, eu.b<? super R>, java.lang.Object> r4 = r5.f16748w
                r5.f16746u = r1
                r5.f16745t = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L39
                goto L44
            L39:
                r3 = 0
                r5.f16746u = r3
                r5.f16745t = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                kotlin.Unit r6 = p638kotlin.Unit.f28062a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p087dv.C3950x.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p369pu.InterfaceC10125n
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super R> interfaceC3922i, T t8, InterfaceC4681b<? super Unit> interfaceC4681b) {
            a aVar = new a(this.f16748w, interfaceC4681b);
            aVar.f16746u = interfaceC3922i;
            aVar.f16747v = t8;
            return aVar.invokeSuspend(Unit.f28062a);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T, R> InterfaceC3920h<R> m20110a(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull Function2<? super T, ? super InterfaceC4681b<? super R>, ? extends Object> function2) {
        return C3924j.m19998T(interfaceC3920h, new a(function2, null));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC3920h<T> m20111b(@NotNull Iterable<? extends InterfaceC3920h<? extends T>> iterable) {
        return new C4697j(iterable, null, 0, null, 14, null);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final <T> InterfaceC3920h<T> m20112c(@NotNull InterfaceC3920h<? extends T>... interfaceC3920hArr) {
        return C3924j.m19980B(C7214m.m30155A(interfaceC3920hArr));
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final <T, R> InterfaceC3920h<R> m20113d(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC10125n<? super InterfaceC3922i<? super R>, ? super T, ? super InterfaceC4681b<? super Unit>, ? extends Object> interfaceC10125n) {
        return new C4696i(interfaceC10125n, interfaceC3920h, null, 0, null, 28, null);
    }
}
