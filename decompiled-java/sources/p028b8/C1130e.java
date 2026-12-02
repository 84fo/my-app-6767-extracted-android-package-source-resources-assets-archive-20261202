package p028b8;

/* JADX INFO: renamed from: b8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1130e extends AbstractC1136k {

    /* JADX INFO: renamed from: a */
    public final AbstractC1136k.b f4714a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1126a f4715b;

    /* JADX INFO: renamed from: b8.e$b */
    public static final class b extends AbstractC1136k.a {

        /* JADX INFO: renamed from: a */
        public AbstractC1136k.b f4716a;

        /* JADX INFO: renamed from: b */
        public AbstractC1126a f4717b;

        @Override // p028b8.AbstractC1136k.a
        /* JADX INFO: renamed from: a */
        public AbstractC1136k mo6365a() {
            return new C1130e(this.f4716a, this.f4717b);
        }

        @Override // p028b8.AbstractC1136k.a
        /* JADX INFO: renamed from: b */
        public AbstractC1136k.a mo6366b(AbstractC1126a abstractC1126a) {
            this.f4717b = abstractC1126a;
            return this;
        }

        @Override // p028b8.AbstractC1136k.a
        /* JADX INFO: renamed from: c */
        public AbstractC1136k.a mo6367c(AbstractC1136k.b bVar) {
            this.f4716a = bVar;
            return this;
        }
    }

    @Override // p028b8.AbstractC1136k
    /* JADX INFO: renamed from: b */
    public AbstractC1126a mo6363b() {
        return this.f4715b;
    }

    @Override // p028b8.AbstractC1136k
    /* JADX INFO: renamed from: c */
    public AbstractC1136k.b mo6364c() {
        return this.f4714a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1136k) {
            AbstractC1136k abstractC1136k = (AbstractC1136k) obj;
            AbstractC1136k.b bVar = this.f4714a;
            if (bVar != null ? bVar.equals(abstractC1136k.mo6364c()) : abstractC1136k.mo6364c() == null) {
                AbstractC1126a abstractC1126a = this.f4715b;
                if (abstractC1126a != null ? abstractC1126a.equals(abstractC1136k.mo6363b()) : abstractC1136k.mo6363b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC1136k.b bVar = this.f4714a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        AbstractC1126a abstractC1126a = this.f4715b;
        return iHashCode ^ (abstractC1126a != null ? abstractC1126a.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f4714a + ", androidClientInfo=" + this.f4715b + "}";
    }

    public C1130e(AbstractC1136k.b bVar, AbstractC1126a abstractC1126a) {
        this.f4714a = bVar;
        this.f4715b = abstractC1126a;
    }
}
