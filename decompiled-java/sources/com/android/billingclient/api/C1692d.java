package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.internal.play_billing.C2439m0;
import p524w7.C12461j1;

/* JADX INFO: renamed from: com.android.billingclient.api.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1692d {

    /* JADX INFO: renamed from: a */
    public int f7396a;

    /* JADX INFO: renamed from: b */
    public int f7397b;

    /* JADX INFO: renamed from: c */
    public String f7398c;

    /* JADX INFO: renamed from: com.android.billingclient.api.d$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f7399a;

        /* JADX INFO: renamed from: b */
        public int f7400b = 0;

        /* JADX INFO: renamed from: c */
        public String f7401c = BuildConfig.FLAVOR;

        public /* synthetic */ a(C12461j1 c12461j1) {
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C1692d m9331a() {
            C1692d c1692d = new C1692d();
            c1692d.f7396a = this.f7399a;
            c1692d.f7397b = this.f7400b;
            c1692d.f7398c = this.f7401c;
            return c1692d;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public a m9332b(@NonNull String str) {
            this.f7401c = str;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: c */
        public a m9333c(int i10) {
            this.f7400b = i10;
            return this;
        }

        @NonNull
        /* JADX INFO: renamed from: d */
        public a m9334d(int i10) {
            this.f7399a = i10;
            return this;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static a m9324d() {
        return new a(null);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public String m9328a() {
        return this.f7398c;
    }

    /* JADX INFO: renamed from: b */
    public int m9329b() {
        return this.f7397b;
    }

    /* JADX INFO: renamed from: c */
    public int m9330c() {
        return this.f7396a;
    }

    @NonNull
    public String toString() {
        return "Response Code: " + C2439m0.m11941j(this.f7396a) + ", Debug Message: " + this.f7398c;
    }
}
