package p527wa;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p329o9.C9177s;
import p525w8.C12512c;
import p525w8.C12513d;
import p525w8.C12514e;

/* JADX INFO: renamed from: wa.d */
/* JADX INFO: loaded from: classes.dex */
public final class C12527d {
    /* JADX INFO: renamed from: a */
    public static C12512c m48094a(@NonNull Status status, String str) {
        C9177s.m37507l(status);
        String strM9747D3 = status.m9747D3();
        if (true != C12553q.m48111a(strM9747D3)) {
            str = strM9747D3;
        }
        int iM9746C3 = status.m9746C3();
        if (iM9746C3 != 17510) {
            return iM9746C3 != 17511 ? new C12512c(str) : new C12514e(str);
        }
        return new C12513d(str);
    }
}
