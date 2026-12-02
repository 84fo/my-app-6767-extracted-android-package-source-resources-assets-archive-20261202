package p282m0;

import java.util.List;
import p547x0.C12756u;

/* JADX INFO: renamed from: m0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7746g extends C7781u0.a {

    /* JADX INFO: renamed from: a */
    public final C12756u<C7781u0.b> f29420a;

    /* JADX INFO: renamed from: b */
    public final C12756u<C7781u0.b> f29421b;

    /* JADX INFO: renamed from: c */
    public final int f29422c;

    /* JADX INFO: renamed from: d */
    public final List<Integer> f29423d;

    public C7746g(C12756u<C7781u0.b> c12756u, C12756u<C7781u0.b> c12756u2, int i10, List<Integer> list) {
        if (c12756u == null) {
            throw new NullPointerException("Null edge");
        }
        this.f29420a = c12756u;
        if (c12756u2 == null) {
            throw new NullPointerException("Null postviewEdge");
        }
        this.f29421b = c12756u2;
        this.f29422c = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.f29423d = list;
    }

    @Override // p282m0.C7781u0.a
    /* JADX INFO: renamed from: a */
    public C12756u<C7781u0.b> mo31963a() {
        return this.f29420a;
    }

    @Override // p282m0.C7781u0.a
    /* JADX INFO: renamed from: b */
    public int mo31964b() {
        return this.f29422c;
    }

    @Override // p282m0.C7781u0.a
    /* JADX INFO: renamed from: c */
    public List<Integer> mo31965c() {
        return this.f29423d;
    }

    @Override // p282m0.C7781u0.a
    /* JADX INFO: renamed from: d */
    public C12756u<C7781u0.b> mo31966d() {
        return this.f29421b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7781u0.a) {
            C7781u0.a aVar = (C7781u0.a) obj;
            if (this.f29420a.equals(aVar.mo31963a()) && this.f29421b.equals(aVar.mo31966d()) && this.f29422c == aVar.mo31964b() && this.f29423d.equals(aVar.mo31965c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f29420a.hashCode() ^ 1000003) * 1000003) ^ this.f29421b.hashCode()) * 1000003) ^ this.f29422c) * 1000003) ^ this.f29423d.hashCode();
    }

    public String toString() {
        return "In{edge=" + this.f29420a + ", postviewEdge=" + this.f29421b + ", inputFormat=" + this.f29422c + ", outputFormats=" + this.f29423d + "}";
    }
}
