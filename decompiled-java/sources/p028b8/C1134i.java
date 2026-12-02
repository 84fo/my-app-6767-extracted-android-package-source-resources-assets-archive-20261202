package p028b8;

/* JADX INFO: renamed from: b8.i */
/* JADX INFO: loaded from: classes.dex */
public final class C1134i extends AbstractC1140o {

    /* JADX INFO: renamed from: a */
    public final AbstractC1140o.c f4747a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1140o.b f4748b;

    /* JADX INFO: renamed from: b8.i$b */
    public static final class b extends AbstractC1140o.a {

        /* JADX INFO: renamed from: a */
        public AbstractC1140o.c f4749a;

        /* JADX INFO: renamed from: b */
        public AbstractC1140o.b f4750b;

        @Override // p028b8.AbstractC1140o.a
        /* JADX INFO: renamed from: a */
        public AbstractC1140o mo6401a() {
            return new C1134i(this.f4749a, this.f4750b);
        }

        @Override // p028b8.AbstractC1140o.a
        /* JADX INFO: renamed from: b */
        public AbstractC1140o.a mo6402b(AbstractC1140o.b bVar) {
            this.f4750b = bVar;
            return this;
        }

        @Override // p028b8.AbstractC1140o.a
        /* JADX INFO: renamed from: c */
        public AbstractC1140o.a mo6403c(AbstractC1140o.c cVar) {
            this.f4749a = cVar;
            return this;
        }
    }

    @Override // p028b8.AbstractC1140o
    /* JADX INFO: renamed from: b */
    public AbstractC1140o.b mo6399b() {
        return this.f4748b;
    }

    @Override // p028b8.AbstractC1140o
    /* JADX INFO: renamed from: c */
    public AbstractC1140o.c mo6400c() {
        return this.f4747a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1140o) {
            AbstractC1140o abstractC1140o = (AbstractC1140o) obj;
            AbstractC1140o.c cVar = this.f4747a;
            if (cVar != null ? cVar.equals(abstractC1140o.mo6400c()) : abstractC1140o.mo6400c() == null) {
                AbstractC1140o.b bVar = this.f4748b;
                if (bVar != null ? bVar.equals(abstractC1140o.mo6399b()) : abstractC1140o.mo6399b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        AbstractC1140o.c cVar = this.f4747a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        AbstractC1140o.b bVar = this.f4748b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f4747a + ", mobileSubtype=" + this.f4748b + "}";
    }

    public C1134i(AbstractC1140o.c cVar, AbstractC1140o.b bVar) {
        this.f4747a = cVar;
        this.f4748b = bVar;
    }
}
