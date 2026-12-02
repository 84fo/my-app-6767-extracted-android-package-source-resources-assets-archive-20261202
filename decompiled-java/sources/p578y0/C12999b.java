package p578y0;

import java.util.List;
import p547x0.C12743n0;

/* JADX INFO: renamed from: y0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12999b extends C13015r.b {

    /* JADX INFO: renamed from: a */
    public final C12743n0 f47634a;

    /* JADX INFO: renamed from: b */
    public final C12743n0 f47635b;

    /* JADX INFO: renamed from: c */
    public final List<AbstractC13001d> f47636c;

    public C12999b(C12743n0 c12743n0, C12743n0 c12743n1, List<AbstractC13001d> list) {
        if (c12743n0 == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.f47634a = c12743n0;
        if (c12743n1 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.f47635b = c12743n1;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.f47636c = list;
    }

    @Override // p578y0.C13015r.b
    /* JADX INFO: renamed from: a */
    public List<AbstractC13001d> mo49620a() {
        return this.f47636c;
    }

    @Override // p578y0.C13015r.b
    /* JADX INFO: renamed from: b */
    public C12743n0 mo49621b() {
        return this.f47634a;
    }

    @Override // p578y0.C13015r.b
    /* JADX INFO: renamed from: c */
    public C12743n0 mo49622c() {
        return this.f47635b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C13015r.b) {
            C13015r.b bVar = (C13015r.b) obj;
            if (this.f47634a.equals(bVar.mo49621b()) && this.f47635b.equals(bVar.mo49622c()) && this.f47636c.equals(bVar.mo49620a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f47634a.hashCode() ^ 1000003) * 1000003) ^ this.f47635b.hashCode()) * 1000003) ^ this.f47636c.hashCode();
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.f47634a + ", secondarySurfaceEdge=" + this.f47635b + ", outConfigs=" + this.f47636c + "}";
    }
}
