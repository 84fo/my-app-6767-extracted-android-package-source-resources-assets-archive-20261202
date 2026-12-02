package mv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: mv.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0012J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013À\u0006\u0003"}, m29992d2 = {"Lmv/e;", BuildConfig.FLAVOR, "Lmv/f0;", "h", "()Lmv/f0;", "Lmv/h0;", "j", "()Lmv/h0;", "Lmv/f;", "responseCallback", BuildConfig.FLAVOR, "b0", "(Lmv/f;)V", "cancel", "()V", BuildConfig.FLAVOR, "m", "()Z", "a", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC8394e extends Cloneable {

    /* JADX INFO: renamed from: mv.e$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, m29992d2 = {"Lmv/e$a;", BuildConfig.FLAVOR, "Lmv/f0;", "request", "Lmv/e;", "a", "(Lmv/f0;)Lmv/e;", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a {
        @NotNull
        /* JADX INFO: renamed from: a */
        InterfaceC8394e mo34289a(@NotNull C8397f0 request);
    }

    /* JADX INFO: renamed from: b0 */
    void mo34363b0(@NotNull InterfaceC8396f responseCallback);

    void cancel();

    @NotNull
    /* JADX INFO: renamed from: h */
    C8397f0 mo34364h();

    @NotNull
    /* JADX INFO: renamed from: j */
    C8401h0 mo34365j();

    /* JADX INFO: renamed from: m */
    boolean mo34366m();
}
