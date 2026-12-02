package mo;

import android.content.Context;
import android.content.SharedPreferences;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mo.p */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R#\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR.\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\n\u0010\u0013\"\u0004\b\u0006\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Lmo/p;", "Lmo/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "a", "Landroid/content/Context;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "b", "Lzt/h;", "d", "()Landroid/content/SharedPreferences;", "prefs", BuildConfig.FLAVOR, "value", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "deviceId", "device_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8146p implements InterfaceC8127a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public String deviceId;

    public C8146p(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.prefs = C13941i.m52686a(new Function0() { // from class: mo.o
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8146p.m33101e(this.f30428a);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static final SharedPreferences m33101e(C8146p c8146p) {
        return c8146p.context.getSharedPreferences("com.withpersona.sdk2.prefs", 0);
    }

    @Override // mo.InterfaceC8127a
    /* JADX INFO: renamed from: a */
    public void mo33043a(@Nullable String str) {
        if ((!Intrinsics.m30301c(str, this.deviceId) ? str : null) != null) {
            this.deviceId = str;
            m33102d().edit().putString("DEVICE_ID", this.deviceId).apply();
        }
    }

    @Override // mo.InterfaceC8127a
    @Nullable
    /* JADX INFO: renamed from: b */
    public String mo33044b() {
        String str = this.deviceId;
        return str == null ? m33102d().getString("DEVICE_ID", null) : str;
    }

    /* JADX INFO: renamed from: d */
    public final SharedPreferences m33102d() {
        return (SharedPreferences) this.prefs.getValue();
    }
}
