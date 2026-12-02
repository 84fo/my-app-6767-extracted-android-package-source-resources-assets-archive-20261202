package p020b0;

import java.util.Objects;

/* JADX INFO: renamed from: b0.n */
/* JADX INFO: loaded from: classes.dex */
public class C1082n implements C1077i.a {

    /* JADX INFO: renamed from: a */
    public final Object f4480a;

    public C1082n(Object obj) {
        this.f4480a = obj;
    }

    @Override // p020b0.C1077i.a
    /* JADX INFO: renamed from: a */
    public void mo6018a(long j10) {
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1082n) {
            return Objects.equals(this.f4480a, ((C1082n) obj).f4480a);
        }
        return false;
    }

    @Override // p020b0.C1077i.a
    /* JADX INFO: renamed from: g */
    public void mo6024g(int i10) {
    }

    public int hashCode() {
        return this.f4480a.hashCode();
    }
}
