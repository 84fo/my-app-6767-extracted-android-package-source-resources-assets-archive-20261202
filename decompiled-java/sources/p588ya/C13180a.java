package p588ya;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: ya.a */
/* JADX INFO: loaded from: classes.dex */
public class C13180a implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f48342a;

    /* JADX INFO: renamed from: b */
    public final String f48343b;

    public C13180a(IBinder iBinder, String str) {
        this.f48342a = iBinder;
        this.f48343b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f48342a;
    }
}
