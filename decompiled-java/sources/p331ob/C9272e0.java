package p331ob;

import p329o9.C9177s;

/* JADX INFO: renamed from: ob.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9272e0 {

    /* JADX INFO: renamed from: a */
    public final String f35150a;

    /* JADX INFO: renamed from: b */
    public final String f35151b;

    /* JADX INFO: renamed from: c */
    public final long f35152c;

    /* JADX INFO: renamed from: d */
    public final long f35153d;

    /* JADX INFO: renamed from: e */
    public final long f35154e;

    /* JADX INFO: renamed from: f */
    public final long f35155f;

    /* JADX INFO: renamed from: g */
    public final long f35156g;

    /* JADX INFO: renamed from: h */
    public final Long f35157h;

    /* JADX INFO: renamed from: i */
    public final Long f35158i;

    /* JADX INFO: renamed from: j */
    public final Long f35159j;

    /* JADX INFO: renamed from: k */
    public final Boolean f35160k;

    public C9272e0(String str, String str2, long j10, long j11, long j12, long j13, long j14, Long l10, Long l11, Long l12, Boolean bool) {
        C9177s.m37501f(str);
        C9177s.m37501f(str2);
        C9177s.m37496a(j10 >= 0);
        C9177s.m37496a(j11 >= 0);
        C9177s.m37496a(j12 >= 0);
        C9177s.m37496a(j14 >= 0);
        this.f35150a = str;
        this.f35151b = str2;
        this.f35152c = j10;
        this.f35153d = j11;
        this.f35154e = j12;
        this.f35155f = j13;
        this.f35156g = j14;
        this.f35157h = l10;
        this.f35158i = l11;
        this.f35159j = l12;
        this.f35160k = bool;
    }

    /* JADX INFO: renamed from: a */
    public final C9272e0 m37707a(long j10) {
        return new C9272e0(this.f35150a, this.f35151b, this.f35152c, this.f35153d, this.f35154e, j10, this.f35156g, this.f35157h, this.f35158i, this.f35159j, this.f35160k);
    }

    /* JADX INFO: renamed from: b */
    public final C9272e0 m37708b(long j10, long j11) {
        return new C9272e0(this.f35150a, this.f35151b, this.f35152c, this.f35153d, this.f35154e, this.f35155f, j10, Long.valueOf(j11), this.f35158i, this.f35159j, this.f35160k);
    }

    /* JADX INFO: renamed from: c */
    public final C9272e0 m37709c(Long l10, Long l11, Boolean bool) {
        return new C9272e0(this.f35150a, this.f35151b, this.f35152c, this.f35153d, this.f35154e, this.f35155f, this.f35156g, this.f35157h, l10, l11, bool);
    }
}
