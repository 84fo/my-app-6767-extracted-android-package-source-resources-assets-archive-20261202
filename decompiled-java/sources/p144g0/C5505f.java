package p144g0;

/* JADX INFO: renamed from: g0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C5505f extends AbstractC5573w.a {

    /* JADX INFO: renamed from: a */
    public final int f21536a;

    /* JADX INFO: renamed from: b */
    public final Throwable f21537b;

    public C5505f(int i10, Throwable th2) {
        this.f21536a = i10;
        this.f21537b = th2;
    }

    @Override // p144g0.AbstractC5573w.a
    /* JADX INFO: renamed from: c */
    public Throwable mo25055c() {
        return this.f21537b;
    }

    @Override // p144g0.AbstractC5573w.a
    /* JADX INFO: renamed from: d */
    public int mo25056d() {
        return this.f21536a;
    }

    public boolean equals(Object obj) {
        Throwable th2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5573w.a) {
            AbstractC5573w.a aVar = (AbstractC5573w.a) obj;
            if (this.f21536a == aVar.mo25056d() && ((th2 = this.f21537b) != null ? th2.equals(aVar.mo25055c()) : aVar.mo25055c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (this.f21536a ^ 1000003) * 1000003;
        Throwable th2 = this.f21537b;
        return i10 ^ (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "StateError{code=" + this.f21536a + ", cause=" + this.f21537b + "}";
    }
}
