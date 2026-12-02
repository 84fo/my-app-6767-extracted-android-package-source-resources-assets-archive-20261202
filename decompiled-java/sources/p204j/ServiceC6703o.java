package p204j;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.mlkit.vision.barcode.common.Barcode;

/* JADX INFO: renamed from: j.o */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceC6703o extends Service {

    /* JADX INFO: renamed from: j.o$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m28478a() {
            return Barcode.FORMAT_UPC_A;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static ServiceInfo m28477a(@NonNull Context context) {
        return context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) ServiceC6703o.class), a.m28478a() | Barcode.FORMAT_ITF);
    }

    @Override // android.app.Service
    @NonNull
    public IBinder onBind(@NonNull Intent intent) {
        throw new UnsupportedOperationException();
    }
}
