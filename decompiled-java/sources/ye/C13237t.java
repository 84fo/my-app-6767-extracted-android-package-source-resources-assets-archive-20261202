package ye;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import re.C10699n;

/* JADX INFO: renamed from: ye.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C13237t {

    /* JADX INFO: renamed from: a */
    public final C13233r f48496a;

    /* JADX INFO: renamed from: b */
    public final List<c> f48497b;

    /* JADX INFO: renamed from: c */
    public final Integer f48498c;

    /* JADX INFO: renamed from: ye.t$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public ArrayList<c> f48499a = new ArrayList<>();

        /* JADX INFO: renamed from: b */
        public C13233r f48500b = C13233r.f48492b;

        /* JADX INFO: renamed from: c */
        public Integer f48501c = null;

        /* JADX INFO: renamed from: a */
        public b m50635a(C10699n c10699n, int i10, String str, String str2) {
            ArrayList<c> arrayList = this.f48499a;
            if (arrayList == null) {
                throw new IllegalStateException("addEntry cannot be called after build()");
            }
            arrayList.add(new c(c10699n, i10, str, str2));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C13237t m50636b() throws GeneralSecurityException {
            if (this.f48499a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            Integer num = this.f48501c;
            if (num != null && !m50637c(num.intValue())) {
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            C13237t c13237t = new C13237t(this.f48500b, Collections.unmodifiableList(this.f48499a), this.f48501c);
            this.f48499a = null;
            return c13237t;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m50637c(int i10) {
            ArrayList<c> arrayList = this.f48499a;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                c cVar = arrayList.get(i11);
                i11++;
                if (cVar.m50640a() == i10) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public b m50638d(C13233r c13233r) {
            if (this.f48499a == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build()");
            }
            this.f48500b = c13233r;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m50639e(int i10) {
            if (this.f48499a == null) {
                throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
            }
            this.f48501c = Integer.valueOf(i10);
            return this;
        }
    }

    /* JADX INFO: renamed from: ye.t$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C10699n f48502a;

        /* JADX INFO: renamed from: b */
        public final int f48503b;

        /* JADX INFO: renamed from: c */
        public final String f48504c;

        /* JADX INFO: renamed from: d */
        public final String f48505d;

        /* JADX INFO: renamed from: a */
        public int m50640a() {
            return this.f48503b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f48502a == cVar.f48502a && this.f48503b == cVar.f48503b && this.f48504c.equals(cVar.f48504c) && this.f48505d.equals(cVar.f48505d);
        }

        public int hashCode() {
            return Objects.hash(this.f48502a, Integer.valueOf(this.f48503b), this.f48504c, this.f48505d);
        }

        public String toString() {
            return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", this.f48502a, Integer.valueOf(this.f48503b), this.f48504c, this.f48505d);
        }

        public c(C10699n c10699n, int i10, String str, String str2) {
            this.f48502a = c10699n;
            this.f48503b = i10;
            this.f48504c = str;
            this.f48505d = str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m50634a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C13237t)) {
            return false;
        }
        C13237t c13237t = (C13237t) obj;
        return this.f48496a.equals(c13237t.f48496a) && this.f48497b.equals(c13237t.f48497b) && Objects.equals(this.f48498c, c13237t.f48498c);
    }

    public int hashCode() {
        return Objects.hash(this.f48496a, this.f48497b);
    }

    public String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.f48496a, this.f48497b, this.f48498c);
    }

    public C13237t(C13233r c13233r, List<c> list, Integer num) {
        this.f48496a = c13233r;
        this.f48497b = list;
        this.f48498c = num;
    }
}
