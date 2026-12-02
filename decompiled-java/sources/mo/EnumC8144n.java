package mo;

import com.github.luben.zstd.BuildConfig;
import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: mo.n */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m29992d2 = {"Lmo/n;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "serializedValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "d", "device_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public enum EnumC8144n {
    ON_CALL("on_call"),
    NONE_DETECTED("none_detected"),
    UNAVAILABLE("unavailable");


    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ InterfaceC6361a f30426f = C6362b.m27375a(m33098a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String serializedValue;

    EnumC8144n(String str) {
        this.serializedValue = str;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSerializedValue() {
        return this.serializedValue;
    }
}
