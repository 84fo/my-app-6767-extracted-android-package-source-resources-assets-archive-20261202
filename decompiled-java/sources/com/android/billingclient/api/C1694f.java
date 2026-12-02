package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.AbstractC2450n0;
import java.util.HashSet;
import java.util.List;
import p524w7.C12506y1;

/* JADX INFO: renamed from: com.android.billingclient.api.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1694f {

    /* JADX INFO: renamed from: a */
    public final AbstractC2450n0 f7456a;

    /* JADX INFO: renamed from: com.android.billingclient.api.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public AbstractC2450n0 f7457a;

        public /* synthetic */ a(C12506y1 c12506y1) {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C1694f m9361a() {
            if (this.f7457a != null) {
                return new C1694f(this, null);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m9362b(@NonNull List<b> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            for (b bVar : list) {
                if (!"play_pass_subs".equals(bVar.m9366d())) {
                    hashSet.add(bVar.m9366d());
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.f7457a = AbstractC2450n0.m11977i(list);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final String f7458a;

        /* JADX INFO: renamed from: b */
        public final String f7459b;

        /* JADX INFO: renamed from: c */
        public final String f7460c;

        /* JADX INFO: renamed from: com.android.billingclient.api.f$b$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public String f7461a;

            /* JADX INFO: renamed from: b */
            public String f7462b;

            /* JADX INFO: renamed from: c */
            public String f7463c;

            public /* synthetic */ a(C12506y1 c12506y1) {
            }

            @NonNull
            /* JADX INFO: renamed from: a */
            public b m9370a() {
                String str = this.f7463c;
                if ("first_party".equals(str)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f7462b == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (str != null) {
                    return new b(this, null);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }

            @NonNull
            /* JADX INFO: renamed from: b */
            public a m9371b(@NonNull String str) {
                this.f7462b = str;
                return this;
            }

            @NonNull
            /* JADX INFO: renamed from: c */
            public a m9372c(@NonNull String str) {
                this.f7463c = str;
                return this;
            }
        }

        public /* synthetic */ b(a aVar, C12506y1 c12506y1) {
            this.f7459b = aVar.f7462b;
            this.f7460c = aVar.f7463c;
            this.f7458a = aVar.f7461a;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public static a m9363b() {
            return new a(null);
        }

        /* JADX INFO: renamed from: a */
        public String m9364a() {
            return this.f7458a;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public final String m9365c() {
            return this.f7459b;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public final String m9366d() {
            return this.f7460c;
        }
    }

    public /* synthetic */ C1694f(a aVar, C12506y1 c12506y1) {
        this.f7456a = aVar.f7457a;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static a m9357a() {
        return new a(null);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC2450n0 m9358b() {
        return this.f7456a;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final String m9359c() {
        return ((b) this.f7456a.get(0)).m9366d();
    }
}
