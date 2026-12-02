package p044c8;

import android.util.Base64;
import com.github.luben.zstd.BuildConfig;
import p615z7.EnumC13747e;

/* JADX INFO: renamed from: c8.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1509o {

    /* JADX INFO: renamed from: c8.o$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC1509o mo8189a();

        /* JADX INFO: renamed from: b */
        public abstract a mo8190b(String str);

        /* JADX INFO: renamed from: c */
        public abstract a mo8191c(byte[] bArr);

        /* JADX INFO: renamed from: d */
        public abstract a mo8192d(EnumC13747e enumC13747e);
    }

    /* JADX INFO: renamed from: a */
    public static a m8219a() {
        return new C1498d.b().mo8192d(EnumC13747e.DEFAULT);
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo8186b();

    /* JADX INFO: renamed from: c */
    public abstract byte[] mo8187c();

    /* JADX INFO: renamed from: d */
    public abstract EnumC13747e mo8188d();

    /* JADX INFO: renamed from: e */
    public boolean m8220e() {
        return mo8187c() != null;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC1509o m8221f(EnumC13747e enumC13747e) {
        return m8219a().mo8190b(mo8186b()).mo8192d(enumC13747e).mo8191c(mo8187c()).mo8189a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", mo8186b(), mo8188d(), mo8187c() == null ? BuildConfig.FLAVOR : Base64.encodeToString(mo8187c(), 2));
    }
}
