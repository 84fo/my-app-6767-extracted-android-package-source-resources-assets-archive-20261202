package p067d5;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import cu.C3457a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p149g5.InterfaceC5639b;
import p149g5.InterfaceC5641d;
import p638kotlin.Metadata;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: d5.m */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000`\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u000e\u001a)\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\"\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00000 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006#"}, m29992d2 = {BuildConfig.FLAVOR, Payload.TYPE, BuildConfig.FLAVOR, "a", "(Ljava/lang/String;)I", "Lg5/b;", "connection", "tableName", "Ld5/o;", "g", "(Lg5/b;Ljava/lang/String;)Ld5/o;", BuildConfig.FLAVOR, "Ld5/o$c;", "d", "(Lg5/b;Ljava/lang/String;)Ljava/util/Set;", "Lg5/d;", "stmt", BuildConfig.FLAVOR, "Ld5/e;", "c", "(Lg5/d;)Ljava/util/List;", BuildConfig.FLAVOR, "Ld5/o$a;", "b", "(Lg5/b;Ljava/lang/String;)Ljava/util/Map;", "Ld5/o$d;", "f", "name", BuildConfig.FLAVOR, "unique", "e", "(Lg5/b;Ljava/lang/String;Z)Ld5/o$d;", BuildConfig.FLAVOR, "[Ljava/lang/String;", "FTS_OPTIONS", "room-runtime"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3569m {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final String[] f15514a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* JADX INFO: renamed from: d5.m$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a((Integer) ((Map.Entry) t8).getKey(), (Integer) ((Map.Entry) t10).getKey());
        }
    }

    /* JADX INFO: renamed from: d5.m$b */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a((Integer) ((Map.Entry) t8).getKey(), (Integer) ((Map.Entry) t10).getKey());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m19029a(@Nullable String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (StringsKt.m30482a0(upperCase, "INT", false, 2, null)) {
            return 3;
        }
        if (StringsKt.m30482a0(upperCase, "CHAR", false, 2, null) || StringsKt.m30482a0(upperCase, "CLOB", false, 2, null) || StringsKt.m30482a0(upperCase, "TEXT", false, 2, null)) {
            return 2;
        }
        if (StringsKt.m30482a0(upperCase, "BLOB", false, 2, null)) {
            return 5;
        }
        return (StringsKt.m30482a0(upperCase, "REAL", false, 2, null) || StringsKt.m30482a0(upperCase, "FLOA", false, 2, null) || StringsKt.m30482a0(upperCase, "DOUB", false, 2, null)) ? 4 : 1;
    }

    /* JADX INFO: renamed from: b */
    public static final Map<String, C3571o.a> m19030b(InterfaceC5639b interfaceC5639b, String str) throws Exception {
        InterfaceC5641d interfaceC5641dMo225w3 = interfaceC5639b.mo225w3("PRAGMA table_info(`" + str + "`)");
        try {
            if (!interfaceC5641dMo225w3.mo233n3()) {
                Map<String, C3571o.a> mapM30117j = C7211k0.m30117j();
                C9042a.m36932a(interfaceC5641dMo225w3, null);
                return mapM30117j;
            }
            int iM19022a = C3566j.m19022a(interfaceC5641dMo225w3, "name");
            int iM19022a2 = C3566j.m19022a(interfaceC5641dMo225w3, Payload.TYPE);
            int iM19022a3 = C3566j.m19022a(interfaceC5641dMo225w3, "notnull");
            int iM19022a4 = C3566j.m19022a(interfaceC5641dMo225w3, "pk");
            int iM19022a5 = C3566j.m19022a(interfaceC5641dMo225w3, "dflt_value");
            Map mapM30110d = C7209j0.m30110d();
            do {
                String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19022a);
                mapM30110d.put(strMo230I2, new C3571o.a(strMo230I2, interfaceC5641dMo225w3.mo230I2(iM19022a2), interfaceC5641dMo225w3.getLong(iM19022a3) != 0, (int) interfaceC5641dMo225w3.getLong(iM19022a4), interfaceC5641dMo225w3.isNull(iM19022a5) ? null : interfaceC5641dMo225w3.mo230I2(iM19022a5), 2));
            } while (interfaceC5641dMo225w3.mo233n3());
            Map<String, C3571o.a> mapM30109c = C7209j0.m30109c(mapM30110d);
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return mapM30109c;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final List<C3561e> m19031c(InterfaceC5641d interfaceC5641d) {
        int iM19022a = C3566j.m19022a(interfaceC5641d, "id");
        int iM19022a2 = C3566j.m19022a(interfaceC5641d, "seq");
        int iM19022a3 = C3566j.m19022a(interfaceC5641d, "from");
        int iM19022a4 = C3566j.m19022a(interfaceC5641d, "to");
        List listM30200c = C7218o.m30200c();
        while (interfaceC5641d.mo233n3()) {
            listM30200c.add(new C3561e((int) interfaceC5641d.getLong(iM19022a), (int) interfaceC5641d.getLong(iM19022a2), interfaceC5641d.mo230I2(iM19022a3), interfaceC5641d.mo230I2(iM19022a4)));
        }
        return CollectionsKt.m30005D0(C7218o.m30198a(listM30200c));
    }

    /* JADX INFO: renamed from: d */
    public static final Set<C3571o.c> m19032d(InterfaceC5639b interfaceC5639b, String str) throws Exception {
        InterfaceC5641d interfaceC5641dMo225w3 = interfaceC5639b.mo225w3("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iM19022a = C3566j.m19022a(interfaceC5641dMo225w3, "id");
            int iM19022a2 = C3566j.m19022a(interfaceC5641dMo225w3, "seq");
            int iM19022a3 = C3566j.m19022a(interfaceC5641dMo225w3, "table");
            int iM19022a4 = C3566j.m19022a(interfaceC5641dMo225w3, "on_delete");
            int iM19022a5 = C3566j.m19022a(interfaceC5641dMo225w3, "on_update");
            List<C3561e> listM19031c = m19031c(interfaceC5641dMo225w3);
            interfaceC5641dMo225w3.reset();
            Set setM30226b = C7221p0.m30226b();
            while (interfaceC5641dMo225w3.mo233n3()) {
                if (interfaceC5641dMo225w3.getLong(iM19022a2) == 0) {
                    int i10 = (int) interfaceC5641dMo225w3.getLong(iM19022a);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listM19031c) {
                        if (((C3561e) obj).getId() == i10) {
                            arrayList3.add(obj);
                        }
                    }
                    int size = arrayList3.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = arrayList3.get(i11);
                        i11++;
                        C3561e c3561e = (C3561e) obj2;
                        arrayList.add(c3561e.getFrom());
                        arrayList2.add(c3561e.getTo());
                    }
                    setM30226b.add(new C3571o.c(interfaceC5641dMo225w3.mo230I2(iM19022a3), interfaceC5641dMo225w3.mo230I2(iM19022a4), interfaceC5641dMo225w3.mo230I2(iM19022a5), arrayList, arrayList2));
                }
            }
            Set<C3571o.c> setM30225a = C7221p0.m30225a(setM30226b);
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return setM30225a;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final C3571o.d m19033e(InterfaceC5639b interfaceC5639b, String str, boolean z10) throws Exception {
        InterfaceC5641d interfaceC5641dMo225w3 = interfaceC5639b.mo225w3("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iM19022a = C3566j.m19022a(interfaceC5641dMo225w3, "seqno");
            int iM19022a2 = C3566j.m19022a(interfaceC5641dMo225w3, "cid");
            int iM19022a3 = C3566j.m19022a(interfaceC5641dMo225w3, "name");
            int iM19022a4 = C3566j.m19022a(interfaceC5641dMo225w3, "desc");
            if (iM19022a != -1 && iM19022a2 != -1 && iM19022a3 != -1 && iM19022a4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (interfaceC5641dMo225w3.mo233n3()) {
                    if (((int) interfaceC5641dMo225w3.getLong(iM19022a2)) >= 0) {
                        int i10 = (int) interfaceC5641dMo225w3.getLong(iM19022a);
                        String strMo230I2 = interfaceC5641dMo225w3.mo230I2(iM19022a3);
                        String str2 = interfaceC5641dMo225w3.getLong(iM19022a4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i10), strMo230I2);
                        linkedHashMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                List listF0 = CollectionsKt.m30007F0(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(C7222q.m30228u(listF0, 10));
                Iterator it = listF0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listM0 = CollectionsKt.m30014M0(arrayList);
                List listF1 = CollectionsKt.m30007F0(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(C7222q.m30228u(listF1, 10));
                Iterator it2 = listF1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                C3571o.d dVar = new C3571o.d(str, z10, listM0, CollectionsKt.m30014M0(arrayList2));
                C9042a.m36932a(interfaceC5641dMo225w3, null);
                return dVar;
            }
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final Set<C3571o.d> m19034f(InterfaceC5639b interfaceC5639b, String str) throws Exception {
        InterfaceC5641d interfaceC5641dMo225w3 = interfaceC5639b.mo225w3("PRAGMA index_list(`" + str + "`)");
        try {
            int iM19022a = C3566j.m19022a(interfaceC5641dMo225w3, "name");
            int iM19022a2 = C3566j.m19022a(interfaceC5641dMo225w3, "origin");
            int iM19022a3 = C3566j.m19022a(interfaceC5641dMo225w3, "unique");
            if (iM19022a != -1 && iM19022a2 != -1 && iM19022a3 != -1) {
                Set setM30226b = C7221p0.m30226b();
                while (interfaceC5641dMo225w3.mo233n3()) {
                    if (Intrinsics.m30301c("c", interfaceC5641dMo225w3.mo230I2(iM19022a2))) {
                        C3571o.d dVarM19033e = m19033e(interfaceC5639b, interfaceC5641dMo225w3.mo230I2(iM19022a), interfaceC5641dMo225w3.getLong(iM19022a3) == 1);
                        if (dVarM19033e == null) {
                            C9042a.m36932a(interfaceC5641dMo225w3, null);
                            return null;
                        }
                        setM30226b.add(dVarM19033e);
                    }
                }
                Set<C3571o.d> setM30225a = C7221p0.m30225a(setM30226b);
                C9042a.m36932a(interfaceC5641dMo225w3, null);
                return setM30225a;
            }
            C9042a.m36932a(interfaceC5641dMo225w3, null);
            return null;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final C3571o m19035g(@NotNull InterfaceC5639b connection, @NotNull String tableName) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return new C3571o(tableName, m19030b(connection, tableName), m19032d(connection, tableName), m19034f(connection, tableName));
    }
}
