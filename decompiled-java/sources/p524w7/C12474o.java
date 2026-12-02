package p524w7;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: w7.o */
/* JADX INFO: loaded from: classes.dex */
public final class C12474o {

    /* JADX INFO: renamed from: a */
    public final String f45773a;

    /* JADX INFO: renamed from: b */
    public final boolean f45774b;

    /* JADX INFO: renamed from: w7.o$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f45775a;

        /* JADX INFO: renamed from: b */
        public boolean f45776b = false;

        public /* synthetic */ a(C12509z1 c12509z1) {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C12474o m48041a() {
            String str = this.f45775a;
            if (str == null) {
                throw new IllegalArgumentException("Product type must be set");
            }
            if (!this.f45776b || str.equals("subs")) {
                return new C12474o(this, null);
            }
            throw new IllegalArgumentException("includeSuspendedSubscriptions is only supported for subscription purchases");
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m48042b(@NonNull String str) {
            this.f45775a = str;
            return this;
        }
    }

    public /* synthetic */ C12474o(a aVar, C12509z1 c12509z1) {
        this.f45773a = aVar.f45775a;
        this.f45774b = aVar.f45776b;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static a m48036b() {
        return new a(null);
    }

    /* JADX INFO: renamed from: a */
    public boolean m48037a() {
        return this.f45774b;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final String m48038c() {
        return this.f45773a;
    }
}
