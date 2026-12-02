package p174hg;

import com.github.luben.zstd.BuildConfig;
import wf.InterfaceC12575c;
import wf.InterfaceC12576d;

/* JADX INFO: renamed from: hg.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6195a {

    /* JADX INFO: renamed from: p */
    public static final C6195a f23595p = new a().m26861a();

    /* JADX INFO: renamed from: a */
    public final long f23596a;

    /* JADX INFO: renamed from: b */
    public final String f23597b;

    /* JADX INFO: renamed from: c */
    public final String f23598c;

    /* JADX INFO: renamed from: d */
    public final c f23599d;

    /* JADX INFO: renamed from: e */
    public final d f23600e;

    /* JADX INFO: renamed from: f */
    public final String f23601f;

    /* JADX INFO: renamed from: g */
    public final String f23602g;

    /* JADX INFO: renamed from: h */
    public final int f23603h;

    /* JADX INFO: renamed from: i */
    public final int f23604i;

    /* JADX INFO: renamed from: j */
    public final String f23605j;

    /* JADX INFO: renamed from: k */
    public final long f23606k;

    /* JADX INFO: renamed from: l */
    public final b f23607l;

    /* JADX INFO: renamed from: m */
    public final String f23608m;

    /* JADX INFO: renamed from: n */
    public final long f23609n;

    /* JADX INFO: renamed from: o */
    public final String f23610o;

    /* JADX INFO: renamed from: hg.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f23611a = 0;

        /* JADX INFO: renamed from: b */
        public String f23612b = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: c */
        public String f23613c = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: d */
        public c f23614d = c.UNKNOWN;

        /* JADX INFO: renamed from: e */
        public d f23615e = d.UNKNOWN_OS;

        /* JADX INFO: renamed from: f */
        public String f23616f = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: g */
        public String f23617g = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: h */
        public int f23618h = 0;

        /* JADX INFO: renamed from: i */
        public int f23619i = 0;

        /* JADX INFO: renamed from: j */
        public String f23620j = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: k */
        public long f23621k = 0;

        /* JADX INFO: renamed from: l */
        public b f23622l = b.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m */
        public String f23623m = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: n */
        public long f23624n = 0;

        /* JADX INFO: renamed from: o */
        public String f23625o = BuildConfig.FLAVOR;

        /* JADX INFO: renamed from: a */
        public C6195a m26861a() {
            return new C6195a(this.f23611a, this.f23612b, this.f23613c, this.f23614d, this.f23615e, this.f23616f, this.f23617g, this.f23618h, this.f23619i, this.f23620j, this.f23621k, this.f23622l, this.f23623m, this.f23624n, this.f23625o);
        }

        /* JADX INFO: renamed from: b */
        public a m26862b(String str) {
            this.f23623m = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m26863c(String str) {
            this.f23617g = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m26864d(String str) {
            this.f23625o = str;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m26865e(b bVar) {
            this.f23622l = bVar;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m26866f(String str) {
            this.f23613c = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m26867g(String str) {
            this.f23612b = str;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public a m26868h(c cVar) {
            this.f23614d = cVar;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m26869i(String str) {
            this.f23616f = str;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a m26870j(int i10) {
            this.f23618h = i10;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public a m26871k(long j10) {
            this.f23611a = j10;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public a m26872l(d dVar) {
            this.f23615e = dVar;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public a m26873m(String str) {
            this.f23620j = str;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public a m26874n(int i10) {
            this.f23619i = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: hg.a$b */
    public enum b implements InterfaceC12575c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* JADX INFO: renamed from: a */
        public final int f23630a;

        b(int i10) {
            this.f23630a = i10;
        }

        @Override // wf.InterfaceC12575c
        public int getNumber() {
            return this.f23630a;
        }
    }

    /* JADX INFO: renamed from: hg.a$c */
    public enum c implements InterfaceC12575c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* JADX INFO: renamed from: a */
        public final int f23636a;

        c(int i10) {
            this.f23636a = i10;
        }

        @Override // wf.InterfaceC12575c
        public int getNumber() {
            return this.f23636a;
        }
    }

    /* JADX INFO: renamed from: hg.a$d */
    public enum d implements InterfaceC12575c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* JADX INFO: renamed from: a */
        public final int f23642a;

        d(int i10) {
            this.f23642a = i10;
        }

        @Override // wf.InterfaceC12575c
        public int getNumber() {
            return this.f23642a;
        }
    }

    public C6195a(long j10, String str, String str2, c cVar, d dVar, String str3, String str4, int i10, int i11, String str5, long j11, b bVar, String str6, long j12, String str7) {
        this.f23596a = j10;
        this.f23597b = str;
        this.f23598c = str2;
        this.f23599d = cVar;
        this.f23600e = dVar;
        this.f23601f = str3;
        this.f23602g = str4;
        this.f23603h = i10;
        this.f23604i = i11;
        this.f23605j = str5;
        this.f23606k = j11;
        this.f23607l = bVar;
        this.f23608m = str6;
        this.f23609n = j12;
        this.f23610o = str7;
    }

    /* JADX INFO: renamed from: p */
    public static a m26845p() {
        return new a();
    }

    @InterfaceC12576d(tag = 13)
    /* JADX INFO: renamed from: a */
    public String m26846a() {
        return this.f23608m;
    }

    @InterfaceC12576d(tag = 11)
    /* JADX INFO: renamed from: b */
    public long m26847b() {
        return this.f23606k;
    }

    @InterfaceC12576d(tag = 14)
    /* JADX INFO: renamed from: c */
    public long m26848c() {
        return this.f23609n;
    }

    @InterfaceC12576d(tag = 7)
    /* JADX INFO: renamed from: d */
    public String m26849d() {
        return this.f23602g;
    }

    @InterfaceC12576d(tag = 15)
    /* JADX INFO: renamed from: e */
    public String m26850e() {
        return this.f23610o;
    }

    @InterfaceC12576d(tag = 12)
    /* JADX INFO: renamed from: f */
    public b m26851f() {
        return this.f23607l;
    }

    @InterfaceC12576d(tag = 3)
    /* JADX INFO: renamed from: g */
    public String m26852g() {
        return this.f23598c;
    }

    @InterfaceC12576d(tag = 2)
    /* JADX INFO: renamed from: h */
    public String m26853h() {
        return this.f23597b;
    }

    @InterfaceC12576d(tag = 4)
    /* JADX INFO: renamed from: i */
    public c m26854i() {
        return this.f23599d;
    }

    @InterfaceC12576d(tag = 6)
    /* JADX INFO: renamed from: j */
    public String m26855j() {
        return this.f23601f;
    }

    @InterfaceC12576d(tag = 8)
    /* JADX INFO: renamed from: k */
    public int m26856k() {
        return this.f23603h;
    }

    @InterfaceC12576d(tag = 1)
    /* JADX INFO: renamed from: l */
    public long m26857l() {
        return this.f23596a;
    }

    @InterfaceC12576d(tag = 5)
    /* JADX INFO: renamed from: m */
    public d m26858m() {
        return this.f23600e;
    }

    @InterfaceC12576d(tag = 10)
    /* JADX INFO: renamed from: n */
    public String m26859n() {
        return this.f23605j;
    }

    @InterfaceC12576d(tag = 9)
    /* JADX INFO: renamed from: o */
    public int m26860o() {
        return this.f23604i;
    }
}
