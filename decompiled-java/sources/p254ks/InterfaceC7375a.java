package p254ks;

import android.content.Context;
import android.media.Image;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p228js.InterfaceC6916a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ks.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u008d\u0001\u0010\u0013\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0007H&¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00022\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u0011H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH&¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\nH&¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH&¢\u0006\u0004\b#\u0010\"R\u001e\u0010)\u001a\u0004\u0018\u00010$8&@&X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010/\u001a\u0004\u0018\u00010*8&@&X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\"¨\u00061À\u0006\u0003"}, m29992d2 = {"Lks/a;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "userName", "credential", "serverUrl", "jwt", BuildConfig.FLAVOR, "width", "height", BuildConfig.FLAVOR, "isAudioRequired", "Lkotlin/Function0;", BuildConfig.FLAVOR, "completion", "onConnectionError", "onIceComplete", "Lkotlin/Function1;", "onStopRequestReceived", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Landroid/media/Image;", "image", "rotation", "c", "(Landroid/media/Image;I)V", "stepName", "webRtcObjectIdReceived", "g", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "a", "()V", "e", "d", "()Z", "h", "Ljs/a;", "getService", "()Ljs/a;", "b", "(Ljs/a;)V", "service", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "i", "(Landroid/content/Context;)V", "context", "isConnected", "webrtc_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC7375a {
    /* JADX INFO: renamed from: a */
    void m30839a();

    /* JADX INFO: renamed from: b */
    void m30840b(@Nullable InterfaceC6916a interfaceC6916a);

    /* JADX INFO: renamed from: c */
    void m30841c(@Nullable Image image, int rotation);

    /* JADX INFO: renamed from: d */
    boolean m30842d();

    /* JADX INFO: renamed from: e */
    void m30843e();

    /* JADX INFO: renamed from: f */
    void m30844f(@Nullable String userName, @Nullable String credential, @Nullable String serverUrl, @Nullable String jwt, int width, int height, boolean isAudioRequired, @NotNull Function0<Unit> completion, @NotNull Function0<Unit> onConnectionError, @NotNull Function0<Unit> onIceComplete, @NotNull Function1<? super String, Unit> onStopRequestReceived);

    /* JADX INFO: renamed from: g */
    void m30845g(@NotNull String stepName, @NotNull Function1<? super String, Unit> webRtcObjectIdReceived);

    /* JADX INFO: renamed from: h */
    boolean m30846h();

    /* JADX INFO: renamed from: i */
    void m30847i(@Nullable Context context);

    boolean isConnected();
}
