package p006a5;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p067d5.C3557a;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p149g5.InterfaceC5639b;
import p582y4.AbstractC13084u;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a5.k */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"R", "Ly4/u;", "db", BuildConfig.FLAVOR, "inTransaction", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "tableNames", "Lkotlin/Function1;", "Lg5/b;", "block", "Ldv/h;", "a", "(Ly4/u;Z[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ldv/h;", "room-runtime"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C0087k {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: a5.k$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<R> implements InterfaceC3920h<R> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f206a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC13084u f207b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f208c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Function1 f209d;

        /* JADX INFO: renamed from: a5.k$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"T", "R", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 1, 0})
        public static final class C13970a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f210a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AbstractC13084u f211b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ boolean f212c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Function1 f213d;

            /* JADX INFO: renamed from: a5.k$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2", m26366f = "FlowBuilder.kt", m26367l = {220, 219}, m26368m = "emit")
            public static final class C13971a extends AbstractC6007d {

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f214t;

                /* JADX INFO: renamed from: u */
                public int f215u;

                /* JADX INFO: renamed from: v */
                public Object f216v;

                public C13971a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f214t = obj;
                    this.f215u |= Integer.MIN_VALUE;
                    return C13970a.this.emit(null, this);
                }
            }

            public C13970a(InterfaceC3922i interfaceC3922i, AbstractC13084u abstractC13084u, boolean z10, Function1 function1) {
                this.f210a = interfaceC3922i;
                this.f211b = abstractC13084u;
                this.f212c = z10;
                this.f213d = function1;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
            
                if (r8.emit(r9, r0) == r1) goto L22;
             */
            @Override // p087dv.InterfaceC3922i
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, @NotNull InterfaceC4681b interfaceC4681b) {
                C13971a c13971a;
                InterfaceC3922i interfaceC3922i;
                if (interfaceC4681b instanceof C13971a) {
                    c13971a = (C13971a) interfaceC4681b;
                    int i10 = c13971a.f215u;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c13971a.f215u = i10 - Integer.MIN_VALUE;
                    } else {
                        c13971a = new C13971a(interfaceC4681b);
                    }
                } else {
                    c13971a = new C13971a(interfaceC4681b);
                }
                Object obj2 = c13971a.f214t;
                Object objM24843e = C5447c.m24843e();
                int i11 = c13971a.f215u;
                if (i11 != 0) {
                    if (i11 == 1) {
                        InterfaceC3922i interfaceC3922i2 = (InterfaceC3922i) c13971a.f216v;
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
                InterfaceC3922i interfaceC3922i3 = this.f210a;
                AbstractC13084u abstractC13084u = this.f211b;
                boolean z10 = this.f212c;
                Function1 function1 = this.f213d;
                c13971a.f216v = interfaceC3922i3;
                c13971a.f215u = 1;
                Object objM18992e = C3557a.m18992e(abstractC13084u, true, z10, function1, c13971a);
                if (objM18992e != objM24843e) {
                    obj2 = objM18992e;
                    interfaceC3922i = interfaceC3922i3;
                }
                return objM24843e;
                c13971a.f216v = null;
                c13971a.f215u = 2;
            }
        }

        public a(InterfaceC3920h interfaceC3920h, AbstractC13084u abstractC13084u, boolean z10, Function1 function1) {
            this.f206a = interfaceC3920h;
            this.f207b = abstractC13084u;
            this.f208c = z10;
            this.f209d = function1;
        }

        @Override // p087dv.InterfaceC3920h
        @Nullable
        public Object collect(@NotNull InterfaceC3922i interfaceC3922i, @NotNull InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f206a.collect(new C13970a(interfaceC3922i, this.f207b, this.f208c, this.f209d), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <R> InterfaceC3920h<R> m238a(@NotNull AbstractC13084u db2, boolean z10, @NotNull String[] tableNames, @NotNull Function1<? super InterfaceC5639b, ? extends R> block) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(block, "block");
        return new a(C3924j.m20010k(db2.m50021t().m4856j((String[]) Arrays.copyOf(tableNames, tableNames.length), true)), db2, z10, block);
    }
}
