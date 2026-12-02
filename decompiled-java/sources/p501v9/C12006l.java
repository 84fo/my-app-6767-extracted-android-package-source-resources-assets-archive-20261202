package p501v9;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: renamed from: v9.l */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C12006l {
    /* JADX INFO: renamed from: a */
    public static void m46553a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
