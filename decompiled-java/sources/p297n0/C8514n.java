package p297n0;

/* JADX INFO: renamed from: n0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C8514n extends AbstractC8466e2 {

    /* JADX INFO: renamed from: a */
    public final Object f32536a;

    public C8514n(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null value");
        }
        this.f32536a = obj;
    }

    @Override // p297n0.AbstractC8466e2
    /* JADX INFO: renamed from: b */
    public Object mo34790b() {
        return this.f32536a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8466e2) {
            return this.f32536a.equals(((AbstractC8466e2) obj).mo34790b());
        }
        return false;
    }

    public int hashCode() {
        return this.f32536a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f32536a + "}";
    }
}
