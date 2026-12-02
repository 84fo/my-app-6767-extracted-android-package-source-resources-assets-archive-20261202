package p291m9;

import androidx.annotation.NonNull;
import p268l9.C7480a;
import p268l9.C7480a.d;
import p329o9.C9171q;

/* JADX INFO: renamed from: m9.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7909b<O extends C7480a.d> {

    /* JADX INFO: renamed from: a */
    public final int f29890a;

    /* JADX INFO: renamed from: b */
    public final C7480a f29891b;

    /* JADX INFO: renamed from: c */
    public final C7480a.d f29892c;

    /* JADX INFO: renamed from: d */
    public final String f29893d;

    public C7909b(C7480a c7480a, C7480a.d dVar, String str) {
        this.f29891b = c7480a;
        this.f29892c = dVar;
        this.f29893d = str;
        this.f29890a = C9171q.m37481c(c7480a, dVar, str);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static <O extends C7480a.d> C7909b<O> m32427a(@NonNull C7480a<O> c7480a, O o10, String str) {
        return new C7909b<>(c7480a, o10, str);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final String m32428b() {
        return this.f29891b.m31184c();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7909b)) {
            return false;
        }
        C7909b c7909b = (C7909b) obj;
        return C9171q.m37480b(this.f29891b, c7909b.f29891b) && C9171q.m37480b(this.f29892c, c7909b.f29892c) && C9171q.m37480b(this.f29893d, c7909b.f29893d);
    }

    public final int hashCode() {
        return this.f29890a;
    }
}
