package nr;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nr.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lnr/f;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Lnr/a;", "config", "Lnr/d;", "a", "(Landroid/content/Context;Lnr/a;)Lnr/d;", "Ljava/lang/Class;", "b", "()Ljava/lang/Class;", "sna_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9023f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9023f f34445a = new C9023f();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final InterfaceC9021d m36917a(@NotNull Context context, @NotNull SilentNetworkAuthConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            Class<?> clsM36918b = m36918b();
            if (clsM36918b == null) {
                return null;
            }
            Object objNewInstance = clsM36918b.newInstance();
            Intrinsics.m30302d(objNewInstance, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.sna.SnaClient.Factory");
            return ((InterfaceC9021d.a) objNewInstance).m36910a(context, config);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Class<?> m36918b() {
        try {
            return Class.forName("com.withpersona.sdk2.inquiry.sna.impl.VonageSnaClientFactory");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
