package p502vd;

import com.google.android.gms.common.api.Status;
import java.util.Locale;
import p268l9.C7481b;
import p529wd.C12569a;

/* JADX INFO: renamed from: vd.a */
/* JADX INFO: loaded from: classes2.dex */
public class C12026a extends C7481b {

    /* JADX INFO: renamed from: b */
    public final Throwable f44035b;

    public C12026a(int i10, Throwable th2) {
        super(new Status(i10, String.format(Locale.ROOT, "Integrity API error (%d): %s.", Integer.valueOf(i10), C12569a.m48120a(i10))));
        if (i10 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f44035b = th2;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f44035b;
    }
}
