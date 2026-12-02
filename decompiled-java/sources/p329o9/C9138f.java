package p329o9;

import android.accounts.Account;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p268l9.C7480a;
import p381qb.C10259a;
import p519w1.C12397b;

/* JADX INFO: renamed from: o9.f */
/* JADX INFO: loaded from: classes.dex */
public final class C9138f {

    /* JADX INFO: renamed from: a */
    public final Account f34830a;

    /* JADX INFO: renamed from: b */
    public final Set f34831b;

    /* JADX INFO: renamed from: c */
    public final Set f34832c;

    /* JADX INFO: renamed from: d */
    public final Map f34833d;

    /* JADX INFO: renamed from: e */
    public final int f34834e;

    /* JADX INFO: renamed from: f */
    public final View f34835f;

    /* JADX INFO: renamed from: g */
    public final String f34836g;

    /* JADX INFO: renamed from: h */
    public final String f34837h;

    /* JADX INFO: renamed from: i */
    public final C10259a f34838i;

    /* JADX INFO: renamed from: j */
    public Integer f34839j;

    /* JADX INFO: renamed from: o9.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public Account f34840a;

        /* JADX INFO: renamed from: b */
        public C12397b f34841b;

        /* JADX INFO: renamed from: c */
        public String f34842c;

        /* JADX INFO: renamed from: d */
        public String f34843d;

        /* JADX INFO: renamed from: e */
        public final C10259a f34844e = C10259a.f38773j;

        @NonNull
        /* JADX INFO: renamed from: a */
        public C9138f m37417a() {
            return new C9138f(this.f34840a, this.f34841b, null, 0, null, this.f34842c, this.f34843d, this.f34844e, false);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m37418b(@NonNull String str) {
            this.f34842c = str;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public final a m37419c(@NonNull Collection collection) {
            if (this.f34841b == null) {
                this.f34841b = new C12397b();
            }
            this.f34841b.addAll(collection);
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public final a m37420d(Account account) {
            this.f34840a = account;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: e */
        public final a m37421e(@NonNull String str) {
            this.f34843d = str;
            return this;
        }
    }

    public C9138f(Account account, @NonNull Set set, @NonNull Map map, int i10, View view, @NonNull String str, @NonNull String str2, C10259a c10259a, boolean z10) {
        this.f34830a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f34831b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f34833d = map;
        this.f34835f = view;
        this.f34834e = i10;
        this.f34836g = str;
        this.f34837h = str2;
        this.f34838i = c10259a == null ? C10259a.f38773j : c10259a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(((C9136e0) it.next()).f34828a);
        }
        this.f34832c = Collections.unmodifiableSet(hashSet);
    }

    /* JADX INFO: renamed from: a */
    public Account m37404a() {
        return this.f34830a;
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public String m37405b() {
        Account account = this.f34830a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public Account m37406c() {
        Account account = this.f34830a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public Set<Scope> m37407d() {
        return this.f34832c;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public Set<Scope> m37408e(@NonNull C7480a<?> c7480a) {
        C9136e0 c9136e0 = (C9136e0) this.f34833d.get(c7480a);
        if (c9136e0 == null || c9136e0.f34828a.isEmpty()) {
            return this.f34831b;
        }
        HashSet hashSet = new HashSet(this.f34831b);
        hashSet.addAll(c9136e0.f34828a);
        return hashSet;
    }

    /* JADX INFO: renamed from: f */
    public int m37409f() {
        return this.f34834e;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public String m37410g() {
        return this.f34836g;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public Set<Scope> m37411h() {
        return this.f34831b;
    }

    /* JADX INFO: renamed from: i */
    public View m37412i() {
        return this.f34835f;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public final C10259a m37413j() {
        return this.f34838i;
    }

    /* JADX INFO: renamed from: k */
    public final Integer m37414k() {
        return this.f34839j;
    }

    /* JADX INFO: renamed from: l */
    public final String m37415l() {
        return this.f34837h;
    }

    /* JADX INFO: renamed from: m */
    public final void m37416m(@NonNull Integer num) {
        this.f34839j = num;
    }
}
