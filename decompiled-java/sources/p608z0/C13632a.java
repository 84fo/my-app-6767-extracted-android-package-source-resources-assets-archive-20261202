package p608z0;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: z0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13632a extends AbstractC13636e {

    /* JADX INFO: renamed from: a */
    public final String f49739a;

    /* JADX INFO: renamed from: b */
    public final String f49740b;

    /* JADX INFO: renamed from: c */
    public final String f49741c;

    /* JADX INFO: renamed from: d */
    public final String f49742d;

    /* JADX INFO: renamed from: z0.a$b */
    public static final class b extends AbstractC13636e.a {

        /* JADX INFO: renamed from: a */
        public String f49743a;

        /* JADX INFO: renamed from: b */
        public String f49744b;

        /* JADX INFO: renamed from: c */
        public String f49745c;

        /* JADX INFO: renamed from: d */
        public String f49746d;

        @Override // p608z0.AbstractC13636e.a
        /* JADX INFO: renamed from: a */
        public AbstractC13636e mo51855a() {
            String str = this.f49743a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " glVersion";
            }
            if (this.f49744b == null) {
                str2 = str2 + " eglVersion";
            }
            if (this.f49745c == null) {
                str2 = str2 + " glExtensions";
            }
            if (this.f49746d == null) {
                str2 = str2 + " eglExtensions";
            }
            if (str2.isEmpty()) {
                return new C13632a(this.f49743a, this.f49744b, this.f49745c, this.f49746d);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // p608z0.AbstractC13636e.a
        /* JADX INFO: renamed from: b */
        public AbstractC13636e.a mo51856b(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglExtensions");
            }
            this.f49746d = str;
            return this;
        }

        @Override // p608z0.AbstractC13636e.a
        /* JADX INFO: renamed from: c */
        public AbstractC13636e.a mo51857c(String str) {
            if (str == null) {
                throw new NullPointerException("Null eglVersion");
            }
            this.f49744b = str;
            return this;
        }

        @Override // p608z0.AbstractC13636e.a
        /* JADX INFO: renamed from: d */
        public AbstractC13636e.a mo51858d(String str) {
            if (str == null) {
                throw new NullPointerException("Null glExtensions");
            }
            this.f49745c = str;
            return this;
        }

        @Override // p608z0.AbstractC13636e.a
        /* JADX INFO: renamed from: e */
        public AbstractC13636e.a mo51859e(String str) {
            if (str == null) {
                throw new NullPointerException("Null glVersion");
            }
            this.f49743a = str;
            return this;
        }
    }

    @Override // p608z0.AbstractC13636e
    /* JADX INFO: renamed from: b */
    public String mo51851b() {
        return this.f49742d;
    }

    @Override // p608z0.AbstractC13636e
    /* JADX INFO: renamed from: c */
    public String mo51852c() {
        return this.f49740b;
    }

    @Override // p608z0.AbstractC13636e
    /* JADX INFO: renamed from: d */
    public String mo51853d() {
        return this.f49741c;
    }

    @Override // p608z0.AbstractC13636e
    /* JADX INFO: renamed from: e */
    public String mo51854e() {
        return this.f49739a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC13636e) {
            AbstractC13636e abstractC13636e = (AbstractC13636e) obj;
            if (this.f49739a.equals(abstractC13636e.mo51854e()) && this.f49740b.equals(abstractC13636e.mo51852c()) && this.f49741c.equals(abstractC13636e.mo51853d()) && this.f49742d.equals(abstractC13636e.mo51851b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f49739a.hashCode() ^ 1000003) * 1000003) ^ this.f49740b.hashCode()) * 1000003) ^ this.f49741c.hashCode()) * 1000003) ^ this.f49742d.hashCode();
    }

    public String toString() {
        return "GraphicDeviceInfo{glVersion=" + this.f49739a + ", eglVersion=" + this.f49740b + ", glExtensions=" + this.f49741c + ", eglExtensions=" + this.f49742d + "}";
    }

    public C13632a(String str, String str2, String str3, String str4) {
        this.f49739a = str;
        this.f49740b = str2;
        this.f49741c = str3;
        this.f49742d = str4;
    }
}
