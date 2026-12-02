package p028b8;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: b8.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1136k {

    /* JADX INFO: renamed from: b8.k$a */
    public static abstract class a {
        @NonNull
        /* JADX INFO: renamed from: a */
        public abstract AbstractC1136k mo6365a();

        @NonNull
        /* JADX INFO: renamed from: b */
        public abstract a mo6366b(AbstractC1126a abstractC1126a);

        @NonNull
        /* JADX INFO: renamed from: c */
        public abstract a mo6367c(b bVar);
    }

    /* JADX INFO: renamed from: b8.k$b */
    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* JADX INFO: renamed from: a */
        public final int f4754a;

        b(int i10) {
            this.f4754a = i10;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static a m6406a() {
        return new C1130e.b();
    }

    /* JADX INFO: renamed from: b */
    public abstract AbstractC1126a mo6363b();

    /* JADX INFO: renamed from: c */
    public abstract b mo6364c();
}
