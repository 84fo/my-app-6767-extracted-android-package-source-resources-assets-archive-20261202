package p149g5;

import android.database.SQLException;
import com.github.luben.zstd.BuildConfig;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g5.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lg5/b;", BuildConfig.FLAVOR, "sql", BuildConfig.FLAVOR, "a", "(Lg5/b;Ljava/lang/String;)V", BuildConfig.FLAVOR, "errorCode", "errorMsg", BuildConfig.FLAVOR, "b", "(ILjava/lang/String;)Ljava/lang/Void;", "sqlite"}, m29993k = 2, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C5638a {
    /* JADX INFO: renamed from: a */
    public static final void m25523a(@NotNull InterfaceC5639b interfaceC5639b, @NotNull String sql) {
        Intrinsics.checkNotNullParameter(interfaceC5639b, "<this>");
        Intrinsics.checkNotNullParameter(sql, "sql");
        InterfaceC5641d interfaceC5641dMo225w3 = interfaceC5639b.mo225w3(sql);
        try {
            interfaceC5641dMo225w3.mo233n3();
            C9042a.m36932a(interfaceC5641dMo225w3, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(interfaceC5641dMo225w3, th2);
                throw th3;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Void m25524b(int i10, @Nullable String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error code: " + i10);
        if (str != null) {
            sb2.append(", message: " + str);
        }
        throw new SQLException(sb2.toString());
    }
}
