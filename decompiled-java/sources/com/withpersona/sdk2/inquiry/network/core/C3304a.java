package com.withpersona.sdk2.inquiry.network.core;

import android.util.Base64;
import com.github.luben.zstd.BuildConfig;
import cu.C3457a;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mv.AbstractC8399g0;
import mv.C8389b0;
import mv.C8391c0;
import mv.C8397f0;
import mv.C8422y;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import p033bq.C1386e;
import p115ew.C4722e;
import p634zt.C13951s;
import p638kotlin.Pair;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.C7225r0;
import p638kotlin.collections.C7229u;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.C7297c0;
import p638kotlin.text.C7299e;
import p638kotlin.text.C7318x;
import p638kotlin.text.Charsets;
import p638kotlin.text.Regex;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C3304a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C3304a f14320a = new C3304a();

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public final String f14321a;

        /* JADX INFO: renamed from: b */
        @NotNull
        public final String f14322b;

        /* JADX INFO: renamed from: c */
        @NotNull
        public final String f14323c;

        /* JADX INFO: renamed from: d */
        @NotNull
        public final String f14324d;

        public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
            this.f14321a = str;
            this.f14322b = str2;
            this.f14323c = str3;
            this.f14324d = str4;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final String m17571a() {
            return this.f14323c;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final String m17572b() {
            return this.f14321a;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final String m17573c() {
            return this.f14324d;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final String m17574d() {
            return this.f14322b;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.a$b */
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            Pair pair = (Pair) t8;
            Pair pair2 = (Pair) t10;
            return C3457a.m18316a(CollectionsKt.m30042m0(C7220p.m30218n(pair.m30000c(), pair.m30001d()), null, null, null, 0, null, null, 63, null), CollectionsKt.m30042m0(C7220p.m30218n(pair2.m30000c(), pair2.m30001d()), null, null, null, 0, null, null, 63, null));
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C8397f0 m17558a(C3304a c3304a, C8397f0 c8397f0, C1386e c1386e, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = System.currentTimeMillis();
        }
        return c3304a.m17565a(c8397f0, c1386e, j10);
    }

    /* JADX INFO: renamed from: b */
    public final String m17567b(AbstractC8399g0 abstractC8399g0) {
        C4722e c4722e = new C4722e();
        abstractC8399g0.mo34228h(c4722e);
        return StringsKt.m30509n1(c4722e.mo22381V2()).toString();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final JSONArray m17570c(@NotNull AbstractC8399g0 abstractC8399g0) {
        List<Pair<String, Object>> listM17569c = f14320a.m17569c(m17564a(abstractC8399g0));
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listM17569c, 10));
        Iterator<T> it = listM17569c.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) pair.m29998a();
            String string = pair.m29999b().toString();
            arrayList.add(new Regex("^[+-]?\\d+(\\.\\d+)?$").m30443f(string) ? C13951s.m52708a(str, C7297c0.m30545z1(string, 10)) : C13951s.m52708a(str, new Regex("\\s").replace(string, BuildConfig.FLAVOR)));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            if (((String) ((Pair) obj).m29999b()).length() > 0) {
                arrayList2.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(arrayList2, 10)), 16));
        int size2 = arrayList2.size();
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            linkedHashMap.put((String) ((Pair) obj2).m30000c(), obj2);
        }
        List<Pair> listF0 = CollectionsKt.m30007F0(linkedHashMap.values(), new b());
        JSONArray jSONArray = new JSONArray();
        for (Pair pair2 : listF0) {
            String str2 = (String) pair2.m29998a();
            String str3 = (String) pair2.m29999b();
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(str2);
            jSONArray2.put(str3);
            jSONArray.put(jSONArray2);
        }
        return jSONArray;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C8397f0 m17565a(@NotNull C8397f0 c8397f0, @NotNull C1386e c1386e, long j10) {
        a aVarM17560a = m17560a(j10, c8397f0, c1386e);
        return aVarM17560a != null ? c8397f0.m34379j().m34383a("NHMJLNRS", aVarM17560a.m17574d()).m34383a("STPBWSBB", aVarM17560a.m17572b()).m34383a("DNLGNZLZ", aVarM17560a.m17571a()).m34383a("TLJLGGDG", aVarM17560a.m17573c()).m34384b() : c8397f0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m17568b(List<String> list) {
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (C7318x.m30637T((String) it.next(), "filename=", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final a m17560a(long j10, C8397f0 c8397f0, C1386e c1386e) {
        String strM34572a = c8397f0.getHeaders().m34572a("Authorization");
        AbstractC8399g0 body = c8397f0.getBody();
        if (strM34572a == null || body == null) {
            return null;
        }
        try {
            String strM34572a2 = c8397f0.getHeaders().m34572a("User-Agent");
            if (strM34572a2 != null && !StringsKt.m30512p0(strM34572a2)) {
                Map mapM30122o = C7211k0.m30122o(C13951s.m52708a("User-Agent", strM34572a2), C13951s.m52708a("VTDGJLGG", c8397f0.getHeaders().m34572a("VTDGJLGG")), C13951s.m52708a("Persona-Device-Vendor-Id", c8397f0.getHeaders().m34572a("Persona-Device-Vendor-Id")), C13951s.m52708a("Persona-Version", c8397f0.getHeaders().m34572a("Persona-Version")), C13951s.m52708a("BMRWJMTB", c8397f0.getHeaders().m34572a("BMRWJMTB")));
                mapM30122o.put("TLJLGGDG", CollectionsKt.m30042m0(C7225r0.m30237j(mapM30122o.keySet(), "TLJLGGDG"), ", ", null, null, 0, null, null, 62, null));
                Set setKeySet = mapM30122o.keySet();
                Collection collectionValues = mapM30122o.values();
                String str = (String) CollectionsKt.m30045p0(StringsKt.split$default(strM34572a, new String[]{" "}, false, 0, 6, null));
                if (str == null) {
                    c1386e.m7600a("Auth token is null.", null);
                    return null;
                }
                String strOptString = new JSONObject(new String(Base64.decode((String) StringsKt.split$default(str, new String[]{"."}, false, 0, 6, null).get(1), 0), Charsets.UTF_8)).optString("sub");
                if (strOptString != null && !StringsKt.m30512p0(strOptString)) {
                    String strValueOf = String.valueOf(j10 / ((long) 1000));
                    return new a(m17561a(CollectionsKt.m30042m0(C7220p.m30218n(strOptString, strValueOf, C7318x.m30631N(m17570c(body).toString(), "\\/", "/", false, 4, null)), ":", null, null, 0, null, null, 62, null)), strValueOf, m17561a(CollectionsKt.m30042m0(C7220p.m30218n(CollectionsKt.m30042m0(collectionValues, BuildConfig.FLAVOR, null, null, 0, null, null, 62, null), strValueOf, C7318x.m30631N(m17570c(body).toString(), "\\/", "/", false, 4, null)), ":", null, null, 0, null, null, 62, null)), CollectionsKt.m30042m0(setKeySet, ", ", null, null, 0, null, null, 62, null));
                }
                c1386e.m7600a("Session token is null.", null);
                return null;
            }
            c1386e.m7600a("User agent is null.", null);
            return null;
        } catch (Exception e10) {
            c1386e.m7600a("An unexpected error occurred: " + e10.getMessage() + ".", null);
            return null;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<Pair<String, Object>> m17569c(@NotNull List<? extends Pair<String, ? extends Object>> list) {
        while (true) {
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            boolean z10 = false;
            for (Pair<String, ? extends Object> pair : list) {
                String strM29998a = pair.m29998a();
                Object objM29999b = pair.m29999b();
                List listSplit$default = StringsKt.split$default(strM29998a, new String[]{"[]"}, false, 2, 2, null);
                if (listSplit$default.size() == 1) {
                    arrayList.add(C13951s.m52708a(strM29998a, objM29999b));
                } else {
                    String str = (String) listSplit$default.get(0);
                    String str2 = (String) listSplit$default.get(1);
                    if (linkedHashMap.get(str) == null) {
                        linkedHashMap.put(str, 0);
                    }
                    if (!linkedHashSet.add(strM29998a) && !StringsKt.m30482a0(str2, "[]", false, 2, null)) {
                        Object obj = linkedHashMap.get(str);
                        if (obj != null) {
                            linkedHashMap.put(str, Integer.valueOf(((Number) obj).intValue() + 1));
                            linkedHashSet.clear();
                            linkedHashSet.add(strM29998a);
                        } else {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    }
                    arrayList.add(C13951s.m52708a(str + "[" + linkedHashMap.get(str) + "]" + str2, objM29999b));
                    z10 = true;
                }
            }
            if (!z10) {
                return arrayList;
            }
            list = arrayList;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m17561a(String str) {
        return C7299e.m30554i(MessageDigest.getInstance("SHA-256").digest(str.getBytes(Charsets.UTF_8)), null, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public final List<Pair<String, Object>> m17564a(AbstractC8399g0 abstractC8399g0) {
        List<String> listM30215k;
        List listM30201d;
        String strM34572a;
        List listSplit$default;
        Object jSONArray;
        C8389b0 contentType = abstractC8399g0.getMediaType();
        if (contentType == null) {
            return C7218o.m30201d(C13951s.m52708a(BuildConfig.FLAVOR, m17567b(abstractC8399g0)));
        }
        if (Intrinsics.m30301c(contentType.getSubtype(), "json")) {
            String strM17567b = m17567b(abstractC8399g0);
            boolean zM30301c = Intrinsics.m30301c(strM17567b, "{}");
            Object obj = strM17567b;
            if (!zM30301c) {
                boolean zM30301c2 = Intrinsics.m30301c(strM17567b, "[]");
                obj = strM17567b;
                if (!zM30301c2) {
                    if (C7318x.m30637T(strM17567b, "{", false, 2, null)) {
                        jSONArray = new JSONObject(strM17567b);
                    } else {
                        boolean zM30637T = C7318x.m30637T(strM17567b, "[", false, 2, null);
                        obj = strM17567b;
                        if (zM30637T) {
                            jSONArray = new JSONArray(strM17567b);
                        }
                    }
                    obj = jSONArray;
                }
            }
            if (obj instanceof String) {
                return C7218o.m30201d(C13951s.m52708a(BuildConfig.FLAVOR, obj));
            }
            return m17563a(obj);
        }
        if (Intrinsics.m30301c(contentType.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String(), "multipart")) {
            List<C8391c0.c> listM34230j = ((C8391c0) abstractC8399g0).m34230j();
            ArrayList arrayList = new ArrayList();
            for (C8391c0.c cVar : listM34230j) {
                C8422y headers = cVar.getHeaders();
                if (headers != null && (strM34572a = headers.m34572a("Content-Disposition")) != null && (listSplit$default = StringsKt.split$default(strM34572a, new String[]{";"}, false, 0, 6, null)) != null) {
                    listM30215k = new ArrayList<>(C7222q.m30228u(listSplit$default, 10));
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        listM30215k.add(StringsKt.m30509n1((String) it.next()).toString());
                    }
                } else {
                    listM30215k = C7220p.m30215k();
                }
                C3304a c3304a = f14320a;
                String strM17562a = c3304a.m17562a(listM30215k);
                if (strM17562a != null) {
                    if (c3304a.m17568b(listM30215k)) {
                        listM30201d = C7218o.m30201d(C13951s.m52708a(strM17562a, Long.valueOf(cVar.getBody().mo34225a())));
                    } else {
                        List<Pair<String, Object>> listM17564a = c3304a.m17564a(cVar.getBody());
                        if (listM17564a.isEmpty()) {
                            listM30201d = C7220p.m30215k();
                        } else if (listM17564a.size() == 1) {
                            listM30201d = C7218o.m30201d(C13951s.m52708a(strM17562a, listM17564a.get(0).m30001d()));
                        } else {
                            throw new IllegalArgumentException("Request body parts must contain a single value. Instead got: " + listM17564a + ". Part name: " + strM17562a);
                        }
                    }
                    C7229u.m30254z(arrayList, listM30201d);
                } else {
                    throw new IllegalArgumentException("Request body parts must have names.");
                }
            }
            return CollectionsKt.m30014M0(arrayList);
        }
        if (Intrinsics.m30301c(contentType.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String(), "image")) {
            return C7218o.m30201d(C13951s.m52708a(BuildConfig.FLAVOR, Long.valueOf(abstractC8399g0.mo34225a())));
        }
        throw new RuntimeException("Unsupported type: " + contentType);
    }

    /* JADX INFO: renamed from: a */
    public final List<Pair<String, Object>> m17563a(Object obj) {
        ArrayList arrayList = new ArrayList();
        m17559a(this, obj, (String) null, arrayList, 2, (Object) null);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m17559a(C3304a c3304a, Object obj, String str, List list, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        c3304a.m17566a(obj, str, (List<Pair<String, Object>>) list);
    }

    /* JADX INFO: renamed from: a */
    public final void m17566a(Object obj, String str, List<Pair<String, Object>> list) {
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C3304a c3304a = f14320a;
                Object objOpt = jSONObject.opt(next);
                if (str != null) {
                    next = str + "[" + next + "]";
                }
                c3304a.m17566a(objOpt, next, list);
            }
            return;
        }
        if (!(obj instanceof JSONArray)) {
            if (str == null) {
                str = BuildConfig.FLAVOR;
            }
            list.add(C13951s.m52708a(str, obj));
            return;
        }
        JSONArray jSONArray = (JSONArray) obj;
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            m17566a(jSONArray.opt(i10), str == null ? "[" + i10 + "]" : str + "[" + i10 + "]", list);
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m17562a(List<String> list) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C7318x.m30637T((String) next, "name=", false, 2, null));
        String str = (String) next;
        if (str != null) {
            return str.substring(6, str.length() - 1);
        }
        return null;
    }
}
