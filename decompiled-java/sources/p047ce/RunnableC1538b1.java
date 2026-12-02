package p047ce;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ce.b1 */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC1538b1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1541d f6429a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1549h f6430b;

    public RunnableC1538b1(C1549h c1549h, C1541d c1541d) {
        this.f6430b = c1549h;
        this.f6429a = c1541d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1535a1 c1535a1 = this.f6430b.f6448b;
        List<String> listM8284b = this.f6429a.m8284b();
        List listM8310i = C1549h.m8310i(this.f6429a.m8283a());
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", 0);
        bundle.putInt("status", 5);
        bundle.putInt("error_code", 0);
        if (!listM8284b.isEmpty()) {
            bundle.putStringArrayList("module_names", new ArrayList<>(listM8284b));
        }
        if (!listM8310i.isEmpty()) {
            bundle.putStringArrayList("languages", new ArrayList<>(listM8310i));
        }
        bundle.putLong("total_bytes_to_download", 0L);
        bundle.putLong("bytes_downloaded", 0L);
        c1535a1.m8269j(AbstractC1543e.m8290n(bundle));
    }
}
