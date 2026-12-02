package p256ku;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p230ju.C6920a;
import p489uu.AbstractC11917d;
import p638kotlin.Metadata;
import vu.C12357a;

/* JADX INFO: renamed from: ku.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, m29992d2 = {"Lku/a;", "Lju/a;", "<init>", "()V", "Luu/d;", "b", "()Luu/d;", BuildConfig.FLAVOR, "version", BuildConfig.FLAVOR, "c", "(I)Z", "a", "kotlin-stdlib-jdk8"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public class C7382a extends C6920a {

    /* JADX INFO: renamed from: ku.a$a */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m29992d2 = {"Lku/a$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "b", "Ljava/lang/Integer;", "sdkVersion", "kotlin-stdlib-jdk8"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f28442a = new a();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public static final Integer sdkVersion;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            sdkVersion = num2;
        }
    }

    @Override // p202iu.C6674a
    @NotNull
    /* JADX INFO: renamed from: b */
    public AbstractC11917d mo28202b() {
        return m30868c(34) ? new C12357a() : super.mo28202b();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m30868c(int version) {
        Integer num = a.sdkVersion;
        return num == null || num.intValue() >= version;
    }
}
