package p521w3;

import android.content.Context;
import android.content.SharedPreferences;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p468u3.InterfaceC11606g;
import p634zt.C13941i;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w3.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010#\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u001bB\u0089\u0001\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015By\b\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t\u0012(\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e¢\u0006\u0004\b\u0014\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001d\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 R0\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R6\u0010\u0010\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\"R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$R\u001b\u0010(\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001c\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, m29992d2 = {"Lw3/a;", "T", "Lu3/g;", "Lkotlin/Function0;", "Landroid/content/SharedPreferences;", "produceSharedPreferences", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "keysToMigrate", "Lkotlin/Function2;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "shouldRunMigration", "Lkotlin/Function3;", "Lw3/c;", "migrate", "Landroid/content/Context;", "context", "name", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/util/Set;Lkotlin/jvm/functions/Function2;Lpu/n;Landroid/content/Context;Ljava/lang/String;)V", "sharedPreferencesName", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;Lkotlin/jvm/functions/Function2;Lpu/n;)V", "currentData", "a", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "c", BuildConfig.FLAVOR, "b", "(Leu/b;)Ljava/lang/Object;", "d", "(Landroid/content/Context;Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function2;", "Lpu/n;", "Landroid/content/Context;", "Ljava/lang/String;", "e", "Lzt/h;", "()Landroid/content/SharedPreferences;", "sharedPrefs", BuildConfig.FLAVOR, "f", "Ljava/util/Set;", "keySet", "datastore_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C12416a<T> implements InterfaceC11606g<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<T, InterfaceC4681b<? super Boolean>, Object> shouldRunMigration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10125n<C12418c, T, InterfaceC4681b<? super T>, Object> migrate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String name;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h sharedPrefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final Set<String> keySet;

    /* JADX INFO: renamed from: w3.a$a */
    @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "T", "it"}, m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.migrations.SharedPreferencesMigration$3", m26366f = "SharedPreferencesMigration.android.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<T, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f45675t;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            return new a(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            C5447c.m24843e();
            if (this.f45675t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C6005b.m26361a(true);
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(T t8, @Nullable InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return ((a) create(t8, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: w3.a$b */
    @Metadata(m29991d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"T", "Landroid/content/SharedPreferences;", "b", "()Landroid/content/SharedPreferences;"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class b extends AbstractC7267m implements Function0<SharedPreferences> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f45676i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f45677j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, String str) {
            super(0);
            this.f45676i = context;
            this.f45677j = str;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.f45676i.getSharedPreferences(this.f45677j, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    /* JADX INFO: renamed from: w3.a$c */
    @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lw3/a$c;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "name", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;Ljava/lang/String;)Z", "datastore_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final c f45678a = new c();

        /* JADX INFO: renamed from: a */
        public static final boolean m47969a(@NotNull Context context, @NotNull String name) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    /* JADX INFO: renamed from: w3.a$d */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.migrations.SharedPreferencesMigration", m26366f = "SharedPreferencesMigration.android.kt", m26367l = {151}, m26368m = "shouldMigrate")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f45679t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f45680u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C12416a<T> f45681v;

        /* JADX INFO: renamed from: w */
        public int f45682w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C12416a<T> c12416a, InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
            this.f45681v = c12416a;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f45680u = obj;
            this.f45682w |= Integer.MIN_VALUE;
            return this.f45681v.mo45033a(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12416a(Function0<? extends SharedPreferences> function0, Set<String> set, Function2<? super T, ? super InterfaceC4681b<? super Boolean>, ? extends Object> function2, InterfaceC10125n<? super C12418c, ? super T, ? super InterfaceC4681b<? super T>, ? extends Object> interfaceC10125n, Context context, String str) {
        this.shouldRunMigration = function2;
        this.migrate = interfaceC10125n;
        this.context = context;
        this.name = str;
        this.sharedPrefs = C13941i.m52686a(function0);
        this.keySet = set == C12417b.m47970a() ? null : CollectionsKt.m30017P0(set);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p468u3.InterfaceC11606g
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo45033a(T t8, @NotNull InterfaceC4681b<? super Boolean> interfaceC4681b) {
        d dVar;
        C12416a<T> c12416a;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f45682w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f45682w = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, interfaceC4681b);
            }
        } else {
            dVar = new d(this, interfaceC4681b);
        }
        Object objInvoke = dVar.f45680u;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f45682w;
        boolean z10 = true;
        if (i11 == 0) {
            C13947o.m52701b(objInvoke);
            Function2<T, InterfaceC4681b<? super Boolean>, Object> function2 = this.shouldRunMigration;
            dVar.f45679t = this;
            dVar.f45682w = 1;
            objInvoke = function2.invoke(t8, dVar);
            if (objInvoke == objM24843e) {
                return objM24843e;
            }
            c12416a = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c12416a = (C12416a) dVar.f45679t;
            C13947o.m52701b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return C6005b.m26361a(false);
        }
        Set<String> set = c12416a.keySet;
        if (set == null) {
            Map<String, ?> all = c12416a.m47966e().getAll();
            Intrinsics.checkNotNullExpressionValue(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z10 = false;
            }
        } else {
            Set<String> set2 = set;
            SharedPreferences sharedPreferencesM47966e = c12416a.m47966e();
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z10 = false;
            } else {
                Iterator<T> it = set2.iterator();
                while (it.hasNext()) {
                    if (sharedPreferencesM47966e.contains((String) it.next())) {
                    }
                }
                z10 = false;
            }
        }
        return C6005b.m26361a(z10);
    }

    @Override // p468u3.InterfaceC11606g
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo45034b(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws IOException {
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = m47966e().edit();
        Set<String> set = this.keySet;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (m47966e().getAll().isEmpty() && (context = this.context) != null && (str = this.name) != null) {
            m47965d(context, str);
        }
        Set<String> set2 = this.keySet;
        if (set2 != null) {
            set2.clear();
        }
        return Unit.f28062a;
    }

    @Override // p468u3.InterfaceC11606g
    @Nullable
    /* JADX INFO: renamed from: c */
    public Object mo45035c(T t8, @NotNull InterfaceC4681b<? super T> interfaceC4681b) {
        return this.migrate.invoke(new C12418c(m47966e(), this.keySet), t8, interfaceC4681b);
    }

    /* JADX INFO: renamed from: d */
    public final void m47965d(Context context, String name) {
        c.m47969a(context, name);
    }

    /* JADX INFO: renamed from: e */
    public final SharedPreferences m47966e() {
        return (SharedPreferences) this.sharedPrefs.getValue();
    }

    public /* synthetic */ C12416a(Context context, String str, Set set, Function2 function2, InterfaceC10125n interfaceC10125n, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i10 & 4) != 0 ? C12417b.m47970a() : set, (i10 & 8) != 0 ? new a(null) : function2, interfaceC10125n);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12416a(@NotNull Context context, @NotNull String sharedPreferencesName, @NotNull Set<String> keysToMigrate, @NotNull Function2<? super T, ? super InterfaceC4681b<? super Boolean>, ? extends Object> shouldRunMigration, @NotNull InterfaceC10125n<? super C12418c, ? super T, ? super InterfaceC4681b<? super T>, ? extends Object> migrate) {
        this(new b(context, sharedPreferencesName), keysToMigrate, shouldRunMigration, migrate, context, sharedPreferencesName);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        Intrinsics.checkNotNullParameter(shouldRunMigration, "shouldRunMigration");
        Intrinsics.checkNotNullParameter(migrate, "migrate");
    }
}
