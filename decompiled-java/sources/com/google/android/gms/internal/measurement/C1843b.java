package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
import ke.AbstractC7154w;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1843b {

    /* JADX INFO: renamed from: d */
    public static final AbstractC7154w f8291d = AbstractC7154w.m29903v("_syn", "_err", "_el");

    /* JADX INFO: renamed from: a */
    public String f8292a;

    /* JADX INFO: renamed from: b */
    public final long f8293b;

    /* JADX INFO: renamed from: c */
    public final Map f8294c;

    public C1843b(String str, long j10, Map map) {
        this.f8292a = str;
        this.f8293b = j10;
        HashMap map2 = new HashMap();
        this.f8294c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    /* JADX INFO: renamed from: h */
    public static Object m10040h(String str, Object obj, Object obj2) {
        if (f8291d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    /* JADX INFO: renamed from: a */
    public final long m10041a() {
        return this.f8293b;
    }

    /* JADX INFO: renamed from: b */
    public final String m10042b() {
        return this.f8292a;
    }

    /* JADX INFO: renamed from: c */
    public final void m10043c(String str) {
        this.f8292a = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m10044d(String str, Object obj) {
        if (obj == null) {
            this.f8294c.remove(str);
        } else {
            Map map = this.f8294c;
            map.put(str, m10040h(str, map.get(str), obj));
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m10045e(String str) {
        Map map = this.f8294c;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1843b)) {
            return false;
        }
        C1843b c1843b = (C1843b) obj;
        if (this.f8293b == c1843b.f8293b && this.f8292a.equals(c1843b.f8292a)) {
            return this.f8294c.equals(c1843b.f8294c);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Map m10046f() {
        return this.f8294c;
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final C1843b clone() {
        return new C1843b(this.f8292a, this.f8293b, new HashMap(this.f8294c));
    }

    public final int hashCode() {
        int iHashCode = this.f8292a.hashCode() * 31;
        long j10 = this.f8293b;
        return ((iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31) + this.f8294c.hashCode();
    }

    public final String toString() {
        String str = this.f8292a;
        String string = this.f8294c.toString();
        int length = String.valueOf(str).length();
        long j10 = this.f8293b;
        StringBuilder sb2 = new StringBuilder(length + 25 + String.valueOf(j10).length() + 9 + string.length() + 1);
        sb2.append("Event{name='");
        sb2.append(str);
        sb2.append("', timestamp=");
        sb2.append(j10);
        sb2.append(", params=");
        sb2.append(string);
        sb2.append("}");
        return sb2.toString();
    }
}
