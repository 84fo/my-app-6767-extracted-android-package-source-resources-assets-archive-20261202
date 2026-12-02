package p128fb;

import java.io.IOException;

/* JADX INFO: renamed from: fb.y3 */
/* JADX INFO: loaded from: classes.dex */
public final class C5147y3 extends IOException {
    public C5147y3(String str) {
        super(str);
    }

    public C5147y3(String str, Throwable th2) {
        super("Error in decoding CborValue from bytes", th2);
    }
}
