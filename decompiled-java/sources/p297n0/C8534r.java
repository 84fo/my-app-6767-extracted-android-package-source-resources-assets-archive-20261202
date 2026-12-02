package p297n0;

/* JADX INFO: renamed from: n0.r */
/* JADX INFO: loaded from: classes.dex */
public final class C8534r extends AbstractC8543s3.a {

    /* JADX INFO: renamed from: a */
    public final Throwable f32615a;

    public C8534r(Throwable th2) {
        if (th2 == null) {
            throw new NullPointerException("Null error");
        }
        this.f32615a = th2;
    }

    @Override // p297n0.AbstractC8543s3.a
    /* JADX INFO: renamed from: a */
    public Throwable mo35103a() {
        return this.f32615a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8543s3.a) {
            return this.f32615a.equals(((AbstractC8543s3.a) obj).mo35103a());
        }
        return false;
    }

    public int hashCode() {
        return this.f32615a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f32615a + "}";
    }
}
