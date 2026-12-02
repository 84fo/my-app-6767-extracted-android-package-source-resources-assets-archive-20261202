package p615z7;

/* JADX INFO: renamed from: z7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13743a<T> extends AbstractC13746d<T> {

    /* JADX INFO: renamed from: a */
    public final Integer f50142a;

    /* JADX INFO: renamed from: b */
    public final T f50143b;

    /* JADX INFO: renamed from: c */
    public final EnumC13747e f50144c;

    /* JADX INFO: renamed from: d */
    public final AbstractC13748f f50145d;

    public C13743a(Integer num, T t8, EnumC13747e enumC13747e, AbstractC13748f abstractC13748f) {
        this.f50142a = num;
        if (t8 == null) {
            throw new NullPointerException("Null payload");
        }
        this.f50143b = t8;
        if (enumC13747e == null) {
            throw new NullPointerException("Null priority");
        }
        this.f50144c = enumC13747e;
        this.f50145d = abstractC13748f;
    }

    @Override // p615z7.AbstractC13746d
    /* JADX INFO: renamed from: a */
    public Integer mo52277a() {
        return this.f50142a;
    }

    @Override // p615z7.AbstractC13746d
    /* JADX INFO: renamed from: b */
    public T mo52278b() {
        return this.f50143b;
    }

    @Override // p615z7.AbstractC13746d
    /* JADX INFO: renamed from: c */
    public EnumC13747e mo52279c() {
        return this.f50144c;
    }

    @Override // p615z7.AbstractC13746d
    /* JADX INFO: renamed from: d */
    public AbstractC13748f mo52280d() {
        return this.f50145d;
    }

    public boolean equals(Object obj) {
        AbstractC13748f abstractC13748f;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC13746d) {
            AbstractC13746d abstractC13746d = (AbstractC13746d) obj;
            Integer num = this.f50142a;
            if (num != null ? num.equals(abstractC13746d.mo52277a()) : abstractC13746d.mo52277a() == null) {
                if (this.f50143b.equals(abstractC13746d.mo52278b()) && this.f50144c.equals(abstractC13746d.mo52279c()) && ((abstractC13748f = this.f50145d) != null ? abstractC13748f.equals(abstractC13746d.mo52280d()) : abstractC13746d.mo52280d() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f50142a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f50143b.hashCode()) * 1000003) ^ this.f50144c.hashCode()) * 1000003;
        AbstractC13748f abstractC13748f = this.f50145d;
        return iHashCode ^ (abstractC13748f != null ? abstractC13748f.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.f50142a + ", payload=" + this.f50143b + ", priority=" + this.f50144c + ", productData=" + this.f50145d + "}";
    }
}
