package p067d5;

import com.github.luben.zstd.BuildConfig;
import cu.C3457a;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7312r;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: d5.p */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\r\u001a\u00020\u0003*\u00020\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0006*\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\t*\u00020\fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u0019\u001a\u00020\u0003*\u00020\u00182\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\t*\u00020\u0018H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010 \u001a\u00020\u0003*\u00020\u001f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b \u0010!\u001a\u0013\u0010\"\u001a\u00020\u0006*\u00020\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\t*\u00020\u001fH\u0000¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010(\u001a\u00020\t2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030&H\u0000¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010*\u001a\u00020\t*\u0006\u0012\u0002\b\u00030&H\u0002¢\u0006\u0004\b*\u0010)\u001a\u0017\u0010+\u001a\u00020\t*\u0006\u0012\u0002\b\u00030&H\u0002¢\u0006\u0004\b+\u0010)¨\u0006,"}, m29992d2 = {"Ld5/o;", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "f", "(Ld5/o;Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "k", "(Ld5/o;)I", BuildConfig.FLAVOR, "q", "(Ld5/o;)Ljava/lang/String;", "Ld5/o$a;", "c", "(Ld5/o$a;Ljava/lang/Object;)Z", "current", "b", "(Ljava/lang/String;Ljava/lang/String;)Z", "a", "(Ljava/lang/String;)Z", "h", "(Ld5/o$a;)I", "n", "(Ld5/o$a;)Ljava/lang/String;", "Ld5/o$c;", "d", "(Ld5/o$c;Ljava/lang/Object;)Z", "i", "(Ld5/o$c;)I", "o", "(Ld5/o$c;)Ljava/lang/String;", "Ld5/o$d;", "e", "(Ld5/o$d;Ljava/lang/Object;)Z", "j", "(Ld5/o$d;)I", "p", "(Ld5/o$d;)Ljava/lang/String;", BuildConfig.FLAVOR, "collection", "g", "(Ljava/util/Collection;)Ljava/lang/String;", "m", "l", "room-runtime"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3572p {

    /* JADX INFO: renamed from: d5.p$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a(((C3571o.a) t8).name, ((C3571o.a) t10).name);
        }
    }

    /* JADX INFO: renamed from: d5.p$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a(((C3571o.d) t8).name, ((C3571o.d) t10).name);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m19039a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            int i13 = i12 + 1;
            if (i12 == 0 && cCharAt != '(') {
                return false;
            }
            if (cCharAt == '(') {
                i11++;
            } else if (cCharAt == ')' && (i11 = i11 - 1) == 0 && i12 != str.length() - 1) {
                return false;
            }
            i10++;
            i12 = i13;
        }
        return i11 == 0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m19040b(@NotNull String current, @Nullable String str) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (Intrinsics.m30301c(current, str)) {
            return true;
        }
        if (!m19039a(current)) {
            return false;
        }
        String strSubstring = current.substring(1, current.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return Intrinsics.m30301c(StringsKt.m30509n1(strSubstring).toString(), str);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m19041c(@NotNull C3571o.a aVar, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof C3571o.a)) {
            return false;
        }
        C3571o.a aVar2 = (C3571o.a) obj;
        if (aVar.m19037a() != aVar2.m19037a() || !Intrinsics.m30301c(aVar.name, aVar2.name) || aVar.notNull != aVar2.notNull) {
            return false;
        }
        String str = aVar.defaultValue;
        String str2 = aVar2.defaultValue;
        if (aVar.createdFrom == 1 && aVar2.createdFrom == 2 && str != null && !m19040b(str, str2)) {
            return false;
        }
        if (aVar.createdFrom == 2 && aVar2.createdFrom == 1 && str2 != null && !m19040b(str2, str)) {
            return false;
        }
        int i10 = aVar.createdFrom;
        return (i10 == 0 || i10 != aVar2.createdFrom || (str == null ? str2 == null : m19040b(str, str2))) && aVar.affinity == aVar2.affinity;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m19042d(@NotNull C3571o.c cVar, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar == obj) {
            return true;
        }
        if (!(obj instanceof C3571o.c)) {
            return false;
        }
        C3571o.c cVar2 = (C3571o.c) obj;
        if (Intrinsics.m30301c(cVar.referenceTable, cVar2.referenceTable) && Intrinsics.m30301c(cVar.onDelete, cVar2.onDelete) && Intrinsics.m30301c(cVar.onUpdate, cVar2.onUpdate) && Intrinsics.m30301c(cVar.columnNames, cVar2.columnNames)) {
            return Intrinsics.m30301c(cVar.referenceColumnNames, cVar2.referenceColumnNames);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m19043e(@NotNull C3571o.d dVar, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        if (dVar == obj) {
            return true;
        }
        if (!(obj instanceof C3571o.d)) {
            return false;
        }
        C3571o.d dVar2 = (C3571o.d) obj;
        if (dVar.unique == dVar2.unique && Intrinsics.m30301c(dVar.columns, dVar2.columns) && Intrinsics.m30301c(dVar.orders, dVar2.orders)) {
            return C7318x.m30637T(dVar.name, "index_", false, 2, null) ? C7318x.m30637T(dVar2.name, "index_", false, 2, null) : Intrinsics.m30301c(dVar.name, dVar2.name);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m19044f(@NotNull C3571o c3571o, @Nullable Object obj) {
        Set<C3571o.d> set;
        Intrinsics.checkNotNullParameter(c3571o, "<this>");
        if (c3571o == obj) {
            return true;
        }
        if (!(obj instanceof C3571o)) {
            return false;
        }
        C3571o c3571o2 = (C3571o) obj;
        if (!Intrinsics.m30301c(c3571o.name, c3571o2.name) || !Intrinsics.m30301c(c3571o.columns, c3571o2.columns) || !Intrinsics.m30301c(c3571o.foreignKeys, c3571o2.foreignKeys)) {
            return false;
        }
        Set<C3571o.d> set2 = c3571o.indices;
        if (set2 == null || (set = c3571o2.indices) == null) {
            return true;
        }
        return Intrinsics.m30301c(set2, set);
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final String m19045g(@NotNull Collection<?> collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return C7312r.m30609j(CollectionsKt.m30042m0(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null) + "},";
    }

    /* JADX INFO: renamed from: h */
    public static final int m19046h(@NotNull C3571o.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return (((((aVar.name.hashCode() * 31) + aVar.affinity) * 31) + (aVar.notNull ? 1231 : 1237)) * 31) + aVar.primaryKeyPosition;
    }

    /* JADX INFO: renamed from: i */
    public static final int m19047i(@NotNull C3571o.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return (((((((cVar.referenceTable.hashCode() * 31) + cVar.onDelete.hashCode()) * 31) + cVar.onUpdate.hashCode()) * 31) + cVar.columnNames.hashCode()) * 31) + cVar.referenceColumnNames.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public static final int m19048j(@NotNull C3571o.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return ((((((C7318x.m30637T(dVar.name, "index_", false, 2, null) ? -1184239155 : dVar.name.hashCode()) * 31) + (dVar.unique ? 1 : 0)) * 31) + dVar.columns.hashCode()) * 31) + dVar.orders.hashCode();
    }

    /* JADX INFO: renamed from: k */
    public static final int m19049k(@NotNull C3571o c3571o) {
        Intrinsics.checkNotNullParameter(c3571o, "<this>");
        return (((c3571o.name.hashCode() * 31) + c3571o.columns.hashCode()) * 31) + c3571o.foreignKeys.hashCode();
    }

    /* JADX INFO: renamed from: l */
    public static final String m19050l(Collection<?> collection) {
        return C7312r.m30609j(CollectionsKt.m30042m0(collection, ",", null, null, 0, null, null, 62, null), null, 1, null) + C7312r.m30609j(" }", null, 1, null);
    }

    /* JADX INFO: renamed from: m */
    public static final String m19051m(Collection<?> collection) {
        return C7312r.m30609j(CollectionsKt.m30042m0(collection, ",", null, null, 0, null, null, 62, null), null, 1, null) + C7312r.m30609j("},", null, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public static final String m19052n(@NotNull C3571o.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |Column {\n            |   name = '");
        sb2.append(aVar.name);
        sb2.append("',\n            |   type = '");
        sb2.append(aVar.type);
        sb2.append("',\n            |   affinity = '");
        sb2.append(aVar.affinity);
        sb2.append("',\n            |   notNull = '");
        sb2.append(aVar.notNull);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(aVar.primaryKeyPosition);
        sb2.append("',\n            |   defaultValue = '");
        String str = aVar.defaultValue;
        if (str == null) {
            str = "undefined";
        }
        sb2.append(str);
        sb2.append("'\n            |}\n        ");
        return C7312r.m30609j(C7312r.m30615p(sb2.toString(), null, 1, null), null, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: o */
    public static final String m19053o(@NotNull C3571o.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return C7312r.m30609j(C7312r.m30615p("\n            |ForeignKey {\n            |   referenceTable = '" + cVar.referenceTable + "',\n            |   onDelete = '" + cVar.onDelete + "',\n            |   onUpdate = '" + cVar.onUpdate + "',\n            |   columnNames = {" + m19051m(CollectionsKt.m30005D0(cVar.columnNames)) + "\n            |   referenceColumnNames = {" + m19050l(CollectionsKt.m30005D0(cVar.referenceColumnNames)) + "\n            |}\n        ", null, 1, null), null, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: p */
    public static final String m19054p(@NotNull C3571o.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        return C7312r.m30609j(C7312r.m30615p("\n            |Index {\n            |   name = '" + dVar.name + "',\n            |   unique = '" + dVar.unique + "',\n            |   columns = {" + m19051m(dVar.columns) + "\n            |   orders = {" + m19050l(dVar.orders) + "\n            |}\n        ", null, 1, null), null, 1, null);
    }

    @NotNull
    /* JADX INFO: renamed from: q */
    public static final String m19055q(@NotNull C3571o c3571o) {
        List listM30215k;
        Intrinsics.checkNotNullParameter(c3571o, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |TableInfo {\n            |    name = '");
        sb2.append(c3571o.name);
        sb2.append("',\n            |    columns = {");
        sb2.append(m19045g(CollectionsKt.m30007F0(c3571o.columns.values(), new a())));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(m19045g(c3571o.foreignKeys));
        sb2.append("\n            |    indices = {");
        Set<C3571o.d> set = c3571o.indices;
        if (set == null || (listM30215k = CollectionsKt.m30007F0(set, new b())) == null) {
            listM30215k = C7220p.m30215k();
        }
        sb2.append(m19045g(listM30215k));
        sb2.append("\n            |}\n        ");
        return C7312r.m30615p(sb2.toString(), null, 1, null);
    }
}
