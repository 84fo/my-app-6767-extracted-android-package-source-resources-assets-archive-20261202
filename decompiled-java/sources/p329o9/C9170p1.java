package p329o9;

import android.content.ComponentName;

/* JADX INFO: renamed from: o9.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9170p1 {

    /* JADX INFO: renamed from: a */
    public final String f34919a;

    /* JADX INFO: renamed from: b */
    public final String f34920b;

    /* JADX INFO: renamed from: c */
    public final ComponentName f34921c;

    /* JADX INFO: renamed from: d */
    public final int f34922d;

    /* JADX INFO: renamed from: e */
    public final boolean f34923e;

    public C9170p1(String str, String str2, int i10, boolean z10) {
        C9177s.m37501f(str);
        this.f34919a = str;
        C9177s.m37501f(str2);
        this.f34920b = str2;
        this.f34921c = null;
        this.f34922d = 4225;
        this.f34923e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final String m37475a() {
        return this.f34919a;
    }

    /* JADX INFO: renamed from: b */
    public final String m37476b() {
        return this.f34920b;
    }

    /* JADX INFO: renamed from: c */
    public final ComponentName m37477c() {
        return this.f34921c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m37478d() {
        return this.f34923e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9170p1)) {
            return false;
        }
        C9170p1 c9170p1 = (C9170p1) obj;
        return C9171q.m37480b(this.f34919a, c9170p1.f34919a) && C9171q.m37480b(this.f34920b, c9170p1.f34920b) && C9171q.m37480b(this.f34921c, c9170p1.f34921c) && this.f34923e == c9170p1.f34923e;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f34919a, this.f34920b, this.f34921c, 4225, Boolean.valueOf(this.f34923e));
    }

    public final String toString() {
        String str = this.f34919a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f34921c;
        C9177s.m37507l(componentName);
        return componentName.flattenToString();
    }
}
