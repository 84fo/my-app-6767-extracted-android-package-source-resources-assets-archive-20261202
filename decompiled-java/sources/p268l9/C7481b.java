package p268l9;

import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: l9.b */
/* JADX INFO: loaded from: classes.dex */
public class C7481b extends Exception {

    /* JADX INFO: renamed from: a */
    @NonNull
    @Deprecated
    public final Status f28684a;

    public C7481b(@NonNull Status status) {
        int iM9746C3 = status.m9746C3();
        String strM9747D3 = status.m9747D3() != null ? status.m9747D3() : BuildConfig.FLAVOR;
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM9746C3).length() + 2 + String.valueOf(strM9747D3).length());
        sb2.append(iM9746C3);
        sb2.append(": ");
        sb2.append(strM9747D3);
        super(sb2.toString());
        this.f28684a = status;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public Status m31187a() {
        return this.f28684a;
    }

    /* JADX INFO: renamed from: b */
    public int m31188b() {
        return this.f28684a.m9746C3();
    }
}
