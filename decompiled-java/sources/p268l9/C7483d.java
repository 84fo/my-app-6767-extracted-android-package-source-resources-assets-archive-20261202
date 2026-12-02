package p268l9;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import p242k9.C7038b;
import p291m9.C7909b;
import p329o9.C9177s;
import p519w1.C12396a;

/* JADX INFO: renamed from: l9.d */
/* JADX INFO: loaded from: classes.dex */
public class C7483d extends Exception {

    /* JADX INFO: renamed from: a */
    public final C12396a f28693a;

    public C7483d(@NonNull C12396a c12396a) {
        this.f28693a = c12396a;
    }

    @Override // java.lang.Throwable
    @NonNull
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        for (C7909b c7909b : this.f28693a.keySet()) {
            C7038b c7038b = (C7038b) C9177s.m37507l((C7038b) this.f28693a.get(c7909b));
            z10 &= !c7038b.m29530F3();
            arrayList.add(c7909b.m32428b() + ": " + String.valueOf(c7038b));
        }
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }
}
