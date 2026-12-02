package com.google.android.gms.internal.measurement;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1902e1 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC1902e1 f8424a;

    static {
        C2232w0 c2232w0 = new C2232w0();
        c2232w0.m11333e(BuildConfig.FLAVOR);
        c2232w0.mo10088a(false);
        c2232w0.mo10090c(1);
        c2232w0.mo10091d(1);
        c2232w0.mo10089b();
        C2232w0 c2232w1 = new C2232w0();
        c2232w1.m11333e(BuildConfig.FLAVOR);
        c2232w1.mo10088a(false);
        c2232w1.mo10090c(4);
        c2232w1.mo10091d(1);
        f8424a = c2232w1.mo10089b();
        C2232w0 c2232w2 = new C2232w0();
        c2232w2.m11333e(BuildConfig.FLAVOR);
        c2232w2.mo10088a(false);
        c2232w2.mo10090c(2);
        c2232w2.mo10091d(1);
        c2232w2.mo10089b();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo10315a();

    /* JADX INFO: renamed from: b */
    public abstract boolean mo10316b();

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC2196u0 mo10317c();

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC2214v0 mo10318d();

    /* JADX INFO: renamed from: e */
    public abstract int mo10319e();

    /* JADX INFO: renamed from: f */
    public abstract int mo10320f();
}
