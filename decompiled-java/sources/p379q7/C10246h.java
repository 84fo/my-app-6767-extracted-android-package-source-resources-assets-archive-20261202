package p379q7;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import p151g7.C5732i;
import p151g7.C5747p0;
import p151g7.C5748q;
import p454t7.C11196e;

/* JADX INFO: renamed from: q7.h */
/* JADX INFO: loaded from: classes3.dex */
public class C10246h {

    /* JADX INFO: renamed from: a */
    public final C10245g f38765a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final InterfaceC10244f f38766b;

    /* JADX INFO: renamed from: q7.h$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38767a;

        static {
            int[] iArr = new int[EnumC10241c.values().length];
            f38767a = iArr;
            try {
                iArr[EnumC10241c.ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38767a[EnumC10241c.GZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C10246h(C10245g c10245g, @NonNull InterfaceC10244f interfaceC10244f) {
        this.f38765a = c10245g;
        this.f38766b = interfaceC10244f;
    }

    /* JADX INFO: renamed from: a */
    public final C5732i m41068a(Context context, @NonNull String str, String str2) {
        C10245g c10245g;
        Pair<EnumC10241c, InputStream> pairM41063a;
        C5747p0<C5732i> c5747p0M25895B;
        if (str2 == null || (c10245g = this.f38765a) == null || (pairM41063a = c10245g.m41063a(str)) == null) {
            return null;
        }
        EnumC10241c enumC10241c = (EnumC10241c) pairM41063a.first;
        InputStream inputStream = (InputStream) pairM41063a.second;
        int i10 = a.f38767a[enumC10241c.ordinal()];
        if (i10 == 1) {
            c5747p0M25895B = C5748q.m25895B(context, new ZipInputStream(inputStream), str2);
        } else if (i10 != 2) {
            c5747p0M25895B = C5748q.m25919p(inputStream, str2);
        } else {
            try {
                c5747p0M25895B = C5748q.m25919p(new GZIPInputStream(inputStream), str2);
            } catch (IOException e10) {
                c5747p0M25895B = new C5747p0<>(e10);
            }
        }
        if (c5747p0M25895B.m25893b() != null) {
            return c5747p0M25895B.m25893b();
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final C5747p0<C5732i> m41069b(Context context, @NonNull String str, String str2) {
        C5747p0<C5732i> c5747p0;
        C11196e.m44054a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                InterfaceC10242d interfaceC10242dMo41058a = this.f38766b.mo41058a(str);
                if (interfaceC10242dMo41058a.isSuccessful()) {
                    c5747p0 = m41072e(context, str, interfaceC10242dMo41058a.mo41055J0(), interfaceC10242dMo41058a.mo41054B0(), str2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Completed fetch from network. Success: ");
                    sb2.append(c5747p0.m25893b() != null);
                    C11196e.m44054a(sb2.toString());
                } else {
                    c5747p0 = new C5747p0<>(new IllegalArgumentException(interfaceC10242dMo41058a.mo41057x2()));
                }
                try {
                    interfaceC10242dMo41058a.close();
                    return c5747p0;
                } catch (IOException e10) {
                    C11196e.m44057d("LottieFetchResult close failed ", e10);
                    return c5747p0;
                }
            } catch (Exception e11) {
                C5747p0<C5732i> c5747p1 = new C5747p0<>(e11);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e12) {
                        C11196e.m44057d("LottieFetchResult close failed ", e12);
                    }
                }
                return c5747p1;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            try {
                closeable.close();
                throw th2;
            } catch (IOException e13) {
                C11196e.m44057d("LottieFetchResult close failed ", e13);
                throw th2;
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C5747p0<C5732i> m41070c(Context context, @NonNull String str, String str2) {
        C5732i c5732iM41068a = m41068a(context, str, str2);
        if (c5732iM41068a != null) {
            return new C5747p0<>(c5732iM41068a);
        }
        C11196e.m44054a("Animation for " + str + " not found in cache. Fetching from network.");
        return m41069b(context, str, str2);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final C5747p0<C5732i> m41071d(@NonNull String str, @NonNull InputStream inputStream, String str2) {
        C10245g c10245g;
        return (str2 == null || (c10245g = this.f38765a) == null) ? C5748q.m25919p(new GZIPInputStream(inputStream), null) : C5748q.m25919p(new GZIPInputStream(new FileInputStream(c10245g.m41067g(str, inputStream, EnumC10241c.GZIP))), str);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public final C5747p0<C5732i> m41072e(Context context, @NonNull String str, @NonNull InputStream inputStream, String str2, String str3) {
        C5747p0<C5732i> c5747p0M41074g;
        EnumC10241c enumC10241c;
        C10245g c10245g;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            C11196e.m44054a("Handling zip response.");
            EnumC10241c enumC10241c2 = EnumC10241c.ZIP;
            c5747p0M41074g = m41074g(context, str, inputStream, str3);
            enumC10241c = enumC10241c2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            C11196e.m44054a("Handling gzip response.");
            enumC10241c = EnumC10241c.GZIP;
            c5747p0M41074g = m41071d(str, inputStream, str3);
        } else {
            C11196e.m44054a("Received json response.");
            enumC10241c = EnumC10241c.JSON;
            c5747p0M41074g = m41073f(str, inputStream, str3);
        }
        if (str3 != null && c5747p0M41074g.m25893b() != null && (c10245g = this.f38765a) != null) {
            c10245g.m41066f(str, enumC10241c);
        }
        return c5747p0M41074g;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public final C5747p0<C5732i> m41073f(@NonNull String str, @NonNull InputStream inputStream, String str2) {
        C10245g c10245g;
        return (str2 == null || (c10245g = this.f38765a) == null) ? C5748q.m25919p(inputStream, null) : C5748q.m25919p(new FileInputStream(c10245g.m41067g(str, inputStream, EnumC10241c.JSON).getAbsolutePath()), str);
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public final C5747p0<C5732i> m41074g(Context context, @NonNull String str, @NonNull InputStream inputStream, String str2) {
        C10245g c10245g;
        return (str2 == null || (c10245g = this.f38765a) == null) ? C5748q.m25895B(context, new ZipInputStream(inputStream), null) : C5748q.m25895B(context, new ZipInputStream(new FileInputStream(c10245g.m41067g(str, inputStream, EnumC10241c.ZIP))), str);
    }
}
