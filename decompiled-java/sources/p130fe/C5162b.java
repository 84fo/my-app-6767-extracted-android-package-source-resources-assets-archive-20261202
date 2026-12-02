package p130fe;

import android.content.Context;
import be.C1206a;
import de.InterfaceC3769u0;
import java.io.File;
import p047ce.C1578v0;
import p047ce.C1582x0;
import p475ud.C11685a;

/* JADX INFO: renamed from: fe.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5162b {

    /* JADX INFO: renamed from: a */
    public static C5161a f20494a;

    /* JADX INFO: renamed from: a */
    public static C5161a m24102a(Context context) {
        try {
            File fileZzb = C1582x0.m8334a(context).zzb();
            if (fileZzb == null) {
                throw new C11685a("Failed to retrieve local testing directory path");
            }
            if (fileZzb.exists()) {
                return m24103b(context, fileZzb);
            }
            throw new C11685a(String.format("Local testing directory not found: %s", fileZzb));
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C5161a m24103b(Context context, File file) {
        try {
            C5161a c5161a = f20494a;
            if (c5161a == null) {
                f20494a = m24104c(context, file);
            } else if (!c5161a.m24089g().getAbsolutePath().equals(file.getAbsolutePath())) {
                throw new RuntimeException(String.format("Different module directories used to initialize FakeSplitInstallManager: '%s' and '%s'", f20494a.m24089g().getAbsolutePath(), file.getAbsolutePath()));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f20494a;
    }

    /* JADX INFO: renamed from: c */
    public static C5161a m24104c(Context context, final File file) {
        C1206a.m6613a(context);
        return new C5161a(context, file, new C1578v0(context, context.getPackageName()), new InterfaceC3769u0() { // from class: fe.s
            @Override // de.InterfaceC3769u0
            public final Object zza() {
                return C5164d.m24109a(file);
            }
        });
    }
}
