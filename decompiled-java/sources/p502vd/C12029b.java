package p502vd;

import com.google.android.gms.common.api.Status;
import java.util.Locale;
import p268l9.C7481b;
import p529wd.C12570b;

/* JADX INFO: renamed from: vd.b */
/* JADX INFO: loaded from: classes2.dex */
public class C12029b extends C7481b {

    /* JADX INFO: renamed from: b */
    public final Throwable f44040b;

    public C12029b(int i10, Throwable th2) {
        super(new Status(i10, String.format(Locale.ROOT, "Standard Integrity API error (%d): %s.", Integer.valueOf(i10), C12570b.m48121a(i10))));
        if (i10 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f44040b = th2;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f44040b;
    }
}
