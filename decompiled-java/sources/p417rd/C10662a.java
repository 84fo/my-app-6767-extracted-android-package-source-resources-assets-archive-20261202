package p417rd;

import com.google.android.gms.common.api.Status;
import java.util.Locale;
import p268l9.C7481b;

/* JADX INFO: renamed from: rd.a */
/* JADX INFO: loaded from: classes2.dex */
public class C10662a extends C7481b {
    public C10662a(int i10) {
        super(new Status(i10, String.format(Locale.getDefault(), "Age Signals Error: %d", Integer.valueOf(i10))));
        if (i10 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }

    /* JADX INFO: renamed from: c */
    public int m42063c() {
        return super.m31188b();
    }
}
