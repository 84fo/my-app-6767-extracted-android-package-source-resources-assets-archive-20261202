package p524w7;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: w7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C12440e {

    /* JADX INFO: renamed from: a */
    public String f45722a;

    /* JADX INFO: renamed from: w7.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f45723a;

        public /* synthetic */ a(C12464k1 c12464k1) {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C12440e m47986a() {
            String str = this.f45723a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            C12440e c12440e = new C12440e(null);
            c12440e.f45722a = str;
            return c12440e;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m47987b(@NonNull String str) {
            this.f45723a = str;
            return this;
        }
    }

    public /* synthetic */ C12440e(C12464k1 c12464k1) {
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static a m47983b() {
        return new a(null);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public String m47985a() {
        return this.f45722a;
    }
}
