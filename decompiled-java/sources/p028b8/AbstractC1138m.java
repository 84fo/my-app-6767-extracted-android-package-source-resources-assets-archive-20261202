package p028b8;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: renamed from: b8.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1138m {

    /* JADX INFO: renamed from: b8.m$a */
    public static abstract class a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public abstract AbstractC1138m mo6390a();

        @NonNull
        /* JADX INFO: renamed from: b */
        public abstract a mo6391b(AbstractC1136k abstractC1136k);

        @NonNull
        /* JADX INFO: renamed from: c */
        public abstract a mo6392c(List<AbstractC1137l> list);

        @NonNull
        /* JADX INFO: renamed from: d */
        public abstract a mo6393d(Integer num);

        @NonNull
        /* JADX INFO: renamed from: e */
        public abstract a mo6394e(String str);

        @NonNull
        /* JADX INFO: renamed from: f */
        public abstract a mo6395f(EnumC1141p enumC1141p);

        @NonNull
        /* JADX INFO: renamed from: g */
        public abstract a mo6396g(long j10);

        @NonNull
        /* JADX INFO: renamed from: h */
        public abstract a mo6397h(long j10);

        @NonNull
        /* JADX INFO: renamed from: i */
        public a m6411i(int i10) {
            return mo6393d(Integer.valueOf(i10));
        }

        @NonNull
        /* JADX INFO: renamed from: j */
        public a m6412j(@NonNull String str) {
            return mo6394e(str);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static a m6410a() {
        return new C1132g.b();
    }

    /* JADX INFO: renamed from: b */
    public abstract AbstractC1136k mo6383b();

    /* JADX INFO: renamed from: c */
    public abstract List<AbstractC1137l> mo6384c();

    /* JADX INFO: renamed from: d */
    public abstract Integer mo6385d();

    /* JADX INFO: renamed from: e */
    public abstract String mo6386e();

    /* JADX INFO: renamed from: f */
    public abstract EnumC1141p mo6387f();

    /* JADX INFO: renamed from: g */
    public abstract long mo6388g();

    /* JADX INFO: renamed from: h */
    public abstract long mo6389h();
}
