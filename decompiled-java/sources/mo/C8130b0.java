package mo;

import android.content.Context;
import android.media.AudioManager;
import android.telephony.TelephonyManager;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mo.b0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lmo/b0;", "Lmo/m;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "a", "()Ljava/lang/Boolean;", "b", "Landroid/content/Context;", "Lmo/n;", "n", "()Lmo/n;", "status", "device_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8130b0 implements InterfaceC8143m {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public C8130b0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m33052a() {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Object systemService = this.context.getSystemService("audio");
            Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            boolean z10 = true;
            if (audioManager.getMode() != 1 && audioManager.getMode() != 2) {
                z10 = false;
            }
            objM52691b = C13946n.m52691b(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52696g(objM52691b)) {
            objM52691b = null;
        }
        return (Boolean) objM52691b;
    }

    /* JADX INFO: renamed from: b */
    public final Boolean m33053b() {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Object systemService = this.context.getSystemService("phone");
            Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            objM52691b = C13946n.m52691b(Boolean.valueOf(((TelephonyManager) systemService).getCallState() != 0));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52696g(objM52691b)) {
            objM52691b = null;
        }
        return (Boolean) objM52691b;
    }

    @Override // mo.InterfaceC8143m
    @NotNull
    /* JADX INFO: renamed from: n */
    public EnumC8144n mo33054n() {
        Boolean boolM33052a = m33052a();
        Boolean boolM33053b = m33053b();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.m30301c(boolM33052a, bool) || Intrinsics.m30301c(boolM33053b, bool)) {
            return EnumC8144n.ON_CALL;
        }
        return (boolM33052a == null && boolM33053b == null) ? EnumC8144n.UNAVAILABLE : EnumC8144n.NONE_DETECTED;
    }
}
