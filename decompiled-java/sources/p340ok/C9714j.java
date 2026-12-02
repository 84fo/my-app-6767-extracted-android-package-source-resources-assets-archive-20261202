package p340ok;

import android.os.Environment;
import android.os.StatFs;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: ok.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002¨\u0006\u0004"}, m29992d2 = {"Landroid/os/StatFs;", "b", "()Landroid/os/StatFs;", "a", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9714j {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final StatFs m38930a() {
        return new StatFs(Environment.getExternalStorageDirectory().getPath());
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final StatFs m38931b() {
        return new StatFs(Environment.getDataDirectory().getPath());
    }
}
