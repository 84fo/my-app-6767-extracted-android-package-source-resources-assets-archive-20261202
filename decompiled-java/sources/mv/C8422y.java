package mv;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p317nv.C9053k;
import p400qu.InterfaceC10549a;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.jvm.internal.C7258g0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: mv.y */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 &2\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0002\t&B\u0017\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0016H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b(\u0010\"¨\u0006)"}, m29992d2 = {"Lmv/y;", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "namesAndValues", "<init>", "([Ljava/lang/String;)V", "name", "a", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "index", "c", "(I)Ljava/lang/String;", "g", BuildConfig.FLAVOR, "d", "()Ljava/util/Set;", BuildConfig.FLAVOR, "h", "(Ljava/lang/String;)Ljava/util/List;", BuildConfig.FLAVOR, "iterator", "()Ljava/util/Iterator;", "Lmv/y$a;", "e", "()Lmv/y$a;", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "[Ljava/lang/String;", "b", "()[Ljava/lang/String;", "size", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8422y implements Iterable<Pair<? extends String, ? extends String>>, InterfaceC10549a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C8422y f32191c = new C8422y(new String[0]);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String[] namesAndValues;

    /* JADX INFO: renamed from: mv.y$a */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0011\u0010\u000bJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0007J \u0010\u0013\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Lmv/y$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "line", "c", "(Ljava/lang/String;)Lmv/y$a;", "name", "value", "a", "(Ljava/lang/String;Ljava/lang/String;)Lmv/y$a;", "e", "Lmv/y;", "headers", "b", "(Lmv/y;)Lmv/y$a;", "d", "i", "j", "g", "(Ljava/lang/String;)Ljava/lang/String;", "f", "()Lmv/y;", BuildConfig.FLAVOR, "Ljava/util/List;", "h", "()Ljava/util/List;", "namesAndValues", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<String> namesAndValues = new ArrayList(20);

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m34579a(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            return C9053k.m36954b(this, name, value);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m34580b(@NotNull C8422y headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return C9053k.m36955c(this, headers);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final a m34581c(@NotNull String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            int iM0 = StringsKt.m30506m0(line, ':', 1, false, 4, null);
            if (iM0 != -1) {
                String strSubstring = line.substring(0, iM0);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = line.substring(iM0 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                m34582d(strSubstring, strSubstring2);
                return this;
            }
            if (line.charAt(0) != ':') {
                m34582d(BuildConfig.FLAVOR, line);
                return this;
            }
            String strSubstring3 = line.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            m34582d(BuildConfig.FLAVOR, strSubstring3);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final a m34582d(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            return C9053k.m36956d(this, name, value);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final a m34583e(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            C9053k.m36971s(name);
            m34582d(name, value);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public final C8422y m34584f() {
            return C9053k.m36957e(this);
        }

        @Nullable
        /* JADX INFO: renamed from: g */
        public final String m34585g(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return C9053k.m36959g(this, name);
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public final List<String> m34586h() {
            return this.namesAndValues;
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public final a m34587i(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return C9053k.m36966n(this, name);
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final a m34588j(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            return C9053k.m36967o(this, name, value);
        }
    }

    /* JADX INFO: renamed from: mv.y$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lmv/y$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "namesAndValues", "Lmv/y;", "a", "([Ljava/lang/String;)Lmv/y;", "EMPTY", "Lmv/y;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C8422y m34589a(@NotNull String... namesAndValues) {
            Intrinsics.checkNotNullParameter(namesAndValues, "namesAndValues");
            return C9053k.m36962j((String[]) Arrays.copyOf(namesAndValues, namesAndValues.length));
        }

        public Companion() {
        }
    }

    public C8422y(@NotNull String[] namesAndValues) {
        Intrinsics.checkNotNullParameter(namesAndValues, "namesAndValues");
        this.namesAndValues = namesAndValues;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public static final C8422y m34571f(@NotNull String... strArr) {
        return INSTANCE.m34589a(strArr);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m34572a(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return C9053k.m36961i(this.namesAndValues, name);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String[] getNamesAndValues() {
        return this.namesAndValues;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m34574c(int index) {
        return C9053k.m36964l(this, index);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final Set<String> m34575d() {
        TreeSet treeSet = new TreeSet(C7318x.m30624G(C7258g0.f28165a));
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            treeSet.add(m34574c(i10));
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(...)");
        return setUnmodifiableSet;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final a m34576e() {
        return C9053k.m36965m(this);
    }

    public boolean equals(@Nullable Object other) {
        return C9053k.m36958f(this, other);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final String m34577g(int index) {
        return C9053k.m36969q(this, index);
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final List<String> m34578h(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return C9053k.m36970r(this, name);
    }

    public int hashCode() {
        return C9053k.m36960h(this);
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Pair<? extends String, ? extends String>> iterator() {
        return C9053k.m36963k(this);
    }

    public final int size() {
        return this.namesAndValues.length / 2;
    }

    @NotNull
    public String toString() {
        return C9053k.m36968p(this);
    }
}
