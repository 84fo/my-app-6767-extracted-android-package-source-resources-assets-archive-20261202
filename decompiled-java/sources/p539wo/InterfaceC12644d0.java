package p539wo;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p251ko.InterfaceC7187c;
import p313nn.ViewEnvironment;
import p509vo.InterfaceC12267y3;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: wo.d0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0003J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000fÀ\u0006\u0003"}, m29992d2 = {"Lwo/d0;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "a", "()V", "Lnn/z;", "viewEnvironment", "Lvo/y3$a;", "rendering", "b", "(Lnn/z;Lvo/y3$a;)V", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "root", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC12644d0 {

    /* JADX INFO: renamed from: wo.d0$a */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lwo/d0$a;", "Lko/c;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "Lwo/d0;", "a", "(Landroid/content/Context;Landroid/view/ViewGroup;)Lwo/d0;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface a extends InterfaceC7187c {
        @NotNull
        /* JADX INFO: renamed from: a */
        InterfaceC12644d0 mo21566a(@NotNull Context context, @Nullable ViewGroup container);
    }

    /* JADX INFO: renamed from: a */
    void mo48315a();

    /* JADX INFO: renamed from: b */
    void mo48316b(@NotNull ViewEnvironment viewEnvironment, @NotNull InterfaceC12267y3.a rendering);

    @NotNull
    View getRoot();
}
