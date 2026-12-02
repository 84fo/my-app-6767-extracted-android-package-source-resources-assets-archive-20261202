package p550x3;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p369pu.InterfaceC10125n;
import p521w3.C12416a;
import p521w3.C12418c;
import p581y3.AbstractC13047f;
import p581y3.C13044c;
import p581y3.C13050i;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x3.i */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a5\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\u000e\u001a$\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00102\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\" \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m29992d2 = {"Landroid/content/Context;", "context", BuildConfig.FLAVOR, "sharedPreferencesName", BuildConfig.FLAVOR, "keysToMigrate", "Lw3/a;", "Ly3/f;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;)Lw3/a;", "Lkotlin/Function3;", "Lw3/c;", "Leu/b;", BuildConfig.FLAVOR, "d", "()Lpu/n;", "Lkotlin/Function2;", BuildConfig.FLAVOR, "e", "(Ljava/util/Set;)Lkotlin/jvm/functions/Function2;", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "MIGRATE_ALL_KEYS", "datastore-preferences_release"}, m29993k = 2, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C12789i {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final Set<String> f46457a = new LinkedHashSet();

    /* JADX INFO: renamed from: x3.i$a */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m29992d2 = {"Lw3/c;", "sharedPrefs", "Ly3/f;", "currentData", "<anonymous>", "(Lw3/c;Ly3/f;)Ly3/f;"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", m26366f = "SharedPreferencesMigration.android.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements InterfaceC10125n<C12418c, AbstractC13047f, InterfaceC4681b<? super AbstractC13047f>, Object> {

        /* JADX INFO: renamed from: t */
        public int f46458t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f46459u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f46460v;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(3, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            C5447c.m24843e();
            if (this.f46458t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C12418c c12418c = (C12418c) this.f46459u;
            AbstractC13047f abstractC13047f = (AbstractC13047f) this.f46460v;
            Set<AbstractC13047f.a<?>> setKeySet = abstractC13047f.mo49833a().keySet();
            ArrayList arrayList = new ArrayList(C7222q.m30228u(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC13047f.a) it.next()).getName());
            }
            Map<String, Object> mapM47971a = c12418c.m47971a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : mapM47971a.entrySet()) {
                if (!arrayList.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            C13044c c13044cM49846c = abstractC13047f.m49846c();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Boolean) {
                    c13044cM49846c.m49839i(C13050i.m49857a(str), value);
                } else if (value instanceof Float) {
                    c13044cM49846c.m49839i(C13050i.m49860d(str), value);
                } else if (value instanceof Integer) {
                    c13044cM49846c.m49839i(C13050i.m49861e(str), value);
                } else if (value instanceof Long) {
                    c13044cM49846c.m49839i(C13050i.m49862f(str), value);
                } else if (value instanceof String) {
                    c13044cM49846c.m49839i(C13050i.m49863g(str), value);
                } else if (value instanceof Set) {
                    AbstractC13047f.a<Set<String>> aVarM49864h = C13050i.m49864h(str);
                    Intrinsics.m30302d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    c13044cM49846c.m49839i(aVarM49864h, (Set) value);
                }
            }
            return c13044cM49846c.m49847d();
        }

        @Override // p369pu.InterfaceC10125n
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull C12418c c12418c, @NotNull AbstractC13047f abstractC13047f, @Nullable InterfaceC4681b<? super AbstractC13047f> interfaceC4681b) {
            a aVar = new a(interfaceC4681b);
            aVar.f46459u = c12418c;
            aVar.f46460v = abstractC13047f;
            return aVar.invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: x3.i$b */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ly3/f;", "prefs", BuildConfig.FLAVOR, "<anonymous>", "(Ly3/f;)Z"}, m29993k = 3, m29994mv = {1, 8, 0})
    @InterfaceC6009f(m26365c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", m26366f = "SharedPreferencesMigration.android.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<AbstractC13047f, InterfaceC4681b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: t */
        public int f46461t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f46462u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Set<String> f46463v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Set<String> set, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f46463v = set;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            b bVar = new b(this.f46463v, interfaceC4681b);
            bVar.f46462u = obj;
            return bVar;
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            C5447c.m24843e();
            if (this.f46461t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            Set<AbstractC13047f.a<?>> setKeySet = ((AbstractC13047f) this.f46462u).mo49833a().keySet();
            ArrayList arrayList = new ArrayList(C7222q.m30228u(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC13047f.a) it.next()).getName());
            }
            boolean z10 = true;
            if (this.f46463v != C12789i.m48661c()) {
                Set<String> set = this.f46463v;
                if ((set instanceof Collection) && set.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator<T> it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                        }
                    }
                    z10 = false;
                }
            }
            return C6005b.m26361a(z10);
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull AbstractC13047f abstractC13047f, @Nullable InterfaceC4681b<? super Boolean> interfaceC4681b) {
            return ((b) create(abstractC13047f, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C12416a<AbstractC13047f> m48659a(@NotNull Context context, @NotNull String sharedPreferencesName, @NotNull Set<String> keysToMigrate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferencesName, "sharedPreferencesName");
        Intrinsics.checkNotNullParameter(keysToMigrate, "keysToMigrate");
        if (keysToMigrate != f46457a) {
            return new C12416a<>(context, sharedPreferencesName, keysToMigrate, m48663e(keysToMigrate), m48662d());
        }
        return new C12416a<>(context, sharedPreferencesName, null, m48663e(keysToMigrate), m48662d(), 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C12416a m48660b(Context context, String str, Set set, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            set = f46457a;
        }
        return m48659a(context, str, set);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final Set<String> m48661c() {
        return f46457a;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC10125n<C12418c, AbstractC13047f, InterfaceC4681b<? super AbstractC13047f>, Object> m48662d() {
        return new a(null);
    }

    /* JADX INFO: renamed from: e */
    public static final Function2<AbstractC13047f, InterfaceC4681b<? super Boolean>, Object> m48663e(Set<String> set) {
        return new b(set, null);
    }
}
