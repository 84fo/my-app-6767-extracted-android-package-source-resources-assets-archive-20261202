package p524w7;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: w7.i */
/* JADX INFO: loaded from: classes.dex */
public final class C12456i {

    /* JADX INFO: renamed from: a */
    public final boolean f45745a;

    /* JADX INFO: renamed from: b */
    public final boolean f45746b;

    /* JADX INFO: renamed from: w7.i$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f45747a;

        /* JADX INFO: renamed from: b */
        public boolean f45748b;

        public a() {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C12456i m47999a() {
            if (!this.f45747a) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            return new C12456i(true, this.f45748b);
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m48000b() {
            this.f45747a = true;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m48001c() {
            this.f45748b = true;
            return this;
        }
    }

    public C12456i(boolean z10, boolean z11) {
        this.f45745a = z10;
        this.f45746b = z11;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static a m47996c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m47997a() {
        return this.f45745a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m47998b() {
        return this.f45746b;
    }
}
