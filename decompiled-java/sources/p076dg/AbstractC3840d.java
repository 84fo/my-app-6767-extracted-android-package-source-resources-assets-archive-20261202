package p076dg;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: dg.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3840d {

    /* JADX INFO: renamed from: a */
    @NonNull
    public static AbstractC3840d f16107a = m19583a().mo19561a();

    /* JADX INFO: renamed from: dg.d$a */
    public static abstract class a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public abstract AbstractC3840d mo19561a();

        @NonNull
        /* JADX INFO: renamed from: b */
        public abstract a mo19562b(String str);

        @NonNull
        /* JADX INFO: renamed from: c */
        public abstract a mo19563c(long j10);

        @NonNull
        /* JADX INFO: renamed from: d */
        public abstract a mo19564d(@NonNull String str);

        @NonNull
        /* JADX INFO: renamed from: e */
        public abstract a mo19565e(String str);

        @NonNull
        /* JADX INFO: renamed from: f */
        public abstract a mo19566f(String str);

        @NonNull
        /* JADX INFO: renamed from: g */
        public abstract a mo19567g(@NonNull C3839c.a aVar);

        @NonNull
        /* JADX INFO: renamed from: h */
        public abstract a mo19568h(long j10);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static a m19583a() {
        return new C3837a.b().mo19568h(0L).mo19567g(C3839c.a.ATTEMPT_MIGRATION).mo19563c(0L);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo19553b();

    /* JADX INFO: renamed from: c */
    public abstract long mo19554c();

    /* JADX INFO: renamed from: d */
    public abstract String mo19555d();

    /* JADX INFO: renamed from: e */
    public abstract String mo19556e();

    /* JADX INFO: renamed from: f */
    public abstract String mo19557f();

    @NonNull
    /* JADX INFO: renamed from: g */
    public abstract C3839c.a mo19558g();

    /* JADX INFO: renamed from: h */
    public abstract long mo19559h();

    /* JADX INFO: renamed from: i */
    public boolean m19584i() {
        return mo19558g() == C3839c.a.REGISTER_ERROR;
    }

    /* JADX INFO: renamed from: j */
    public boolean m19585j() {
        return mo19558g() == C3839c.a.NOT_GENERATED || mo19558g() == C3839c.a.ATTEMPT_MIGRATION;
    }

    /* JADX INFO: renamed from: k */
    public boolean m19586k() {
        return mo19558g() == C3839c.a.REGISTERED;
    }

    /* JADX INFO: renamed from: l */
    public boolean m19587l() {
        return mo19558g() == C3839c.a.UNREGISTERED;
    }

    /* JADX INFO: renamed from: m */
    public boolean m19588m() {
        return mo19558g() == C3839c.a.ATTEMPT_MIGRATION;
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public abstract a mo19560n();

    @NonNull
    /* JADX INFO: renamed from: o */
    public AbstractC3840d m19589o(@NonNull String str, long j10, long j11) {
        return mo19560n().mo19562b(str).mo19563c(j10).mo19568h(j11).mo19561a();
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public AbstractC3840d m19590p() {
        return mo19560n().mo19562b(null).mo19561a();
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public AbstractC3840d m19591q(@NonNull String str) {
        return mo19560n().mo19565e(str).mo19567g(C3839c.a.REGISTER_ERROR).mo19561a();
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public AbstractC3840d m19592r() {
        return mo19560n().mo19567g(C3839c.a.NOT_GENERATED).mo19561a();
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public AbstractC3840d m19593s(@NonNull String str, @NonNull String str2, long j10, String str3, long j11) {
        return mo19560n().mo19564d(str).mo19567g(C3839c.a.REGISTERED).mo19562b(str3).mo19566f(str2).mo19563c(j11).mo19568h(j10).mo19561a();
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public AbstractC3840d m19594t(@NonNull String str) {
        return mo19560n().mo19564d(str).mo19567g(C3839c.a.UNREGISTERED).mo19561a();
    }
}
