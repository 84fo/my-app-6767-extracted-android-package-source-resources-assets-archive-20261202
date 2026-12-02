package nr;

import com.github.luben.zstd.BuildConfig;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: nr.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u000b\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m29992d2 = {"Lnr/e;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "key", "message", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "e", "f", "g", "sna_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public enum EnumC9022e {
    IntegrationError("integration_error", "Silent Network Authentication implementation is not available. Please ensure sna-impl module is included."),
    InvalidCheckUrlError("invalid_check_url", "Silent Network Authentication check_url is missing or invalid."),
    ParsingError("parsing_error", null, 2, null),
    UnknownError("unknown_error", null, 2, null),
    TimeoutError("timeout_error", null, 2, null);


    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ InterfaceC6361a f34442i = C6362b.m27375a(m36914a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String message;

    EnumC9022e(String str, String str2) {
        this.key = str;
        this.message = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* synthetic */ EnumC9022e(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? BuildConfig.FLAVOR : str2);
    }
}
