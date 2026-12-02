package mo;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mo.t */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lmo/t;", "Lmo/d;", "Landroid/content/Context;", "context", "Lmo/m;", "phoneCallMonitor", "<init>", "(Landroid/content/Context;Lmo/m;)V", "Lmo/c;", "a", "()Lmo/c;", BuildConfig.FLAVOR, "b", "()J", "Landroid/content/Context;", "Lmo/m;", "device_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8150t implements InterfaceC8133d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8143m phoneCallMonitor;

    public C8150t(@NotNull Context context, @NotNull InterfaceC8143m phoneCallMonitor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneCallMonitor, "phoneCallMonitor");
        this.context = context;
        this.phoneCallMonitor = phoneCallMonitor;
    }

    @Override // mo.InterfaceC8133d
    @NotNull
    /* JADX INFO: renamed from: a */
    public DeviceMetrics mo33062a() {
        Object objM52691b;
        Object objM52691b2;
        Object objM52691b3;
        Object objM52691b4;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(Long.valueOf(SystemClock.elapsedRealtime()));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52696g(objM52691b)) {
            objM52691b = null;
        }
        Long l10 = (Long) objM52691b;
        try {
            objM52691b2 = C13946n.m52691b(Long.valueOf(m33109b()));
        } catch (Throwable th3) {
            C13946n.Companion companion3 = C13946n.INSTANCE;
            objM52691b2 = C13946n.m52691b(C13947o.m52700a(th3));
        }
        if (C13946n.m52696g(objM52691b2)) {
            objM52691b2 = null;
        }
        Long l11 = (Long) objM52691b2;
        try {
            objM52691b3 = C13946n.m52691b(Long.valueOf(new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes()));
        } catch (Throwable th4) {
            C13946n.Companion companion4 = C13946n.INSTANCE;
            objM52691b3 = C13946n.m52691b(C13947o.m52700a(th4));
        }
        Long l12 = (Long) (C13946n.m52696g(objM52691b3) ? null : objM52691b3);
        try {
            objM52691b4 = C13946n.m52691b(this.phoneCallMonitor.mo33054n());
        } catch (Throwable th5) {
            C13946n.Companion companion5 = C13946n.INSTANCE;
            objM52691b4 = C13946n.m52691b(C13947o.m52700a(th5));
        }
        EnumC8144n enumC8144n = EnumC8144n.UNAVAILABLE;
        if (C13946n.m52696g(objM52691b4)) {
            objM52691b4 = enumC8144n;
        }
        return new DeviceMetrics(l10, l11, l12, (EnumC8144n) objM52691b4);
    }

    /* JADX INFO: renamed from: b */
    public final long m33109b() {
        Object systemService = this.context.getSystemService("activity");
        Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }
}
