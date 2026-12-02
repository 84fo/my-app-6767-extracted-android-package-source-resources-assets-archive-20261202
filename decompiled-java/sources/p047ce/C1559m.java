package p047ce;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.mlkit.vision.barcode.common.Barcode;
import de.InterfaceC3779y0;
import java.io.File;

/* JADX INFO: renamed from: ce.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C1559m implements InterfaceC3779y0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3779y0 f6472a;

    public C1559m(InterfaceC3779y0 interfaceC3779y0) {
        this.f6472a = interfaceC3779y0;
    }

    @Override // de.InterfaceC3779y0
    public final /* bridge */ /* synthetic */ Object zza() {
        String string;
        Context contextM8314a = ((C1555k) this.f6472a).m8314a();
        try {
            Bundle bundle = contextM8314a.getPackageManager().getApplicationInfo(contextM8314a.getPackageName(), Barcode.FORMAT_ITF).metaData;
            if (bundle != null && (string = bundle.getString("local_testing_dir")) != null) {
                return new File(contextM8314a.getExternalFilesDir(null), string);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }
}
