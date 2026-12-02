package p376q4;

import android.os.Build;
import android.os.ext.SdkExtensions;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: q4.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0005\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m29992d2 = {"Lq4/a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "a", "()I", "b", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C10226a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C10226a f38551a = new C10226a();

    /* JADX INFO: renamed from: q4.a$a */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Lq4/a$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "a", "()I", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f38552a = new a();

        /* JADX INFO: renamed from: a */
        public final int m40977a() {
            return SdkExtensions.getExtensionVersion(31);
        }
    }

    /* JADX INFO: renamed from: q4.a$b */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"Lq4/a$b;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "a", "()I", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final b f38553a = new b();

        /* JADX INFO: renamed from: a */
        public final int m40978a() {
            return SdkExtensions.getExtensionVersion(1000000);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m40975a() {
        if (Build.VERSION.SDK_INT >= 33) {
            return b.f38553a.m40978a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m40976b() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 31 || i10 == 32) {
            return a.f38552a.m40977a();
        }
        return 0;
    }
}
