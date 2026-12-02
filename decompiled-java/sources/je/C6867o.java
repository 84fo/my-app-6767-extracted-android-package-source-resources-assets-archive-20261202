package je;

/* JADX INFO: renamed from: je.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C6867o<T> extends AbstractC6863k<T> {

    /* JADX INFO: renamed from: a */
    public final T f27056a;

    public C6867o(T t8) {
        this.f27056a = t8;
    }

    @Override // je.AbstractC6863k
    /* JADX INFO: renamed from: b */
    public T mo28821b() {
        return this.f27056a;
    }

    @Override // je.AbstractC6863k
    /* JADX INFO: renamed from: c */
    public boolean mo28822c() {
        return true;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6867o) {
            return this.f27056a.equals(((C6867o) obj).f27056a);
        }
        return false;
    }

    public int hashCode() {
        return this.f27056a.hashCode() + 1502476572;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.f27056a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 13);
        sb2.append("Optional.of(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }
}
