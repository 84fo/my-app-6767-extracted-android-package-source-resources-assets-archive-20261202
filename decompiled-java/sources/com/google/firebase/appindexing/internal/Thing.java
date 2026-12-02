package com.google.firebase.appindexing.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.firebase.appindexing.internal.Thing;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import nf.C8678j;
import nf.C8679k;
import p329o9.C9171q;
import p361p9.AbstractC9975a;
import p361p9.C9977c;
import p525w8.InterfaceC12516g;
import p527wa.C12561u;

/* JADX INFO: loaded from: classes2.dex */
public final class Thing extends AbstractC9975a implements InterfaceC12516g, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Thing> CREATOR = new C8679k();

    /* JADX INFO: renamed from: f */
    public final int f11241f;

    /* JADX INFO: renamed from: g */
    public final Bundle f11242g;

    /* JADX INFO: renamed from: h */
    public final C8678j f11243h;

    /* JADX INFO: renamed from: i */
    public final String f11244i;

    /* JADX INFO: renamed from: j */
    public final String f11245j;

    public Thing(int i10, Bundle bundle, C8678j c8678j, String str, String str2) {
        this.f11241f = i10;
        this.f11242g = bundle;
        this.f11243h = c8678j;
        this.f11244i = str;
        this.f11245j = str2;
        ClassLoader classLoader = Thing.class.getClassLoader();
        C12561u.m48115a(classLoader);
        bundle.setClassLoader(classLoader);
    }

    /* JADX INFO: renamed from: C3 */
    public static int m14744C3(Bundle bundle) {
        ArrayList arrayList = new ArrayList(bundle.keySet());
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = bundle.get((String) arrayList.get(i10));
            if (obj instanceof boolean[]) {
                arrayList2.add(Integer.valueOf(Arrays.hashCode((boolean[]) obj)));
            } else if (obj instanceof long[]) {
                arrayList2.add(Integer.valueOf(Arrays.hashCode((long[]) obj)));
            } else if (obj instanceof double[]) {
                arrayList2.add(Integer.valueOf(Arrays.hashCode((double[]) obj)));
            } else if (obj instanceof byte[]) {
                arrayList2.add(Integer.valueOf(Arrays.hashCode((byte[]) obj)));
            } else if (obj instanceof Object[]) {
                arrayList2.add(Integer.valueOf(Arrays.hashCode((Object[]) obj)));
            } else {
                arrayList2.add(Integer.valueOf(C9171q.m37481c(obj)));
            }
        }
        return C9171q.m37481c(arrayList2.toArray());
    }

    /* JADX INFO: renamed from: D3 */
    public static void m14745D3(@NonNull Bundle bundle, @NonNull StringBuilder sb2) {
        try {
            Set<String> setKeySet = bundle.keySet();
            String[] strArr = (String[]) setKeySet.toArray(new String[setKeySet.size()]);
            Arrays.sort(strArr, new Comparator() { // from class: nf.i
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    String str = (String) obj;
                    String str2 = (String) obj2;
                    Parcelable.Creator<Thing> creator = Thing.CREATOR;
                    if (str == null) {
                        return str2 != null ? -1 : 0;
                    }
                    if (str2 == null) {
                        return 1;
                    }
                    return str.compareTo(str2);
                }
            });
            for (String str : strArr) {
                sb2.append("{ key: '");
                sb2.append(str);
                sb2.append("' value: ");
                Object obj = bundle.get(str);
                if (obj == null) {
                    sb2.append("<null>");
                } else if (obj.getClass().isArray()) {
                    sb2.append("[ ");
                    for (int i10 = 0; i10 < Array.getLength(obj); i10++) {
                        sb2.append("'");
                        sb2.append(Array.get(obj, i10));
                        sb2.append("' ");
                    }
                    sb2.append("]");
                } else {
                    sb2.append(obj);
                }
                sb2.append(" } ");
            }
        } catch (RuntimeException unused) {
            sb2.append("<error>");
        }
    }

    /* JADX INFO: renamed from: E3 */
    public static boolean m14746E3(Bundle bundle, Bundle bundle2) {
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle) && !m14746E3((Bundle) obj, (Bundle) obj2)) {
                return false;
            }
            if (obj == null) {
                if (obj2 != null || !bundle2.containsKey(str)) {
                    return false;
                }
                obj2 = null;
            }
            if (obj instanceof boolean[]) {
                if (!(obj2 instanceof boolean[]) || !Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                    return false;
                }
            } else if (obj instanceof long[]) {
                if (!(obj2 instanceof long[]) || !Arrays.equals((long[]) obj, (long[]) obj2)) {
                    return false;
                }
            } else if (obj instanceof double[]) {
                if (!(obj2 instanceof double[]) || !Arrays.equals((double[]) obj, (double[]) obj2)) {
                    return false;
                }
            } else if (obj instanceof byte[]) {
                if (!(obj2 instanceof byte[]) || !Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                    return false;
                }
            } else if ((obj instanceof Object[]) && (!(obj2 instanceof Object[]) || !Arrays.equals((Object[]) obj, (Object[]) obj2))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(@NonNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Thing)) {
            return false;
        }
        Thing thing = (Thing) obj;
        return C9171q.m37480b(Integer.valueOf(this.f11241f), Integer.valueOf(thing.f11241f)) && C9171q.m37480b(this.f11244i, thing.f11244i) && C9171q.m37480b(this.f11245j, thing.f11245j) && C9171q.m37480b(this.f11243h, thing.f11243h) && m14746E3(this.f11242g, thing.f11242g);
    }

    public final int hashCode() {
        return C9171q.m37481c(Integer.valueOf(this.f11241f), this.f11244i, this.f11245j, Integer.valueOf(this.f11243h.hashCode()), Integer.valueOf(m14744C3(this.f11242g)));
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f11245j.equals("Thing") ? "Indexable" : this.f11245j);
        sb2.append(" { { id: ");
        if (this.f11244i == null) {
            sb2.append("<null>");
        } else {
            sb2.append("'");
            sb2.append(this.f11244i);
            sb2.append("'");
        }
        sb2.append(" } Properties { ");
        m14745D3(this.f11242g, sb2);
        sb2.append("} Metadata { ");
        sb2.append(this.f11243h);
        sb2.append(" } }");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39917f(parcel, 1, this.f11242g, false);
        C9977c.m39931t(parcel, 2, this.f11243h, i10, false);
        C9977c.m39933v(parcel, 3, this.f11244i, false);
        C9977c.m39933v(parcel, 4, this.f11245j, false);
        C9977c.m39925n(parcel, 1000, this.f11241f);
        C9977c.m39913b(parcel, iM39912a);
    }

    public Thing(@NonNull Bundle bundle, @NonNull C8678j c8678j, String str, @NonNull String str2) {
        this.f11241f = 10;
        this.f11242g = bundle;
        this.f11243h = c8678j;
        this.f11244i = str;
        this.f11245j = str2;
    }
}
