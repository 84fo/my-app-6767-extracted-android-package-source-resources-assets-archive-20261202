package p076dg;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: dg.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3837a extends AbstractC3840d {

    /* JADX INFO: renamed from: b */
    public final String f16081b;

    /* JADX INFO: renamed from: c */
    public final C3839c.a f16082c;

    /* JADX INFO: renamed from: d */
    public final String f16083d;

    /* JADX INFO: renamed from: e */
    public final String f16084e;

    /* JADX INFO: renamed from: f */
    public final long f16085f;

    /* JADX INFO: renamed from: g */
    public final long f16086g;

    /* JADX INFO: renamed from: h */
    public final String f16087h;

    /* JADX INFO: renamed from: dg.a$b */
    public static final class b extends AbstractC3840d.a {

        /* JADX INFO: renamed from: a */
        public String f16088a;

        /* JADX INFO: renamed from: b */
        public C3839c.a f16089b;

        /* JADX INFO: renamed from: c */
        public String f16090c;

        /* JADX INFO: renamed from: d */
        public String f16091d;

        /* JADX INFO: renamed from: e */
        public long f16092e;

        /* JADX INFO: renamed from: f */
        public long f16093f;

        /* JADX INFO: renamed from: g */
        public String f16094g;

        /* JADX INFO: renamed from: h */
        public byte f16095h;

        @Override // p076dg.AbstractC3840d.a
        /* JADX INFO: renamed from: a */
        public AbstractC3840d mo19561a() {
            if (this.f16095h == 3 && this.f16089b != null) {
                return new C3837a(this.f16088a, this.f16089b, this.f16090c, this.f16091d, this.f16092e, this.f16093f, this.f16094g);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f16089b == null) {
                sb2.append(" registrationStatus");
            }
            if ((this.f16095h & 1) == 0) {
                sb2.append(" expiresInSecs");
            }
            if ((this.f16095h & 2) == 0) {
                sb2.append(" tokenCreationEpochInSecs");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // p076dg.AbstractC3840d.a
        /* JADX INFO: renamed from: b */
        public AbstractC3840d.a mo19562b(String str) {
            this.f16090c = str;
            return this;
        }

        @Override // p076dg.AbstractC3840d.a
        /* JADX INFO: renamed from: c */
        public AbstractC3840d.a mo19563c(long j10) {
            this.f16092e = j10;
            this.f16095h = (byte) (this.f16095h | 1);
            return this;
        }

        @Override // p076dg.AbstractC3840d.a
        /* JADX INFO: renamed from: d */
        public AbstractC3840d.a mo19564d(String str) {
            this.f16088a = str;
            return this;
        }

        @Override // p076dg.AbstractC3840d.a
        /* JADX INFO: renamed from: e */
        public AbstractC3840d.a mo19565e(String str) {
            this.f16094g = str;
            return this;
        }

        @Override // p076dg.AbstractC3840d.a
        /* JADX INFO: renamed from: f */
        public AbstractC3840d.a mo19566f(String str) {
            this.f16091d = str;
            return this;
        }

        @Override // p076dg.AbstractC3840d.a
        /* JADX INFO: renamed from: g */
        public AbstractC3840d.a mo19567g(C3839c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f16089b = aVar;
            return this;
        }

        @Override // p076dg.AbstractC3840d.a
        /* JADX INFO: renamed from: h */
        public AbstractC3840d.a mo19568h(long j10) {
            this.f16093f = j10;
            this.f16095h = (byte) (this.f16095h | 2);
            return this;
        }

        public b() {
        }

        public b(AbstractC3840d abstractC3840d) {
            this.f16088a = abstractC3840d.mo19555d();
            this.f16089b = abstractC3840d.mo19558g();
            this.f16090c = abstractC3840d.mo19553b();
            this.f16091d = abstractC3840d.mo19557f();
            this.f16092e = abstractC3840d.mo19554c();
            this.f16093f = abstractC3840d.mo19559h();
            this.f16094g = abstractC3840d.mo19556e();
            this.f16095h = (byte) 3;
        }
    }

    @Override // p076dg.AbstractC3840d
    /* JADX INFO: renamed from: b */
    public String mo19553b() {
        return this.f16083d;
    }

    @Override // p076dg.AbstractC3840d
    /* JADX INFO: renamed from: c */
    public long mo19554c() {
        return this.f16085f;
    }

    @Override // p076dg.AbstractC3840d
    /* JADX INFO: renamed from: d */
    public String mo19555d() {
        return this.f16081b;
    }

    @Override // p076dg.AbstractC3840d
    /* JADX INFO: renamed from: e */
    public String mo19556e() {
        return this.f16087h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3840d) {
            AbstractC3840d abstractC3840d = (AbstractC3840d) obj;
            String str4 = this.f16081b;
            if (str4 != null ? str4.equals(abstractC3840d.mo19555d()) : abstractC3840d.mo19555d() == null) {
                if (this.f16082c.equals(abstractC3840d.mo19558g()) && ((str = this.f16083d) != null ? str.equals(abstractC3840d.mo19553b()) : abstractC3840d.mo19553b() == null) && ((str2 = this.f16084e) != null ? str2.equals(abstractC3840d.mo19557f()) : abstractC3840d.mo19557f() == null) && this.f16085f == abstractC3840d.mo19554c() && this.f16086g == abstractC3840d.mo19559h() && ((str3 = this.f16087h) != null ? str3.equals(abstractC3840d.mo19556e()) : abstractC3840d.mo19556e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p076dg.AbstractC3840d
    /* JADX INFO: renamed from: f */
    public String mo19557f() {
        return this.f16084e;
    }

    @Override // p076dg.AbstractC3840d
    @NonNull
    /* JADX INFO: renamed from: g */
    public C3839c.a mo19558g() {
        return this.f16082c;
    }

    @Override // p076dg.AbstractC3840d
    /* JADX INFO: renamed from: h */
    public long mo19559h() {
        return this.f16086g;
    }

    public int hashCode() {
        String str = this.f16081b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f16082c.hashCode()) * 1000003;
        String str2 = this.f16083d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f16084e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j10 = this.f16085f;
        int i10 = (iHashCode3 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f16086g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.f16087h;
        return i11 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // p076dg.AbstractC3840d
    /* JADX INFO: renamed from: n */
    public AbstractC3840d.a mo19560n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f16081b + ", registrationStatus=" + this.f16082c + ", authToken=" + this.f16083d + ", refreshToken=" + this.f16084e + ", expiresInSecs=" + this.f16085f + ", tokenCreationEpochInSecs=" + this.f16086g + ", fisError=" + this.f16087h + "}";
    }

    public C3837a(String str, C3839c.a aVar, String str2, String str3, long j10, long j11, String str4) {
        this.f16081b = str;
        this.f16082c = aVar;
        this.f16083d = str2;
        this.f16084e = str3;
        this.f16085f = j10;
        this.f16086g = j11;
        this.f16087h = str4;
    }
}
