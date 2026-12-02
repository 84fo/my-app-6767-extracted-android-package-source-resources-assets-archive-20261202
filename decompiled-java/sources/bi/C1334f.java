package bi;

import android.content.SharedPreferences;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.flags.C2962a;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p340ok.C9721q;
import p605yu.C13422p;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: bi.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010#\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ3\u0010\u000f\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003J \u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010\u001d\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010#\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010\u001c\u0012\u0004\b%\u0010\u0003\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\"\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010+\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010\u001c\u0012\u0004\b-\u0010\u0003\u001a\u0004\b+\u0010\u001e\"\u0004\b,\u0010 R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R-\u00107\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f040302*\u00020.8F¢\u0006\u0006\u001a\u0004\b5\u00106R$\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0402*\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00106¨\u0006:"}, m29992d2 = {"Lbi/f;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/SharedPreferences;", "sharedPreferences", BuildConfig.FLAVOR, "p", "(Landroid/content/SharedPreferences;)V", "h", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "flagsToUpdate", "isBackgroundRefresh", "j", "(Ljava/util/Map;Landroid/content/SharedPreferences;Z)V", "q", "cachingKey", "defaultValue", "l", "(Ljava/lang/String;Z)Z", "o", BuildConfig.FLAVOR, "b", "Ljava/util/Set;", "readBeforeFetch", "c", "Z", "isFetchFinished", "()Z", "setFetchFinished", "(Z)V", "isFetchFinished$annotations", "d", "isFetchForNativeFinished", "setFetchForNativeFinished", "isFetchForNativeFinished$annotations", BuildConfig.FLAVOR, "e", "Ljava/util/Map;", "flagLocalCache", "f", "isCacheInitialized", "setCacheInitialized", "isCacheInitialized$annotations", "Lbi/g;", "g", "Lbi/g;", "flags", "Lkotlin/sequences/Sequence;", BuildConfig.FLAVOR, "Lcom/roblox/client/flags/a;", "m", "(Lbi/g;)Lkotlin/sequences/Sequence;", "cachedFlagEntries", "n", "cachedFlags", "flags_prodRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1334f {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static boolean isFetchFinished;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static boolean isFetchForNativeFinished;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static volatile boolean isCacheInitialized;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static InterfaceC1335g flags;

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1334f f5715a = new C1334f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> readBeforeFetch = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, Boolean> flagLocalCache = new LinkedHashMap();

    /* JADX INFO: renamed from: bi.f$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f5722a = new a();

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof C2962a);
        }
    }

    /* JADX INFO: renamed from: bi.f$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final b f5723a = new b();

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(obj instanceof Map.Entry);
        }
    }

    static {
        InterfaceC1337i interfaceC1337iM7066a = C1336h.m7066a();
        Intrinsics.checkNotNullExpressionValue(interfaceC1337iM7066a, "get(...)");
        flags = interfaceC1337iM7066a;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m7049e(Map.Entry entry) {
        return ((C2962a) entry.getValue()).m15469a();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m7050f(Map.Entry entry) {
        return ((C2962a) entry.getValue()).m15469a();
    }

    /* JADX INFO: renamed from: g */
    public static final C2962a m7051g(Map.Entry entry) {
        Intrinsics.checkNotNull(entry);
        return (C2962a) entry.getValue();
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m7052i(C2962a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !(it instanceof C2962a.d);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m7053k(C1334f c1334f, Map map, SharedPreferences sharedPreferences, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        c1334f.m7055j(map, sharedPreferences, z10);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m7054h(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        if (isFetchFinished) {
            C9721q.m38951k("FlagCache", "Duplicate cacheAndLoadServerFlags call! Please file a ticket to MOBAPP to report this log.");
            return;
        }
        Sequence<C2962a> sequenceM51122p = C13422p.m51122p(m7058n(flags), new Function1() { // from class: bi.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C1334f.m7052i((C2962a) obj));
            }
        });
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (C2962a c2962a : sequenceM51122p) {
            Boolean bool = (Boolean) c2962a.m15478j(c2962a.m15473e());
            String strMo15470b = c2962a.mo15470b();
            Intrinsics.checkNotNullExpressionValue(strMo15470b, "cachingKey(...)");
            Intrinsics.checkNotNull(bool);
            editorEdit.putBoolean(strMo15470b, bool.booleanValue());
            C9721q.m38942b("FlagCache", "Saved " + strMo15470b + " to SharedPreference with value " + bool + ", priority " + c2962a.m15473e() + ".");
            if (readBeforeFetch.contains(strMo15470b)) {
                C9721q.m38942b("FlagCache", "Won't update " + strMo15470b + " in memory since it's been read before.");
            } else {
                flagLocalCache.put(strMo15470b, bool);
            }
        }
        editorEdit.apply();
        isFetchFinished = true;
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m7055j(@NotNull Map<String, Boolean> flagsToUpdate, @NotNull SharedPreferences sharedPreferences, boolean isBackgroundRefresh) {
        Intrinsics.checkNotNullParameter(flagsToUpdate, "flagsToUpdate");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        if (!isBackgroundRefresh && isFetchForNativeFinished) {
            C9721q.m38951k("FlagCache", "Duplicate cacheAndUpdateNativeFlags call! Please file a ticket to MOBAPP to report this log.");
            return;
        }
        C9721q.m38942b("FlagCache", "(NativeFlag): Size of flag-Map to update = " + flagsToUpdate.size());
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (Map.Entry<String, Boolean> entry : flagsToUpdate.entrySet()) {
            String key = entry.getKey();
            Boolean value = entry.getValue();
            boolean zBooleanValue = value.booleanValue();
            editorEdit.putBoolean(key, zBooleanValue);
            C9721q.m38949i("FlagCache", "(NativeFlag): Saved " + key + " = " + zBooleanValue + " to SharedPreference");
            if (readBeforeFetch.contains(key)) {
                C9721q.m38942b("FlagCache", "(NativeFlag) Won't update " + key + " in memory since it's been read.");
            } else if (!isBackgroundRefresh) {
                flagLocalCache.put(key, value);
            }
        }
        editorEdit.apply();
        if (!isBackgroundRefresh) {
            isFetchForNativeFinished = true;
        }
    }

    /* JADX INFO: renamed from: l */
    public final synchronized boolean m7056l(@NotNull String cachingKey, boolean defaultValue) {
        try {
            Intrinsics.checkNotNullParameter(cachingKey, "cachingKey");
            if (!isFetchFinished) {
                readBeforeFetch.add(cachingKey);
            }
            Boolean bool = flagLocalCache.get(cachingKey);
            if (bool != null) {
                return bool.booleanValue();
            }
            C9721q.m38945e("FlagCache", "FlagCache doesn't contain " + cachingKey + ".");
            return defaultValue;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: m */
    public final Sequence<Map.Entry<String, C2962a<Boolean>>> m7057m(@NotNull InterfaceC1335g interfaceC1335g) {
        Intrinsics.checkNotNullParameter(interfaceC1335g, "<this>");
        Set<Map.Entry<String, C2962a>> setMo7065Z3 = interfaceC1335g.mo7065Z3();
        Intrinsics.checkNotNullExpressionValue(setMo7065Z3, "getEntrySet(...)");
        Sequence<Map.Entry<String, C2962a<Boolean>>> sequenceM51122p = C13422p.m51122p(C13422p.m51122p(CollectionsKt.m30023U(setMo7065Z3), new Function1() { // from class: bi.e
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C1334f.m7049e((Map.Entry) obj));
            }
        }), b.f5723a);
        Intrinsics.m30302d(sequenceM51122p, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return sequenceM51122p;
    }

    /* JADX INFO: renamed from: n */
    public final Sequence<C2962a<Boolean>> m7058n(InterfaceC1335g interfaceC1335g) {
        Set<Map.Entry<String, C2962a>> setMo7065Z3 = interfaceC1335g.mo7065Z3();
        Intrinsics.checkNotNullExpressionValue(setMo7065Z3, "getEntrySet(...)");
        Sequence<C2962a<Boolean>> sequenceM51122p = C13422p.m51122p(C13422p.m51130x(C13422p.m51122p(CollectionsKt.m30023U(setMo7065Z3), new Function1() { // from class: bi.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C1334f.m7050f((Map.Entry) obj));
            }
        }), new Function1() { // from class: bi.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C1334f.m7051g((Map.Entry) obj);
            }
        }), a.f5722a);
        Intrinsics.m30302d(sequenceM51122p, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        return sequenceM51122p;
    }

    /* JADX INFO: renamed from: o */
    public final synchronized boolean m7059o(@NotNull String cachingKey, boolean defaultValue) {
        try {
            Intrinsics.checkNotNullParameter(cachingKey, "cachingKey");
            if (!isFetchForNativeFinished) {
                readBeforeFetch.add(cachingKey);
            }
            Boolean bool = flagLocalCache.get(cachingKey);
            if (bool != null) {
                return bool.booleanValue();
            }
            C9721q.m38945e("FlagCache", "FlagCache doesn't contain Native " + cachingKey + ".");
            return defaultValue;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    public final synchronized void m7060p(@NotNull SharedPreferences sharedPreferences) {
        try {
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            if (isCacheInitialized) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (C2962a<Boolean> c2962a : f5715a.m7058n(flags)) {
                Boolean boolM15478j = c2962a.m15478j(c2962a.m15473e());
                String strMo15470b = c2962a.mo15470b();
                Intrinsics.checkNotNullExpressionValue(strMo15470b, "cachingKey(...)");
                Map<String, Boolean> map = flagLocalCache;
                Intrinsics.checkNotNull(boolM15478j);
                map.put(strMo15470b, Boolean.valueOf(sharedPreferences.getBoolean(strMo15470b, boolM15478j.booleanValue())));
                editorEdit.remove(strMo15470b);
                C9721q.m38942b("FlagCache", "Loaded and removed flag " + strMo15470b + " from SharedPreference with value " + map.get(strMo15470b));
            }
            editorEdit.commit();
            isCacheInitialized = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q */
    public final synchronized void m7061q() {
        isFetchFinished = false;
        isFetchForNativeFinished = false;
    }
}
