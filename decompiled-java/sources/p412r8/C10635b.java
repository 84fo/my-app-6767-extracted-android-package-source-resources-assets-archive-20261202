package p412r8;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: r8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C10635b extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map f39632a;

    public C10635b(C10634a c10634a, Map map) {
        this.f39632a = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map map = this.f39632a;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        C10637d.m42018a(builderBuildUpon.build().toString());
    }
}
