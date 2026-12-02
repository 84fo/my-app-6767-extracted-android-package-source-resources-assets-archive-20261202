package eg;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: eg.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4225b extends AbstractC4229f {

    /* JADX INFO: renamed from: a */
    public final String f17350a;

    /* JADX INFO: renamed from: b */
    public final long f17351b;

    /* JADX INFO: renamed from: c */
    public final AbstractC4229f.b f17352c;

    /* JADX INFO: renamed from: eg.b$b */
    public static final class b extends AbstractC4229f.a {

        /* JADX INFO: renamed from: a */
        public String f17353a;

        /* JADX INFO: renamed from: b */
        public long f17354b;

        /* JADX INFO: renamed from: c */
        public AbstractC4229f.b f17355c;

        /* JADX INFO: renamed from: d */
        public byte f17356d;

        @Override // eg.AbstractC4229f.a
        /* JADX INFO: renamed from: a */
        public AbstractC4229f mo20770a() {
            if (this.f17356d == 1) {
                return new C4225b(this.f17353a, this.f17354b, this.f17355c);
            }
            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
        }

        @Override // eg.AbstractC4229f.a
        /* JADX INFO: renamed from: b */
        public AbstractC4229f.a mo20771b(AbstractC4229f.b bVar) {
            this.f17355c = bVar;
            return this;
        }

        @Override // eg.AbstractC4229f.a
        /* JADX INFO: renamed from: c */
        public AbstractC4229f.a mo20772c(String str) {
            this.f17353a = str;
            return this;
        }

        @Override // eg.AbstractC4229f.a
        /* JADX INFO: renamed from: d */
        public AbstractC4229f.a mo20773d(long j10) {
            this.f17354b = j10;
            this.f17356d = (byte) (this.f17356d | 1);
            return this;
        }
    }

    @Override // eg.AbstractC4229f
    /* JADX INFO: renamed from: b */
    public AbstractC4229f.b mo20767b() {
        return this.f17352c;
    }

    @Override // eg.AbstractC4229f
    /* JADX INFO: renamed from: c */
    public String mo20768c() {
        return this.f17350a;
    }

    @Override // eg.AbstractC4229f
    @NonNull
    /* JADX INFO: renamed from: d */
    public long mo20769d() {
        return this.f17351b;
    }

    public boolean equals(Object obj) {
        AbstractC4229f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4229f) {
            AbstractC4229f abstractC4229f = (AbstractC4229f) obj;
            String str = this.f17350a;
            if (str != null ? str.equals(abstractC4229f.mo20768c()) : abstractC4229f.mo20768c() == null) {
                if (this.f17351b == abstractC4229f.mo20769d() && ((bVar = this.f17352c) != null ? bVar.equals(abstractC4229f.mo20767b()) : abstractC4229f.mo20767b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f17350a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j10 = this.f17351b;
        int i10 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        AbstractC4229f.b bVar = this.f17352c;
        return i10 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f17350a + ", tokenExpirationTimestamp=" + this.f17351b + ", responseCode=" + this.f17352c + "}";
    }

    public C4225b(String str, long j10, AbstractC4229f.b bVar) {
        this.f17350a = str;
        this.f17351b = j10;
        this.f17352c = bVar;
    }
}
