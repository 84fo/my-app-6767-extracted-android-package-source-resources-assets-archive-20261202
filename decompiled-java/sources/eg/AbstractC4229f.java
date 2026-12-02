package eg;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: eg.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4229f {

    /* JADX INFO: renamed from: eg.f$a */
    public static abstract class a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public abstract AbstractC4229f mo20770a();

        @NonNull
        /* JADX INFO: renamed from: b */
        public abstract a mo20771b(@NonNull b bVar);

        @NonNull
        /* JADX INFO: renamed from: c */
        public abstract a mo20772c(@NonNull String str);

        @NonNull
        /* JADX INFO: renamed from: d */
        public abstract a mo20773d(long j10);
    }

    /* JADX INFO: renamed from: eg.f$b */
    public enum b {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static a m20801a() {
        return new C4225b.b().mo20773d(0L);
    }

    /* JADX INFO: renamed from: b */
    public abstract b mo20767b();

    /* JADX INFO: renamed from: c */
    public abstract String mo20768c();

    @NonNull
    /* JADX INFO: renamed from: d */
    public abstract long mo20769d();
}
