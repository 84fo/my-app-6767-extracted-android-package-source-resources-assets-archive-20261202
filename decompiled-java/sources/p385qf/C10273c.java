package p385qf;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p019av.C0992j;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p140fu.C5447c;
import p463tu.InterfaceC11563a;
import p468u3.C11600d;
import p468u3.InterfaceC11610i;
import p496v3.C11974b;
import p550x3.C12781a;
import p550x3.C12789i;
import p575xu.InterfaceC12978l;
import p581y3.AbstractC13047f;
import p581y3.C13044c;
import p581y3.C13048g;
import p581y3.C13051j;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7277w;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qf.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u000f2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R%\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0(*\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, m29992d2 = {"Lqf/c;", BuildConfig.FLAVOR, "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "name", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "T", "Ly3/f$a;", "key", "defaultValue", "j", "(Ly3/f$a;Ljava/lang/Object;)Ljava/lang/Object;", "value", "Ly3/f;", "k", "(Ly3/f$a;Ljava/lang/Object;)Ly3/f;", BuildConfig.FLAVOR, "h", "()Ljava/util/Map;", "Lkotlin/Function1;", "Ly3/c;", BuildConfig.FLAVOR, "transform", "g", "(Lkotlin/jvm/functions/Function1;)Ly3/f;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Ljava/lang/ThreadLocal;", BuildConfig.FLAVOR, "c", "Ljava/lang/ThreadLocal;", "editLock", "Lu3/i;", "d", "Ltu/a;", "i", "(Landroid/content/Context;)Lu3/i;", "dataStore", "e", "Lu3/i;", "com.google.firebase-firebase-common"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C10273c {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ InterfaceC12978l<Object>[] f38822f = {C7252d0.m30329h(new C7277w(C10273c.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ThreadLocal<Boolean> editLock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11563a dataStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11610i<AbstractC13047f> dataStore;

    /* JADX INFO: renamed from: qf.c$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ly3/f;", "<anonymous>", "(Lav/p0;)Ly3/f;"}, m29993k = 3, m29994mv = {2, 0, 0})
    @InterfaceC6009f(m26365c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1", m26366f = "JavaDataStorage.kt", m26367l = {220}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC13047f>, Object> {

        /* JADX INFO: renamed from: t */
        public int f38828t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function1<C13044c, Unit> f38830v;

        /* JADX INFO: renamed from: qf.c$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ly3/c;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Ly3/c;)V"}, m29993k = 3, m29994mv = {2, 0, 0})
        @InterfaceC6009f(m26365c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1$1", m26366f = "JavaDataStorage.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class C14208a extends AbstractC6016m implements Function2<C13044c, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f38831t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f38832u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Function1<C13044c, Unit> f38833v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C14208a(Function1<? super C13044c, Unit> function1, InterfaceC4681b<? super C14208a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f38833v = function1;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                C14208a c14208a = new C14208a(this.f38833v, interfaceC4681b);
                c14208a.f38832u = obj;
                return c14208a;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f38831t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                this.f38833v.invoke((C13044c) this.f38832u);
                return Unit.f28062a;
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C13044c c13044c, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C14208a) create(c13044c, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super C13044c, Unit> function1, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f38830v = function1;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10273c.this.new a(this.f38830v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC13047f> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f38828t;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    if (Intrinsics.m30301c(C10273c.this.editLock.get(), C6005b.m26361a(true))) {
                        throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                    }
                    C10273c.this.editLock.set(C6005b.m26361a(true));
                    InterfaceC11610i interfaceC11610i = C10273c.this.dataStore;
                    C14208a c14208a = new C14208a(this.f38830v, null);
                    this.f38828t = 1;
                    obj = C13051j.m49865a(interfaceC11610i, c14208a, this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                AbstractC13047f abstractC13047f = (AbstractC13047f) obj;
                C10273c.this.editLock.set(C6005b.m26361a(false));
                return abstractC13047f;
            } catch (Throwable th2) {
                C10273c.this.editLock.set(C6005b.m26361a(false));
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: qf.c$b */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "Ly3/f$a;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)Ljava/util/Map;"}, m29993k = 3, m29994mv = {2, 0, 0})
    @InterfaceC6009f(m26365c = "com.google.firebase.datastorage.JavaDataStorage$getAllSync$1", m26366f = "JavaDataStorage.kt", m26367l = {170}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Map<AbstractC13047f.a<?>, ? extends Object>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f38834t;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10273c.this.new b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Map<AbstractC13047f.a<?>, ? extends Object>> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Map<AbstractC13047f.a<?>, Object> mapMo49833a;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f38834t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h data = C10273c.this.dataStore.getData();
                this.f38834t = 1;
                obj = C3924j.m20021v(data, this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            AbstractC13047f abstractC13047f = (AbstractC13047f) obj;
            return (abstractC13047f == null || (mapMo49833a = abstractC13047f.mo49833a()) == null) ? C7211k0.m30117j() : mapMo49833a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: qf.c$c */
    @Metadata(m29991d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, m29992d2 = {"T", "Lav/p0;", "<anonymous>"}, m29993k = 3, m29994mv = {2, 0, 0})
    @InterfaceC6009f(m26365c = "com.google.firebase.datastorage.JavaDataStorage$getSync$1", m26366f = "JavaDataStorage.kt", m26367l = {104}, m26368m = "invokeSuspend")
    public static final class c<T> extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super T>, Object> {

        /* JADX INFO: renamed from: t */
        public int f38836t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC13047f.a<T> f38838v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ T f38839w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC13047f.a<T> aVar, T t8, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f38838v = aVar;
            this.f38839w = t8;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10273c.this.new c(this.f38838v, this.f38839w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super T> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objMo49834b;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f38836t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h<T> data = C10273c.this.dataStore.getData();
                this.f38836t = 1;
                obj = C3924j.m20021v(data, this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            AbstractC13047f abstractC13047f = (AbstractC13047f) obj;
            return (abstractC13047f == null || (objMo49834b = abstractC13047f.mo49834b(this.f38838v)) == null) ? this.f38839w : objMo49834b;
        }
    }

    /* JADX INFO: renamed from: qf.c$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Ly3/f;", "<anonymous>", "(Lav/p0;)Ly3/f;"}, m29993k = 3, m29994mv = {2, 0, 0})
    @InterfaceC6009f(m26365c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1", m26366f = "JavaDataStorage.kt", m26367l = {145}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super AbstractC13047f>, Object> {

        /* JADX INFO: renamed from: t */
        public int f38840t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC13047f.a<T> f38842v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ T f38843w;

        /* JADX INFO: renamed from: qf.c$d$a */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ly3/c;", "it", BuildConfig.FLAVOR, "<anonymous>", "(Ly3/c;)V"}, m29993k = 3, m29994mv = {2, 0, 0})
        @InterfaceC6009f(m26365c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1$1", m26366f = "JavaDataStorage.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<C13044c, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f38844t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f38845u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ AbstractC13047f.a<T> f38846v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ T f38847w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC13047f.a<T> aVar, T t8, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f38846v = aVar;
                this.f38847w = t8;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                a aVar = new a(this.f38846v, this.f38847w, interfaceC4681b);
                aVar.f38845u = obj;
                return aVar;
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f38844t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                ((C13044c) this.f38845u).m49839i(this.f38846v, this.f38847w);
                return Unit.f28062a;
            }

            @Override // p638kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C13044c c13044c, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(c13044c, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC13047f.a<T> aVar, T t8, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f38842v = aVar;
            this.f38843w = t8;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10273c.this.new d(this.f38842v, this.f38843w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super AbstractC13047f> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f38840t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                return obj;
            }
            C13947o.m52701b(obj);
            InterfaceC11610i interfaceC11610i = C10273c.this.dataStore;
            a aVar = new a(this.f38842v, this.f38843w, null);
            this.f38840t = 1;
            Object objM49865a = C13051j.m49865a(interfaceC11610i, aVar, this);
            return objM49865a == objM24843e ? objM24843e : objM49865a;
        }
    }

    public C10273c(@NotNull Context context, @NotNull String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        this.context = context;
        this.name = name;
        this.editLock = new ThreadLocal<>();
        this.dataStore = C12781a.m48597b(name, new C11974b(new Function1() { // from class: qf.a
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10273c.m41147e(this.f38820a, (C11600d) obj);
            }
        }), new Function1() { // from class: qf.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10273c.m41148f(this.f38821a, (Context) obj);
            }
        }, null, 8, null);
        this.dataStore = m41151i(context);
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC13047f m41147e(C10273c c10273c, C11600d ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        Log.w(C7252d0.m30323b(C10273c.class).mo30348h(), "CorruptionException in " + c10273c.name + " DataStore running in process " + Process.myPid(), ex);
        return C13048g.m49851a();
    }

    /* JADX INFO: renamed from: f */
    public static final List m41148f(C10273c c10273c, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7218o.m30201d(C12789i.m48660b(it, c10273c.name, null, 4, null));
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final AbstractC13047f m41149g(@NotNull Function1<? super C13044c, Unit> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        return (AbstractC13047f) C0992j.m5717b(null, new a(transform, null), 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final Map<AbstractC13047f.a<?>, Object> m41150h() {
        return (Map) C0992j.m5717b(null, new b(null), 1, null);
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC11610i<AbstractC13047f> m41151i(Context context) {
        return (InterfaceC11610i) this.dataStore.getValue(context, f38822f[0]);
    }

    /* JADX INFO: renamed from: j */
    public final <T> T m41152j(@NotNull AbstractC13047f.a<T> key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) C0992j.m5717b(null, new c(key, defaultValue, null), 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final <T> AbstractC13047f m41153k(@NotNull AbstractC13047f.a<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (AbstractC13047f) C0992j.m5717b(null, new d(key, value, null), 1, null);
    }
}
