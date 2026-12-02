package p524w7;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: w7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12428b {

    /* JADX INFO: renamed from: a */
    public String f45708a;

    /* JADX INFO: renamed from: w7.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f45709a;

        public /* synthetic */ a(C12483r c12483r) {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C12428b m47981a() {
            String str = this.f45709a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C12428b c12428b = new C12428b(null);
            c12428b.f45708a = str;
            return c12428b;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m47982b(@NonNull String str) {
            this.f45709a = str;
            return this;
        }
    }

    public /* synthetic */ C12428b(C12483r c12483r) {
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static a m47978b() {
        return new a(null);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public String m47980a() {
        return this.f45708a;
    }
}
