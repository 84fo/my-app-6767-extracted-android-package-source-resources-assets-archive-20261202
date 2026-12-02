package p118f1;

import android.location.Location;
import com.github.luben.zstd.BuildConfig;
import java.io.File;

/* JADX INFO: renamed from: f1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C4788f extends C4824r.b {

    /* JADX INFO: renamed from: a */
    public final long f19175a;

    /* JADX INFO: renamed from: b */
    public final long f19176b;

    /* JADX INFO: renamed from: c */
    public final Location f19177c;

    /* JADX INFO: renamed from: d */
    public final File f19178d;

    /* JADX INFO: renamed from: f1.f$b */
    public static final class b extends C4824r.b.a {

        /* JADX INFO: renamed from: a */
        public Long f19179a;

        /* JADX INFO: renamed from: b */
        public Long f19180b;

        /* JADX INFO: renamed from: c */
        public Location f19181c;

        /* JADX INFO: renamed from: d */
        public File f19182d;

        @Override // p118f1.C4824r.b.a
        /* JADX INFO: renamed from: c */
        public C4824r.b mo22695c() {
            Long l10 = this.f19179a;
            String str = BuildConfig.FLAVOR;
            if (l10 == null) {
                str = BuildConfig.FLAVOR + " fileSizeLimit";
            }
            if (this.f19180b == null) {
                str = str + " durationLimitMillis";
            }
            if (this.f19182d == null) {
                str = str + " file";
            }
            if (str.isEmpty()) {
                return new C4788f(this.f19179a.longValue(), this.f19180b.longValue(), this.f19181c, this.f19182d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p118f1.C4824r.b.a
        /* JADX INFO: renamed from: d */
        public C4824r.b.a mo22696d(File file) {
            if (file == null) {
                throw new NullPointerException("Null file");
            }
            this.f19182d = file;
            return this;
        }

        @Override // p118f1.AbstractC4833u.b.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C4824r.b.a mo22693a(long j10) {
            this.f19180b = Long.valueOf(j10);
            return this;
        }

        @Override // p118f1.AbstractC4833u.b.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public C4824r.b.a mo22694b(long j10) {
            this.f19179a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p118f1.AbstractC4833u.b
    /* JADX INFO: renamed from: a */
    public long mo22689a() {
        return this.f19176b;
    }

    @Override // p118f1.AbstractC4833u.b
    /* JADX INFO: renamed from: b */
    public long mo22690b() {
        return this.f19175a;
    }

    @Override // p118f1.AbstractC4833u.b
    /* JADX INFO: renamed from: c */
    public Location mo22691c() {
        return this.f19177c;
    }

    @Override // p118f1.C4824r.b
    /* JADX INFO: renamed from: d */
    public File mo22692d() {
        return this.f19178d;
    }

    public boolean equals(Object obj) {
        Location location;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4824r.b) {
            C4824r.b bVar = (C4824r.b) obj;
            if (this.f19175a == bVar.mo22690b() && this.f19176b == bVar.mo22689a() && ((location = this.f19177c) != null ? location.equals(bVar.mo22691c()) : bVar.mo22691c() == null) && this.f19178d.equals(bVar.mo22692d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f19175a;
        long j11 = this.f19176b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        Location location = this.f19177c;
        return ((i10 ^ (location == null ? 0 : location.hashCode())) * 1000003) ^ this.f19178d.hashCode();
    }

    public String toString() {
        return "FileOutputOptionsInternal{fileSizeLimit=" + this.f19175a + ", durationLimitMillis=" + this.f19176b + ", location=" + this.f19177c + ", file=" + this.f19178d + "}";
    }

    public C4788f(long j10, long j11, Location location, File file) {
        this.f19175a = j10;
        this.f19176b = j11;
        this.f19177c = location;
        this.f19178d = file;
    }
}
