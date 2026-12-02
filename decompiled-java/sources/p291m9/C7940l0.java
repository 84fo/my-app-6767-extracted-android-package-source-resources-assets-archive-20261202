package p291m9;

import p242k9.C7042d;
import p329o9.C9171q;

/* JADX INFO: renamed from: m9.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7940l0 {

    /* JADX INFO: renamed from: a */
    public final C7909b f29962a;

    /* JADX INFO: renamed from: b */
    public final C7042d f29963b;

    public /* synthetic */ C7940l0(C7909b c7909b, C7042d c7042d, C7937k0 c7937k0) {
        this.f29962a = c7909b;
        this.f29963b = c7042d;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C7940l0)) {
            C7940l0 c7940l0 = (C7940l0) obj;
            if (C9171q.m37480b(this.f29962a, c7940l0.f29962a) && C9171q.m37480b(this.f29963b, c7940l0.f29963b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C9171q.m37481c(this.f29962a, this.f29963b);
    }

    public final String toString() {
        return C9171q.m37482d(this).m37483a("key", this.f29962a).m37483a("feature", this.f29963b).toString();
    }
}
