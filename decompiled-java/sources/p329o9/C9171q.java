package p329o9;

import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: o9.q */
/* JADX INFO: loaded from: classes.dex */
public final class C9171q {

    /* JADX INFO: renamed from: o9.q$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final List f34924a;

        /* JADX INFO: renamed from: b */
        public final Object f34925b;

        public /* synthetic */ a(Object obj, byte[] bArr) {
            C9177s.m37507l(obj);
            this.f34925b = obj;
            this.f34924a = new ArrayList();
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public a m37483a(@NonNull String str, Object obj) {
            C9177s.m37507l(str);
            int length = str.length();
            String strValueOf = String.valueOf(obj);
            StringBuilder sb2 = new StringBuilder(length + 1 + strValueOf.length());
            sb2.append(str);
            sb2.append("=");
            sb2.append(strValueOf);
            this.f34924a.add(sb2.toString());
            return this;
        }

        @NonNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f34925b.getClass().getSimpleName());
            sb2.append('{');
            List list = this.f34924a;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) list.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37479a(@NonNull Bundle bundle, @NonNull Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return bundle == bundle2;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        Set<String> setKeySet = bundle.keySet();
        if (!setKeySet.containsAll(bundle2.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            if (!m37480b(bundle.get(str), bundle2.get(str))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m37480b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static int m37481c(@NonNull Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static a m37482d(@NonNull Object obj) {
        return new a(obj, null);
    }
}
