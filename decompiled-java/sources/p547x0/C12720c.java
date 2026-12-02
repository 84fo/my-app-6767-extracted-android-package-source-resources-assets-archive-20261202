package p547x0;

import java.util.List;
import p608z0.AbstractC13637f;

/* JADX INFO: renamed from: x0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C12720c extends C12759v0.b {

    /* JADX INFO: renamed from: a */
    public final C12743n0 f46282a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC13637f> f46283b;

    public C12720c(C12743n0 c12743n0, List<AbstractC13637f> list) {
        if (c12743n0 == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.f46282a = c12743n0;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f46283b = list;
    }

    @Override // p547x0.C12759v0.b
    /* JADX INFO: renamed from: a */
    public List<AbstractC13637f> mo48452a() {
        return this.f46283b;
    }

    @Override // p547x0.C12759v0.b
    /* JADX INFO: renamed from: b */
    public C12743n0 mo48453b() {
        return this.f46282a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C12759v0.b) {
            C12759v0.b bVar = (C12759v0.b) obj;
            if (this.f46282a.equals(bVar.mo48453b()) && this.f46283b.equals(bVar.mo48452a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f46282a.hashCode() ^ 1000003) * 1000003) ^ this.f46283b.hashCode();
    }

    public String toString() {
        return "In{surfaceEdge=" + this.f46282a + ", outConfigs=" + this.f46283b + "}";
    }
}
