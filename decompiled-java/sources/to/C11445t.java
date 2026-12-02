package to;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: to.t */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m29992d2 = {"Lto/t;", "Lto/d;", "<init>", "()V", BuildConfig.FLAVOR, "b", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "key", BuildConfig.FLAVOR, "c", "Z", "getDefaultValue", "()Z", "defaultValue", "feature-flag_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11445t implements InterfaceC11429d {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11445t f42060a = new C11445t();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final String key = "file_upload_multipart_transition_mobile_sdk";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final boolean defaultValue = false;

    @Override // to.InterfaceC11429d
    public boolean getDefaultValue() {
        return defaultValue;
    }

    @Override // to.InterfaceC11429d
    @NotNull
    public String getKey() {
        return key;
    }
}
