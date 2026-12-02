package p615z7;

/* JADX INFO: renamed from: z7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13744b extends AbstractC13748f {

    /* JADX INFO: renamed from: a */
    public final Integer f50146a;

    public C13744b(Integer num) {
        this.f50146a = num;
    }

    @Override // p615z7.AbstractC13748f
    /* JADX INFO: renamed from: a */
    public Integer mo52281a() {
        return this.f50146a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC13748f)) {
            return false;
        }
        Integer num = this.f50146a;
        Integer numMo52281a = ((AbstractC13748f) obj).mo52281a();
        if (num == null) {
            return numMo52281a == null;
        }
        return num.equals(numMo52281a);
    }

    public int hashCode() {
        Integer num = this.f50146a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.f50146a + "}";
    }
}
