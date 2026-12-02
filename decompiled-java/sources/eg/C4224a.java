package eg;

/* JADX INFO: renamed from: eg.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4224a extends AbstractC4227d {

    /* JADX INFO: renamed from: a */
    public final String f17340a;

    /* JADX INFO: renamed from: b */
    public final String f17341b;

    /* JADX INFO: renamed from: c */
    public final String f17342c;

    /* JADX INFO: renamed from: d */
    public final AbstractC4229f f17343d;

    /* JADX INFO: renamed from: e */
    public final AbstractC4227d.b f17344e;

    /* JADX INFO: renamed from: eg.a$b */
    public static final class b extends AbstractC4227d.a {

        /* JADX INFO: renamed from: a */
        public String f17345a;

        /* JADX INFO: renamed from: b */
        public String f17346b;

        /* JADX INFO: renamed from: c */
        public String f17347c;

        /* JADX INFO: renamed from: d */
        public AbstractC4229f f17348d;

        /* JADX INFO: renamed from: e */
        public AbstractC4227d.b f17349e;

        @Override // eg.AbstractC4227d.a
        /* JADX INFO: renamed from: a */
        public AbstractC4227d mo20761a() {
            return new C4224a(this.f17345a, this.f17346b, this.f17347c, this.f17348d, this.f17349e);
        }

        @Override // eg.AbstractC4227d.a
        /* JADX INFO: renamed from: b */
        public AbstractC4227d.a mo20762b(AbstractC4229f abstractC4229f) {
            this.f17348d = abstractC4229f;
            return this;
        }

        @Override // eg.AbstractC4227d.a
        /* JADX INFO: renamed from: c */
        public AbstractC4227d.a mo20763c(String str) {
            this.f17346b = str;
            return this;
        }

        @Override // eg.AbstractC4227d.a
        /* JADX INFO: renamed from: d */
        public AbstractC4227d.a mo20764d(String str) {
            this.f17347c = str;
            return this;
        }

        @Override // eg.AbstractC4227d.a
        /* JADX INFO: renamed from: e */
        public AbstractC4227d.a mo20765e(AbstractC4227d.b bVar) {
            this.f17349e = bVar;
            return this;
        }

        @Override // eg.AbstractC4227d.a
        /* JADX INFO: renamed from: f */
        public AbstractC4227d.a mo20766f(String str) {
            this.f17345a = str;
            return this;
        }
    }

    @Override // eg.AbstractC4227d
    /* JADX INFO: renamed from: b */
    public AbstractC4229f mo20756b() {
        return this.f17343d;
    }

    @Override // eg.AbstractC4227d
    /* JADX INFO: renamed from: c */
    public String mo20757c() {
        return this.f17341b;
    }

    @Override // eg.AbstractC4227d
    /* JADX INFO: renamed from: d */
    public String mo20758d() {
        return this.f17342c;
    }

    @Override // eg.AbstractC4227d
    /* JADX INFO: renamed from: e */
    public AbstractC4227d.b mo20759e() {
        return this.f17344e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4227d) {
            AbstractC4227d abstractC4227d = (AbstractC4227d) obj;
            String str = this.f17340a;
            if (str != null ? str.equals(abstractC4227d.mo20760f()) : abstractC4227d.mo20760f() == null) {
                String str2 = this.f17341b;
                if (str2 != null ? str2.equals(abstractC4227d.mo20757c()) : abstractC4227d.mo20757c() == null) {
                    String str3 = this.f17342c;
                    if (str3 != null ? str3.equals(abstractC4227d.mo20758d()) : abstractC4227d.mo20758d() == null) {
                        AbstractC4229f abstractC4229f = this.f17343d;
                        if (abstractC4229f != null ? abstractC4229f.equals(abstractC4227d.mo20756b()) : abstractC4227d.mo20756b() == null) {
                            AbstractC4227d.b bVar = this.f17344e;
                            if (bVar != null ? bVar.equals(abstractC4227d.mo20759e()) : abstractC4227d.mo20759e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // eg.AbstractC4227d
    /* JADX INFO: renamed from: f */
    public String mo20760f() {
        return this.f17340a;
    }

    public int hashCode() {
        String str = this.f17340a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f17341b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f17342c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        AbstractC4229f abstractC4229f = this.f17343d;
        int iHashCode4 = (iHashCode3 ^ (abstractC4229f == null ? 0 : abstractC4229f.hashCode())) * 1000003;
        AbstractC4227d.b bVar = this.f17344e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f17340a + ", fid=" + this.f17341b + ", refreshToken=" + this.f17342c + ", authToken=" + this.f17343d + ", responseCode=" + this.f17344e + "}";
    }

    public C4224a(String str, String str2, String str3, AbstractC4229f abstractC4229f, AbstractC4227d.b bVar) {
        this.f17340a = str;
        this.f17341b = str2;
        this.f17342c = str3;
        this.f17343d = abstractC4229f;
        this.f17344e = bVar;
    }
}
