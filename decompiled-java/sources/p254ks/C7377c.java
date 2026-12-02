package p254ks;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: ks.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u0015\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005\"\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m29992d2 = {"Ljava/lang/Class;", "c", "()Ljava/lang/Class;", "Lks/a;", "b", "()Lks/a;", BuildConfig.FLAVOR, "a", "Lzt/h;", "d", "()Z", "webRtcWrapperExists", "webrtc_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7377c {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final InterfaceC13940h f28441a = C13941i.m52686a(new Function0() { // from class: ks.b
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C7377c.m30852e());
        }
    });

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final InterfaceC7375a m30849b() {
        Class<?> clsM30850c = m30850c();
        Object objNewInstance = clsM30850c != null ? clsM30850c.newInstance() : null;
        if (objNewInstance instanceof InterfaceC7375a) {
            return (InterfaceC7375a) objNewInstance;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final Class<?> m30850c() {
        try {
            return Class.forName("com.withpersona.sdk2.inquiry.webrtc.impl.WebRtcManager");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m30851d() {
        return ((Boolean) f28441a.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m30852e() {
        return m30850c() != null;
    }
}
