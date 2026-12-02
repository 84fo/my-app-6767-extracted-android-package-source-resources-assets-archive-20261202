package mv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p350ov.C9809a;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mv.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J#\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lmv/b;", BuildConfig.FLAVOR, "Lmv/j0;", "route", "Lmv/h0;", Payload.RESPONSE, "Lmv/f0;", "a", "(Lmv/j0;Lmv/h0;)Lmv/f0;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC8388b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f31746a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final InterfaceC8388b f31744b = new Companion.C14167a();

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final InterfaceC8388b f31745c = new C9809a(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: mv.b$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001R\u0017\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\u0001¨\u0006\t"}, m29992d2 = {"Lmv/b$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lmv/b;", "NONE", "Lmv/b;", "JAVA_NET_AUTHENTICATOR", "a", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f31746a = new Companion();

        /* JADX INFO: renamed from: mv.b$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lmv/b$a$a;", "Lmv/b;", "<init>", "()V", "Lmv/j0;", "route", "Lmv/h0;", Payload.RESPONSE, "Lmv/f0;", "a", "(Lmv/j0;Lmv/h0;)Lmv/f0;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14167a implements InterfaceC8388b {
            @Override // mv.InterfaceC8388b
            @Nullable
            /* JADX INFO: renamed from: a */
            public C8397f0 mo34179a(@Nullable C8405j0 route, @NotNull C8401h0 response) {
                Intrinsics.checkNotNullParameter(response, "response");
                return null;
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    C8397f0 mo34179a(@Nullable C8405j0 route, @NotNull C8401h0 response);
}
